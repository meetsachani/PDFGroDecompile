package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.SJowARcXwM;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.C7031OooOo0o;

public final /* synthetic */ class h$i extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public h$i(Object obj) {
        super(1, obj, OyIbF7L6XB.class, "onMuteChange", "onMuteChange(Z)V", 0);
    }

    public final void a(boolean z) {
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) ((OyIbF7L6XB) this.receiver);
        C7031OooOo0o oooOo0o = bsUTWEAMAI.o0000o0O;
        Boolean valueOf = Boolean.valueOf(z);
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, valueOf);
        String str = bsUTWEAMAI.o0000o0;
        SJowARcXwM sJowARcXwM = bsUTWEAMAI.o000O0O;
        if (z) {
            Integer valueOf2 = Integer.valueOf(bsUTWEAMAI.o000O00O);
            List list = sJowARcXwM.eyd3OXAZgV;
            if (list != null) {
                sJowARcXwM.OooO0O0.HISPj7KHQ7(list, (x) null, valueOf2, str);
                return;
            }
            return;
        }
        Integer valueOf3 = Integer.valueOf(bsUTWEAMAI.o000O00O);
        List list2 = sJowARcXwM.DxDJysLV5r;
        if (list2 != null) {
            sJowARcXwM.OooO0O0.HISPj7KHQ7(list2, (x) null, valueOf3, str);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }
}
