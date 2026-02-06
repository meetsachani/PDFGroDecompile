package oOOO0O0O.o00O00OO;

import android.system.ErrnoException;
import android.system.OsConstants;

/* renamed from: oOOO0O0O.o00O00OO.OooO0oO  reason: case insensitive filesystem */
public abstract class C1922OooO0oO {
    /* access modifiers changed from: private */
    public static boolean Wja3o2vx62(Throwable th) {
        return (th instanceof ErrnoException) && ((ErrnoException) th).errno == OsConstants.EACCES;
    }
}
