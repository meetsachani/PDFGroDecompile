package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.startup.AppInitializer;
import androidx.startup.Initializer;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o000oo0o.C1768OooO00o;
import oOOO0O0O.o000oo0o.C1772OooO0oO;
import oOOO0O0O.o000oo0o.C1773OooO0oo;
import oOOO0O0O.o000oo0o.OooOO0O;

public class EmojiCompatInitializer implements Initializer<Boolean> {
    private static final long STARTUP_THREAD_CREATION_DELAY_MS = 500;
    private static final String S_INITIALIZER_THREAD_NAME = "EmojiCompatInitializer";

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o000oo0o.OooO00o, oOOO0O0O.o000oo0o.OooO] */
    public final Object create(Context context) {
        ? oooO00o = new C1768OooO00o(new OooOO0O(context));
        oooO00o.Wja3o2vx62 = 1;
        C1772OooO0oO.R7N8DF4OVS(oooO00o);
        Lifecycle lifecycle = ((LifecycleOwner) AppInitializer.getInstance(context).initializeComponent(ProcessLifecycleInitializer.class)).getLifecycle();
        lifecycle.addObserver(new C1773OooO0oo(this, lifecycle));
        return Boolean.TRUE;
    }

    public final List dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
