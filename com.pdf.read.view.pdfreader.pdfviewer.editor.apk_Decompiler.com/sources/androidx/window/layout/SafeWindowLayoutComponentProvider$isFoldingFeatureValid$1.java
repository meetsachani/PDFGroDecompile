package androidx.window.layout;

import android.graphics.Rect;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;

final class SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1(HISPj7KHQ7 hISPj7KHQ7) {
        super(0);
        this.this$0 = hISPj7KHQ7;
    }

    public final Boolean invoke() {
        boolean z;
        Class Wja3o2vx62 = HISPj7KHQ7.Wja3o2vx62(this.this$0);
        Method method = Wja3o2vx62.getMethod("getBounds", (Class[]) null);
        Method method2 = Wja3o2vx62.getMethod("getType", (Class[]) null);
        Method method3 = Wja3o2vx62.getMethod("getState", (Class[]) null);
        C8255OooO0o0.OooOO0o(method, "getBoundsMethod");
        if (C5505OooOOO0.Ooooooo(OooO0O0.OooOO0o(C8256OooO0oO.Wja3o2vx62(Rect.class)), method) && Modifier.isPublic(method.getModifiers())) {
            C8255OooO0o0.OooOO0o(method2, "getTypeMethod");
            Class cls = Integer.TYPE;
            if (C5505OooOOO0.Ooooooo(OooO0O0.OooOO0o(C8256OooO0oO.Wja3o2vx62(cls)), method2) && Modifier.isPublic(method2.getModifiers())) {
                C8255OooO0o0.OooOO0o(method3, "getStateMethod");
                if (C5505OooOOO0.Ooooooo(OooO0O0.OooOO0o(C8256OooO0oO.Wja3o2vx62(cls)), method3) && Modifier.isPublic(method3.getModifiers())) {
                    z = true;
                    return Boolean.valueOf(z);
                }
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
