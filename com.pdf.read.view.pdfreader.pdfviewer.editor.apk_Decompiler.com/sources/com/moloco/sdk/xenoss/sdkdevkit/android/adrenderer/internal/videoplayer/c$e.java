package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import android.os.Looper;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6953OooO0Oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4152OooOO0o;
import oOOO0O0O.o0OOo0O.C4159OooOo0o;
import oOOO0O0O.o0Oo0OOo.C4611OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class c$e extends FunctionReferenceImpl implements Function0<Unit> {
    public c$e(Object obj) {
        super(0, obj, cWbN6pumKk.class, "initOrResumeExoPlayer", "initOrResumeExoPlayer()V", 0);
    }

    public final void a() {
        cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.receiver;
        cwbn6pumkk.getClass();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "SimplifiedExoPlayer", "Init exo player", (Throwable) null, false, 12, (Object) null);
        C4611OooOoO0 oooOoO0 = cwbn6pumkk.o0000o;
        if (oooOoO0 != null) {
            if (cwbn6pumkk.o0000oo0 == null) {
                C4152OooOO0o oooOO0o = new C4152OooOO0o(cwbn6pumkk.o0000OO0);
                C3607eyd3OXAZgV.OooO0Oo(!oooOO0o.OooOO0o);
                Looper looper = cwbn6pumkk.o0000oOo;
                looper.getClass();
                oooOO0o.OyIbF7L6XB = looper;
                C3607eyd3OXAZgV.OooO0Oo(!oooOO0o.OooOO0o);
                oooOO0o.OooOO0 = true;
                C3607eyd3OXAZgV.OooO0Oo(!oooOO0o.OooOO0o);
                oooOO0o.OooOO0o = true;
                C4159OooOo0o oooOo0o = new C4159OooOo0o(oooOO0o);
                oooOoO0.setPlayer(oooOo0o);
                cwbn6pumkk.o0000oo0 = oooOo0o;
                oooOo0o.o00000oo(false);
                oooOo0o.OoooO00(cwbn6pumkk.o000O000);
                oooOo0o.o0000OO0(cwbn6pumkk.o0000oOO ? 0.0f : 1.0f);
                cwbn6pumkk.HISPj7KHQ7(oooOo0o, cwbn6pumkk.o0000oO0);
                long j = cwbn6pumkk.o000O0o;
                int OooooO0 = oooOo0o.OooooO0();
                oooOo0o.o0000Oo();
                oooOo0o.o00000O(j, OooooO0, false);
                if (cwbn6pumkk.o000) {
                    oooOo0o.o00000oo(true);
                } else {
                    oooOo0o.o00000oo(false);
                }
                if (C8255OooO0o0.OooO0o(cwbn6pumkk.o0000Oo.getValue(), C6953OooO0Oo.HISPj7KHQ7)) {
                    OooO0o oooO0o = new OooO0o(oooOo0o.o0OoOo0());
                    C7031OooOo0o oooOo0o2 = cwbn6pumkk.o0000Oo0;
                    oooOo0o2.getClass();
                    oooOo0o2.OooO0o0((Object) null, oooO0o);
                }
            }
            oooOoO0.OooO0OO();
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.INSTANCE;
    }
}
