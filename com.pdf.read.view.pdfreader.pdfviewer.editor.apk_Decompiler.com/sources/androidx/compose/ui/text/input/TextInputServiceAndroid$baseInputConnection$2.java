package androidx.compose.ui.text.input;

import android.view.inputmethod.BaseInputConnection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class TextInputServiceAndroid$baseInputConnection$2 extends Lambda implements Function0<BaseInputConnection> {
    final /* synthetic */ DxDJysLV5r this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextInputServiceAndroid$baseInputConnection$2(DxDJysLV5r dxDJysLV5r) {
        super(0);
        this.this$0 = dxDJysLV5r;
    }

    public final BaseInputConnection invoke() {
        return new BaseInputConnection(this.this$0.BsUTWEAMAI(), false);
    }
}
