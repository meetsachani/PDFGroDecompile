package oOOO0O0O.o0Oo0Oo0;

import android.system.ErrnoException;
import android.system.OsConstants;
import androidx.annotation.Nullable;

/* renamed from: oOOO0O0O.o0Oo0Oo0.OooOOo  reason: case insensitive filesystem */
public abstract class C4662OooOOo {
    /* access modifiers changed from: private */
    public static boolean Wja3o2vx62(@Nullable Throwable th) {
        return (th instanceof ErrnoException) && ((ErrnoException) th).errno == OsConstants.EACCES;
    }
}
