package org.koin.androidx.viewmodel.parameter;

import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.reflect.KClass;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 extends C9245HISPj7KHQ7 {
    @NotNull
    private final CreationExtras extras;

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000f, code lost:
        r2 = (r2 = (oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7) r2.invoke()).BsUTWEAMAI();
     */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public HISPj7KHQ7(kotlin.jvm.functions.Function0 r2, androidx.lifecycle.viewmodel.CreationExtras r3) {
        /*
            r1 = this;
            java.lang.String r0 = "extras"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            if (r2 == 0) goto L_0x001c
            java.lang.Object r2 = r2.invoke()
            oOOO0O0O.oOOOO0Oo.HISPj7KHQ7 r2 = (oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7) r2
            if (r2 == 0) goto L_0x001c
            java.util.List r2 = r2.BsUTWEAMAI()
            if (r2 == 0) goto L_0x001c
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.ArrayList r2 = oOOO0O0O.oO0oO0.OooOO0.o0000ooO(r2)
            goto L_0x0021
        L_0x001c:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L_0x0021:
            r0 = 2
            r1.<init>(r0, r2)
            r1.extras = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.koin.androidx.viewmodel.parameter.HISPj7KHQ7.<init>(kotlin.jvm.functions.Function0, androidx.lifecycle.viewmodel.CreationExtras):void");
    }

    public final Object DxDJysLV5r(KClass kClass) {
        C8255OooO0o0.OooOOO0(kClass, "clazz");
        return kClass.equals(C8256OooO0oO.Wja3o2vx62(SavedStateHandle.class)) ? SavedStateHandleSupport.createSavedStateHandle(this.extras) : new AndroidParametersHolder$getOrNull$1(this, kClass).invoke();
    }
}
