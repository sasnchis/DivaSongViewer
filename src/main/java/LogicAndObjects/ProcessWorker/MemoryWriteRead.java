package LogicAndObjects.ProcessWorker;

import LogicAndObjects.ProcessWorker.Exceptions.DllNotFoundException;
import LogicAndObjects.ProcessWorker.Exceptions.MemoryAccessException;
import LogicAndObjects.CustomExceptions.ProcessNotFound;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.Psapi;
import com.sun.jna.platform.win32.WinDef.HMODULE;
import com.sun.jna.platform.win32.WinNT;
import com.sun.jna.ptr.IntByReference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MemoryWriteRead {
    protected WinNT.HANDLE processHandle;
    protected Pointer baseAddress;

    public MemoryWriteRead(int pid) throws MemoryAccessException, ProcessNotFound {
        if (pid == -1) {
            LogWorker.out(LogLevel.CRITICAL, LogType.PROCESS_AND_MEMORY, getClass(), "Process  not found.");
            return;
        }
        this.processHandle = DivaProcess.openProcess(pid);
        this.baseAddress = DivaProcess.getDivaAddress();
    }

    /**
     * Method for reading from memory at an offset relative to the base memory address.
     * @param offset - offset of base pointer.
     * @return value in memory at current address.
     * @throws MemoryAccessException when unsuccessful writing to memory.
     */
    public int readInt(long offset) throws MemoryAccessException {
        Pointer address = baseAddress.share(offset);
        return readInt(address);
    }
    /**
     * Method for universal read to memory
     * @param address - pointer to write in memory.
     * @return value in memory at current address.
     * @throws MemoryAccessException when unsuccessful writing to memory.
     */
    public int readInt(Pointer address) throws MemoryAccessException {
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
            LogWorker.out(LogLevel.CRITICAL, LogType.PROCESS_AND_MEMORY, getClass(), "Failed to read memory at: " + address);
            throw new MemoryAccessException("Failed to read memory at: " + address);
        }
        return buffer.getValue();
    }

    /**
     * Method for writing to memory at an offset relative to the base memory address.
     * @param offset - offset of base pointer.
     * @param value - value to write in memory.
     * @throws MemoryAccessException when unsuccessful writing to memory.
     */
    protected void writeInt(long offset, int value) throws MemoryAccessException {
        Pointer address = baseAddress.share(offset);
        writeInt(address, value);
    }

    /**
     * Method for universal writing to memory
     * @param address - pointer to write in memory.
     * @param value - value to write in memory.
     * @throws MemoryAccessException when unsuccessful writing to memory.
     */
    protected void writeInt(Pointer address, int value) throws MemoryAccessException {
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
            LogWorker.out(LogLevel.CRITICAL, LogType.PROCESS_AND_MEMORY, getClass(), "Failed to write memory at:" + address);
            throw new MemoryAccessException("Failed to write memory at: " + address);
        }
    }

    /**
     * For testing
     * @return base address of program
     */
    public Pointer getBaseAddress() {
        return baseAddress;
    }

    /**
     * @return list of modules attached to process
     */
    private List<HMODULE> getModules() {
        List<HMODULE> modules = new ArrayList<>();
        IntByReference neededBytes = new IntByReference();
        if (!Psapi.INSTANCE.EnumProcessModules(processHandle, null, 0, neededBytes)) {
            return modules;
        }
        int moduleCount = neededBytes.getValue() / 4;
        HMODULE[] moduleArray = new HMODULE[moduleCount];
        if (Psapi.INSTANCE.EnumProcessModules(processHandle, moduleArray, moduleArray.length * 4, neededBytes)) {
            for (HMODULE h : moduleArray) {
                if (h != null) {
                    modules.add(h);
                }
            }
        }
        return modules;
    }

    /**
     * Method for getting all DLLs attached to program.
     * Ignore "Windows" folder DLLs.
     * @return map of Name DLL and DLL module.
     */
    protected HashMap<String, HMODULE> getDllList() {
        HashMap<String, HMODULE> output = new HashMap<>();
        getModules().forEach(module -> {
            char[] pathBuffer = new char[1024];
            int size = Psapi.INSTANCE.GetModuleFileNameExW(
                    processHandle,
                    module,
                    pathBuffer,
                    pathBuffer.length
            );
            if (size > 0) {
                String moduleName = Native.toString(pathBuffer);
                if (!moduleName.contains("Windows"))
                    output.put(moduleName, module);
            }
        });
        return output;
    }

    /**
     * Method for finding specific DLL
     *
     * @param name of module. Ignore letter case.
     * @return found module in process
     * @throws DllNotFoundException can't find specific dll with name
     */
    protected HMODULE getDll(String name) throws DllNotFoundException {
        name = name.toLowerCase();
        HashMap<String, HMODULE> dllList = getDllList();
        for (String s : dllList.keySet()) {
            if (s.toLowerCase().contains(name))
                return dllList.get(s);
        }
        throw new DllNotFoundException(name);
    }

    /**
     * Close process handle
     */
    public void close() {
        if (processHandle != null) {
            Kernel32.INSTANCE.CloseHandle(processHandle);
        }
    }
}
