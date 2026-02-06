package oOOO0O0O.o000oo0o;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

public final class Oooo000 extends C1778OooOOoo {
    private static Paint sDebugPaint;
    private TextPaint mWorkingPaint;

    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        CharSequence charSequence2 = charSequence;
        float f2 = f;
        int i6 = i3;
        int i7 = i5;
        TextPaint textPaint = paint;
        TextPaint textPaint2 = null;
        if (charSequence2 instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence2).getSpans(i, i2, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (!(characterStyleArr.length == 1 && characterStyleArr[0] == this)) {
                    TextPaint textPaint3 = this.mWorkingPaint;
                    if (textPaint3 == null) {
                        textPaint3 = new TextPaint();
                        this.mWorkingPaint = textPaint3;
                    }
                    textPaint2 = textPaint3;
                    textPaint2.set(textPaint);
                    for (CharacterStyle updateDrawState : characterStyleArr) {
                        updateDrawState.updateDrawState(textPaint2);
                    }
                }
            }
            if (textPaint instanceof TextPaint) {
                textPaint2 = (TextPaint) textPaint;
            }
        } else if (textPaint instanceof TextPaint) {
            textPaint2 = (TextPaint) textPaint;
        }
        TextPaint textPaint4 = textPaint2;
        if (!(textPaint4 == null || textPaint4.bgColor == 0)) {
            int color = textPaint4.getColor();
            Paint.Style style = textPaint4.getStyle();
            textPaint4.setColor(textPaint4.bgColor);
            textPaint4.setStyle(Paint.Style.FILL);
            canvas.drawRect(f, (float) i6, f2 + ((float) Wja3o2vx62()), (float) i7, textPaint4);
            textPaint4.setStyle(style);
            textPaint4.setColor(color);
        }
        if (C1772OooO0oO.eyd3OXAZgV().SJowARcXwM()) {
            float f3 = (float) i6;
            float Wja3o2vx62 = f2 + ((float) Wja3o2vx62());
            float f4 = (float) i7;
            if (sDebugPaint == null) {
                TextPaint textPaint5 = new TextPaint();
                sDebugPaint = textPaint5;
                textPaint5.setColor(C1772OooO0oO.eyd3OXAZgV().DxDJysLV5r());
                sDebugPaint.setStyle(Paint.Style.FILL);
            }
            canvas.drawRect(f, f3, Wja3o2vx62, f4, sDebugPaint);
        }
        C1788OooOooo HISPj7KHQ7 = HISPj7KHQ7();
        float f5 = (float) i4;
        Canvas canvas2 = canvas;
        if (textPaint4 != null) {
            textPaint = textPaint4;
        }
        HISPj7KHQ7.HISPj7KHQ7(canvas, f2, f5, textPaint);
    }
}
