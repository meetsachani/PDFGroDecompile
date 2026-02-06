package androidx.profileinstaller;

import android.content.Context;
import android.view.Choreographer;
import androidx.startup.Initializer;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.o00OoO0o.BsUTWEAMAI;

public class ProfileInstallerInitializer implements Initializer<C2264OooO0o0> {
    private static final int DELAY_MS = 5000;

    public final Object create(Context context) {
        Choreographer.getInstance().postFrameCallback(new BsUTWEAMAI(0, this, context.getApplicationContext()));
        return new C2264OooO0o0(5);
    }

    public final List dependencies() {
        return Collections.emptyList();
    }
}
