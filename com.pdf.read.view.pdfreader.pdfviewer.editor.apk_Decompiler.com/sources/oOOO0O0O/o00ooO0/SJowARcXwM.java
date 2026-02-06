package oOOO0O0O.o00OOO0;

import android.text.Layout;

public final class SJowARcXwM {
    private static final int OFF = 0;
    private static final int ON = 1;
    private int backgroundColor;
    private int bold = -1;
    private int fontColor;
    private String fontFamily;
    private float fontSize;
    private int fontSizeUnit = -1;
    private boolean hasBackgroundColor;
    private boolean hasFontColor;
    private String id;
    private int italic = -1;
    private int linethrough = -1;
    private Layout.Alignment multiRowAlign;
    private int rubyPosition = -1;
    private int rubyType = -1;
    private float shearPercentage = Float.MAX_VALUE;
    private Layout.Alignment textAlign;
    private int textCombine = -1;
    private Wja3o2vx62 textEmphasis;
    private int underline = -1;

    public final float BsUTWEAMAI() {
        return this.fontSize;
    }

    public final String DxDJysLV5r() {
        return this.fontFamily;
    }

    public final void HISPj7KHQ7(SJowARcXwM sJowARcXwM) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (sJowARcXwM != null) {
            if (!this.hasFontColor && sJowARcXwM.hasFontColor) {
                OooOOO0(sJowARcXwM.fontColor);
            }
            if (this.bold == -1) {
                this.bold = sJowARcXwM.bold;
            }
            if (this.italic == -1) {
                this.italic = sJowARcXwM.italic;
            }
            if (this.fontFamily == null && (str = sJowARcXwM.fontFamily) != null) {
                this.fontFamily = str;
            }
            if (this.linethrough == -1) {
                this.linethrough = sJowARcXwM.linethrough;
            }
            if (this.underline == -1) {
                this.underline = sJowARcXwM.underline;
            }
            if (this.rubyPosition == -1) {
                this.rubyPosition = sJowARcXwM.rubyPosition;
            }
            if (this.textAlign == null && (alignment2 = sJowARcXwM.textAlign) != null) {
                this.textAlign = alignment2;
            }
            if (this.multiRowAlign == null && (alignment = sJowARcXwM.multiRowAlign) != null) {
                this.multiRowAlign = alignment;
            }
            if (this.textCombine == -1) {
                this.textCombine = sJowARcXwM.textCombine;
            }
            if (this.fontSizeUnit == -1) {
                this.fontSizeUnit = sJowARcXwM.fontSizeUnit;
                this.fontSize = sJowARcXwM.fontSize;
            }
            if (this.textEmphasis == null) {
                this.textEmphasis = sJowARcXwM.textEmphasis;
            }
            if (this.shearPercentage == Float.MAX_VALUE) {
                this.shearPercentage = sJowARcXwM.shearPercentage;
            }
            if (!this.hasBackgroundColor && sJowARcXwM.hasBackgroundColor) {
                OooOO0O(sJowARcXwM.backgroundColor);
            }
            if (this.rubyType == -1 && (i = sJowARcXwM.rubyType) != -1) {
                this.rubyType = i;
            }
        }
    }

    public final boolean OooO() {
        return this.linethrough == 1;
    }

    public final int OooO00o() {
        return this.rubyType;
    }

    public final float OooO0O0() {
        return this.shearPercentage;
    }

    public final int OooO0OO() {
        int i = this.bold;
        if (i == -1 && this.italic == -1) {
            return -1;
        }
        int i2 = 0;
        int i3 = i == 1 ? 1 : 0;
        if (this.italic == 1) {
            i2 = 2;
        }
        return i3 | i2;
    }

    public final Layout.Alignment OooO0Oo() {
        return this.textAlign;
    }

    public final Wja3o2vx62 OooO0o() {
        return this.textEmphasis;
    }

    public final boolean OooO0o0() {
        return this.textCombine == 1;
    }

    public final boolean OooO0oO() {
        return this.hasBackgroundColor;
    }

    public final boolean OooO0oo() {
        return this.hasFontColor;
    }

    public final boolean OooOO0() {
        return this.underline == 1;
    }

    public final void OooOO0O(int i) {
        this.backgroundColor = i;
        this.hasBackgroundColor = true;
    }

    public final void OooOO0o(boolean z) {
        this.bold = z ? 1 : 0;
    }

    public final void OooOOO(String str) {
        this.fontFamily = str;
    }

    public final void OooOOO0(int i) {
        this.fontColor = i;
        this.hasFontColor = true;
    }

    public final void OooOOOO(float f) {
        this.fontSize = f;
    }

    public final void OooOOOo(int i) {
        this.fontSizeUnit = i;
    }

    public final void OooOOo(boolean z) {
        this.italic = z ? 1 : 0;
    }

    public final void OooOOo0(String str) {
        this.id = str;
    }

    public final void OooOOoo(boolean z) {
        this.linethrough = z ? 1 : 0;
    }

    public final void OooOo(Layout.Alignment alignment) {
        this.textAlign = alignment;
    }

    public final void OooOo0(int i) {
        this.rubyPosition = i;
    }

    public final void OooOo00(Layout.Alignment alignment) {
        this.multiRowAlign = alignment;
    }

    public final void OooOo0O(int i) {
        this.rubyType = i;
    }

    public final void OooOo0o(float f) {
        this.shearPercentage = f;
    }

    public final void OooOoO(Wja3o2vx62 wja3o2vx62) {
        this.textEmphasis = wja3o2vx62;
    }

    public final void OooOoO0(boolean z) {
        this.textCombine = z ? 1 : 0;
    }

    public final void OooOoOO(boolean z) {
        this.underline = z ? 1 : 0;
    }

    public final int OyIbF7L6XB() {
        return this.rubyPosition;
    }

    public final int R7N8DF4OVS() {
        return this.fontSizeUnit;
    }

    public final Layout.Alignment SJowARcXwM() {
        return this.multiRowAlign;
    }

    public final int Wja3o2vx62() {
        if (this.hasBackgroundColor) {
            return this.backgroundColor;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    public final String cWbN6pumKk() {
        return this.id;
    }

    public final int eyd3OXAZgV() {
        if (this.hasFontColor) {
            return this.fontColor;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }
}
