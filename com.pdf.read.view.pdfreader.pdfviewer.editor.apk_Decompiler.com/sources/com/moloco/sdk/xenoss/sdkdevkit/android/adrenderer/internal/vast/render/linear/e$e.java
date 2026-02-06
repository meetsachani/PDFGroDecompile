package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear;

import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6940OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class e$e extends Lambda implements Function0<Unit> {
    public final /* synthetic */ BsUTWEAMAI a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e$e(BsUTWEAMAI bsUTWEAMAI) {
        super(0);
        this.a = bsUTWEAMAI;
    }

    public final void a() {
        BsUTWEAMAI bsUTWEAMAI = this.a;
        R7N8DF4OVS r7n8df4ovs = bsUTWEAMAI.o0000ooO;
        Integer valueOf = Integer.valueOf(bsUTWEAMAI.o000O00O);
        String str = this.a.o0000o0;
        List list = (List) r7n8df4ovs.o0000OOO;
        if (list != null) {
            ((C6940OooO0oo) r7n8df4ovs.o0000OOo).HISPj7KHQ7(list, (x) null, valueOf, str);
            r7n8df4ovs.o0000OOO = null;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.INSTANCE;
    }
}
