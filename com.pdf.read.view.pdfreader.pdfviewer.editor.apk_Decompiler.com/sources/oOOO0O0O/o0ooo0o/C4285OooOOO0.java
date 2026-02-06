package oOOO0O0O.o0OOo0o;

import android.media.MediaDrm;
import androidx.annotation.Nullable;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0o.OooOOO0  reason: case insensitive filesystem */
public abstract class C4285OooOOO0 {
    public static boolean HISPj7KHQ7(@Nullable Throwable th) {
        return th instanceof MediaDrm.MediaDrmStateException;
    }

    public static int Wja3o2vx62(Throwable th) {
        return C4650Oooo0o0.OooO0o(C4650Oooo0o0.OooO0oO(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
    }
}
