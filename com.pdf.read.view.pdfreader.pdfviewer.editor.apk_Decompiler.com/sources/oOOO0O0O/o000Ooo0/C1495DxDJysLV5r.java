package oOOO0O0O.o000Ooo0;

import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.Objects;

/* renamed from: oOOO0O0O.o000Ooo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C1495DxDJysLV5r {
    private final int mBreakStrategy;
    private final int mHyphenationFrequency;
    private final TextPaint mPaint;
    private final TextDirectionHeuristic mTextDir;

    public C1495DxDJysLV5r(PrecomputedText.Params params) {
        this.mPaint = params.getTextPaint();
        this.mTextDir = params.getTextDirection();
        this.mBreakStrategy = params.getBreakStrategy();
        this.mHyphenationFrequency = params.getHyphenationFrequency();
    }

    public final TextPaint DxDJysLV5r() {
        return this.mPaint;
    }

    public final int HISPj7KHQ7() {
        return this.mBreakStrategy;
    }

    public final int Wja3o2vx62() {
        return this.mHyphenationFrequency;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1495DxDJysLV5r)) {
            return false;
        }
        C1495DxDJysLV5r dxDJysLV5r = (C1495DxDJysLV5r) obj;
        if (this.mBreakStrategy == dxDJysLV5r.mBreakStrategy && this.mHyphenationFrequency == dxDJysLV5r.mHyphenationFrequency && this.mPaint.getTextSize() == dxDJysLV5r.mPaint.getTextSize() && this.mPaint.getTextScaleX() == dxDJysLV5r.mPaint.getTextScaleX() && this.mPaint.getTextSkewX() == dxDJysLV5r.mPaint.getTextSkewX() && this.mPaint.getLetterSpacing() == dxDJysLV5r.mPaint.getLetterSpacing() && TextUtils.equals(this.mPaint.getFontFeatureSettings(), dxDJysLV5r.mPaint.getFontFeatureSettings()) && this.mPaint.getFlags() == dxDJysLV5r.mPaint.getFlags() && this.mPaint.getTextLocales().equals(dxDJysLV5r.mPaint.getTextLocales()) && (this.mPaint.getTypeface() != null ? this.mPaint.getTypeface().equals(dxDJysLV5r.mPaint.getTypeface()) : dxDJysLV5r.mPaint.getTypeface() == null)) {
            return this.mTextDir == dxDJysLV5r.mTextDir;
        }
        return false;
    }

    public final TextDirectionHeuristic eyd3OXAZgV() {
        return this.mTextDir;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Float.valueOf(this.mPaint.getTextSize()), Float.valueOf(this.mPaint.getTextScaleX()), Float.valueOf(this.mPaint.getTextSkewX()), Float.valueOf(this.mPaint.getLetterSpacing()), Integer.valueOf(this.mPaint.getFlags()), this.mPaint.getTextLocales(), this.mPaint.getTypeface(), Boolean.valueOf(this.mPaint.isElegantTextHeight()), this.mTextDir, Integer.valueOf(this.mBreakStrategy), Integer.valueOf(this.mHyphenationFrequency)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        sb.append("textSize=" + this.mPaint.getTextSize());
        sb.append(", textScaleX=" + this.mPaint.getTextScaleX());
        sb.append(", textSkewX=" + this.mPaint.getTextSkewX());
        sb.append(", letterSpacing=" + this.mPaint.getLetterSpacing());
        sb.append(", elegantTextHeight=" + this.mPaint.isElegantTextHeight());
        sb.append(", textLocale=" + this.mPaint.getTextLocales());
        sb.append(", typeface=" + this.mPaint.getTypeface());
        sb.append(", variationSettings=" + this.mPaint.getFontVariationSettings());
        sb.append(", textDir=" + this.mTextDir);
        sb.append(", breakStrategy=" + this.mBreakStrategy);
        sb.append(", hyphenationFrequency=" + this.mHyphenationFrequency);
        sb.append("}");
        return sb.toString();
    }
}
