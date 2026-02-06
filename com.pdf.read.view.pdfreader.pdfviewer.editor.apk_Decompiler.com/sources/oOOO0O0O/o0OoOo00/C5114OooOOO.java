package oOOO0O0O.o0OoOo00;

import android.content.Context;
import android.text.TextPaint;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import oOOO0O0O.o0OoOO0o.C5037Wja3o2vx62;
import oOOO0O0O.o0OoOoO0.C5133R7N8DF4OVS;
import oOOO0O0O.o0OoOoO0.C5134SJowARcXwM;

/* renamed from: oOOO0O0O.o0OoOo00.OooOOO  reason: case insensitive filesystem */
public final class C5114OooOOO {
    /* access modifiers changed from: private */
    @Nullable
    public WeakReference<C5115OooOOO0> delegate = new WeakReference<>((Object) null);
    private final C5134SJowARcXwM fontCallback = new C5037Wja3o2vx62(this, 1);
    @Nullable
    private C5133R7N8DF4OVS textAppearance;
    private float textHeight;
    private final TextPaint textPaint = new TextPaint(1);
    /* access modifiers changed from: private */
    public boolean textSizeDirty = true;
    private float textWidth;

    public C5114OooOOO(C5115OooOOO0 oooOOO0) {
        this.delegate = new WeakReference<>(oooOOO0);
    }

    public final TextPaint BsUTWEAMAI() {
        return this.textPaint;
    }

    public final float DxDJysLV5r(String str) {
        if (!this.textSizeDirty) {
            return this.textHeight;
        }
        cWbN6pumKk(str);
        return this.textHeight;
    }

    public final void OooO00o() {
        this.textSizeDirty = true;
    }

    public final void OooO0O0(Context context) {
        this.textAppearance.OooO0OO(context, this.textPaint, this.fontCallback);
    }

    public final void OyIbF7L6XB() {
        this.textSizeDirty = true;
    }

    public final float R7N8DF4OVS(String str) {
        if (!this.textSizeDirty) {
            return this.textWidth;
        }
        cWbN6pumKk(str);
        return this.textWidth;
    }

    public final void SJowARcXwM(C5133R7N8DF4OVS r7n8df4ovs, Context context) {
        if (this.textAppearance != r7n8df4ovs) {
            this.textAppearance = r7n8df4ovs;
            if (r7n8df4ovs != null) {
                r7n8df4ovs.OooO0Oo(context, this.textPaint, this.fontCallback);
                C5115OooOOO0 oooOOO0 = this.delegate.get();
                if (oooOOO0 != null) {
                    this.textPaint.drawableState = oooOOO0.getState();
                }
                r7n8df4ovs.OooO0OO(context, this.textPaint, this.fontCallback);
                this.textSizeDirty = true;
            }
            C5115OooOOO0 oooOOO02 = this.delegate.get();
            if (oooOOO02 != null) {
                oooOOO02.HISPj7KHQ7();
                oooOOO02.onStateChange(oooOOO02.getState());
            }
        }
    }

    public final void cWbN6pumKk(String str) {
        float f = 0.0f;
        this.textWidth = str == null ? 0.0f : this.textPaint.measureText(str, 0, str.length());
        if (str != null) {
            f = Math.abs(this.textPaint.getFontMetrics().ascent);
        }
        this.textHeight = f;
        this.textSizeDirty = false;
    }

    public final C5133R7N8DF4OVS eyd3OXAZgV() {
        return this.textAppearance;
    }
}
