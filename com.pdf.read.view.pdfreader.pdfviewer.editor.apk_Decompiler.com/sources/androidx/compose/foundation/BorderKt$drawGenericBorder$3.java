package androidx.compose.foundation;

import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o00000Oo.C1096OooOOo0;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.o0000Ooo.C1277BsUTWEAMAI;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o0000Ooo.C1287Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class BorderKt$drawGenericBorder$3 extends Lambda implements Function1<C1277BsUTWEAMAI, Unit> {
    final /* synthetic */ Ref$ObjectRef<C1096OooOOo0> $cacheImageBitmap;
    final /* synthetic */ C1093OooOO0o $colorFilter;
    final /* synthetic */ DxDJysLV5r $pathBounds;
    final /* synthetic */ long $pathBoundsSize;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BorderKt$drawGenericBorder$3(DxDJysLV5r dxDJysLV5r, Ref$ObjectRef<C1096OooOOo0> ref$ObjectRef, long j, C1093OooOO0o oooOO0o) {
        super(1);
        this.$pathBounds = dxDJysLV5r;
        this.$cacheImageBitmap = ref$ObjectRef;
        this.$pathBoundsSize = j;
        this.$colorFilter = oooOO0o;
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
        float OyIbF7L6XB = this.$pathBounds.OyIbF7L6XB();
        float OooO0O0 = this.$pathBounds.OooO0O0();
        Ref$ObjectRef<C1096OooOOo0> ref$ObjectRef = this.$cacheImageBitmap;
        long j = this.$pathBoundsSize;
        C1093OooOO0o oooOO0o = this.$colorFilter;
        ((eyd3OXAZgV) ((C1287Wja3o2vx62) oooO0oO.OoooO0()).eyd3OXAZgV()).OooOOOO(OyIbF7L6XB, OooO0O0);
        C1286SJowARcXwM.OooOo0(bsUTWEAMAI2, (C1096OooOOo0) ref$ObjectRef.element, 0, j, 0, 0.0f, oooOO0o, 0, 890);
        ((eyd3OXAZgV) ((C1287Wja3o2vx62) oooO0oO.OoooO0()).eyd3OXAZgV()).OooOOOO(-OyIbF7L6XB, -OooO0O0);
    }
}
