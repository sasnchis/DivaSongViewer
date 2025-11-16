package ProcessWork;

import CustomExceptions.LogsTypes;
import CustomExceptions.MemoryAccessException;
import CustomExceptions.ProcessNotFound;
import Utility.Logs;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.Tlhelp32;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinNT;

public class DivaProcess {

    public static int getDivaProcess() throws ProcessNotFound {
        return findProcessId("DivaMegaMix.exe");
    }

    public static Pointer getDivaAddress() throws ProcessNotFound {
        return getProcessBaseAddress(getDivaProcess());
    }

    private static int findProcessId(String processName) throws ProcessNotFound {
        WinNT.HANDLE snapshot = null;
        try {
            // Try get kernel
            snapshot = Kernel32.INSTANCE.CreateToolhelp32Snapshot(Tlhelp32.TH32CS_SNAPPROCESS, new WinDef.DWORD(0));

            if (snapshot == null || WinNT.INVALID_HANDLE_VALUE.equals(snapshot)) {
                Logs.out(LogsTypes.CRITICAL, "Failed to create process snapshot.\n Exception in DivaProcess.findProcessId()");
                throw new ProcessNotFound(processName);
            }

            Tlhelp32.PROCESSENTRY32.ByReference processEntry =
                    new Tlhelp32.PROCESSENTRY32.ByReference();


            if (!Kernel32.INSTANCE.Process32First(snapshot, processEntry)) {
                Logs.out(LogsTypes.CRITICAL, "Failed to get first process.\n Exception in DivaProcess.findProcessId()");
                throw new ProcessNotFound(processName);
            }

            do {
                String currentProcessName = Native.toString(processEntry.szExeFile);
                if (processName.equals(currentProcessName)) {
                    Logs.out(LogsTypes.INFO, "DivaMegaMix.exe ID = " + processEntry.th32ProcessID.intValue());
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

    private static Pointer getProcessBaseAddress(int pid) {
        WinNT.HANDLE snapshot = null;

        try {
            // Try get kernel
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

    public static WinNT.HANDLE openProcess(int pid) throws MemoryAccessException {
        return openProcess(pid, 0x0010 | 0x0020 | 0x0008); // Чтение + запись + операция
    }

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
            Logs.out(LogsTypes.CRITICAL, "Failed to open process with PID: " + pid + "/" + getProcessName(pid));
            throw new MemoryAccessException(pid);
        }

        return handle;
    }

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
