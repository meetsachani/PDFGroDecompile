package androidx.compose.ui.node;

import androidx.compose.ui.platform.eyd3OXAZgV;
import com.google.android.gms.common.internal.ImagesContract;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000OOO.DxDJysLV5r;
import oOOO0O0O.o0000OOO.HISPj7KHQ7;
import oOOO0O0O.o0000OOO.Wja3o2vx62;
import oOOO0O0O.o0000OOo.C1208OooOo0O;
import oOOO0O0O.o0000OOo.C1209OooOo0o;
import oOOO0O0O.o0000OOo.OooO;
import oOOO0O0O.o0000OOo.OooOO0;
import oOOO0O0O.o0000OOo.OooOOOO;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class SJowARcXwM implements Function0, C1209OooOo0o, DxDJysLV5r {
    private static final DxDJysLV5r DetachedModifierLocalReadScope = new OooOO0(2);
    private static final Function1<SJowARcXwM, Unit> onReadValuesChanged = ModifierLocalConsumerEntity$Companion$onReadValuesChanged$1.INSTANCE;
    private boolean isAttached;
    private final Wja3o2vx62 modifier;
    private final BsUTWEAMAI modifierLocalsRead = new BsUTWEAMAI(new HISPj7KHQ7[16]);
    private OooOOOO provider;

    public SJowARcXwM(OooOOOO oooOOOO, Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(oooOOOO, IronSourceConstants.EVENTS_PROVIDER);
        C8255OooO0o0.OooOOO0(wja3o2vx62, "modifier");
        this.provider = oooOOOO;
        this.modifier = wja3o2vx62;
    }

    public final void BsUTWEAMAI(oOOO0O0O.o0000OOO.BsUTWEAMAI bsUTWEAMAI) {
        C1208OooOo0O Oooo0oo;
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, ImagesContract.LOCAL);
        if (this.modifierLocalsRead.OyIbF7L6XB(bsUTWEAMAI) && (Oooo0oo = this.provider.R7N8DF4OVS().Oooo0oo()) != null) {
            ((eyd3OXAZgV) Oooo0oo).OooOooO(this);
        }
    }

    public final Wja3o2vx62 DxDJysLV5r() {
        return this.modifier;
    }

    public final void HISPj7KHQ7() {
        this.isAttached = true;
        cWbN6pumKk();
    }

    public final boolean OooOoo0() {
        return this.isAttached;
    }

    public final Object R7N8DF4OVS(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "<this>");
        this.modifierLocalsRead.Wja3o2vx62(hISPj7KHQ7);
        oOOO0O0O.o0000OOO.eyd3OXAZgV DxDJysLV5r = this.provider.DxDJysLV5r(hISPj7KHQ7);
        return DxDJysLV5r == null ? hISPj7KHQ7.HISPj7KHQ7().invoke() : DxDJysLV5r.getValue();
    }

    public final void SJowARcXwM(OooOOOO oooOOOO) {
        C8255OooO0o0.OooOOO0(oooOOOO, "<set-?>");
        this.provider = oooOOOO;
    }

    public final void Wja3o2vx62() {
        this.isAttached = true;
        C1208OooOo0O Oooo0oo = this.provider.R7N8DF4OVS().Oooo0oo();
        if (Oooo0oo != null) {
            ((eyd3OXAZgV) Oooo0oo).OooOooO(this);
        }
    }

    public final void cWbN6pumKk() {
        if (this.isAttached) {
            this.modifierLocalsRead.SJowARcXwM();
            ((eyd3OXAZgV) OooO.HISPj7KHQ7(this.provider.R7N8DF4OVS())).getSnapshotObserver().BsUTWEAMAI(this, onReadValuesChanged, new ModifierLocalConsumerEntity$notifyConsumerOfChanges$1(this));
        }
    }

    public final void eyd3OXAZgV() {
        this.modifier.OoooOO0(DetachedModifierLocalReadScope);
        this.isAttached = false;
    }

    public final Object invoke() {
        cWbN6pumKk();
        return Unit.INSTANCE;
    }
}
