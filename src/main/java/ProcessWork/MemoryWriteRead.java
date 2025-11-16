package ProcessWork;

import CustomExceptions.LogsTypes;
import CustomExceptions.MemoryAccessException;
import CustomExceptions.ProcessNotFound;
import Utility.Logs;
import com.sun.jna.Memory;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.WinNT;
import com.sun.jna.ptr.IntByReference;

public class MemoryWriteRead {
    private WinNT.HANDLE processHandle;
    private Pointer baseAddress;

    public MemoryWriteRead(int pid) throws MemoryAccessException, ProcessNotFound {
        if (pid == -1) {
            Logs.out(LogsTypes.CRITICAL, "Process  not found. " + this.getClass());
            return;
        }
        this.processHandle = DivaProcess.openProcess(pid);
        this.baseAddress = DivaProcess.getDivaAddress();
    }

    protected int readInt(long offset) {
        Pointer address = baseAddress.share(offset);
        IntByReference buffer = new IntByReference();
        IntByReference bytesRead = new IntByReference();

        boolean success = Kernel32.INSTANCE.ReadProcessMemory(
                processHandle,
                address,
                buffer.getPointer(),
                4,
                bytesRead
        );

        if (!success || bytesRead.getValue() != 4) {
            Logs.out(LogsTypes.CRITICAL, "Failed to read memory at: 0x" + Long.toHexString(offset));
            throw new RuntimeException("Failed to read memory at: 0x" + Long.toHexString(offset));
        }

        return buffer.getValue();
    }

    protected void writeInt(long offset, int value) {
        Pointer address = baseAddress.share(offset);
        Memory buffer = new Memory(4);
        buffer.setInt(0, value);
        IntByReference bytesWritten = new IntByReference();

        boolean success = Kernel32.INSTANCE.WriteProcessMemory(
                processHandle,
                address,
                buffer,
                4,
                bytesWritten
        );

        if (!success || bytesWritten.getValue() != 4) {
            Logs.out(LogsTypes.CRITICAL, "Failed to write memory at: 0x" + Long.toHexString(offset));
            throw new RuntimeException("Failed to write memory at: 0x" + Long.toHexString(offset));
        }
    }

    public void close() {
        if (processHandle != null) {
            Kernel32.INSTANCE.CloseHandle(processHandle);
        }
    }
}
