package oOOO0O0O.o0Oo0O0;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4143OooO0O0;
import oOOO0O0O.o0OOoOo.C4430OooOo0;

/* renamed from: oOOO0O0O.o0Oo0O0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4567Wja3o2vx62 implements C4143OooO0O0 {
    private static final int FIELD_BITMAP = 3;
    private static final int FIELD_BITMAP_HEIGHT = 12;
    private static final int FIELD_LINE = 4;
    private static final int FIELD_LINE_ANCHOR = 6;
    private static final int FIELD_LINE_TYPE = 5;
    private static final int FIELD_MULTI_ROW_ALIGNMENT = 2;
    private static final int FIELD_POSITION = 7;
    private static final int FIELD_POSITION_ANCHOR = 8;
    private static final int FIELD_SHEAR_DEGREES = 16;
    private static final int FIELD_SIZE = 11;
    private static final int FIELD_TEXT = 0;
    private static final int FIELD_TEXT_ALIGNMENT = 1;
    private static final int FIELD_TEXT_SIZE = 10;
    private static final int FIELD_TEXT_SIZE_TYPE = 9;
    private static final int FIELD_VERTICAL_TYPE = 15;
    private static final int FIELD_WINDOW_COLOR = 13;
    private static final int FIELD_WINDOW_COLOR_SET = 14;
    public static final C4567Wja3o2vx62 o000O000;
    public static final C4430OooOo0 o000OoO = new C4430OooOo0(11);
    public final float o000;
    public final Layout.Alignment o0000OO;
    public final CharSequence o0000OO0;
    public final Layout.Alignment o0000OOO;
    public final Bitmap o0000OOo;
    public final int o0000Oo;
    public final float o0000Oo0;
    public final int o0000OoO;
    public final float o0000o;
    public final float o0000o0;
    public final int o0000o0O;
    public final float o0000o0o;
    public final boolean o0000oO0;
    public final int o0000oOO;
    public final int o0000oOo;
    public final float o0000oo0;
    public final int o0000ooO;

    static {
        C4560HISPj7KHQ7 hISPj7KHQ7 = new C4560HISPj7KHQ7();
        hISPj7KHQ7.OooO0o("");
        o000O000 = hISPj7KHQ7.HISPj7KHQ7();
    }

    public C4567Wja3o2vx62(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z, int i5, int i6, float f6) {
        CharSequence charSequence2 = charSequence;
        Bitmap bitmap2 = bitmap;
        if (charSequence2 == null) {
            bitmap.getClass();
        } else {
            C3607eyd3OXAZgV.OooO00o(bitmap2 == null);
        }
        if (charSequence2 instanceof Spanned) {
            this.o0000OO0 = SpannedString.valueOf(charSequence);
        } else if (charSequence2 != null) {
            this.o0000OO0 = charSequence.toString();
        } else {
            this.o0000OO0 = null;
        }
        this.o0000OO = alignment;
        this.o0000OOO = alignment2;
        this.o0000OOo = bitmap2;
        this.o0000Oo0 = f;
        this.o0000Oo = i;
        this.o0000OoO = i2;
        this.o0000o0 = f2;
        this.o0000o0O = i3;
        this.o0000o0o = f4;
        this.o0000o = f5;
        this.o0000oO0 = z;
        this.o0000oOO = i5;
        this.o0000oOo = i4;
        this.o0000oo0 = f3;
        this.o0000ooO = i6;
        this.o000 = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4567Wja3o2vx62.class != obj.getClass()) {
            return false;
        }
        C4567Wja3o2vx62 wja3o2vx62 = (C4567Wja3o2vx62) obj;
        if (TextUtils.equals(this.o0000OO0, wja3o2vx62.o0000OO0) && this.o0000OO == wja3o2vx62.o0000OO && this.o0000OOO == wja3o2vx62.o0000OOO) {
            Bitmap bitmap = wja3o2vx62.o0000OOo;
            Bitmap bitmap2 = this.o0000OOo;
            if (bitmap2 != null ? !(bitmap == null || !bitmap2.sameAs(bitmap)) : bitmap == null) {
                if (this.o0000Oo0 == wja3o2vx62.o0000Oo0 && this.o0000Oo == wja3o2vx62.o0000Oo && this.o0000OoO == wja3o2vx62.o0000OoO && this.o0000o0 == wja3o2vx62.o0000o0 && this.o0000o0O == wja3o2vx62.o0000o0O && this.o0000o0o == wja3o2vx62.o0000o0o && this.o0000o == wja3o2vx62.o0000o && this.o0000oO0 == wja3o2vx62.o0000oO0 && this.o0000oOO == wja3o2vx62.o0000oOO && this.o0000oOo == wja3o2vx62.o0000oOo && this.o0000oo0 == wja3o2vx62.o0000oo0 && this.o0000ooO == wja3o2vx62.o0000ooO && this.o000 == wja3o2vx62.o000) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.o0000OO0, this.o0000OO, this.o0000OOO, this.o0000OOo, Float.valueOf(this.o0000Oo0), Integer.valueOf(this.o0000Oo), Integer.valueOf(this.o0000OoO), Float.valueOf(this.o0000o0), Integer.valueOf(this.o0000o0O), Float.valueOf(this.o0000o0o), Float.valueOf(this.o0000o), Boolean.valueOf(this.o0000oO0), Integer.valueOf(this.o0000oOO), Integer.valueOf(this.o0000oOo), Float.valueOf(this.o0000oo0), Integer.valueOf(this.o0000ooO), Float.valueOf(this.o000)});
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence(Integer.toString(0, 36), this.o0000OO0);
        bundle.putSerializable(Integer.toString(1, 36), this.o0000OO);
        bundle.putSerializable(Integer.toString(2, 36), this.o0000OOO);
        bundle.putParcelable(Integer.toString(3, 36), this.o0000OOo);
        bundle.putFloat(Integer.toString(4, 36), this.o0000Oo0);
        bundle.putInt(Integer.toString(5, 36), this.o0000Oo);
        bundle.putInt(Integer.toString(6, 36), this.o0000OoO);
        bundle.putFloat(Integer.toString(7, 36), this.o0000o0);
        bundle.putInt(Integer.toString(8, 36), this.o0000o0O);
        bundle.putInt(Integer.toString(9, 36), this.o0000oOo);
        bundle.putFloat(Integer.toString(10, 36), this.o0000oo0);
        bundle.putFloat(Integer.toString(11, 36), this.o0000o0o);
        bundle.putFloat(Integer.toString(12, 36), this.o0000o);
        bundle.putBoolean(Integer.toString(14, 36), this.o0000oO0);
        bundle.putInt(Integer.toString(13, 36), this.o0000oOO);
        bundle.putInt(Integer.toString(15, 36), this.o0000ooO);
        bundle.putFloat(Integer.toString(16, 36), this.o000);
        return bundle;
    }
}
