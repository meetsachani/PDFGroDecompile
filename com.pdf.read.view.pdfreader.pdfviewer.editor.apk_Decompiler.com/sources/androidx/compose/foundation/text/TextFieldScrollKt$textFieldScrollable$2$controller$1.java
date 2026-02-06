package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

public final class TextFieldScrollKt$textFieldScrollable$2$controller$1 extends Lambda implements Function1<Float, Float> {
    final /* synthetic */ C0300OooO0o0 $scrollerPosition;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldScrollKt$textFieldScrollable$2$controller$1(C0300OooO0o0 oooO0o0) {
        super(1);
        this.$scrollerPosition = oooO0o0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).floatValue());
    }

    public final Float invoke(float f) {
        float eyd3OXAZgV = this.$scrollerPosition.eyd3OXAZgV() + f;
        if (eyd3OXAZgV > this.$scrollerPosition.Wja3o2vx62()) {
            f = this.$scrollerPosition.Wja3o2vx62() - this.$scrollerPosition.eyd3OXAZgV();
        } else if (eyd3OXAZgV < 0.0f) {
            f = -this.$scrollerPosition.eyd3OXAZgV();
        }
        C0300OooO0o0 oooO0o0 = this.$scrollerPosition;
        oooO0o0.R7N8DF4OVS(oooO0o0.eyd3OXAZgV() + f);
        return Float.valueOf(f);
    }
}
