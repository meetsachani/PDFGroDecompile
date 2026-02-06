package androidx.compose.ui.graphics;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000Oo.C1111Oooo0O0;
import oOOO0O0O.o00000Oo.OooOOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SimpleGraphicsLayerModifier$layerBlock$1 extends Lambda implements Function1<OooOOOO, Unit> {
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SimpleGraphicsLayerModifier$layerBlock$1(Wja3o2vx62 wja3o2vx62) {
        super(1);
        this.this$0 = wja3o2vx62;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((OooOOOO) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(OooOOOO oooOOOO) {
        C8255OooO0o0.OooOOO0(oooOOOO, "$this$null");
        C1111Oooo0O0 oooo0O0 = (C1111Oooo0O0) oooOOOO;
        oooo0O0.Ooooooo(this.this$0.scaleX);
        oooo0O0.o0OoOo0(this.this$0.scaleY);
        oooo0O0.Oooo0OO(this.this$0.alpha);
        oooo0O0.o00o0O(this.this$0.translationX);
        oooo0O0.o00ooo(this.this$0.translationY);
        oooo0O0.ooOO(this.this$0.shadowElevation);
        oooo0O0.Oooooo0(this.this$0.rotationX);
        oooo0O0.Oooooo(this.this$0.rotationY);
        oooo0O0.OoooooO(this.this$0.rotationZ);
        oooo0O0.OoooOO0(this.this$0.cameraDistance);
        oooo0O0.o00Ooo(this.this$0.transformOrigin);
        oooo0O0.o00O0O(this.this$0.shape);
        oooo0O0.OooooO0(this.this$0.clip);
        oooo0O0.OooooOo(this.this$0.renderEffect);
        oooo0O0.OoooO0O(this.this$0.ambientShadowColor);
        oooo0O0.o00Oo0(this.this$0.spotShadowColor);
    }
}
