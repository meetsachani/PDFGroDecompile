package androidx.compose.ui.platform;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000oo.C1364HISPj7KHQ7;

final class AndroidComposeView$_inputModeManager$1 extends Lambda implements Function1<C1364HISPj7KHQ7, Boolean> {
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidComposeView$_inputModeManager$1(eyd3OXAZgV eyd3oxazgv) {
        super(1);
        this.this$0 = eyd3oxazgv;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m194invokeiuPiT84(((C1364HISPj7KHQ7) obj).eyd3OXAZgV());
    }

    /* renamed from: invoke-iuPiT84  reason: not valid java name */
    public final Boolean m194invokeiuPiT84(int i) {
        return Boolean.valueOf(i == C1364HISPj7KHQ7.Touch ? this.this$0.isInTouchMode() : i == C1364HISPj7KHQ7.Keyboard ? this.this$0.isInTouchMode() ? this.this$0.requestFocusFromTouch() : true : false);
    }
}
