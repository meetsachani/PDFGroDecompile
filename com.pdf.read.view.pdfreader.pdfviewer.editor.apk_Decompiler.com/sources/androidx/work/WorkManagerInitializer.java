package androidx.work;

import android.content.Context;
import androidx.startup.Initializer;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0Oo0.C2846Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class WorkManagerInitializer implements Initializer<C8255OooO0o0> {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("WrkMgrInitializer");

    public final Object create(Context context) {
        C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(TAG, "Initializing WorkManager with default configuration.");
        OooOOO0.o00ooo(context, new C2846Wja3o2vx62(new C2264OooO0o0(13)));
        return OooOOO0.Ooooooo(context);
    }

    public final List dependencies() {
        return Collections.emptyList();
    }
}
