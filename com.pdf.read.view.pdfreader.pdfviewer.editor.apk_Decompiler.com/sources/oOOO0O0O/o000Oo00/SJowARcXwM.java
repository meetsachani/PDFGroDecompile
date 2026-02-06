package oOOO0O0O.o000Oo00;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import com.facebook.HISPj7KHQ7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import oOOO0O0O.OoooOo0.C0772OooO00o;
import oOOO0O0O.o000OOoO.BsUTWEAMAI;
import oOOO0O0O.o000OOoO.C1445OooO0Oo;
import oOOO0O0O.o000OOoO.R7N8DF4OVS;
import oOOO0O0O.o000OoOo.C1469OooO0O0;
import oOOO0O0O.o000OoOo.C1472OooO0o;
import oOOO0O0O.o000OoOo.C1475OyIbF7L6XB;
import oOOO0O0O.o000OoOo.C1476R7N8DF4OVS;
import oOOO0O0O.o000OoOo.C1478Wja3o2vx62;
import oOOO0O0O.o00Ooooo.C2642HISPj7KHQ7;

public abstract class SJowARcXwM {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final C0772OooO00o sTypefaceCache = new C0772OooO00o(16);
    private static final C1450OooO0Oo sTypefaceCompatImpl;

    static {
        C2642HISPj7KHQ7.HISPj7KHQ7("TypefaceCompat static init");
        if (Build.VERSION.SDK_INT >= 29) {
            sTypefaceCompatImpl = new C1450OooO0Oo();
        } else {
            sTypefaceCompatImpl = new OooO00o();
        }
        Trace.endSection();
    }

    public static String BsUTWEAMAI(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    public static Typeface DxDJysLV5r(Context context, Resources resources, int i, String str, int i2, int i3) {
        Typeface DxDJysLV5r = sTypefaceCompatImpl.DxDJysLV5r(context, resources, i, str, i3);
        if (DxDJysLV5r != null) {
            sTypefaceCache.put(BsUTWEAMAI(resources, i, str, i2, i3), DxDJysLV5r);
        }
        return DxDJysLV5r;
    }

    public static Typeface HISPj7KHQ7(Context context, C1469OooO0O0[] oooO0O0Arr, int i) {
        C2642HISPj7KHQ7.HISPj7KHQ7("TypefaceCompat.createFromFontInfo");
        try {
            return sTypefaceCompatImpl.Wja3o2vx62(context, oooO0O0Arr, i);
        } finally {
            Trace.endSection();
        }
    }

    public static Typeface R7N8DF4OVS(Resources resources, int i, String str, int i2, int i3) {
        return (Typeface) sTypefaceCache.get(BsUTWEAMAI(resources, i, str, i2, i3));
    }

    public static Typeface Wja3o2vx62(Context context, List list, int i) {
        C2642HISPj7KHQ7.HISPj7KHQ7("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return sTypefaceCompatImpl.eyd3OXAZgV(context, list, i);
        } finally {
            Trace.endSection();
        }
    }

    public static Typeface eyd3OXAZgV(Context context, BsUTWEAMAI bsUTWEAMAI, Resources resources, int i, String str, int i2, int i3, C1445OooO0Oo oooO0Oo, boolean z) {
        Typeface typeface;
        List list;
        Context context2 = context;
        BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI;
        int i4 = i3;
        C1445OooO0Oo oooO0Oo2 = oooO0Oo;
        if (bsUTWEAMAI2 instanceof oOOO0O0O.o000OOoO.SJowARcXwM) {
            oOOO0O0O.o000OOoO.SJowARcXwM sJowARcXwM = (oOOO0O0O.o000OOoO.SJowARcXwM) bsUTWEAMAI2;
            String DxDJysLV5r = sJowARcXwM.DxDJysLV5r();
            Typeface typeface2 = null;
            if (DxDJysLV5r != null && !DxDJysLV5r.isEmpty()) {
                Typeface create = Typeface.create(DxDJysLV5r, 0);
                Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
                if (create != null && !create.equals(create2)) {
                    typeface2 = create;
                }
            }
            if (typeface2 != null) {
                if (oooO0Oo2 != null) {
                    new Handler(Looper.getMainLooper()).post(new HISPj7KHQ7(14, oooO0Oo2, typeface2));
                }
                return typeface2;
            }
            boolean z2 = !z ? oooO0Oo2 == null : sJowARcXwM.Wja3o2vx62() == 0;
            int BsUTWEAMAI = z ? sJowARcXwM.BsUTWEAMAI() : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(oooO0Oo2);
            if (sJowARcXwM.HISPj7KHQ7() != null) {
                Object[] objArr = {sJowARcXwM.eyd3OXAZgV(), sJowARcXwM.HISPj7KHQ7()};
                ArrayList arrayList = new ArrayList(2);
                for (int i5 = 0; i5 < 2; i5++) {
                    Object obj = objArr[i5];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                list = Collections.unmodifiableList(arrayList);
            } else {
                ArrayList arrayList2 = new ArrayList(1);
                Object obj2 = new Object[]{sJowARcXwM.eyd3OXAZgV()}[0];
                Objects.requireNonNull(obj2);
                arrayList2.add(obj2);
                list = Collections.unmodifiableList(arrayList2);
            }
            C1478Wja3o2vx62 wja3o2vx62 = new C1478Wja3o2vx62(cwbn6pumkk, new C1472OooO0o(handler));
            if (!z2) {
                typeface = C1475OyIbF7L6XB.eyd3OXAZgV(context, list, i4, wja3o2vx62);
            } else if (list.size() <= 1) {
                typeface = C1475OyIbF7L6XB.DxDJysLV5r(context, (C1476R7N8DF4OVS) list.get(0), wja3o2vx62, i4, BsUTWEAMAI);
            } else {
                throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
            }
            Resources resources2 = resources;
        } else {
            Resources resources3 = resources;
            typeface = sTypefaceCompatImpl.HISPj7KHQ7(context, (R7N8DF4OVS) bsUTWEAMAI2, resources, i4);
            if (oooO0Oo2 != null) {
                if (typeface != null) {
                    new Handler(Looper.getMainLooper()).post(new HISPj7KHQ7(14, oooO0Oo2, typeface));
                } else {
                    oooO0Oo2.HISPj7KHQ7(-3);
                }
            }
        }
        if (typeface != null) {
            sTypefaceCache.put(BsUTWEAMAI(resources, i, str, i2, i3), typeface);
        }
        return typeface;
    }
}
