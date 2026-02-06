package oOOO0O0O.o00000Oo;

public final class OooO00o {
    /* access modifiers changed from: private */
    public static final int Clear = 0;
    /* access modifiers changed from: private */
    public static final int Color = 27;
    /* access modifiers changed from: private */
    public static final int ColorBurn = 19;
    /* access modifiers changed from: private */
    public static final int ColorDodge = 18;
    /* access modifiers changed from: private */
    public static final int Darken = 16;
    /* access modifiers changed from: private */
    public static final int Difference = 22;
    /* access modifiers changed from: private */
    public static final int Dst = 2;
    /* access modifiers changed from: private */
    public static final int DstAtop = 10;
    /* access modifiers changed from: private */
    public static final int DstIn = 6;
    /* access modifiers changed from: private */
    public static final int DstOut = 8;
    /* access modifiers changed from: private */
    public static final int DstOver = 4;
    /* access modifiers changed from: private */
    public static final int Exclusion = 23;
    /* access modifiers changed from: private */
    public static final int Hardlight = 20;
    /* access modifiers changed from: private */
    public static final int Hue = 25;
    /* access modifiers changed from: private */
    public static final int Lighten = 17;
    /* access modifiers changed from: private */
    public static final int Luminosity = 28;
    /* access modifiers changed from: private */
    public static final int Modulate = 13;
    /* access modifiers changed from: private */
    public static final int Multiply = 24;
    /* access modifiers changed from: private */
    public static final int Overlay = 15;
    /* access modifiers changed from: private */
    public static final int Plus = 12;
    /* access modifiers changed from: private */
    public static final int Saturation = 26;
    /* access modifiers changed from: private */
    public static final int Screen = 14;
    /* access modifiers changed from: private */
    public static final int Softlight = 21;
    /* access modifiers changed from: private */
    public static final int Src = 1;
    /* access modifiers changed from: private */
    public static final int SrcAtop = 9;
    /* access modifiers changed from: private */
    public static final int SrcIn = 5;
    /* access modifiers changed from: private */
    public static final int SrcOut = 7;
    /* access modifiers changed from: private */
    public static final int SrcOver = 3;
    /* access modifiers changed from: private */
    public static final int Xor = 11;
    private final int value;

    public /* synthetic */ OooO00o(int i) {
        this.value = i;
    }

    public static final boolean OooOo0(int i, int i2) {
        return i == i2;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof OooO00o) && this.value == ((OooO00o) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        int i = this.value;
        return OooOo0(i, Clear) ? "Clear" : OooOo0(i, Src) ? "Src" : OooOo0(i, Dst) ? "Dst" : OooOo0(i, SrcOver) ? "SrcOver" : OooOo0(i, DstOver) ? "DstOver" : OooOo0(i, SrcIn) ? "SrcIn" : OooOo0(i, DstIn) ? "DstIn" : OooOo0(i, SrcOut) ? "SrcOut" : OooOo0(i, DstOut) ? "DstOut" : OooOo0(i, SrcAtop) ? "SrcAtop" : OooOo0(i, DstAtop) ? "DstAtop" : OooOo0(i, Xor) ? "Xor" : OooOo0(i, Plus) ? "Plus" : OooOo0(i, Modulate) ? "Modulate" : OooOo0(i, Screen) ? "Screen" : OooOo0(i, Overlay) ? "Overlay" : OooOo0(i, Darken) ? "Darken" : OooOo0(i, Lighten) ? "Lighten" : OooOo0(i, ColorDodge) ? "ColorDodge" : OooOo0(i, ColorBurn) ? "ColorBurn" : OooOo0(i, Hardlight) ? "HardLight" : OooOo0(i, Softlight) ? "Softlight" : OooOo0(i, Difference) ? "Difference" : OooOo0(i, Exclusion) ? "Exclusion" : OooOo0(i, Multiply) ? "Multiply" : OooOo0(i, Hue) ? "Hue" : OooOo0(i, Saturation) ? "Saturation" : OooOo0(i, Color) ? "Color" : OooOo0(i, Luminosity) ? "Luminosity" : "Unknown";
    }
}
