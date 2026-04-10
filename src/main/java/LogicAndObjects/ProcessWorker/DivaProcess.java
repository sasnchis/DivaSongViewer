package LogicAndObjects.ProcessWorker;

import LogicAndObjects.ProcessWorker.Exceptions.MemoryAccessException;
import LogicAndObjects.CustomExceptions.ProcessNotFound;
import LogicAndObjects.LogsAndNotifications.LogLevel;
import LogicAndObjects.LogsAndNotifications.LogType;
import LogicAndObjects.LogsAndNotifications.LogWorker;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.Tlhelp32;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinNT;

public class DivaProcess {
    /**
     * @return pid of diva process
     * @throws ProcessNotFound can't find DivaMegaMix.exe
     */
    public static int getDivaProcess() throws ProcessNotFound {
        return findProcessId("DivaMegaMix.exe");
    }

    /**
     * @return get base address pointer of game
     * @throws ProcessNotFound can't find DivaMegaMix.exe
     */
    public static Pointer getDivaAddress() throws ProcessNotFound {
        return getProcessBaseAddress(getDivaProcess());
    }

    /**
     * Checking all process on PC and find required process by name.
     * Letter case is important. (equals method)
     *
     * @param processName - name of process (can be used for other programs)
     * @return pid of process
     * @throws ProcessNotFound can't find DivaMegaMix.exe
     */
    private static int findProcessId(String processName) throws ProcessNotFound {
        WinNT.HANDLE snapshot = null;
        try {
            snapshot = Kernel32.INSTANCE.CreateToolhelp32Snapshot(Tlhelp32.TH32CS_SNAPPROCESS, new WinDef.DWORD(0));
            if (snapshot == null || WinNT.INVALID_HANDLE_VALUE.equals(snapshot)) {
                LogWorker.out(LogLevel.CRITICAL, LogType.PROCESS_AND_MEMORY, DivaProcess.class, "Failed to create process snapshot. Exception in DivaProcess.findProcessId()");
                throw new ProcessNotFound(processName);
            }
            Tlhelp32.PROCESSENTRY32.ByReference processEntry =
                    new Tlhelp32.PROCESSENTRY32.ByReference();
            if (!Kernel32.INSTANCE.Process32First(snapshot, processEntry)) {
                LogWorker.out(LogLevel.CRITICAL, LogType.PROCESS_AND_MEMORY, DivaProcess.class, "Failed to get first process. Exception in DivaProcess.findProcessId()");
                throw new ProcessNotFound(processName);
            }
            do {
                String currentProcessName = Native.toString(processEntry.szExeFile);
                if (processName.equals(currentProcessName)) {
                    LogWorker.out(LogLevel.INFO, LogType.PROCESS_AND_MEMORY, DivaProcess.class, "\"DivaMegaMix.exe ID = \" + processEntry.th32ProcessID.intValue()");
                    return processEntry.th32ProcessID.intValue(); // Get Process Id
                }
            } while (Kernel32.INSTANCE.Process32Next(snapshot, processEntry));

        } finally { // Close
            if (snapshot != null && !WinNT.INVALID_HANDLE_VALUE.equals(snapshot)) {
                Kernel32.INSTANCE.CloseHandle(snapshot);
            }
        }
        throw new ProcessNotFound(processName);
    }

    /**
     * Checking all programs and find by id.
     * @param pid - id of process
     * @return base address of process
     */
    private static Pointer getProcessBaseAddress(int pid) {
        WinNT.HANDLE snapshot = null;
        try {
            snapshot = Kernel32.INSTANCE.CreateToolhelp32Snapshot(Tlhelp32.TH32CS_SNAPMODULE, new WinDef.DWORD(pid));
            if (snapshot == null || WinNT.INVALID_HANDLE_VALUE.equals(snapshot)) {
                return Pointer.NULL;
            }
            Tlhelp32.MODULEENTRY32W.ByReference moduleEntry =
                    new Tlhelp32.MODULEENTRY32W.ByReference();
            if (Kernel32.INSTANCE.Module32FirstW(snapshot, moduleEntry)) {
                return moduleEntry.modBaseAddr;
            }
        } finally {
            if (snapshot != null && !WinNT.INVALID_HANDLE_VALUE.equals(snapshot)) {
                Kernel32.INSTANCE.CloseHandle(snapshot);
            }
        }
        return Pointer.NULL;
    }

    /**
     *
     * @param pid - process id
     * @return process handle for read/write operations with memory.
     * @throws MemoryAccessException when read/write not allowed. "Run as Administrator" can fix this.
     */
    public static WinNT.HANDLE openProcess(int pid) throws MemoryAccessException {
        return openProcess(pid, 0x0010 | 0x0020 | 0x0008);
    }

    /**
     * @param pid - process id
     * @param permissions - custom permissions
     * @return process handle for custom operations with memory.
     * @throws MemoryAccessException when read/write not allowed. "Run as Administrator" can fix this.
     */
    public static WinNT.HANDLE openProcess(int pid, int permissions) throws MemoryAccessException {
        if (pid <= 0) {
            return null;
        }
        WinNT.HANDLE handle = Kernel32.INSTANCE.OpenProcess(
                permissions,
                false,
                pid
        );
        if (handle == null) {
            LogWorker.out(LogLevel.CRITICAL, LogType.PROCESS_AND_MEMORY, DivaProcess.class,
                    "Failed to open process with PID: " + pid + "/" + getProcessName(pid));
            throw new MemoryAccessException(pid);
        }
        return handle;
    }

    /**
     *
     * @param pid - id of process
     * @return - name of process, found by id.
     */
    public static String getProcessName(int pid) {
        WinNT.HANDLE snapshot = Kernel32.INSTANCE.CreateToolhelp32Snapshot(
                Tlhelp32.TH32CS_SNAPPROCESS, new WinDef.DWORD(0));
        try {
            Tlhelp32.PROCESSENTRY32.ByReference processEntry =
                    new Tlhelp32.PROCESSENTRY32.ByReference();
            if (Kernel32.INSTANCE.Process32First(snapshot, processEntry)) {
                do {
                    if (processEntry.th32ProcessID.intValue() == pid) {
                        return Native.toString(processEntry.szExeFile);
                    }
                } while (Kernel32.INSTANCE.Process32Next(snapshot, processEntry));
            }
        } finally {
            Kernel32.INSTANCE.CloseHandle(snapshot);
        }

        return null;
    }
}
