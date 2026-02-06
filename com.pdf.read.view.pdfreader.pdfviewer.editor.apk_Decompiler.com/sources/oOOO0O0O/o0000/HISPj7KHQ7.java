package oOOO0O0O.o0000;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import oOOO0O0O.o000OOoO.C1448OooO0oo;
import oOOO0O0O.o000OOoO.DxDJysLV5r;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.xmlpull.v1.XmlPullParser;

public final class HISPj7KHQ7 {
    private int config = 0;
    private final XmlPullParser xmlParser;

    public HISPj7KHQ7(XmlResourceParser xmlResourceParser) {
        this.xmlParser = xmlResourceParser;
    }

    public final float BsUTWEAMAI(TypedArray typedArray, String str, int i, float f) {
        if (C1448OooO0oo.DxDJysLV5r(this.xmlParser, str)) {
            f = typedArray.getFloat(i, f);
        }
        OyIbF7L6XB(typedArray.getChangingConfigurations());
        return f;
    }

    public final DxDJysLV5r DxDJysLV5r(TypedArray typedArray, Resources.Theme theme, String str, int i) {
        DxDJysLV5r eyd3OXAZgV = C1448OooO0oo.eyd3OXAZgV(typedArray, this.xmlParser, theme, str, i);
        OyIbF7L6XB(typedArray.getChangingConfigurations());
        return eyd3OXAZgV;
    }

    public final int HISPj7KHQ7() {
        return this.config;
    }

    public final void OyIbF7L6XB(int i) {
        this.config = i | this.config;
    }

    public final int R7N8DF4OVS(TypedArray typedArray, String str, int i, int i2) {
        if (C1448OooO0oo.DxDJysLV5r(this.xmlParser, str)) {
            i2 = typedArray.getInt(i, i2);
        }
        OyIbF7L6XB(typedArray.getChangingConfigurations());
        return i2;
    }

    public final TypedArray SJowARcXwM(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        C8255OooO0o0.OooOOO0(iArr, "attrs");
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        C8255OooO0o0.OooOO0o(obtainStyledAttributes, "obtainAttributes(\n      …          attrs\n        )");
        OyIbF7L6XB(obtainStyledAttributes.getChangingConfigurations());
        return obtainStyledAttributes;
    }

    public final boolean Wja3o2vx62(TypedArray typedArray, int i) {
        boolean z = false;
        if (C1448OooO0oo.DxDJysLV5r(this.xmlParser, "autoMirrored")) {
            z = typedArray.getBoolean(i, false);
        }
        OyIbF7L6XB(typedArray.getChangingConfigurations());
        return z;
    }

    public final XmlPullParser cWbN6pumKk() {
        return this.xmlParser;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HISPj7KHQ7)) {
            return false;
        }
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
        return C8255OooO0o0.OooO0o(this.xmlParser, hISPj7KHQ7.xmlParser) && this.config == hISPj7KHQ7.config;
    }

    public final ColorStateList eyd3OXAZgV(TypedArray typedArray, Resources.Theme theme, int i) {
        ColorStateList Wja3o2vx62 = C1448OooO0oo.Wja3o2vx62(typedArray, this.xmlParser, theme, i);
        OyIbF7L6XB(typedArray.getChangingConfigurations());
        return Wja3o2vx62;
    }

    public final int hashCode() {
        return Integer.hashCode(this.config) + (this.xmlParser.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidVectorParser(xmlParser=");
        sb.append(this.xmlParser);
        sb.append(", config=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.config, ')');
    }
}
