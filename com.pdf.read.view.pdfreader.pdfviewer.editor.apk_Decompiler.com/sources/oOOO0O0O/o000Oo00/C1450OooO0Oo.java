package oOOO0O0O.o000Oo00;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o000OOoO.R7N8DF4OVS;
import oOOO0O0O.o000OoOo.C1469OooO0O0;

/* renamed from: oOOO0O0O.o000Oo00.OooO0Oo  reason: case insensitive filesystem */
public abstract class C1450OooO0Oo {
    private static final int INVALID_KEY = 0;
    private static final String TAG = "TypefaceCompatBaseImpl";
    private ConcurrentHashMap<Long, R7N8DF4OVS> mFontFamilies = new ConcurrentHashMap<>();

    public C1469OooO0O0 BsUTWEAMAI(C1469OooO0O0[] oooO0O0Arr, int i) {
        C1303OooOO0o oooOO0o = new C1303OooOO0o(8);
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        C1469OooO0O0 oooO0O0 = null;
        int i3 = Integer.MAX_VALUE;
        for (C1469OooO0O0 oooO0O02 : oooO0O0Arr) {
            int abs = (Math.abs(oooOO0o.OooO0oo(oooO0O02) - i2) * 2) + (oooOO0o.OooO(oooO0O02) == z ? 0 : 1);
            if (oooO0O0 == null || i3 > abs) {
                oooO0O0 = oooO0O02;
                i3 = abs;
            }
        }
        return oooO0O0;
    }

    public Typeface DxDJysLV5r(Context context, Resources resources, int i, String str, int i2) {
        File DxDJysLV5r = C1451OooO0o0.DxDJysLV5r(context);
        if (DxDJysLV5r == null) {
            return null;
        }
        try {
            if (!C1451OooO0o0.Wja3o2vx62(DxDJysLV5r, resources, i)) {
                return null;
            }
            Typeface createFromFile = Typeface.createFromFile(DxDJysLV5r.getPath());
            DxDJysLV5r.delete();
            return createFromFile;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            DxDJysLV5r.delete();
        }
    }

    public abstract Typeface HISPj7KHQ7(Context context, R7N8DF4OVS r7n8df4ovs, Resources resources, int i);

    public abstract Typeface Wja3o2vx62(Context context, C1469OooO0O0[] oooO0O0Arr, int i);

    public Typeface eyd3OXAZgV(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }
}
