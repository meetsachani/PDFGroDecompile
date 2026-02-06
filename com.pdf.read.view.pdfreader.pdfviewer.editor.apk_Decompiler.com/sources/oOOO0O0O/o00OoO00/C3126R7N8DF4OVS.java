package oOOO0O0O.o00oOo00;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.Wja3o2vx62;
import coil.memory.MemoryCache$Key;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oOOOo.C3113HISPj7KHQ7;
import oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB;
import oOOO0O0O.o00oOo0O.OooO0OO;
import oOOO0O0O.o00oOo0O.OooO0o;
import oOOO0O0O.o00oOoOO.C3163OooO0OO;
import oOOO0O0O.o0oOOo.R7N8DF4OVS;
import oOOO0O0O.o0oOOo.cWbN6pumKk;

/* renamed from: oOOO0O0O.o00oOo00.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3126R7N8DF4OVS {
    private static final String TAG = "MemoryCacheService";
    private final cWbN6pumKk imageLoader;
    private final C3163OooO0OO logger;
    private final OooO0o requestService;

    public C3126R7N8DF4OVS(cWbN6pumKk cwbn6pumkk, OooO0o oooO0o) {
        this.imageLoader = cwbn6pumkk;
        this.requestService = oooO0o;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: java.lang.Boolean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o00oOo0O.C3137OooO0oO eyd3OXAZgV(coil.intercept.Wja3o2vx62 r9, oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB r10, coil.memory.MemoryCache$Key r11, oOOO0O0O.o00oOo00.C3122DxDJysLV5r r12) {
        /*
            oOOO0O0O.o00oOo0O.OooO0oO r8 = new oOOO0O0O.o00oOo0O.OooO0oO
            android.graphics.Bitmap r0 = r12.HISPj7KHQ7()
            android.content.Context r1 = r10.OooO0OO()
            android.content.res.Resources r1 = r1.getResources()
            android.graphics.drawable.BitmapDrawable r2 = new android.graphics.drawable.BitmapDrawable
            r2.<init>(r1, r0)
            coil.decode.DataSource r3 = coil.decode.DataSource.MEMORY_CACHE
            java.util.Map r0 = r12.Wja3o2vx62()
            java.lang.String r1 = "coil#disk_cache_key"
            java.lang.Object r0 = r0.get(r1)
            boolean r1 = r0 instanceof java.lang.String
            r4 = 0
            if (r1 == 0) goto L_0x0028
            java.lang.String r0 = (java.lang.String) r0
            r5 = r0
            goto L_0x0029
        L_0x0028:
            r5 = r4
        L_0x0029:
            java.util.Map r12 = r12.Wja3o2vx62()
            java.lang.String r0 = "coil#is_sampled"
            java.lang.Object r12 = r12.get(r0)
            boolean r0 = r12 instanceof java.lang.Boolean
            if (r0 == 0) goto L_0x003a
            r4 = r12
            java.lang.Boolean r4 = (java.lang.Boolean) r4
        L_0x003a:
            r12 = 0
            if (r4 == 0) goto L_0x0043
            boolean r0 = r4.booleanValue()
            r6 = r0
            goto L_0x0044
        L_0x0043:
            r6 = r12
        L_0x0044:
            int r0 = oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.HISPj7KHQ7
            boolean r0 = r9 instanceof coil.intercept.Wja3o2vx62
            if (r0 == 0) goto L_0x0053
            boolean r9 = r9.BsUTWEAMAI()
            if (r9 == 0) goto L_0x0053
            r9 = 1
            r7 = r9
            goto L_0x0054
        L_0x0053:
            r7 = r12
        L_0x0054:
            r0 = r8
            r1 = r2
            r2 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oOo00.C3126R7N8DF4OVS.eyd3OXAZgV(coil.intercept.Wja3o2vx62, oOOO0O0O.o00oOo0O.OyIbF7L6XB, coil.memory.MemoryCache$Key, oOOO0O0O.o00oOo00.DxDJysLV5r):oOOO0O0O.o00oOo0O.OooO0oO");
    }

    public final boolean DxDJysLV5r(MemoryCache$Key memoryCache$Key, C3139OyIbF7L6XB oyIbF7L6XB, C3113HISPj7KHQ7 hISPj7KHQ7) {
        C3121BsUTWEAMAI R7N8DF4OVS;
        Bitmap bitmap;
        if (!(!oyIbF7L6XB.OooOo00().getWriteEnabled() || (R7N8DF4OVS = ((Wja3o2vx62) this.imageLoader).R7N8DF4OVS()) == null || memoryCache$Key == null)) {
            Drawable DxDJysLV5r = hISPj7KHQ7.DxDJysLV5r();
            BitmapDrawable bitmapDrawable = DxDJysLV5r instanceof BitmapDrawable ? (BitmapDrawable) DxDJysLV5r : null;
            if (!(bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("coil#is_sampled", Boolean.valueOf(hISPj7KHQ7.BsUTWEAMAI()));
                String eyd3OXAZgV = hISPj7KHQ7.eyd3OXAZgV();
                if (eyd3OXAZgV != null) {
                    linkedHashMap.put("coil#disk_cache_key", eyd3OXAZgV);
                }
                ((C3129cWbN6pumKk) R7N8DF4OVS).Wja3o2vx62(memoryCache$Key, new C3122DxDJysLV5r(bitmap, linkedHashMap));
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x006d, code lost:
        if (r4 != false) goto L_0x006f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0101, code lost:
        if (java.lang.Math.abs(r9 - r3) <= 1) goto L_0x0103;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x010d, code lost:
        if (java.lang.Math.abs(r8 - r5) > r6) goto L_0x0110;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0115, code lost:
        if (r10 != false) goto L_0x0119;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x011d, code lost:
        if (r4 == false) goto L_0x0121;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o00oOo00.C3122DxDJysLV5r HISPj7KHQ7(oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB r19, coil.memory.MemoryCache$Key r20, oOOO0O0O.o00oOo0o.C3153cWbN6pumKk r21, coil.size.Scale r22) {
        /*
            r18 = this;
            r0 = r18
            coil.request.CachePolicy r1 = r19.OooOo00()
            boolean r1 = r1.getReadEnabled()
            r2 = 0
            if (r1 != 0) goto L_0x000e
            return r2
        L_0x000e:
            oOOO0O0O.o0oOOo.cWbN6pumKk r1 = r0.imageLoader
            coil.Wja3o2vx62 r1 = (coil.Wja3o2vx62) r1
            oOOO0O0O.o00oOo00.BsUTWEAMAI r1 = r1.R7N8DF4OVS()
            if (r1 == 0) goto L_0x0021
            oOOO0O0O.o00oOo00.cWbN6pumKk r1 = (oOOO0O0O.o00oOo00.C3129cWbN6pumKk) r1
            r3 = r20
            oOOO0O0O.o00oOo00.DxDJysLV5r r1 = r1.HISPj7KHQ7(r3)
            goto L_0x0024
        L_0x0021:
            r3 = r20
            r1 = r2
        L_0x0024:
            if (r1 == 0) goto L_0x0126
            oOOO0O0O.o00oOo0O.OooO0o r4 = r0.requestService
            android.graphics.Bitmap r5 = r1.HISPj7KHQ7()
            android.graphics.Bitmap$Config r5 = r5.getConfig()
            if (r5 != 0) goto L_0x0034
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888
        L_0x0034:
            r4.getClass()
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.HARDWARE
            if (r5 != r4) goto L_0x0043
            boolean r4 = r19.SJowARcXwM()
            if (r4 != 0) goto L_0x0043
            r4 = 0
            goto L_0x0044
        L_0x0043:
            r4 = 1
        L_0x0044:
            if (r4 != 0) goto L_0x0049
            r7 = 0
            goto L_0x0122
        L_0x0049:
            java.util.Map r4 = r1.Wja3o2vx62()
            java.lang.String r5 = "coil#is_sampled"
            java.lang.Object r4 = r4.get(r5)
            boolean r5 = r4 instanceof java.lang.Boolean
            if (r5 == 0) goto L_0x005a
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            goto L_0x005b
        L_0x005a:
            r4 = r2
        L_0x005b:
            if (r4 == 0) goto L_0x0062
            boolean r4 = r4.booleanValue()
            goto L_0x0063
        L_0x0062:
            r4 = 0
        L_0x0063:
            oOOO0O0O.o00oOo0o.cWbN6pumKk r5 = oOOO0O0O.o00oOo0o.C3153cWbN6pumKk.HISPj7KHQ7
            r8 = r21
            boolean r5 = r8.equals(r5)
            if (r5 == 0) goto L_0x0075
            if (r4 == 0) goto L_0x0072
        L_0x006f:
            r6 = 0
            goto L_0x0121
        L_0x0072:
            r6 = 1
            goto L_0x0121
        L_0x0075:
            java.util.Map r3 = r20.eyd3OXAZgV()
            java.lang.String r5 = "coil#transformation_size"
            java.lang.Object r3 = r3.get(r5)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L_0x008d
            java.lang.String r4 = r21.toString()
            boolean r6 = r3.equals(r4)
            goto L_0x0121
        L_0x008d:
            android.graphics.Bitmap r3 = r1.HISPj7KHQ7()
            int r3 = r3.getWidth()
            android.graphics.Bitmap r5 = r1.HISPj7KHQ7()
            int r5 = r5.getHeight()
            oOOO0O0O.o00oOo0o.eyd3OXAZgV r9 = r21.Wja3o2vx62()
            boolean r10 = r9 instanceof oOOO0O0O.o00oOo0o.C3147HISPj7KHQ7
            r11 = 2147483647(0x7fffffff, float:NaN)
            if (r10 == 0) goto L_0x00ad
            oOOO0O0O.o00oOo0o.HISPj7KHQ7 r9 = (oOOO0O0O.o00oOo0o.C3147HISPj7KHQ7) r9
            int r9 = r9.HISPj7KHQ7
            goto L_0x00ae
        L_0x00ad:
            r9 = r11
        L_0x00ae:
            oOOO0O0O.o00oOo0o.eyd3OXAZgV r8 = r21.HISPj7KHQ7()
            boolean r10 = r8 instanceof oOOO0O0O.o00oOo0o.C3147HISPj7KHQ7
            if (r10 == 0) goto L_0x00bd
            oOOO0O0O.o00oOo0o.HISPj7KHQ7 r8 = (oOOO0O0O.o00oOo0o.C3147HISPj7KHQ7) r8
            int r8 = r8.HISPj7KHQ7
            r10 = r22
            goto L_0x00c0
        L_0x00bd:
            r10 = r22
            r8 = r11
        L_0x00c0:
            double r12 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOO0o(r3, r5, r9, r8, r10)
            boolean r10 = oOOO0O0O.o00oOoOO.C3159DxDJysLV5r.HISPj7KHQ7(r19)
            r14 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            if (r10 == 0) goto L_0x00f3
            int r11 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r11 <= 0) goto L_0x00d3
            r16 = r14
            goto L_0x00d5
        L_0x00d3:
            r16 = r12
        L_0x00d5:
            double r6 = (double) r9
            double r2 = (double) r3
            double r2 = r2 * r16
            double r6 = r6 - r2
            double r2 = java.lang.Math.abs(r6)
            int r2 = (r2 > r14 ? 1 : (r2 == r14 ? 0 : -1))
            if (r2 <= 0) goto L_0x0072
            double r2 = (double) r8
            double r5 = (double) r5
            double r16 = r16 * r5
            double r2 = r2 - r16
            double r2 = java.lang.Math.abs(r2)
            int r2 = (r2 > r14 ? 1 : (r2 == r14 ? 0 : -1))
            if (r2 > 0) goto L_0x00f1
            goto L_0x0072
        L_0x00f1:
            r6 = 1
            goto L_0x0110
        L_0x00f3:
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r9 == r2) goto L_0x00f9
            if (r9 != r11) goto L_0x00fb
        L_0x00f9:
            r6 = 1
            goto L_0x0103
        L_0x00fb:
            int r9 = r9 - r3
            int r3 = java.lang.Math.abs(r9)
            r6 = 1
            if (r3 > r6) goto L_0x0110
        L_0x0103:
            if (r8 == r2) goto L_0x0121
            if (r8 != r11) goto L_0x0108
            goto L_0x0121
        L_0x0108:
            int r8 = r8 - r5
            int r2 = java.lang.Math.abs(r8)
            if (r2 > r6) goto L_0x0110
            goto L_0x0121
        L_0x0110:
            int r2 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r2 != 0) goto L_0x0115
            goto L_0x0119
        L_0x0115:
            if (r10 != 0) goto L_0x0119
            goto L_0x006f
        L_0x0119:
            int r2 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r2 <= 0) goto L_0x0121
            if (r4 == 0) goto L_0x0121
            goto L_0x006f
        L_0x0121:
            r7 = r6
        L_0x0122:
            if (r7 == 0) goto L_0x0126
            r2 = r1
            goto L_0x0127
        L_0x0126:
            r2 = 0
        L_0x0127:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oOo00.C3126R7N8DF4OVS.HISPj7KHQ7(oOOO0O0O.o00oOo0O.OyIbF7L6XB, coil.memory.MemoryCache$Key, oOOO0O0O.o00oOo0o.cWbN6pumKk, coil.size.Scale):oOOO0O0O.o00oOo00.DxDJysLV5r");
    }

    public final MemoryCache$Key Wja3o2vx62(C3139OyIbF7L6XB oyIbF7L6XB, Object obj, OooO0OO oooO0OO, R7N8DF4OVS r7n8df4ovs) {
        MemoryCache$Key OooOOoo = oyIbF7L6XB.OooOOoo();
        if (OooOOoo != null) {
            return OooOOoo;
        }
        String R7N8DF4OVS = ((Wja3o2vx62) this.imageLoader).DxDJysLV5r().R7N8DF4OVS(obj, oooO0OO);
        if (R7N8DF4OVS == null) {
            return null;
        }
        List Oooo000 = oyIbF7L6XB.Oooo000();
        Map DxDJysLV5r = oyIbF7L6XB.OooOo0O().DxDJysLV5r();
        if (Oooo000.isEmpty() && DxDJysLV5r.isEmpty()) {
            return new MemoryCache$Key(R7N8DF4OVS, HISPj7KHQ7.BsUTWEAMAI());
        }
        LinkedHashMap OooO0o = HISPj7KHQ7.OooO0o(DxDJysLV5r);
        if (!Oooo000.isEmpty()) {
            List Oooo0002 = oyIbF7L6XB.Oooo000();
            if (Oooo0002.size() <= 0) {
                OooO0o.put("coil#transformation_size", oooO0OO.OooO0Oo().toString());
            } else {
                C2371HISPj7KHQ7.OooOo00(Oooo0002.get(0));
                throw null;
            }
        }
        return new MemoryCache$Key(R7N8DF4OVS, OooO0o);
    }
}
