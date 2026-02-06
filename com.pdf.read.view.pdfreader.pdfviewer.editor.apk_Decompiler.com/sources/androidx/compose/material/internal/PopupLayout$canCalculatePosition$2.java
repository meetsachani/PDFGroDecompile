package androidx.compose.material.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class PopupLayout$canCalculatePosition$2 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ DxDJysLV5r this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PopupLayout$canCalculatePosition$2(DxDJysLV5r dxDJysLV5r) {
        super(0);
        this.this$0 = dxDJysLV5r;
    }

    public final Boolean invoke() {
        return Boolean.valueOf((this.this$0.OooO0O0() == null || this.this$0.m185getPopupContentSizebOM6tXw() == null) ? false : true);
    }
}
