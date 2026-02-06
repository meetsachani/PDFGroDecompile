package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6920OooOOOo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooOOO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.OyIbF7L6XB;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

public final /* synthetic */ class h$k extends FunctionReferenceImpl implements Function0<Unit> {
    public h$k(Object obj) {
        super(0, obj, OyIbF7L6XB.class, "onVastPrivacyIconClick", "onVastPrivacyIconClick()V", 0);
    }

    public final void a() {
        OooOOO oooOOO = ((BsUTWEAMAI) ((OyIbF7L6XB) this.receiver)).o000;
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
