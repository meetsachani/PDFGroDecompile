package oOOO0O0O.OooOooo;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import oOOO0O0O.OooOo.cWbN6pumKk;
import oOOO0O0O.OooOo00.HISPj7KHQ7;
import oOOO0O0O.OooOo00.Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.OooOooo.OooOoOO  reason: case insensitive filesystem */
public class C0526OooOoOO extends TextView {
    private final C0559OyIbF7L6XB mBackgroundTintHelper;
    private Future<Wja3o2vx62> mPrecomputedTextFuture;
    private final C0524OooOoO mTextHelper;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0526OooOoOO(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 16842884);
        o00Ooo.HISPj7KHQ7(context);
        C0559OyIbF7L6XB oyIbF7L6XB = new C0559OyIbF7L6XB(this);
        this.mBackgroundTintHelper = oyIbF7L6XB;
        oyIbF7L6XB.DxDJysLV5r(attributeSet, 16842884);
        C0524OooOoO oooOoO = new C0524OooOoO(this);
        this.mTextHelper = oooOoO;
        oooOoO.DxDJysLV5r(attributeSet, 16842884);
        oooOoO.Wja3o2vx62();
    }

    public final void HISPj7KHQ7() {
        Future<Wja3o2vx62> future = this.mPrecomputedTextFuture;
        if (future != null) {
            try {
                this.mPrecomputedTextFuture = null;
                C2371HISPj7KHQ7.OooOo00(future.get());
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.HISPj7KHQ7();
        }
        C0524OooOoO oooOoO = this.mTextHelper;
        if (oooOoO != null) {
            oooOoO.Wja3o2vx62();
        }
    }

    public int getAutoSizeMaxTextSize() {
        return super.getAutoSizeMaxTextSize();
    }

    public int getAutoSizeMinTextSize() {
        return super.getAutoSizeMinTextSize();
    }

    public int getAutoSizeStepGranularity() {
        return super.getAutoSizeStepGranularity();
    }

    public int[] getAutoSizeTextAvailableSizes() {
        return super.getAutoSizeTextAvailableSizes();
    }

    public int getAutoSizeTextType() {
        return super.getAutoSizeTextType() == 1 ? 1 : 0;
    }

    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            return oyIbF7L6XB.Wja3o2vx62();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            return oyIbF7L6XB.eyd3OXAZgV();
        }
        return null;
    }

    public CharSequence getText() {
        HISPj7KHQ7();
        return super.getText();
    }

    public HISPj7KHQ7 getTextMetricsParamsCompat() {
        return new HISPj7KHQ7(getTextMetricsParams());
    }

    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        C8275HISPj7KHQ7.OoooO0(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    public final void onMeasure(int i, int i2) {
        HISPj7KHQ7();
        super.onMeasure(i, i2);
    }

    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
    }

    public void setAutoSizeTextTypeWithDefaults(int i) {
        super.setAutoSizeTextTypeWithDefaults(i);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.BsUTWEAMAI();
        }
    }

    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.R7N8DF4OVS(i);
        }
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setFirstBaselineToTopHeight(int i) {
        super.setFirstBaselineToTopHeight(i);
    }

    public void setLastBaselineToBottomHeight(int i) {
        super.setLastBaselineToBottomHeight(i);
    }

    public void setLineHeight(int i) {
        cWbN6pumKk.eyd3OXAZgV(this, i);
    }

    public void setPrecomputedText(Wja3o2vx62 wja3o2vx62) {
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.SJowARcXwM(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0559OyIbF7L6XB oyIbF7L6XB = this.mBackgroundTintHelper;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.OyIbF7L6XB(mode);
        }
    }

    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0524OooOoO oooOoO = this.mTextHelper;
        if (oooOoO != null) {
            oooOoO.R7N8DF4OVS(i, context);
        }
    }

    public void setTextFuture(Future<Wja3o2vx62> future) {
        this.mPrecomputedTextFuture = future;
        requestLayout();
    }

    public void setTextMetricsParamsCompat(HISPj7KHQ7 hISPj7KHQ7) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic eyd3OXAZgV = hISPj7KHQ7.eyd3OXAZgV();
        TextDirectionHeuristic textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i = 1;
        if (!(eyd3OXAZgV == textDirectionHeuristic2 || eyd3OXAZgV == (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR))) {
            if (eyd3OXAZgV == TextDirectionHeuristics.ANYRTL_LTR) {
                i = 2;
            } else if (eyd3OXAZgV == TextDirectionHeuristics.LTR) {
                i = 3;
            } else if (eyd3OXAZgV == TextDirectionHeuristics.RTL) {
                i = 4;
            } else if (eyd3OXAZgV == TextDirectionHeuristics.LOCALE) {
                i = 5;
            } else if (eyd3OXAZgV == textDirectionHeuristic) {
                i = 6;
            } else if (eyd3OXAZgV == textDirectionHeuristic2) {
                i = 7;
            }
        }
        setTextDirection(i);
        getPaint().set(hISPj7KHQ7.DxDJysLV5r());
        setBreakStrategy(hISPj7KHQ7.HISPj7KHQ7());
        setHyphenationFrequency(hISPj7KHQ7.Wja3o2vx62());
    }
}
