package oOOO0O0O.OooOo00;

import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.Objects;

public final class HISPj7KHQ7 {
    public final PrecomputedText.Params HISPj7KHQ7;
    private final int mBreakStrategy;
    private final int mHyphenationFrequency;
    private final TextPaint mPaint;
    private final TextDirectionHeuristic mTextDir;

    public HISPj7KHQ7(PrecomputedText.Params params) {
        this.mPaint = params.getTextPaint();
        this.mTextDir = params.getTextDirection();
        this.mBreakStrategy = params.getBreakStrategy();
        this.mHyphenationFrequency = params.getHyphenationFrequency();
        this.HISPj7KHQ7 = params;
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
        if (obj == null || !(obj instanceof HISPj7KHQ7)) {
            return false;
        }
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
        PrecomputedText.Params params = this.HISPj7KHQ7;
        if (params != null) {
            return params.equals(hISPj7KHQ7.HISPj7KHQ7);
        }
        if (this.mBreakStrategy != hISPj7KHQ7.mBreakStrategy || this.mHyphenationFrequency != hISPj7KHQ7.mHyphenationFrequency || this.mTextDir != hISPj7KHQ7.mTextDir || this.mPaint.getTextSize() != hISPj7KHQ7.mPaint.getTextSize() || this.mPaint.getTextScaleX() != hISPj7KHQ7.mPaint.getTextScaleX() || this.mPaint.getTextSkewX() != hISPj7KHQ7.mPaint.getTextSkewX() || this.mPaint.getLetterSpacing() != hISPj7KHQ7.mPaint.getLetterSpacing() || !TextUtils.equals(this.mPaint.getFontFeatureSettings(), hISPj7KHQ7.mPaint.getFontFeatureSettings()) || this.mPaint.getFlags() != hISPj7KHQ7.mPaint.getFlags() || !this.mPaint.getTextLocales().equals(hISPj7KHQ7.mPaint.getTextLocales())) {
            return false;
        }
        if (this.mPaint.getTypeface() == null) {
            if (hISPj7KHQ7.mPaint.getTypeface() != null) {
                return false;
            }
        } else if (!this.mPaint.getTypeface().equals(hISPj7KHQ7.mPaint.getTypeface())) {
            return false;
        }
        return true;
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
        StringBuilder sb2 = new StringBuilder(", typeface=");
        sb2.append(this.mPaint.getTypeface());
        sb.append(sb2.toString());
        sb.append(", variationSettings=" + this.mPaint.getFontVariationSettings());
        sb.append(", textDir=" + this.mTextDir);
        sb.append(", breakStrategy=" + this.mBreakStrategy);
        sb.append(", hyphenationFrequency=" + this.mHyphenationFrequency);
        sb.append("}");
        return sb.toString();
    }
}
