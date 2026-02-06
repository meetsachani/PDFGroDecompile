package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.content.Context;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0O0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOO;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.json.JSONObject;

public abstract class BsUTWEAMAI implements OooO0O0 {
    public final r o0000OO;
    public final String o0000OO0;
    public Function0 o0000OOO;
    public Function1 o0000OOo;
    public final boolean o0000Oo;
    public final OooOOOO o0000Oo0;
    public final R7N8DF4OVS o0000OoO;
    public final OooOOO o0000o;
    public final String o0000o0 = "MraidBaseAd";
    public final C8577R7N8DF4OVS o0000o0O;
    public t o0000o0o;

    public BsUTWEAMAI(Context context, String str, r rVar, Function0 function0, Function1 function1, OooOOOO oooOOOO, boolean z, R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "adm");
        C8255OooO0o0.OooOOO0(rVar, "mraidPlacementType");
        C8255OooO0o0.OooOOO0(function0, "onClick");
        C8255OooO0o0.OooOOO0(function1, "onError");
        C8255OooO0o0.OooOOO0(oooOOOO, "externalLinkHandler");
        this.o0000OO0 = str;
        this.o0000OO = rVar;
        this.o0000OOO = function0;
        this.o0000OOo = function1;
        this.o0000Oo0 = oooOOOO;
        this.o0000Oo = z;
        this.o0000OoO = r7n8df4ovs;
        int i = C8374OooOooO.HISPj7KHQ7;
        C8577R7N8DF4OVS HISPj7KHQ7 = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7);
        this.o0000o0O = HISPj7KHQ7;
        this.o0000o = new OooOOO(r7n8df4ovs.o0000Oo, context, HISPj7KHQ7);
    }

    public final Object DxDJysLV5r(C9872eyd3OXAZgV eyd3oxazgv) {
        Object OooOOo0 = HISPj7KHQ7.HISPj7KHQ7(this.o0000o0O, (C9869SJowARcXwM) null, new e$c(this, (C9872eyd3OXAZgV<? super e$c>) null), 3).OooOOo0(eyd3oxazgv);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return OooOOo0;
    }

    public abstract void SJowARcXwM();

    public final void cWbN6pumKk(t tVar) {
        this.o0000o0o = tVar;
        if (tVar != null) {
            R7N8DF4OVS r7n8df4ovs = this.o0000OoO;
            r7n8df4ovs.getClass();
            r7n8df4ovs.cWbN6pumKk("mraidbridge.setState(" + JSONObject.quote(tVar.b()) + ')');
        }
    }

    public final void destroy() {
        C6887OooO0oo.OooO0oo(this.o0000o0O, (CancellationException) null);
        this.o0000OoO.destroy();
        this.o0000o.destroy();
    }

    public void eyd3OXAZgV() {
    }
}
