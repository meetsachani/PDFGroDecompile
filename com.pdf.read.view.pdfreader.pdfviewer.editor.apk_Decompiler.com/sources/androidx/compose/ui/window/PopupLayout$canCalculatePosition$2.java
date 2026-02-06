package androidx.compose.ui.window;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class PopupLayout$canCalculatePosition$2 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ SJowARcXwM this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PopupLayout$canCalculatePosition$2(SJowARcXwM sJowARcXwM) {
        super(0);
        this.this$0 = sJowARcXwM;
    }

    public final Boolean invoke() {
        return Boolean.valueOf((this.this$0.getParentLayoutCoordinates() == null || this.this$0.m214getPopupContentSizebOM6tXw() == null) ? false : true);
    }
}
