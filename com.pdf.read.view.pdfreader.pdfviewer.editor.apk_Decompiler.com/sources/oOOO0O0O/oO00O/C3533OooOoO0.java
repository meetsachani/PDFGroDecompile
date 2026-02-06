package oOOO0O0O.oo00o;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.exoplayer.drm.MediaDrmCallbackException;
import com.google.common.collect.ImmutableMap;
import com.ironsource.dc;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import oOOO0O0O.o00O000.OooO00o;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00OO.BsUTWEAMAI;
import oOOO0O0O.o00O00OO.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.oo00o.OooOoO0  reason: case insensitive filesystem */
public final class C3533OooOoO0 implements C3532OooOoO {
    private static final int MAX_MANUAL_REDIRECTS = 5;
    private final BsUTWEAMAI dataSourceFactory;
    private final String defaultLicenseUrl;
    private final boolean forceDefaultLicenseUrl;
    private final Map<String, String> keyRequestProperties;

    public C3533OooOoO0(String str, boolean z, BsUTWEAMAI bsUTWEAMAI) {
        C8253OooO0Oo.OooO0oo(!z || !TextUtils.isEmpty(str));
        this.dataSourceFactory = bsUTWEAMAI;
        this.defaultLicenseUrl = str;
        this.forceDefaultLicenseUrl = z;
        this.keyRequestProperties = new HashMap();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: java.lang.String} */
    /* JADX WARNING: Code restructure failed: missing block: B:6:?, code lost:
        r9 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:1:0x0025 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:40:0x007d */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:1:0x0025 A[LOOP:0: B:1:0x0025->B:45:0x0025, LOOP_START, PHI: r10 r11 
      PHI: (r10v2 oOOO0O0O.o00O00OO.OyIbF7L6XB) = (r10v1 oOOO0O0O.o00O00OO.OyIbF7L6XB), (r10v3 oOOO0O0O.o00O00OO.OyIbF7L6XB) binds: [B:0:0x0000, B:45:0x0025] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r11v2 int) = (r11v1 int), (r11v3 int) binds: [B:0:0x0000, B:45:0x0025] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC, Splitter:B:1:0x0025] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte[] Wja3o2vx62(oOOO0O0O.o00O00OO.BsUTWEAMAI r8, java.lang.String r9, byte[] r10, java.util.Map r11) {
        /*
            oOOO0O0O.o00O00OO.OooOO0o r0 = new oOOO0O0O.o00O00OO.OooOO0o
            oOOO0O0O.o00O00OO.R7N8DF4OVS r8 = r8.createDataSource()
            r0.<init>(r8)
            oOOO0O0O.o00O00OO.SJowARcXwM r8 = new oOOO0O0O.o00O00OO.SJowARcXwM
            r8.<init>()
            r8.OyIbF7L6XB(r9)
            r8.BsUTWEAMAI(r11)
            r8.DxDJysLV5r()
            r8.eyd3OXAZgV(r10)
            r9 = 1
            r8.Wja3o2vx62(r9)
            oOOO0O0O.o00O00OO.OyIbF7L6XB r2 = r8.HISPj7KHQ7()
            r8 = 0
            r11 = r8
            r10 = r2
        L_0x0025:
            oOOO0O0O.o00O00OO.cWbN6pumKk r1 = new oOOO0O0O.o00O00OO.cWbN6pumKk     // Catch:{ Exception -> 0x007e }
            r1.<init>(r0, r10)     // Catch:{ Exception -> 0x007e }
            byte[] r8 = oOOO0O0O.o0Oooo.C5440R7N8DF4OVS.Wja3o2vx62(r1)     // Catch:{ HttpDataSource$InvalidResponseCodeException -> 0x0038 }
            int r9 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7     // Catch:{ Exception -> 0x007e }
            r1.close()     // Catch:{ IOException -> 0x0033 }
        L_0x0033:
            return r8
        L_0x0034:
            r7 = r8
            goto L_0x0080
        L_0x0036:
            r8 = move-exception
            goto L_0x0078
        L_0x0038:
            r3 = move-exception
            int r4 = r3.responseCode     // Catch:{ all -> 0x0036 }
            r5 = 307(0x133, float:4.3E-43)
            r6 = 0
            if (r4 == r5) goto L_0x0044
            r5 = 308(0x134, float:4.32E-43)
            if (r4 != r5) goto L_0x0062
        L_0x0044:
            r4 = 5
            if (r11 >= r4) goto L_0x0062
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r4 = r3.headerFields     // Catch:{ all -> 0x0036 }
            if (r4 == 0) goto L_0x0062
            java.lang.String r5 = "Location"
            java.lang.Object r4 = r4.get(r5)     // Catch:{ all -> 0x0036 }
            java.util.List r4 = (java.util.List) r4     // Catch:{ all -> 0x0036 }
            if (r4 == 0) goto L_0x0062
            boolean r5 = r4.isEmpty()     // Catch:{ all -> 0x0036 }
            if (r5 != 0) goto L_0x0062
            java.lang.Object r4 = r4.get(r8)     // Catch:{ all -> 0x0036 }
            r6 = r4
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0036 }
        L_0x0062:
            if (r6 == 0) goto L_0x0077
            int r11 = r11 + r9
            oOOO0O0O.o00O00OO.SJowARcXwM r3 = new oOOO0O0O.o00O00OO.SJowARcXwM     // Catch:{ all -> 0x0036 }
            r3.<init>(r10)     // Catch:{ all -> 0x0036 }
            r3.OyIbF7L6XB(r6)     // Catch:{ all -> 0x0036 }
            oOOO0O0O.o00O00OO.OyIbF7L6XB r10 = r3.HISPj7KHQ7()     // Catch:{ all -> 0x0036 }
            int r3 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7     // Catch:{ Exception -> 0x007e }
            r1.close()     // Catch:{ IOException -> 0x0025 }
            goto L_0x0025
        L_0x0077:
            throw r3     // Catch:{ all -> 0x0036 }
        L_0x0078:
            int r9 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7     // Catch:{ Exception -> 0x007e }
            r1.close()     // Catch:{ IOException -> 0x007d }
        L_0x007d:
            throw r8     // Catch:{ Exception -> 0x007e }
        L_0x007e:
            r8 = move-exception
            goto L_0x0034
        L_0x0080:
            androidx.media3.exoplayer.drm.MediaDrmCallbackException r8 = new androidx.media3.exoplayer.drm.MediaDrmCallbackException
            android.net.Uri r3 = r0.BsUTWEAMAI()
            r3.getClass()
            java.util.Map r4 = r0.getResponseHeaders()
            long r5 = r0.DxDJysLV5r()
            r1 = r8
            r1.<init>(r2, r3, r4, r5, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oo00o.C3533OooOoO0.Wja3o2vx62(oOOO0O0O.o00O00OO.BsUTWEAMAI, java.lang.String, byte[], java.util.Map):byte[]");
    }

    public final void DxDJysLV5r(String str, String str2) {
        str.getClass();
        str2.getClass();
        synchronized (this.keyRequestProperties) {
            this.keyRequestProperties.put(str, str2);
        }
    }

    public final byte[] HISPj7KHQ7(UUID uuid, C3526OooOOo oooOOo) {
        String Wja3o2vx62 = oooOOo.Wja3o2vx62();
        if (this.forceDefaultLicenseUrl || TextUtils.isEmpty(Wja3o2vx62)) {
            Wja3o2vx62 = this.defaultLicenseUrl;
        }
        if (!TextUtils.isEmpty(Wja3o2vx62)) {
            HashMap hashMap = new HashMap();
            UUID uuid2 = OooO00o.BsUTWEAMAI;
            hashMap.put(dc.K, uuid2.equals(uuid) ? "text/xml" : OooO00o.eyd3OXAZgV.equals(uuid) ? dc.L : "application/octet-stream");
            if (uuid2.equals(uuid)) {
                hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
            }
            synchronized (this.keyRequestProperties) {
                hashMap.putAll(this.keyRequestProperties);
            }
            return Wja3o2vx62(this.dataSourceFactory, Wja3o2vx62, oooOOo.HISPj7KHQ7(), hashMap);
        }
        SJowARcXwM sJowARcXwM = new SJowARcXwM();
        Uri uri = Uri.EMPTY;
        sJowARcXwM.SJowARcXwM(uri);
        throw new MediaDrmCallbackException(sJowARcXwM.HISPj7KHQ7(), uri, ImmutableMap.of(), 0, new IllegalStateException("No license URL"));
    }

    public final byte[] eyd3OXAZgV(OooOo00 oooOo00) {
        return Wja3o2vx62(this.dataSourceFactory, oooOo00.Wja3o2vx62() + "&signedRequest=" + C1919OooOo0o.OooO0o0(oooOo00.HISPj7KHQ7()), (byte[]) null, Collections.emptyMap());
    }
}
