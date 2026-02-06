package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.internal.services.OooOOO0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0OO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.Wja3o2vx62;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.SJowARcXwM;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;

public final class DxDJysLV5r implements OooO0OO {
    public final C6914OooO0oO o0000OO;
    public final Context o0000OO0;
    public final i o0000OOO = i.STATIC;
    public final C8577R7N8DF4OVS o0000OOo;
    public final C6925OooOo0O o0000Oo;
    public final Wja3o2vx62 o0000Oo0;
    public final C7031OooOo0o o0000OoO;
    public final C8218SJowARcXwM o0000o0;
    public final C7031OooOo0o o0000o0O;

    public DxDJysLV5r(Context context, OyIbF7L6XB oyIbF7L6XB, String str, C6920OooOOOo oooOOOo, HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "customUserEventBuilderService");
        C8255OooO0o0.OooOOO0(str, "adm");
        this.o0000OO0 = context;
        this.o0000OO = hISPj7KHQ7;
        int i = C8374OooOooO.HISPj7KHQ7;
        C8577R7N8DF4OVS HISPj7KHQ7 = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7);
        this.o0000OOo = HISPj7KHQ7;
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(context, new OooOOO0(oooOOOo, oyIbF7L6XB), new SJowARcXwM(), false, 50);
        this.o0000Oo0 = wja3o2vx62;
        this.o0000Oo = new C6925OooOo0O(str, HISPj7KHQ7, wja3o2vx62);
        Boolean bool = Boolean.FALSE;
        this.o0000OoO = C8503Oooooo0.HISPj7KHQ7(bool);
        this.o0000o0 = kotlin.HISPj7KHQ7.Wja3o2vx62(new a0$a(this));
        this.o0000o0O = C8503Oooooo0.HISPj7KHQ7(bool);
    }

    public final void HISPj7KHQ7(long j, eyd3OXAZgV eyd3oxazgv) {
        this.o0000Oo.HISPj7KHQ7(j, eyd3oxazgv);
    }

    public final void destroy() {
        C6887OooO0oo.OooO0oo(this.o0000OOo, (CancellationException) null);
        this.o0000Oo0.destroy();
    }

    public final i getCreativeType() {
        return this.o0000OOO;
    }

    public final C8501OooooOo isLoaded() {
        return this.o0000Oo.o0000Oo0;
    }

    public final C8501OooooOo k() {
        return this.o0000o0O;
    }

    public final C8501OooooOo m() {
        return (C8501OooooOo) this.o0000o0.getValue();
    }
}
