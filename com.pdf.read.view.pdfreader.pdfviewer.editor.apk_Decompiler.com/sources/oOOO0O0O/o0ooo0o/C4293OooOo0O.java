package oOOO0O0O.o0OOo0o;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.MediaDrmCallbackException;
import com.google.common.collect.ImmutableMap;
import com.ironsource.dc;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4144OooO0OO;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo0.OooO0OO;
import oOOO0O0O.o0Oo0Oo0.OooO0o;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;

/* renamed from: oOOO0O0O.o0OOo0o.OooOo0O  reason: case insensitive filesystem */
public final class C4293OooOo0O implements C4294OooOo0o {
    private static final int MAX_MANUAL_REDIRECTS = 5;
    private final OooO0OO dataSourceFactory;
    @Nullable
    private final String defaultLicenseUrl;
    private final boolean forceDefaultLicenseUrl;
    private final Map<String, String> keyRequestProperties;

    public C4293OooOo0O(String str, boolean z, OooO0OO oooO0OO) {
        C3607eyd3OXAZgV.OooO00o(!z || !TextUtils.isEmpty(str));
        this.dataSourceFactory = oooO0OO;
        this.defaultLicenseUrl = str;
        this.forceDefaultLicenseUrl = z;
        this.keyRequestProperties = new HashMap();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: java.lang.String} */
    /* JADX WARNING: Code restructure failed: missing block: B:10:?, code lost:
        r9 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0035, code lost:
        r5 = r1.read(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x003a, code lost:
        if (r5 == -1) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x003c, code lost:
        r4.write(r3, 0, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0040, code lost:
        r8 = r4.toByteArray();
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:1:0x0025 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:44:0x0093 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:1:0x0025 A[LOOP:0: B:1:0x0025->B:49:0x0025, LOOP_START, PHI: r10 r11 
      PHI: (r10v2 oOOO0O0O.o0Oo0Oo0.OooO0oO) = (r10v1 oOOO0O0O.o0Oo0Oo0.OooO0oO), (r10v3 oOOO0O0O.o0Oo0Oo0.OooO0oO) binds: [B:0:0x0000, B:49:0x0025] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r11v2 int) = (r11v1 int), (r11v3 int) binds: [B:0:0x0000, B:49:0x0025] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC, Splitter:B:1:0x0025] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte[] Wja3o2vx62(oOOO0O0O.o0Oo0Oo0.OooO0OO r8, java.lang.String r9, byte[] r10, java.util.Map r11) {
        /*
            oOOO0O0O.o0Oo0Oo0.Oooo00O r0 = new oOOO0O0O.o0Oo0Oo0.Oooo00O
            oOOO0O0O.o0Oo0Oo0.OooO0Oo r8 = r8.createDataSource()
            r0.<init>(r8)
            oOOO0O0O.o0Oo0Oo0.OooO0o r8 = new oOOO0O0O.o0Oo0Oo0.OooO0o
            r8.<init>()
            r8.OyIbF7L6XB(r9)
            r8.BsUTWEAMAI(r11)
            r8.DxDJysLV5r()
            r8.eyd3OXAZgV(r10)
            r9 = 1
            r8.Wja3o2vx62(r9)
            oOOO0O0O.o0Oo0Oo0.OooO0oO r2 = r8.HISPj7KHQ7()
            r8 = 0
            r11 = r8
            r10 = r2
        L_0x0025:
            oOOO0O0O.o0Oo0Oo0.OooO0o0 r1 = new oOOO0O0O.o0Oo0Oo0.OooO0o0     // Catch:{ Exception -> 0x0094 }
            r1.<init>(r0, r10)     // Catch:{ Exception -> 0x0094 }
            int r3 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7     // Catch:{ HttpDataSource$InvalidResponseCodeException -> 0x004c }
            r3 = 4096(0x1000, float:5.74E-42)
            byte[] r3 = new byte[r3]     // Catch:{ HttpDataSource$InvalidResponseCodeException -> 0x004c }
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream     // Catch:{ HttpDataSource$InvalidResponseCodeException -> 0x004c }
            r4.<init>()     // Catch:{ HttpDataSource$InvalidResponseCodeException -> 0x004c }
        L_0x0035:
            int r5 = r1.read(r3)     // Catch:{ HttpDataSource$InvalidResponseCodeException -> 0x004c }
            r6 = -1
            if (r5 == r6) goto L_0x0040
            r4.write(r3, r8, r5)     // Catch:{ HttpDataSource$InvalidResponseCodeException -> 0x004c }
            goto L_0x0035
        L_0x0040:
            byte[] r8 = r4.toByteArray()     // Catch:{ HttpDataSource$InvalidResponseCodeException -> 0x004c }
            int r9 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7     // Catch:{ Exception -> 0x0094 }
            r1.close()     // Catch:{ IOException -> 0x0049 }
        L_0x0049:
            return r8
        L_0x004a:
            r7 = r8
            goto L_0x0096
        L_0x004c:
            r3 = move-exception
            int r4 = r3.responseCode     // Catch:{ all -> 0x008b }
            r5 = 307(0x133, float:4.3E-43)
            r6 = 0
            if (r4 == r5) goto L_0x0058
            r5 = 308(0x134, float:4.32E-43)
            if (r4 != r5) goto L_0x0076
        L_0x0058:
            r4 = 5
            if (r11 >= r4) goto L_0x0076
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r4 = r3.headerFields     // Catch:{ all -> 0x008b }
            if (r4 == 0) goto L_0x0076
            java.lang.String r5 = "Location"
            java.lang.Object r4 = r4.get(r5)     // Catch:{ all -> 0x008b }
            java.util.List r4 = (java.util.List) r4     // Catch:{ all -> 0x008b }
            if (r4 == 0) goto L_0x0076
            boolean r5 = r4.isEmpty()     // Catch:{ all -> 0x008b }
            if (r5 != 0) goto L_0x0076
            java.lang.Object r4 = r4.get(r8)     // Catch:{ all -> 0x008b }
            r6 = r4
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x008b }
        L_0x0076:
            if (r6 == 0) goto L_0x008d
            int r11 = r11 + r9
            oOOO0O0O.o0Oo0Oo0.OooO0o r3 = new oOOO0O0O.o0Oo0Oo0.OooO0o     // Catch:{ all -> 0x008b }
            r3.<init>(r10)     // Catch:{ all -> 0x008b }
            r3.OyIbF7L6XB(r6)     // Catch:{ all -> 0x008b }
            oOOO0O0O.o0Oo0Oo0.OooO0oO r10 = r3.HISPj7KHQ7()     // Catch:{ all -> 0x008b }
            int r3 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7     // Catch:{ Exception -> 0x0094 }
            r1.close()     // Catch:{ IOException -> 0x0025 }
            goto L_0x0025
        L_0x008b:
            r8 = move-exception
            goto L_0x008e
        L_0x008d:
            throw r3     // Catch:{ all -> 0x008b }
        L_0x008e:
            int r9 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7     // Catch:{ Exception -> 0x0094 }
            r1.close()     // Catch:{ IOException -> 0x0093 }
        L_0x0093:
            throw r8     // Catch:{ Exception -> 0x0094 }
        L_0x0094:
            r8 = move-exception
            goto L_0x004a
        L_0x0096:
            com.google.android.exoplayer2.drm.MediaDrmCallbackException r8 = new com.google.android.exoplayer2.drm.MediaDrmCallbackException
            android.net.Uri r3 = r0.BsUTWEAMAI()
            r3.getClass()
            java.util.Map r4 = r0.getResponseHeaders()
            long r5 = r0.DxDJysLV5r()
            r1 = r8
            r1.<init>(r2, r3, r4, r5, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0o.C4293OooOo0O.Wja3o2vx62(oOOO0O0O.o0Oo0Oo0.OooO0OO, java.lang.String, byte[], java.util.Map):byte[]");
    }

    public final void DxDJysLV5r(String str, String str2) {
        str.getClass();
        str2.getClass();
        synchronized (this.keyRequestProperties) {
            this.keyRequestProperties.put(str, str2);
        }
    }

    public final byte[] HISPj7KHQ7(UUID uuid, C4287OooOOOo oooOOOo) {
        String Wja3o2vx62 = oooOOOo.Wja3o2vx62();
        if (this.forceDefaultLicenseUrl || TextUtils.isEmpty(Wja3o2vx62)) {
            Wja3o2vx62 = this.defaultLicenseUrl;
        }
        if (!TextUtils.isEmpty(Wja3o2vx62)) {
            HashMap hashMap = new HashMap();
            UUID uuid2 = C4144OooO0OO.BsUTWEAMAI;
            hashMap.put(dc.K, uuid2.equals(uuid) ? "text/xml" : C4144OooO0OO.eyd3OXAZgV.equals(uuid) ? dc.L : "application/octet-stream");
            if (uuid2.equals(uuid)) {
                hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
            }
            synchronized (this.keyRequestProperties) {
                hashMap.putAll(this.keyRequestProperties);
            }
            return Wja3o2vx62(this.dataSourceFactory, Wja3o2vx62, oooOOOo.HISPj7KHQ7(), hashMap);
        }
        OooO0o oooO0o = new OooO0o();
        Uri uri = Uri.EMPTY;
        oooO0o.SJowARcXwM(uri);
        throw new MediaDrmCallbackException(oooO0o.HISPj7KHQ7(), uri, ImmutableMap.of(), 0, new IllegalStateException("No license URL"));
    }

    public final byte[] eyd3OXAZgV(C4288OooOOo oooOOo) {
        StringBuilder sb = new StringBuilder();
        sb.append(oooOOo.Wja3o2vx62());
        sb.append("&signedRequest=");
        byte[] HISPj7KHQ7 = oooOOo.HISPj7KHQ7();
        int i = C4650Oooo0o0.HISPj7KHQ7;
        sb.append(new String(HISPj7KHQ7, C5391OyIbF7L6XB.eyd3OXAZgV));
        return Wja3o2vx62(this.dataSourceFactory, sb.toString(), (byte[]) null, Collections.emptyMap());
    }
}
