package oOOO0O0O.o00ooO00;

import android.util.Log;
import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.o00oOoo0.C3190OooOOOO;

/* renamed from: oOOO0O0O.o00ooO00.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3326eyd3OXAZgV implements C3190OooOOOO {
    private static final Set<String> loggedMessages = new HashSet();

    public final void HISPj7KHQ7(String str, Throwable th) {
        Set<String> set = loggedMessages;
        if (!set.contains(str)) {
            Log.w("LOTTIE", str, th);
            set.add(str);
        }
    }
}
