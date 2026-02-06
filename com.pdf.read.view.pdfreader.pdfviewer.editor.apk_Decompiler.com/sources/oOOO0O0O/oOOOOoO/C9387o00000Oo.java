package oOOO0O0O.oOOOOoo;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Locale;
import oOOO0O0O.o00oo000.C3241OooO0Oo;
import oOOO0O0O.o00oo000.OyIbF7L6XB;
import oOOO0O0O.o00oo000.R7N8DF4OVS;
import oOOO0O0O.o00oo000.SJowARcXwM;
import oOOO0O0O.o00oo000.cWbN6pumKk;
import oOOO0O0O.o0O0oOOO.BsUTWEAMAI;
import oOOO0O0O.o0O0oOOO.C3932Wja3o2vx62;
import oOOO0O0O.o0O0oOOO.DxDJysLV5r;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import oOOO0O0O.oO00ooOO.C7547Wja3o2vx62;
import okhttp3.MediaType;
import okhttp3.ResponseBody;

/* renamed from: oOOO0O0O.oOOOOoo.o00000Oo  reason: case insensitive filesystem */
public final class C9387o00000Oo implements C9325OooO0o0 {
    private final File directory;
    private final long maxSize;
    private final C9369OoooOoO serializer;
    private BsUTWEAMAI storage;

    public C9387o00000Oo(File file, C9369OoooOoO ooooOoO) {
        this.directory = file;
        long j = (long) 20971520;
        this.maxSize = j;
        this.storage = cWbN6pumKk(file, j);
        this.serializer = ooooOoO;
    }

    public static void BsUTWEAMAI(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static BsUTWEAMAI cWbN6pumKk(File file, long j) {
        try {
            return BsUTWEAMAI.OyIbF7L6XB(file, j);
        } catch (IOException unused) {
            C7543eyd3OXAZgV.OyIbF7L6XB("DiskLruStorage", "Unable to open cache", new Object[0]);
            return null;
        }
    }

    public final Object DxDJysLV5r(Class cls, String str) {
        if (this.storage == null) {
            return null;
        }
        if (cls.equals(ResponseBody.class)) {
            try {
                DxDJysLV5r DxDJysLV5r = this.storage.DxDJysLV5r(C7547Wja3o2vx62.HISPj7KHQ7(str));
                if (DxDJysLV5r == null) {
                    return null;
                }
                R7N8DF4OVS Wja3o2vx62 = cWbN6pumKk.Wja3o2vx62(DxDJysLV5r.Wja3o2vx62());
                long eyd3OXAZgV = DxDJysLV5r.eyd3OXAZgV();
                Locale locale = Locale.US;
                String R7N8DF4OVS = R7N8DF4OVS(C7547Wja3o2vx62.HISPj7KHQ7(str + "_content_type"));
                return ResponseBody.create(C7545DxDJysLV5r.HISPj7KHQ7(R7N8DF4OVS) ? MediaType.parse(R7N8DF4OVS) : null, eyd3OXAZgV, new OyIbF7L6XB(Wja3o2vx62));
            } catch (IOException e) {
                C7543eyd3OXAZgV.SJowARcXwM("DiskLruStorage", "Unable to read from cache", e, new Object[0]);
                return null;
            }
        } else {
            return this.serializer.HISPj7KHQ7(cls, R7N8DF4OVS(str));
        }
    }

    public final void HISPj7KHQ7(String str, String str2) {
        if (this.storage != null && !C7545DxDJysLV5r.eyd3OXAZgV(str2)) {
            SJowARcXwM(str, str2);
        }
    }

    public final void OyIbF7L6XB(String str, C3241OooO0Oo oooO0Oo) {
        oOOO0O0O.o00oo000.BsUTWEAMAI bsUTWEAMAI;
        C3932Wja3o2vx62 OooOOoo;
        SJowARcXwM sJowARcXwM = null;
        try {
            synchronized (this.directory) {
                OooOOoo = this.storage.OooOOoo(C7547Wja3o2vx62.HISPj7KHQ7(str));
            }
            if (OooOOoo != null) {
                bsUTWEAMAI = cWbN6pumKk.HISPj7KHQ7(OooOOoo.HISPj7KHQ7());
                try {
                    SJowARcXwM sJowARcXwM2 = new SJowARcXwM(bsUTWEAMAI);
                    try {
                        sJowARcXwM2.Wja3o2vx62(oooO0Oo);
                        sJowARcXwM2.flush();
                        OooOOoo.eyd3OXAZgV();
                        sJowARcXwM = sJowARcXwM2;
                    } catch (IOException e) {
                        e = e;
                        sJowARcXwM = sJowARcXwM2;
                        try {
                            C7543eyd3OXAZgV.SJowARcXwM("DiskLruStorage", "Unable to cache data", e, new Object[0]);
                            BsUTWEAMAI(sJowARcXwM);
                            BsUTWEAMAI(bsUTWEAMAI);
                            BsUTWEAMAI(oooO0Oo);
                        } catch (Throwable th) {
                            th = th;
                            BsUTWEAMAI(sJowARcXwM);
                            BsUTWEAMAI(bsUTWEAMAI);
                            BsUTWEAMAI(oooO0Oo);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sJowARcXwM = sJowARcXwM2;
                        BsUTWEAMAI(sJowARcXwM);
                        BsUTWEAMAI(bsUTWEAMAI);
                        BsUTWEAMAI(oooO0Oo);
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                    C7543eyd3OXAZgV.SJowARcXwM("DiskLruStorage", "Unable to cache data", e, new Object[0]);
                    BsUTWEAMAI(sJowARcXwM);
                    BsUTWEAMAI(bsUTWEAMAI);
                    BsUTWEAMAI(oooO0Oo);
                }
            } else {
                bsUTWEAMAI = null;
            }
        } catch (IOException e3) {
            e = e3;
            bsUTWEAMAI = null;
        } catch (Throwable th3) {
            th = th3;
            bsUTWEAMAI = null;
            BsUTWEAMAI(sJowARcXwM);
            BsUTWEAMAI(bsUTWEAMAI);
            BsUTWEAMAI(oooO0Oo);
            throw th;
        }
        BsUTWEAMAI(sJowARcXwM);
        BsUTWEAMAI(bsUTWEAMAI);
        BsUTWEAMAI(oooO0Oo);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: oOOO0O0O.o00oo000.R7N8DF4OVS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v13, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r0v8, types: [java.lang.String] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String R7N8DF4OVS(java.lang.String r9) {
        /*
            r8 = this;
            r0 = 0
            oOOO0O0O.o0O0oOOO.BsUTWEAMAI r1 = r8.storage     // Catch:{ IOException -> 0x004d, all -> 0x004a }
            java.lang.String r9 = oOOO0O0O.oO00ooOO.C7547Wja3o2vx62.HISPj7KHQ7(r9)     // Catch:{ IOException -> 0x004d, all -> 0x004a }
            oOOO0O0O.o0O0oOOO.DxDJysLV5r r9 = r1.DxDJysLV5r(r9)     // Catch:{ IOException -> 0x004d, all -> 0x004a }
            if (r9 == 0) goto L_0x0050
            java.io.InputStream r9 = r9.Wja3o2vx62()     // Catch:{ IOException -> 0x004d, all -> 0x004a }
            oOOO0O0O.o00oo000.R7N8DF4OVS r9 = oOOO0O0O.o00oo000.cWbN6pumKk.Wja3o2vx62(r9)     // Catch:{ IOException -> 0x004d, all -> 0x004a }
            oOOO0O0O.o00oo000.OyIbF7L6XB r1 = new oOOO0O0O.o00oo000.OyIbF7L6XB     // Catch:{ IOException -> 0x0046, all -> 0x0040 }
            r1.<init>(r9)     // Catch:{ IOException -> 0x0046, all -> 0x0040 }
            b.HISPj7KHQ7 r2 = r1.o0000OO0     // Catch:{ IOException -> 0x003c }
            r2.getClass()     // Catch:{ IOException -> 0x003c }
        L_0x001f:
            r3 = 8192(0x2000, double:4.0474E-320)
            long r3 = r9.o00000OO(r2, r3)     // Catch:{ IOException -> 0x003c }
            r5 = -1
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x002c
            goto L_0x001f
        L_0x002c:
            long r3 = r2.o0000OO     // Catch:{ EOFException -> 0x0035 }
            java.nio.charset.Charset r5 = oOOO0O0O.o00oo000.OooO0o.HISPj7KHQ7     // Catch:{ EOFException -> 0x0035 }
            java.lang.String r0 = r2.eyd3OXAZgV(r3)     // Catch:{ EOFException -> 0x0035 }
            goto L_0x0062
        L_0x0035:
            r2 = move-exception
            java.lang.AssertionError r3 = new java.lang.AssertionError     // Catch:{ IOException -> 0x003c }
            r3.<init>(r2)     // Catch:{ IOException -> 0x003c }
            throw r3     // Catch:{ IOException -> 0x003c }
        L_0x003c:
            r2 = move-exception
            goto L_0x0058
        L_0x003e:
            r2 = r1
            goto L_0x0048
        L_0x0040:
            r1 = move-exception
            r7 = r0
            r0 = r9
            r9 = r1
            r1 = r7
            goto L_0x0070
        L_0x0046:
            r1 = move-exception
            goto L_0x003e
        L_0x0048:
            r1 = r0
            goto L_0x0058
        L_0x004a:
            r9 = move-exception
            r1 = r9
            goto L_0x0053
        L_0x004d:
            r9 = move-exception
            r2 = r9
            goto L_0x0056
        L_0x0050:
            r9 = r0
            r1 = r9
            goto L_0x0065
        L_0x0053:
            r9 = r1
            r1 = r0
            goto L_0x0070
        L_0x0056:
            r9 = r0
            r1 = r9
        L_0x0058:
            java.lang.String r3 = "DiskLruStorage"
            java.lang.String r4 = "Unable to read from cache"
            r5 = 0
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch:{ all -> 0x006c }
            oOOO0O0O.oO00ooO.C7543eyd3OXAZgV.SJowARcXwM(r3, r4, r2, r5)     // Catch:{ all -> 0x006c }
        L_0x0062:
            r7 = r0
            r0 = r9
            r9 = r7
        L_0x0065:
            BsUTWEAMAI(r0)
            BsUTWEAMAI(r1)
            return r9
        L_0x006c:
            r0 = move-exception
            r7 = r0
            r0 = r9
            r9 = r7
        L_0x0070:
            BsUTWEAMAI(r0)
            BsUTWEAMAI(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOOOOoo.C9387o00000Oo.R7N8DF4OVS(java.lang.String):java.lang.String");
    }

    public final void SJowARcXwM(String str, String str2) {
        try {
            OyIbF7L6XB(str, cWbN6pumKk.Wja3o2vx62(new ByteArrayInputStream(str2.getBytes(C.UTF8_NAME))));
        } catch (UnsupportedEncodingException e) {
            C7543eyd3OXAZgV.SJowARcXwM("DiskLruStorage", "Unable to encode string", e, new Object[0]);
        }
    }

    public final void Wja3o2vx62(Object obj, String str) {
        if (this.storage != null) {
            if (obj instanceof ResponseBody) {
                ResponseBody responseBody = (ResponseBody) obj;
                OyIbF7L6XB(str, responseBody.source());
                Locale locale = Locale.US;
                SJowARcXwM(C7547Wja3o2vx62.HISPj7KHQ7(str + "_content_type"), responseBody.contentType().toString());
                return;
            }
            HISPj7KHQ7(str, obj != null ? this.serializer.serialize(obj) : null);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x002e A[Catch:{ IOException -> 0x0036, all -> 0x0034 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void clear() {
        /*
            r4 = this;
            oOOO0O0O.o0O0oOOO.BsUTWEAMAI r0 = r4.storage
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            java.io.File r0 = r0.Wja3o2vx62()     // Catch:{ IOException -> 0x0036 }
            if (r0 == 0) goto L_0x0038
            oOOO0O0O.o0O0oOOO.BsUTWEAMAI r0 = r4.storage     // Catch:{ IOException -> 0x0036 }
            java.io.File r0 = r0.Wja3o2vx62()     // Catch:{ IOException -> 0x0036 }
            boolean r0 = r0.exists()     // Catch:{ IOException -> 0x0036 }
            if (r0 == 0) goto L_0x0038
            oOOO0O0O.o0O0oOOO.BsUTWEAMAI r0 = r4.storage     // Catch:{ IOException -> 0x0036 }
            java.io.File r0 = r0.Wja3o2vx62()     // Catch:{ IOException -> 0x0036 }
            java.io.File[] r0 = r0.listFiles()     // Catch:{ IOException -> 0x0036 }
            r1 = 1
            if (r0 == 0) goto L_0x002a
            int r0 = r0.length     // Catch:{ IOException -> 0x0036 }
            if (r0 != 0) goto L_0x0028
            goto L_0x002a
        L_0x0028:
            r0 = 0
            goto L_0x002b
        L_0x002a:
            r0 = r1
        L_0x002b:
            r0 = r0 ^ r1
            if (r0 == 0) goto L_0x0038
            oOOO0O0O.o0O0oOOO.BsUTWEAMAI r0 = r4.storage     // Catch:{ IOException -> 0x0036 }
            r0.OooOo0o()     // Catch:{ IOException -> 0x0036 }
            goto L_0x004d
        L_0x0034:
            r0 = move-exception
            goto L_0x0058
        L_0x0036:
            r0 = move-exception
            goto L_0x003e
        L_0x0038:
            oOOO0O0O.o0O0oOOO.BsUTWEAMAI r0 = r4.storage     // Catch:{ IOException -> 0x0036 }
            r0.close()     // Catch:{ IOException -> 0x0036 }
            goto L_0x004d
        L_0x003e:
            java.lang.String r1 = "DiskLruStorage"
            java.lang.String r2 = "Error clearing cache. Error: %s"
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x0034 }
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch:{ all -> 0x0034 }
            oOOO0O0O.oO00ooO.C7543eyd3OXAZgV.Wja3o2vx62(r1, r2, r0)     // Catch:{ all -> 0x0034 }
        L_0x004d:
            java.io.File r0 = r4.directory
            long r1 = r4.maxSize
            oOOO0O0O.o0O0oOOO.BsUTWEAMAI r0 = cWbN6pumKk(r0, r1)
            r4.storage = r0
            return
        L_0x0058:
            java.io.File r1 = r4.directory
            long r2 = r4.maxSize
            oOOO0O0O.o0O0oOOO.BsUTWEAMAI r1 = cWbN6pumKk(r1, r2)
            r4.storage = r1
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOOOOoo.C9387o00000Oo.clear():void");
    }

    public final String eyd3OXAZgV(String str) {
        if (this.storage == null) {
            return null;
        }
        return R7N8DF4OVS(str);
    }

    public final void remove(String str) {
    }
}
