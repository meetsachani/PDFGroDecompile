package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6920OooOOOo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooOOO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

public final /* synthetic */ class f$e extends FunctionReferenceImpl implements Function0<Unit> {
    public f$e(Object obj) {
        super(0, obj, eyd3OXAZgV.class, "onVastPrivacyIconClick", "onVastPrivacyIconClick()V", 0);
    }

    public final void a() {
        OooOOO oooOOO = ((HISPj7KHQ7) ((eyd3OXAZgV) this.receiver)).o0000o;
        String str = oooOOO.o0000OO;
        if (str != null) {
            Function0 function0 = oooOOO.o0000Oo0;
            if (function0 != null) {
                function0.invoke();
            }
            ((C6920OooOOOo) oooOOO.o0000OOo).HISPj7KHQ7(str);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.INSTANCE;
    }
}
