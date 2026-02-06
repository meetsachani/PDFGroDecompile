package androidx.compose.ui.platform;

import android.os.SystemClock;
import android.view.MotionEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class AndroidComposeView$resendMotionEventOnLayout$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidComposeView$resendMotionEventOnLayout$1(eyd3OXAZgV eyd3oxazgv) {
        super(0);
        this.this$0 = eyd3oxazgv;
    }

    public final void invoke() {
        MotionEvent DxDJysLV5r = this.this$0.previousMotionEvent;
        if (DxDJysLV5r != null) {
            int actionMasked = DxDJysLV5r.getActionMasked();
            if (actionMasked == 7 || actionMasked == 9) {
                this.this$0.relayoutTime = SystemClock.uptimeMillis();
                eyd3OXAZgV eyd3oxazgv = this.this$0;
                eyd3oxazgv.post(eyd3oxazgv.resendMotionEventRunnable);
            }
        }
    }
}
