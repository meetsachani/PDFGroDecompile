package androidx.compose.ui.text.android;

import android.text.BoringLayout;
import android.text.TextPaint;
import kotlin.LazyThreadSafetyMode;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 {
    private final C8218SJowARcXwM boringMetrics$delegate;
    private final C8218SJowARcXwM maxIntrinsicWidth$delegate;
    private final C8218SJowARcXwM minIntrinsicWidth$delegate;

    public HISPj7KHQ7(int i, CharSequence charSequence, TextPaint textPaint) {
        C8255OooO0o0.OooOOO0(charSequence, "charSequence");
        C8255OooO0o0.OooOOO0(textPaint, "textPaint");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.boringMetrics$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new LayoutIntrinsics$boringMetrics$2(i, charSequence, textPaint));
        this.minIntrinsicWidth$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new LayoutIntrinsics$minIntrinsicWidth$2(charSequence, textPaint));
        this.maxIntrinsicWidth$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new LayoutIntrinsics$maxIntrinsicWidth$2(this, charSequence, textPaint));
    }

    public final BoringLayout.Metrics HISPj7KHQ7() {
        return (BoringLayout.Metrics) this.boringMetrics$delegate.getValue();
    }

    public final float Wja3o2vx62() {
        return ((Number) this.maxIntrinsicWidth$delegate.getValue()).floatValue();
    }

    public final float eyd3OXAZgV() {
        return ((Number) this.minIntrinsicWidth$delegate.getValue()).floatValue();
    }
}
