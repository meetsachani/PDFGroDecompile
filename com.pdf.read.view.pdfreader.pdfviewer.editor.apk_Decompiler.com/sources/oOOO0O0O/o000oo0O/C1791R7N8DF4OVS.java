package oOOO0O0O.o000oo0o;

import android.text.TextPaint;
import oOOO0O0O.o000Oo00.DxDJysLV5r;

/* renamed from: oOOO0O0O.o000oo0o.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C1791R7N8DF4OVS implements C1769OooO0O0 {
    private static final int PAINT_TEXT_SIZE = 10;
    private static final ThreadLocal<StringBuilder> sStringBuilder = new ThreadLocal<>();
    private final TextPaint mTextPaint;

    public C1791R7N8DF4OVS() {
        TextPaint textPaint = new TextPaint();
        this.mTextPaint = textPaint;
        textPaint.setTextSize(10.0f);
    }

    public final boolean HISPj7KHQ7(int i, int i2, CharSequence charSequence) {
        ThreadLocal<StringBuilder> threadLocal = sStringBuilder;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        StringBuilder sb = threadLocal.get();
        sb.setLength(0);
        while (i < i2) {
            sb.append(charSequence.charAt(i));
            i++;
        }
        TextPaint textPaint = this.mTextPaint;
        String sb2 = sb.toString();
        int i3 = DxDJysLV5r.HISPj7KHQ7;
        return textPaint.hasGlyph(sb2);
    }
}
