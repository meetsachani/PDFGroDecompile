package androidx.compose.ui.text.android;

import android.text.BoringLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0o.C1311OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class LayoutIntrinsics$boringMetrics$2 extends Lambda implements Function0<BoringLayout.Metrics> {
    final /* synthetic */ CharSequence $charSequence;
    final /* synthetic */ int $textDirectionHeuristic;
    final /* synthetic */ TextPaint $textPaint;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LayoutIntrinsics$boringMetrics$2(int i, CharSequence charSequence, TextPaint textPaint) {
        super(0);
        this.$textDirectionHeuristic = i;
        this.$charSequence = charSequence;
        this.$textPaint = textPaint;
    }

    public final BoringLayout.Metrics invoke() {
        TextDirectionHeuristic eyd3OXAZgV = C1311OooO0OO.eyd3OXAZgV(this.$textDirectionHeuristic);
        CharSequence charSequence = this.$charSequence;
        TextPaint textPaint = this.$textPaint;
        C8255OooO0o0.OooOOO0(charSequence, "text");
        if (!eyd3OXAZgV.isRtl(charSequence, 0, charSequence.length())) {
            return BoringLayout.isBoring(charSequence, textPaint, (BoringLayout.Metrics) null);
        }
        return null;
    }
}
