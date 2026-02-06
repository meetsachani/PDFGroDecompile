package oOOO0O0O.OooOooo;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import java.io.IOException;
import oOOO0O0O.OooOO0o.BsUTWEAMAI;
import oOOO0O0O.OooOO0o.C0422HISPj7KHQ7;
import oOOO0O0O.OooOoO.C0460HISPj7KHQ7;
import org.xmlpull.v1.XmlPullParserException;

public final class oo000o {
    private final Context mContext;
    private TypedValue mTypedValue;
    private final TypedArray mWrapped;

    public oo000o(Context context, TypedArray typedArray) {
        this.mContext = context;
        this.mWrapped = typedArray;
    }

    public static oo000o OooO0o(Context context, AttributeSet attributeSet, int[] iArr) {
        return new oo000o(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static oo000o OooO0o0(Context context, int i, int[] iArr) {
        return new oo000o(context, context.obtainStyledAttributes(i, iArr));
    }

    public static oo000o OooO0oO(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new oo000o(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r0 = r2.mWrapped.getResourceId(r3, 0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.drawable.Drawable BsUTWEAMAI(int r3) {
        /*
            r2 = this;
            android.content.res.TypedArray r0 = r2.mWrapped
            boolean r0 = r0.hasValue(r3)
            if (r0 == 0) goto L_0x0018
            android.content.res.TypedArray r0 = r2.mWrapped
            r1 = 0
            int r0 = r0.getResourceId(r3, r1)
            if (r0 == 0) goto L_0x0018
            android.content.Context r3 = r2.mContext
            android.graphics.drawable.Drawable r3 = oOOO0O0O.OooOoO.C0460HISPj7KHQ7.Wja3o2vx62(r3, r0)
            return r3
        L_0x0018:
            android.content.res.TypedArray r0 = r2.mWrapped
            android.graphics.drawable.Drawable r3 = r0.getDrawable(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooo.oo000o.BsUTWEAMAI(int):android.graphics.drawable.Drawable");
    }

    public final int DxDJysLV5r(int i) {
        return this.mWrapped.getDimensionPixelSize(i, -1);
    }

    public final boolean HISPj7KHQ7(int i) {
        return this.mWrapped.getBoolean(i, false);
    }

    public final int OooO00o(int i, int i2) {
        return this.mWrapped.getResourceId(i, i2);
    }

    public final String OooO0O0(int i) {
        return this.mWrapped.getString(i);
    }

    public final CharSequence[] OooO0OO(int i) {
        return this.mWrapped.getTextArray(i);
    }

    public final boolean OooO0Oo(int i) {
        return this.mWrapped.hasValue(i);
    }

    public final void OooO0oo() {
        this.mWrapped.recycle();
    }

    public final int OyIbF7L6XB(int i, int i2) {
        return this.mWrapped.getLayoutDimension(i, i2);
    }

    public final Drawable R7N8DF4OVS(int i) {
        int resourceId;
        if (!this.mWrapped.hasValue(i) || (resourceId = this.mWrapped.getResourceId(i, 0)) == 0) {
            return null;
        }
        return C0512OooO0oO.OyIbF7L6XB().OooO0O0(this.mContext, resourceId, true);
    }

    public final int SJowARcXwM(int i, int i2) {
        return this.mWrapped.getInt(i, i2);
    }

    public final int Wja3o2vx62() {
        return this.mWrapped.getColor(0, 0);
    }

    public final Typeface cWbN6pumKk(int i, int i2, Wja3o2vx62 wja3o2vx62) {
        String str;
        StringBuilder sb;
        int resourceId = this.mWrapped.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.mTypedValue == null) {
            this.mTypedValue = new TypedValue();
        }
        Context context = this.mContext;
        TypedValue typedValue = this.mTypedValue;
        if (context.isRestricted()) {
            return null;
        }
        Resources resources = context.getResources();
        resources.getValue(resourceId, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence != null) {
            String charSequence2 = charSequence.toString();
            if (charSequence2.startsWith("res/")) {
                Typeface BsUTWEAMAI = oOOO0O0O.OooOOO0.Wja3o2vx62.BsUTWEAMAI(resources, resourceId, i2);
                if (BsUTWEAMAI != null) {
                    wja3o2vx62.OooO(BsUTWEAMAI);
                    return BsUTWEAMAI;
                }
                try {
                    if (charSequence2.toLowerCase().endsWith(".xml")) {
                        C0422HISPj7KHQ7 HISPj7KHQ7 = BsUTWEAMAI.HISPj7KHQ7(resources.getXml(resourceId), resources);
                        if (HISPj7KHQ7 != null) {
                            return oOOO0O0O.OooOOO0.Wja3o2vx62.Wja3o2vx62(context, HISPj7KHQ7, resources, resourceId, i2, wja3o2vx62);
                        }
                        Log.e("ResourcesCompat", "Failed to find font-family tag");
                        wja3o2vx62.OooO0oo(-3);
                        return null;
                    }
                    Typeface eyd3OXAZgV = oOOO0O0O.OooOOO0.Wja3o2vx62.eyd3OXAZgV(context, resources, resourceId, charSequence2, i2);
                    if (eyd3OXAZgV != null) {
                        wja3o2vx62.OooO(eyd3OXAZgV);
                    } else {
                        wja3o2vx62.OooO0oo(-3);
                    }
                    return eyd3OXAZgV;
                } catch (XmlPullParserException e) {
                    e = e;
                    sb = new StringBuilder();
                    str = "Failed to parse xml resource ";
                    sb.append(str);
                    sb.append(charSequence2);
                    Log.e("ResourcesCompat", sb.toString(), e);
                    wja3o2vx62.OooO0oo(-3);
                    return null;
                } catch (IOException e2) {
                    e = e2;
                    sb = new StringBuilder();
                    str = "Failed to read xml resource ";
                    sb.append(str);
                    sb.append(charSequence2);
                    Log.e("ResourcesCompat", sb.toString(), e);
                    wja3o2vx62.OooO0oo(-3);
                    return null;
                }
            }
            wja3o2vx62.OooO0oo(-3);
            return null;
        }
        throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
    }

    public final ColorStateList eyd3OXAZgV(int i) {
        int resourceId;
        if (this.mWrapped.hasValue(i) && (resourceId = this.mWrapped.getResourceId(i, 0)) != 0) {
            Context context = this.mContext;
            int i2 = C0460HISPj7KHQ7.HISPj7KHQ7;
            ColorStateList colorStateList = context.getColorStateList(resourceId);
            if (colorStateList != null) {
                return colorStateList;
            }
        }
        return this.mWrapped.getColorStateList(i);
    }
}
