package oOOO0O0O.o0000Oo0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o0000OoO.C1276eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000Oo0.OooOOoo  reason: case insensitive filesystem */
public final class C1228OooOOoo implements ComponentCallbacks2 {
    public final /* synthetic */ C1276eyd3OXAZgV o0000OO;
    public final /* synthetic */ Ref$ObjectRef o0000OO0;

    public C1228OooOOoo(Ref$ObjectRef ref$ObjectRef, C1276eyd3OXAZgV eyd3oxazgv) {
        this.o0000OO0 = ref$ObjectRef;
        this.o0000OO = eyd3oxazgv;
    }

    public final void onConfigurationChanged(Configuration configuration) {
        C8255OooO0o0.OooOOO0(configuration, "configuration");
        Ref$ObjectRef ref$ObjectRef = this.o0000OO0;
        Configuration configuration2 = (Configuration) ref$ObjectRef.element;
        this.o0000OO.eyd3OXAZgV(configuration2 != null ? configuration2.updateFrom(configuration) : -1);
        ref$ObjectRef.element = configuration;
    }

    public final void onLowMemory() {
        this.o0000OO.HISPj7KHQ7();
    }

    public final void onTrimMemory(int i) {
        this.o0000OO.HISPj7KHQ7();
    }
}
