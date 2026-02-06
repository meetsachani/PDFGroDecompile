package androidx.compose.ui.node;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00000O0.DxDJysLV5r;
import oOOO0O0O.o00000O0.HISPj7KHQ7;
import oOOO0O0O.o00000O0.R7N8DF4OVS;
import oOOO0O0O.o00000Oo.OooO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.o0000OOo.C1201OooO0oo;
import oOOO0O0O.o0000OOo.C1209OooOo0o;
import oOOO0O0O.o0000OOo.C1214Wja3o2vx62;
import oOOO0O0O.o0000OOo.OooO;
import oOOO0O0O.o0000Ooo.C1279HISPj7KHQ7;
import oOOO0O0O.o0000Ooo.C1289eyd3OXAZgV;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class eyd3OXAZgV extends C1201OooO0oo implements C1209OooOo0o {
    private static final Function1<eyd3OXAZgV, Unit> onCommitAffectingDrawEntity = DrawEntity$Companion$onCommitAffectingDrawEntity$1.INSTANCE;
    /* access modifiers changed from: private */
    public final HISPj7KHQ7 buildCacheParams;
    /* access modifiers changed from: private */
    public DxDJysLV5r cacheDrawModifier;
    /* access modifiers changed from: private */
    public boolean invalidateCache;
    private final Function0<Unit> updateCache;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public eyd3OXAZgV(R7N8DF4OVS r7n8df4ovs, R7N8DF4OVS r7n8df4ovs2) {
        super(r7n8df4ovs, r7n8df4ovs2);
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "layoutNodeWrapper");
        C8255OooO0o0.OooOOO0(r7n8df4ovs2, "modifier");
        R7N8DF4OVS r7n8df4ovs3 = (R7N8DF4OVS) eyd3OXAZgV();
        this.cacheDrawModifier = r7n8df4ovs3 instanceof DxDJysLV5r ? (DxDJysLV5r) r7n8df4ovs3 : null;
        this.buildCacheParams = new C1214Wja3o2vx62(this, r7n8df4ovs);
        this.invalidateCache = true;
        this.updateCache = new DrawEntity$updateCache$1(this);
    }

    public final void OooO0Oo(OooO0o oooO0o) {
        C8255OooO0o0.OooOOO0(oooO0o, "canvas");
        long Oooo0oo = C9591OooOO0o.Oooo0oo(BsUTWEAMAI());
        if (this.cacheDrawModifier != null && this.invalidateCache) {
            ((androidx.compose.ui.platform.eyd3OXAZgV) OooO.HISPj7KHQ7(HISPj7KHQ7())).getSnapshotObserver().BsUTWEAMAI(this, onCommitAffectingDrawEntity, this.updateCache);
        }
        BsUTWEAMAI HISPj7KHQ7 = HISPj7KHQ7();
        HISPj7KHQ7.getClass();
        C1200OooO0oO sharedDrawScope = ((androidx.compose.ui.platform.eyd3OXAZgV) OooO.HISPj7KHQ7(HISPj7KHQ7)).getSharedDrawScope();
        R7N8DF4OVS Wja3o2vx62 = Wja3o2vx62();
        eyd3OXAZgV Wja3o2vx622 = sharedDrawScope.drawEntity;
        sharedDrawScope.drawEntity = this;
        C1289eyd3OXAZgV HISPj7KHQ72 = sharedDrawScope.canvasDrawScope;
        C1179OooOOOo o0Oo0oo = Wja3o2vx62.o0Oo0oo();
        LayoutDirection layoutDirection = Wja3o2vx62.o0Oo0oo().getLayoutDirection();
        C1279HISPj7KHQ7 BsUTWEAMAI = HISPj7KHQ72.BsUTWEAMAI();
        C1491Wja3o2vx62 HISPj7KHQ73 = BsUTWEAMAI.HISPj7KHQ7();
        LayoutDirection Wja3o2vx623 = BsUTWEAMAI.Wja3o2vx62();
        OooO0o eyd3OXAZgV = BsUTWEAMAI.eyd3OXAZgV();
        long DxDJysLV5r = BsUTWEAMAI.DxDJysLV5r();
        C1279HISPj7KHQ7 BsUTWEAMAI2 = HISPj7KHQ72.BsUTWEAMAI();
        BsUTWEAMAI2.OooO00o(o0Oo0oo);
        BsUTWEAMAI2.OooO0O0(layoutDirection);
        BsUTWEAMAI2.OyIbF7L6XB(oooO0o);
        BsUTWEAMAI2.OooO0OO(Oooo0oo);
        oooO0o.OooO0OO();
        ((R7N8DF4OVS) eyd3OXAZgV()).OooOOO(sharedDrawScope);
        oooO0o.OyIbF7L6XB();
        C1279HISPj7KHQ7 BsUTWEAMAI3 = HISPj7KHQ72.BsUTWEAMAI();
        BsUTWEAMAI3.OooO00o(HISPj7KHQ73);
        BsUTWEAMAI3.OooO0O0(Wja3o2vx623);
        BsUTWEAMAI3.OyIbF7L6XB(eyd3OXAZgV);
        BsUTWEAMAI3.OooO0OO(DxDJysLV5r);
        sharedDrawScope.drawEntity = Wja3o2vx622;
    }

    public final void OooO0o0() {
        this.invalidateCache = true;
    }

    public final boolean OooOoo0() {
        return Wja3o2vx62().o00000Oo();
    }

    public final void cWbN6pumKk() {
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) eyd3OXAZgV();
        this.cacheDrawModifier = r7n8df4ovs instanceof DxDJysLV5r ? (DxDJysLV5r) r7n8df4ovs : null;
        this.invalidateCache = true;
        super.cWbN6pumKk();
    }
}
