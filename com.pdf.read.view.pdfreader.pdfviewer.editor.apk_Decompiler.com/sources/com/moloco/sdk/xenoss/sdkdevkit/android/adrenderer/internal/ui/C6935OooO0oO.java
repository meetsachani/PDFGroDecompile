package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oO00o.C8207OooO0oO;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.OooO0oO  reason: case insensitive filesystem */
public final class C6935OooO0oO implements C8510cWbN6pumKk {
    public final /* synthetic */ o00000O o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6935OooO0oO(o00000O o00000o, int i) {
        this.o0000OO0 = i;
        this.o0000OO = o00000o;
    }

    public final Object emit(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        switch (this.o0000OO0) {
            case 0:
                ((C8207OooO0oO) obj).HISPj7KHQ7();
                ((Function0) this.o0000OO.getValue()).invoke();
                return Unit.INSTANCE;
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                Object invoke = ((Function1) this.o0000OO.getValue()).invoke(bool);
                return invoke == CoroutineSingletons.COROUTINE_SUSPENDED ? invoke : Unit.INSTANCE;
        }
    }
}
