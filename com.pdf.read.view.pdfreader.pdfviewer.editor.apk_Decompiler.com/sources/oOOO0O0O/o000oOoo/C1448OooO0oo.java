package oOOO0O0O.o000OOoO;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: oOOO0O0O.o000OOoO.OooO0oo  reason: case insensitive filesystem */
public abstract class C1448OooO0oo {
    private static final String NAMESPACE = "http://schemas.android.com/apk/res/android";

    public static TypedArray BsUTWEAMAI(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static boolean DxDJysLV5r(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue(NAMESPACE, str) != null;
    }

    public static int HISPj7KHQ7(Context context, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId != 0 ? i : i2;
    }

    public static ColorStateList Wja3o2vx62(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, int i) {
        if (!DxDJysLV5r(xmlPullParser, "tint")) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i, typedValue);
        int i2 = typedValue.type;
        if (i2 == 2) {
            throw new UnsupportedOperationException("Failed to resolve attribute at index " + i + ": " + typedValue);
        } else if (i2 >= 28 && i2 <= 31) {
            return ColorStateList.valueOf(typedValue.data);
        } else {
            Resources resources = typedArray.getResources();
            int resourceId = typedArray.getResourceId(i, 0);
            int i3 = eyd3OXAZgV.HISPj7KHQ7;
            try {
                return eyd3OXAZgV.HISPj7KHQ7(resources, resources.getXml(resourceId), theme);
            } catch (Exception e) {
                Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                return null;
            }
        }
    }

    public static DxDJysLV5r eyd3OXAZgV(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i) {
        DxDJysLV5r dxDJysLV5r;
        if (DxDJysLV5r(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i2 = typedValue.type;
            if (i2 >= 28 && i2 <= 31) {
                return new DxDJysLV5r((Shader) null, (ColorStateList) null, typedValue.data);
            }
            try {
                dxDJysLV5r = DxDJysLV5r.HISPj7KHQ7(typedArray.getResourceId(i, 0), theme, typedArray.getResources());
            } catch (Exception e) {
                Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
                dxDJysLV5r = null;
            }
            if (dxDJysLV5r != null) {
                return dxDJysLV5r;
            }
        }
        return new DxDJysLV5r((Shader) null, (ColorStateList) null, 0);
    }
}
