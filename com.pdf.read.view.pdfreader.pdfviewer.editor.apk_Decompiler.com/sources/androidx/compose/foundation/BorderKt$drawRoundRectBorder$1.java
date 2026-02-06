package androidx.compose.foundation;

import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000OO.HISPj7KHQ7;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000Oo.C1089OooO0Oo;
import oOOO0O0O.o00000Oo.OooOO0;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.o0000Ooo.C1277BsUTWEAMAI;
import oOOO0O0O.o0000Ooo.C1283OooO0Oo;
import oOOO0O0O.o0000Ooo.C1284OyIbF7L6XB;
import oOOO0O0O.o0000Ooo.C1285R7N8DF4OVS;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o0000Ooo.C1287Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class BorderKt$drawRoundRectBorder$1 extends Lambda implements Function1<C1277BsUTWEAMAI, Unit> {
    final /* synthetic */ long $borderSize;
    final /* synthetic */ C1283OooO0Oo $borderStroke;
    final /* synthetic */ C1089OooO0Oo $brush;
    final /* synthetic */ long $cornerRadius;
    final /* synthetic */ boolean $fillArea;
    final /* synthetic */ float $halfStroke;
    final /* synthetic */ float $strokeWidth;
    final /* synthetic */ long $topLeft;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BorderKt$drawRoundRectBorder$1(boolean z, C1089OooO0Oo oooO0Oo, long j, float f, float f2, long j2, long j3, C1283OooO0Oo oooO0Oo2) {
        super(1);
        this.$fillArea = z;
        this.$brush = oooO0Oo;
        this.$cornerRadius = j;
        this.$halfStroke = f;
        this.$strokeWidth = f2;
        this.$topLeft = j2;
        this.$borderSize = j3;
        this.$borderStroke = oooO0Oo2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1277BsUTWEAMAI) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1277BsUTWEAMAI bsUTWEAMAI) {
        C1277BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI;
        C8255OooO0o0.OooOOO0(bsUTWEAMAI2, "$this$onDrawWithContent");
        C1200OooO0oO oooO0oO = (C1200OooO0oO) bsUTWEAMAI2;
        oooO0oO.DxDJysLV5r();
        if (this.$fillArea) {
            C1286SJowARcXwM.Oooo0(bsUTWEAMAI, this.$brush, 0, 0, this.$cornerRadius, (C1284OyIbF7L6XB) null, 246);
            return;
        }
        float eyd3OXAZgV = HISPj7KHQ7.eyd3OXAZgV(this.$cornerRadius);
        float f = this.$halfStroke;
        if (eyd3OXAZgV < f) {
            float f2 = this.$strokeWidth;
            float cWbN6pumKk = R7N8DF4OVS.cWbN6pumKk(oooO0oO.SJowARcXwM()) - this.$strokeWidth;
            float BsUTWEAMAI = R7N8DF4OVS.BsUTWEAMAI(oooO0oO.SJowARcXwM()) - this.$strokeWidth;
            int HISPj7KHQ7 = OooOO0.Difference;
            C1089OooO0Oo oooO0Oo = this.$brush;
            long j = this.$cornerRadius;
            C1287Wja3o2vx62 wja3o2vx62 = (C1287Wja3o2vx62) oooO0oO.OoooO0();
            long Wja3o2vx62 = wja3o2vx62.Wja3o2vx62();
            wja3o2vx62.HISPj7KHQ7().OooO0OO();
            ((C1287Wja3o2vx62) ((C1285R7N8DF4OVS) ((eyd3OXAZgV) wja3o2vx62.eyd3OXAZgV()).o0000OO)).HISPj7KHQ7().R7N8DF4OVS(f2, f2, cWbN6pumKk, BsUTWEAMAI, HISPj7KHQ7);
            C1286SJowARcXwM.Oooo0(bsUTWEAMAI, oooO0Oo, 0, 0, j, (C1284OyIbF7L6XB) null, 246);
            wja3o2vx62.HISPj7KHQ7().OyIbF7L6XB();
            wja3o2vx62.DxDJysLV5r(Wja3o2vx62);
            return;
        }
        C1286SJowARcXwM.Oooo0(bsUTWEAMAI, this.$brush, this.$topLeft, this.$borderSize, eyd3OXAZgV.OooO0o0(this.$cornerRadius, f), this.$borderStroke, Sdk$SDKError.Reason.INVALID_BID_PAYLOAD_VALUE);
    }
}
