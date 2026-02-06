package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0O.C2960HISPj7KHQ7;
import oOOO0O0O.o00oO0O.C2987Wja3o2vx62;
import oOOO0O0O.o00oO0o.C3035Oooo0o0;
import oOOO0O0O.o00oO0o.C3071ooOO;
import oOOO0O0O.o0ooOO0.HISPj7KHQ7;

final class ComposerImpl$insertMovableContentGuarded$1$1$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ C2960HISPj7KHQ7 $offsetChanges;
    final /* synthetic */ C3071ooOO $reader;
    final /* synthetic */ C3035Oooo0o0 $to;
    final /* synthetic */ DxDJysLV5r this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ComposerImpl$insertMovableContentGuarded$1$1$1$1(DxDJysLV5r dxDJysLV5r, C2960HISPj7KHQ7 hISPj7KHQ7, C3071ooOO oooo, C3035Oooo0o0 oooo0o0) {
        super(0);
        this.this$0 = dxDJysLV5r;
        this.$offsetChanges = hISPj7KHQ7;
        this.$reader = oooo;
    }

    public final void invoke() {
        C3071ooOO OoooO00;
        int[] DxDJysLV5r;
        HISPj7KHQ7 R7N8DF4OVS;
        C2987Wja3o2vx62 Wja3o2vx62;
        boolean OooO0OO;
        C2987Wja3o2vx62 Wja3o2vx622 = this.this$0.changeListWriter;
        C2960HISPj7KHQ7 hISPj7KHQ7 = this.$offsetChanges;
        DxDJysLV5r dxDJysLV5r = this.this$0;
        C3071ooOO oooo = this.$reader;
        C3035Oooo0o0 oooo0o0 = this.$to;
        C2960HISPj7KHQ7 OooO0O0 = Wja3o2vx622.OooO0O0();
        try {
            Wja3o2vx622.OooOo0o(hISPj7KHQ7);
            OoooO00 = dxDJysLV5r.OoooO00();
            DxDJysLV5r = dxDJysLV5r.nodeCountOverrides;
            R7N8DF4OVS = dxDJysLV5r.providerUpdates;
            dxDJysLV5r.nodeCountOverrides = null;
            dxDJysLV5r.providerUpdates = null;
            dxDJysLV5r.OoooooO(oooo);
            Wja3o2vx62 = dxDJysLV5r.changeListWriter;
            OooO0OO = Wja3o2vx62.OooO0OO();
            Wja3o2vx62.OooOo(false);
            oooo0o0.getClass();
            dxDJysLV5r.OoooOO0(oooo0o0.DxDJysLV5r(), oooo0o0.BsUTWEAMAI());
            Wja3o2vx62.OooOo(OooO0OO);
            Unit unit = Unit.INSTANCE;
            dxDJysLV5r.OoooooO(OoooO00);
            dxDJysLV5r.nodeCountOverrides = DxDJysLV5r;
            dxDJysLV5r.providerUpdates = R7N8DF4OVS;
            Wja3o2vx622.OooOo0o(OooO0O0);
        } catch (Throwable th) {
            Wja3o2vx622.OooOo0o(OooO0O0);
            throw th;
        }
    }
}
