package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import androidx.compose.runtime.saveable.BsUTWEAMAI;
import androidx.compose.runtime.snapshots.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.SJowARcXwM;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOoo.C0803DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3019OooOo00;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoO0.o00O0O;

public final class OooO00o implements C3019OooOo00 {
    public final /* synthetic */ Object DxDJysLV5r;
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;
    public final /* synthetic */ Object eyd3OXAZgV;

    public /* synthetic */ OooO00o(Object obj, int i, Object obj2, Object obj3) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
        this.eyd3OXAZgV = obj2;
        this.DxDJysLV5r = obj3;
    }

    public final void dispose() {
        Object obj = this.DxDJysLV5r;
        Object obj2 = this.Wja3o2vx62;
        Object obj3 = this.eyd3OXAZgV;
        switch (this.HISPj7KHQ7) {
            case 0:
                for (C8395OoooOoO Wja3o2vx622 : (List) obj2) {
                    Wja3o2vx622.Wja3o2vx62((CancellationException) null);
                }
                ((SJowARcXwM) obj3).destroy();
                o00O0O o00o0o = OooO0O0.HISPj7KHQ7;
                ((Function1) ((o00000O) obj).getValue()).invoke(Boolean.FALSE);
                return;
            case 1:
                ((DxDJysLV5r) obj2).remove(obj3);
                ((C0803DxDJysLV5r) obj).SJowARcXwM().remove(obj3);
                return;
            default:
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj3;
                ((androidx.compose.runtime.saveable.DxDJysLV5r) obj2).Wja3o2vx62(bsUTWEAMAI.savedStates);
                bsUTWEAMAI.registryHolders.remove(obj);
                return;
        }
    }
}
