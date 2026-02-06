package oOOO0O0O.o000oo0o;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o000oo.C1755HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000oo0o.OooOOoo  reason: case insensitive filesystem */
public abstract class C1778OooOOoo extends ReplacementSpan {
    private short mHeight = -1;
    private final C1788OooOooo mRasterizer;
    private float mRatio = 1.0f;
    private final Paint.FontMetricsInt mTmpFontMetrics = new Paint.FontMetricsInt();
    private short mWidth = -1;

    public C1778OooOOoo(C1788OooOooo oooOooo) {
        eyd3OXAZgV.OooO0Oo(oooOooo, "rasterizer cannot be null");
        this.mRasterizer = oooOooo;
    }

    public final C1788OooOooo HISPj7KHQ7() {
        return this.mRasterizer;
    }

    public final int Wja3o2vx62() {
        return this.mWidth;
    }

    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.mTmpFontMetrics);
        Paint.FontMetricsInt fontMetricsInt2 = this.mTmpFontMetrics;
        float abs = ((float) Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent)) * 1.0f;
        C1755HISPj7KHQ7 BsUTWEAMAI = this.mRasterizer.BsUTWEAMAI();
        int HISPj7KHQ7 = BsUTWEAMAI.HISPj7KHQ7(14);
        short s = 0;
        this.mRatio = abs / ((float) (HISPj7KHQ7 != 0 ? BsUTWEAMAI.Wja3o2vx62.getShort(HISPj7KHQ7 + BsUTWEAMAI.HISPj7KHQ7) : 0));
        C1755HISPj7KHQ7 BsUTWEAMAI2 = this.mRasterizer.BsUTWEAMAI();
        int HISPj7KHQ72 = BsUTWEAMAI2.HISPj7KHQ7(14);
        this.mHeight = (short) ((int) (((float) (HISPj7KHQ72 != 0 ? BsUTWEAMAI2.Wja3o2vx62.getShort(HISPj7KHQ72 + BsUTWEAMAI2.HISPj7KHQ7) : 0)) * this.mRatio));
        C1755HISPj7KHQ7 BsUTWEAMAI3 = this.mRasterizer.BsUTWEAMAI();
        int HISPj7KHQ73 = BsUTWEAMAI3.HISPj7KHQ7(12);
        if (HISPj7KHQ73 != 0) {
            s = BsUTWEAMAI3.Wja3o2vx62.getShort(HISPj7KHQ73 + BsUTWEAMAI3.HISPj7KHQ7);
        }
        short s2 = (short) ((int) (((float) s) * this.mRatio));
        this.mWidth = s2;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.mTmpFontMetrics;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return s2;
    }
}
