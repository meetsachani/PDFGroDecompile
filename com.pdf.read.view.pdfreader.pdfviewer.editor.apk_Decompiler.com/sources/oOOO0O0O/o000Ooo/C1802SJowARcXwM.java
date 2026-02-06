package oOOO0O0O.o000ooO;

import android.system.ErrnoException;
import android.system.Os;
import java.io.FileDescriptor;

/* renamed from: oOOO0O0O.o000ooO.SJowARcXwM  reason: case insensitive filesystem */
public abstract class C1802SJowARcXwM {
    public static void HISPj7KHQ7(FileDescriptor fileDescriptor) throws ErrnoException {
        Os.close(fileDescriptor);
    }

    public static FileDescriptor Wja3o2vx62(FileDescriptor fileDescriptor) throws ErrnoException {
        return Os.dup(fileDescriptor);
    }

    public static long eyd3OXAZgV(FileDescriptor fileDescriptor, long j, int i) throws ErrnoException {
        return Os.lseek(fileDescriptor, j, i);
    }
}
