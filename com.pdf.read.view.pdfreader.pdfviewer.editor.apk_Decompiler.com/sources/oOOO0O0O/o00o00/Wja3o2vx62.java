package oOOO0O0O.o00O00;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class Wja3o2vx62 {
    private static final String FIELD_BITMAP_BYTES = Integer.toString(18, 36);
    private static final String FIELD_BITMAP_HEIGHT = Integer.toString(12, 36);
    private static final String FIELD_BITMAP_PARCELABLE = Integer.toString(3, 36);
    private static final String FIELD_CUSTOM_SPANS = Integer.toString(17, 36);
    private static final String FIELD_LINE = Integer.toString(4, 36);
    private static final String FIELD_LINE_ANCHOR = Integer.toString(6, 36);
    private static final String FIELD_LINE_TYPE = Integer.toString(5, 36);
    private static final String FIELD_MULTI_ROW_ALIGNMENT = Integer.toString(2, 36);
    private static final String FIELD_POSITION = Integer.toString(7, 36);
    private static final String FIELD_POSITION_ANCHOR = Integer.toString(8, 36);
    private static final String FIELD_SHEAR_DEGREES = Integer.toString(16, 36);
    private static final String FIELD_SIZE = Integer.toString(11, 36);
    private static final String FIELD_TEXT = Integer.toString(0, 36);
    private static final String FIELD_TEXT_ALIGNMENT = Integer.toString(1, 36);
    private static final String FIELD_TEXT_SIZE = Integer.toString(10, 36);
    private static final String FIELD_TEXT_SIZE_TYPE = Integer.toString(9, 36);
    private static final String FIELD_VERTICAL_TYPE = Integer.toString(15, 36);
    private static final String FIELD_WINDOW_COLOR = Integer.toString(13, 36);
    private static final String FIELD_WINDOW_COLOR_SET = Integer.toString(14, 36);
    public final float BsUTWEAMAI;
    public final Bitmap DxDJysLV5r;
    public final CharSequence HISPj7KHQ7;
    public final float OooO00o;
    public final float OooO0O0;
    public final boolean OooO0OO;
    public final int OooO0Oo;
    public final float OooO0o;
    public final int OooO0o0;
    public final int OooO0oO;
    public final float OooO0oo;
    public final int OyIbF7L6XB;
    public final int R7N8DF4OVS;
    public final float SJowARcXwM;
    public final Layout.Alignment Wja3o2vx62;
    public final int cWbN6pumKk;
    public final Layout.Alignment eyd3OXAZgV;

    static {
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7();
        hISPj7KHQ7.OooO0o("");
        hISPj7KHQ7.HISPj7KHQ7();
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public Wja3o2vx62(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z, int i5, int i6, float f6) {
        CharSequence charSequence2 = charSequence;
        Bitmap bitmap2 = bitmap;
        if (charSequence2 == null) {
            bitmap.getClass();
        } else {
            C8253OooO0Oo.OooO0oo(bitmap2 == null);
        }
        if (charSequence2 instanceof Spanned) {
            this.HISPj7KHQ7 = SpannedString.valueOf(charSequence);
        } else if (charSequence2 != null) {
            this.HISPj7KHQ7 = charSequence.toString();
        } else {
            this.HISPj7KHQ7 = null;
        }
        this.Wja3o2vx62 = alignment;
        this.eyd3OXAZgV = alignment2;
        this.DxDJysLV5r = bitmap2;
        this.BsUTWEAMAI = f;
        this.R7N8DF4OVS = i;
        this.cWbN6pumKk = i2;
        this.SJowARcXwM = f2;
        this.OyIbF7L6XB = i3;
        this.OooO00o = f4;
        this.OooO0O0 = f5;
        this.OooO0OO = z;
        this.OooO0Oo = i5;
        this.OooO0o0 = i4;
        this.OooO0o = f3;
        this.OooO0oO = i6;
        this.OooO0oo = f6;
    }

    public static Wja3o2vx62 HISPj7KHQ7(Bundle bundle) {
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7();
        CharSequence charSequence = bundle.getCharSequence(FIELD_TEXT);
        if (charSequence != null) {
            hISPj7KHQ7.OooO0o(charSequence);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(FIELD_CUSTOM_SPANS);
            if (parcelableArrayList != null) {
                SpannableString valueOf = SpannableString.valueOf(charSequence);
                Iterator it2 = parcelableArrayList.iterator();
                while (it2.hasNext()) {
                    DxDJysLV5r.Wja3o2vx62((Bundle) it2.next(), valueOf);
                }
                hISPj7KHQ7.OooO0o(valueOf);
            }
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(FIELD_TEXT_ALIGNMENT);
        if (alignment != null) {
            hISPj7KHQ7.OooO0oO(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(FIELD_MULTI_ROW_ALIGNMENT);
        if (alignment2 != null) {
            hISPj7KHQ7.OooO00o(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(FIELD_BITMAP_PARCELABLE);
        if (bitmap != null) {
            hISPj7KHQ7.R7N8DF4OVS(bitmap);
        } else {
            byte[] byteArray = bundle.getByteArray(FIELD_BITMAP_BYTES);
            if (byteArray != null) {
                hISPj7KHQ7.R7N8DF4OVS(BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length));
            }
        }
        String str = FIELD_LINE;
        if (bundle.containsKey(str)) {
            String str2 = FIELD_LINE_TYPE;
            if (bundle.containsKey(str2)) {
                hISPj7KHQ7.SJowARcXwM(bundle.getFloat(str), bundle.getInt(str2));
            }
        }
        String str3 = FIELD_LINE_ANCHOR;
        if (bundle.containsKey(str3)) {
            hISPj7KHQ7.OyIbF7L6XB(bundle.getInt(str3));
        }
        String str4 = FIELD_POSITION;
        if (bundle.containsKey(str4)) {
            hISPj7KHQ7.OooO0O0(bundle.getFloat(str4));
        }
        String str5 = FIELD_POSITION_ANCHOR;
        if (bundle.containsKey(str5)) {
            hISPj7KHQ7.OooO0OO(bundle.getInt(str5));
        }
        String str6 = FIELD_TEXT_SIZE;
        if (bundle.containsKey(str6)) {
            String str7 = FIELD_TEXT_SIZE_TYPE;
            if (bundle.containsKey(str7)) {
                hISPj7KHQ7.OooO0oo(bundle.getFloat(str6), bundle.getInt(str7));
            }
        }
        String str8 = FIELD_SIZE;
        if (bundle.containsKey(str8)) {
            hISPj7KHQ7.OooO0o0(bundle.getFloat(str8));
        }
        String str9 = FIELD_BITMAP_HEIGHT;
        if (bundle.containsKey(str9)) {
            hISPj7KHQ7.cWbN6pumKk(bundle.getFloat(str9));
        }
        String str10 = FIELD_WINDOW_COLOR;
        if (bundle.containsKey(str10)) {
            hISPj7KHQ7.OooOO0(bundle.getInt(str10));
        }
        if (!bundle.getBoolean(FIELD_WINDOW_COLOR_SET, false)) {
            hISPj7KHQ7.Wja3o2vx62();
        }
        String str11 = FIELD_VERTICAL_TYPE;
        if (bundle.containsKey(str11)) {
            hISPj7KHQ7.OooO(bundle.getInt(str11));
        }
        String str12 = FIELD_SHEAR_DEGREES;
        if (bundle.containsKey(str12)) {
            hISPj7KHQ7.OooO0Oo(bundle.getFloat(str12));
        }
        return hISPj7KHQ7.HISPj7KHQ7();
    }

    public final Bundle Wja3o2vx62() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.HISPj7KHQ7;
        if (charSequence != null) {
            bundle.putCharSequence(FIELD_TEXT, charSequence);
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                int i = DxDJysLV5r.HISPj7KHQ7;
                ArrayList arrayList = new ArrayList();
                for (R7N8DF4OVS r7n8df4ovs : (R7N8DF4OVS[]) spanned.getSpans(0, spanned.length(), R7N8DF4OVS.class)) {
                    arrayList.add(DxDJysLV5r.HISPj7KHQ7(spanned, r7n8df4ovs, 1, r7n8df4ovs.Wja3o2vx62()));
                }
                for (cWbN6pumKk cwbn6pumkk : (cWbN6pumKk[]) spanned.getSpans(0, spanned.length(), cWbN6pumKk.class)) {
                    arrayList.add(DxDJysLV5r.HISPj7KHQ7(spanned, cwbn6pumkk, 2, cwbn6pumkk.Wja3o2vx62()));
                }
                for (BsUTWEAMAI HISPj7KHQ72 : (BsUTWEAMAI[]) spanned.getSpans(0, spanned.length(), BsUTWEAMAI.class)) {
                    arrayList.add(DxDJysLV5r.HISPj7KHQ7(spanned, HISPj7KHQ72, 3, (Bundle) null));
                }
                if (!arrayList.isEmpty()) {
                    bundle.putParcelableArrayList(FIELD_CUSTOM_SPANS, arrayList);
                }
            }
        }
        bundle.putSerializable(FIELD_TEXT_ALIGNMENT, this.Wja3o2vx62);
        bundle.putSerializable(FIELD_MULTI_ROW_ALIGNMENT, this.eyd3OXAZgV);
        bundle.putFloat(FIELD_LINE, this.BsUTWEAMAI);
        bundle.putInt(FIELD_LINE_TYPE, this.R7N8DF4OVS);
        bundle.putInt(FIELD_LINE_ANCHOR, this.cWbN6pumKk);
        bundle.putFloat(FIELD_POSITION, this.SJowARcXwM);
        bundle.putInt(FIELD_POSITION_ANCHOR, this.OyIbF7L6XB);
        bundle.putInt(FIELD_TEXT_SIZE_TYPE, this.OooO0o0);
        bundle.putFloat(FIELD_TEXT_SIZE, this.OooO0o);
        bundle.putFloat(FIELD_SIZE, this.OooO00o);
        bundle.putFloat(FIELD_BITMAP_HEIGHT, this.OooO0O0);
        bundle.putBoolean(FIELD_WINDOW_COLOR_SET, this.OooO0OO);
        bundle.putInt(FIELD_WINDOW_COLOR, this.OooO0Oo);
        bundle.putInt(FIELD_VERTICAL_TYPE, this.OooO0oO);
        bundle.putFloat(FIELD_SHEAR_DEGREES, this.OooO0oo);
        Bitmap bitmap = this.DxDJysLV5r;
        if (bitmap != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C8253OooO0Oo.OooOOO0(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
            bundle.putByteArray(FIELD_BITMAP_BYTES, byteArrayOutputStream.toByteArray());
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Wja3o2vx62.class != obj.getClass()) {
            return false;
        }
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
        if (TextUtils.equals(this.HISPj7KHQ7, wja3o2vx62.HISPj7KHQ7) && this.Wja3o2vx62 == wja3o2vx62.Wja3o2vx62 && this.eyd3OXAZgV == wja3o2vx62.eyd3OXAZgV) {
            Bitmap bitmap = wja3o2vx62.DxDJysLV5r;
            Bitmap bitmap2 = this.DxDJysLV5r;
            if (bitmap2 != null ? !(bitmap == null || !bitmap2.sameAs(bitmap)) : bitmap == null) {
                if (this.BsUTWEAMAI == wja3o2vx62.BsUTWEAMAI && this.R7N8DF4OVS == wja3o2vx62.R7N8DF4OVS && this.cWbN6pumKk == wja3o2vx62.cWbN6pumKk && this.SJowARcXwM == wja3o2vx62.SJowARcXwM && this.OyIbF7L6XB == wja3o2vx62.OyIbF7L6XB && this.OooO00o == wja3o2vx62.OooO00o && this.OooO0O0 == wja3o2vx62.OooO0O0 && this.OooO0OO == wja3o2vx62.OooO0OO && this.OooO0Oo == wja3o2vx62.OooO0Oo && this.OooO0o0 == wja3o2vx62.OooO0o0 && this.OooO0o == wja3o2vx62.OooO0o && this.OooO0oO == wja3o2vx62.OooO0oO && this.OooO0oo == wja3o2vx62.OooO0oo) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.HISPj7KHQ7, this.Wja3o2vx62, this.eyd3OXAZgV, this.DxDJysLV5r, Float.valueOf(this.BsUTWEAMAI), Integer.valueOf(this.R7N8DF4OVS), Integer.valueOf(this.cWbN6pumKk), Float.valueOf(this.SJowARcXwM), Integer.valueOf(this.OyIbF7L6XB), Float.valueOf(this.OooO00o), Float.valueOf(this.OooO0O0), Boolean.valueOf(this.OooO0OO), Integer.valueOf(this.OooO0Oo), Integer.valueOf(this.OooO0o0), Float.valueOf(this.OooO0o), Integer.valueOf(this.OooO0oO), Float.valueOf(this.OooO0oo)});
    }
}
