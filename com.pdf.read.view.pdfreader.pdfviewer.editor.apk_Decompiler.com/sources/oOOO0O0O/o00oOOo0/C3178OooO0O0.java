package oOOO0O0O.o00oOoo0;

import android.content.Context;
import android.content.res.Resources;
import com.airbnb.lottie.parser.moshi.HISPj7KHQ7;
import com.airbnb.lottie.parser.moshi.Wja3o2vx62;
import com.facebook.appevents.DxDJysLV5r;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oo000.C3244eyd3OXAZgV;
import oOOO0O0O.o00oo0O.C3261cWbN6pumKk;
import oOOO0O0O.o00ooO00.C3316DxDJysLV5r;
import oOOO0O0O.o00ooO00.C3320OooO0OO;
import oOOO0O0O.o0O0o.OooOOO0;
import oOOO0O0O.oO0oooOO.C8794OooOoOO;

/* renamed from: oOOO0O0O.o00oOoo0.OooO0O0  reason: case insensitive filesystem */
public abstract class C3178OooO0O0 {
    private static final byte[] GZIP_MAGIC = {31, -117, 8};
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final byte[] ZIP_MAGIC = {80, 75, 3, 4};
    private static final Map<String, C3194OooOOoo> taskCache = new HashMap();
    private static final Set<Object> taskIdleListeners = new HashSet();

    public static C3193OooOOo0 BsUTWEAMAI(Context context, InputStream inputStream, String str) {
        C3203cWbN6pumKk HISPj7KHQ72 = str == null ? null : C3261cWbN6pumKk.Wja3o2vx62().HISPj7KHQ7(str);
        if (HISPj7KHQ72 != null) {
            return new C3193OooOOo0(HISPj7KHQ72);
        }
        try {
            C8794OooOoOO OooO0Oo = SJowARcXwM.OooO0Oo(SJowARcXwM.OooOooo(inputStream));
            if (OooO0O0(OooO0Oo, ZIP_MAGIC).booleanValue()) {
                return OyIbF7L6XB(context, new ZipInputStream(new C3244eyd3OXAZgV(OooO0Oo, 3)), str);
            }
            if (OooO0O0(OooO0Oo, GZIP_MAGIC).booleanValue()) {
                return R7N8DF4OVS(new GZIPInputStream(new C3244eyd3OXAZgV(OooO0Oo, 3)), str);
            }
            int i = HISPj7KHQ7.o0000Oo0;
            return cWbN6pumKk(new Wja3o2vx62(OooO0Oo), str, true);
        } catch (IOException e) {
            return new C3193OooOOo0((Throwable) e);
        }
    }

    public static C3193OooOOo0 DxDJysLV5r(Context context, String str, String str2) {
        C3203cWbN6pumKk HISPj7KHQ72 = str2 == null ? null : C3261cWbN6pumKk.Wja3o2vx62().HISPj7KHQ7(str2);
        if (HISPj7KHQ72 != null) {
            return new C3193OooOOo0(HISPj7KHQ72);
        }
        try {
            return BsUTWEAMAI(context, context.getAssets().open(str), str2);
        } catch (IOException e) {
            return new C3193OooOOo0((Throwable) e);
        }
    }

    public static /* synthetic */ void HISPj7KHQ7(String str, AtomicBoolean atomicBoolean) {
        Map<String, C3194OooOOoo> map = taskCache;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            OooO0OO();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v48, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: oOOO0O0O.o00oOoo0.cWbN6pumKk} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o00oOoo0.C3193OooOOo0 OooO00o(android.content.Context r13, java.util.zip.ZipInputStream r14, java.lang.String r15) {
        /*
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r2 = 0
            if (r15 != 0) goto L_0x000f
            r3 = r2
            goto L_0x0017
        L_0x000f:
            oOOO0O0O.o00oo0O.cWbN6pumKk r3 = oOOO0O0O.o00oo0O.C3261cWbN6pumKk.Wja3o2vx62()     // Catch:{ IOException -> 0x001f }
            oOOO0O0O.o00oOoo0.cWbN6pumKk r3 = r3.HISPj7KHQ7(r15)     // Catch:{ IOException -> 0x001f }
        L_0x0017:
            if (r3 == 0) goto L_0x0022
            oOOO0O0O.o00oOoo0.OooOOo0 r13 = new oOOO0O0O.o00oOoo0.OooOOo0     // Catch:{ IOException -> 0x001f }
            r13.<init>((oOOO0O0O.o00oOoo0.C3203cWbN6pumKk) r3)     // Catch:{ IOException -> 0x001f }
            return r13
        L_0x001f:
            r13 = move-exception
            goto L_0x02d3
        L_0x0022:
            java.util.zip.ZipEntry r3 = r14.getNextEntry()     // Catch:{ IOException -> 0x001f }
            r4 = r2
        L_0x0027:
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L_0x0187
            java.lang.String r7 = r3.getName()     // Catch:{ IOException -> 0x001f }
            java.lang.String r8 = "__MACOSX"
            boolean r8 = r7.contains(r8)     // Catch:{ IOException -> 0x001f }
            if (r8 == 0) goto L_0x003c
            r14.closeEntry()     // Catch:{ IOException -> 0x001f }
            goto L_0x0181
        L_0x003c:
            java.lang.String r8 = r3.getName()     // Catch:{ IOException -> 0x001f }
            java.lang.String r9 = "manifest.json"
            boolean r8 = r8.equalsIgnoreCase(r9)     // Catch:{ IOException -> 0x001f }
            if (r8 == 0) goto L_0x004d
            r14.closeEntry()     // Catch:{ IOException -> 0x001f }
            goto L_0x0181
        L_0x004d:
            java.lang.String r3 = r3.getName()     // Catch:{ IOException -> 0x001f }
            java.lang.String r8 = ".json"
            boolean r3 = r3.contains(r8)     // Catch:{ IOException -> 0x001f }
            if (r3 == 0) goto L_0x0075
            oOOO0O0O.oO0oooOO.OooOOo0 r3 = oOOO0O0O.o00O0O.SJowARcXwM.OooOooo(r14)     // Catch:{ IOException -> 0x001f }
            oOOO0O0O.oO0oooOO.OooOoOO r3 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r3)     // Catch:{ IOException -> 0x001f }
            int r4 = com.airbnb.lottie.parser.moshi.HISPj7KHQ7.o0000Oo0     // Catch:{ IOException -> 0x001f }
            com.airbnb.lottie.parser.moshi.Wja3o2vx62 r4 = new com.airbnb.lottie.parser.moshi.Wja3o2vx62     // Catch:{ IOException -> 0x001f }
            r4.<init>(r3)     // Catch:{ IOException -> 0x001f }
            oOOO0O0O.o00oOoo0.OooOOo0 r3 = cWbN6pumKk(r4, r2, r6)     // Catch:{ IOException -> 0x001f }
            java.lang.Object r3 = r3.Wja3o2vx62()     // Catch:{ IOException -> 0x001f }
            r4 = r3
            oOOO0O0O.o00oOoo0.cWbN6pumKk r4 = (oOOO0O0O.o00oOoo0.C3203cWbN6pumKk) r4     // Catch:{ IOException -> 0x001f }
            goto L_0x0181
        L_0x0075:
            java.lang.String r3 = ".png"
            boolean r3 = r7.contains(r3)     // Catch:{ IOException -> 0x001f }
            java.lang.String r8 = "/"
            if (r3 != 0) goto L_0x0172
            java.lang.String r3 = ".webp"
            boolean r3 = r7.contains(r3)     // Catch:{ IOException -> 0x001f }
            if (r3 != 0) goto L_0x0172
            java.lang.String r3 = ".jpg"
            boolean r3 = r7.contains(r3)     // Catch:{ IOException -> 0x001f }
            if (r3 != 0) goto L_0x0172
            java.lang.String r3 = ".jpeg"
            boolean r3 = r7.contains(r3)     // Catch:{ IOException -> 0x001f }
            if (r3 == 0) goto L_0x0099
            goto L_0x0172
        L_0x0099:
            java.lang.String r3 = ".ttf"
            boolean r3 = r7.contains(r3)     // Catch:{ IOException -> 0x001f }
            if (r3 != 0) goto L_0x00af
            java.lang.String r3 = ".otf"
            boolean r3 = r7.contains(r3)     // Catch:{ IOException -> 0x001f }
            if (r3 == 0) goto L_0x00aa
            goto L_0x00af
        L_0x00aa:
            r14.closeEntry()     // Catch:{ IOException -> 0x001f }
            goto L_0x0181
        L_0x00af:
            java.lang.String[] r3 = r7.split(r8)     // Catch:{ IOException -> 0x001f }
            int r7 = r3.length     // Catch:{ IOException -> 0x001f }
            int r7 = r7 - r5
            r3 = r3[r7]     // Catch:{ IOException -> 0x001f }
            java.lang.String r5 = "\\."
            java.lang.String[] r5 = r3.split(r5)     // Catch:{ IOException -> 0x001f }
            r5 = r5[r6]     // Catch:{ IOException -> 0x001f }
            if (r13 != 0) goto L_0x00e2
            oOOO0O0O.o00oOoo0.OooOOo0 r13 = new oOOO0O0O.o00oOoo0.OooOOo0     // Catch:{ IOException -> 0x001f }
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException     // Catch:{ IOException -> 0x001f }
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x001f }
            r15.<init>()     // Catch:{ IOException -> 0x001f }
            java.lang.String r0 = "Unable to extract font "
            r15.append(r0)     // Catch:{ IOException -> 0x001f }
            r15.append(r5)     // Catch:{ IOException -> 0x001f }
            java.lang.String r0 = " please pass a non-null Context parameter"
            r15.append(r0)     // Catch:{ IOException -> 0x001f }
            java.lang.String r15 = r15.toString()     // Catch:{ IOException -> 0x001f }
            r14.<init>(r15)     // Catch:{ IOException -> 0x001f }
            r13.<init>((java.lang.Throwable) r14)     // Catch:{ IOException -> 0x001f }
            return r13
        L_0x00e2:
            java.io.File r7 = new java.io.File     // Catch:{ IOException -> 0x001f }
            java.io.File r8 = r13.getCacheDir()     // Catch:{ IOException -> 0x001f }
            r7.<init>(r8, r3)     // Catch:{ IOException -> 0x001f }
            java.io.FileOutputStream r8 = new java.io.FileOutputStream     // Catch:{ all -> 0x0110 }
            r8.<init>(r7)     // Catch:{ all -> 0x0110 }
            java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch:{ all -> 0x0112 }
            r9.<init>(r7)     // Catch:{ all -> 0x0112 }
            r10 = 4096(0x1000, float:5.74E-42)
            byte[] r10 = new byte[r10]     // Catch:{ all -> 0x0104 }
        L_0x00f9:
            int r11 = r14.read(r10)     // Catch:{ all -> 0x0104 }
            r12 = -1
            if (r11 == r12) goto L_0x0106
            r9.write(r10, r6, r11)     // Catch:{ all -> 0x0104 }
            goto L_0x00f9
        L_0x0104:
            r6 = move-exception
            goto L_0x0114
        L_0x0106:
            r9.flush()     // Catch:{ all -> 0x0104 }
            r9.close()     // Catch:{ all -> 0x0112 }
            r8.close()     // Catch:{ all -> 0x0110 }
            goto L_0x0147
        L_0x0110:
            r6 = move-exception
            goto L_0x0126
        L_0x0112:
            r6 = move-exception
            goto L_0x011d
        L_0x0114:
            r9.close()     // Catch:{ all -> 0x0118 }
            goto L_0x011c
        L_0x0118:
            r9 = move-exception
            r6.addSuppressed(r9)     // Catch:{ all -> 0x0112 }
        L_0x011c:
            throw r6     // Catch:{ all -> 0x0112 }
        L_0x011d:
            r8.close()     // Catch:{ all -> 0x0121 }
            goto L_0x0125
        L_0x0121:
            r8 = move-exception
            r6.addSuppressed(r8)     // Catch:{ all -> 0x0110 }
        L_0x0125:
            throw r6     // Catch:{ all -> 0x0110 }
        L_0x0126:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x001f }
            r8.<init>()     // Catch:{ IOException -> 0x001f }
            java.lang.String r9 = "Unable to save font "
            r8.append(r9)     // Catch:{ IOException -> 0x001f }
            r8.append(r5)     // Catch:{ IOException -> 0x001f }
            java.lang.String r9 = " to the temporary file: "
            r8.append(r9)     // Catch:{ IOException -> 0x001f }
            r8.append(r3)     // Catch:{ IOException -> 0x001f }
            java.lang.String r3 = ". "
            r8.append(r3)     // Catch:{ IOException -> 0x001f }
            java.lang.String r3 = r8.toString()     // Catch:{ IOException -> 0x001f }
            oOOO0O0O.o00ooO00.C3316DxDJysLV5r.DxDJysLV5r(r3, r6)     // Catch:{ IOException -> 0x001f }
        L_0x0147:
            android.graphics.Typeface r3 = android.graphics.Typeface.createFromFile(r7)     // Catch:{ IOException -> 0x001f }
            boolean r6 = r7.delete()     // Catch:{ IOException -> 0x001f }
            if (r6 != 0) goto L_0x016e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x001f }
            r6.<init>()     // Catch:{ IOException -> 0x001f }
            java.lang.String r8 = "Failed to delete temp font file "
            r6.append(r8)     // Catch:{ IOException -> 0x001f }
            java.lang.String r7 = r7.getAbsolutePath()     // Catch:{ IOException -> 0x001f }
            r6.append(r7)     // Catch:{ IOException -> 0x001f }
            java.lang.String r7 = "."
            r6.append(r7)     // Catch:{ IOException -> 0x001f }
            java.lang.String r6 = r6.toString()     // Catch:{ IOException -> 0x001f }
            oOOO0O0O.o00ooO00.C3316DxDJysLV5r.eyd3OXAZgV(r6)     // Catch:{ IOException -> 0x001f }
        L_0x016e:
            r1.put(r5, r3)     // Catch:{ IOException -> 0x001f }
            goto L_0x0181
        L_0x0172:
            java.lang.String[] r3 = r7.split(r8)     // Catch:{ IOException -> 0x001f }
            int r6 = r3.length     // Catch:{ IOException -> 0x001f }
            int r6 = r6 - r5
            r3 = r3[r6]     // Catch:{ IOException -> 0x001f }
            android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeStream(r14)     // Catch:{ IOException -> 0x001f }
            r0.put(r3, r5)     // Catch:{ IOException -> 0x001f }
        L_0x0181:
            java.util.zip.ZipEntry r3 = r14.getNextEntry()     // Catch:{ IOException -> 0x001f }
            goto L_0x0027
        L_0x0187:
            if (r4 != 0) goto L_0x0196
            oOOO0O0O.o00oOoo0.OooOOo0 r13 = new oOOO0O0O.o00oOoo0.OooOOo0
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r15 = "Unable to parse composition"
            r14.<init>(r15)
            r13.<init>((java.lang.Throwable) r14)
            return r13
        L_0x0196:
            java.util.Set r13 = r0.entrySet()
            java.util.Iterator r13 = r13.iterator()
        L_0x019e:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L_0x01ec
            java.lang.Object r14 = r13.next()
            java.util.Map$Entry r14 = (java.util.Map.Entry) r14
            java.lang.Object r3 = r14.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.util.Map r7 = r4.OooO00o()
            java.util.Collection r7 = r7.values()
            java.util.Iterator r7 = r7.iterator()
        L_0x01bc:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x01d3
            java.lang.Object r8 = r7.next()
            oOOO0O0O.o00oOoo0.OooOOO0 r8 = (oOOO0O0O.o00oOoo0.C3189OooOOO0) r8
            java.lang.String r9 = r8.eyd3OXAZgV()
            boolean r9 = r9.equals(r3)
            if (r9 == 0) goto L_0x01bc
            goto L_0x01d4
        L_0x01d3:
            r8 = r2
        L_0x01d4:
            if (r8 == 0) goto L_0x019e
            java.lang.Object r14 = r14.getValue()
            android.graphics.Bitmap r14 = (android.graphics.Bitmap) r14
            int r3 = r8.R7N8DF4OVS()
            int r7 = r8.DxDJysLV5r()
            android.graphics.Bitmap r14 = oOOO0O0O.o00ooO00.C3320OooO0OO.R7N8DF4OVS(r14, r3, r7)
            r8.cWbN6pumKk(r14)
            goto L_0x019e
        L_0x01ec:
            java.util.Set r13 = r1.entrySet()
            java.util.Iterator r13 = r13.iterator()
        L_0x01f4:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L_0x0251
            java.lang.Object r14 = r13.next()
            java.util.Map$Entry r14 = (java.util.Map.Entry) r14
            java.util.Map r1 = r4.cWbN6pumKk()
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
            r3 = r6
        L_0x020d:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L_0x0232
            java.lang.Object r7 = r1.next()
            oOOO0O0O.o00oo0O.eyd3OXAZgV r7 = (oOOO0O0O.o00oo0O.C3262eyd3OXAZgV) r7
            java.lang.String r8 = r7.HISPj7KHQ7()
            java.lang.Object r9 = r14.getKey()
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L_0x020d
            java.lang.Object r3 = r14.getValue()
            android.graphics.Typeface r3 = (android.graphics.Typeface) r3
            r7.BsUTWEAMAI(r3)
            r3 = r5
            goto L_0x020d
        L_0x0232:
            if (r3 != 0) goto L_0x01f4
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Parsed font for "
            r1.<init>(r3)
            java.lang.Object r14 = r14.getKey()
            java.lang.String r14 = (java.lang.String) r14
            r1.append(r14)
            java.lang.String r14 = " however it was not found in the animation."
            r1.append(r14)
            java.lang.String r14 = r1.toString()
            oOOO0O0O.o00ooO00.C3316DxDJysLV5r.eyd3OXAZgV(r14)
            goto L_0x01f4
        L_0x0251:
            boolean r13 = r0.isEmpty()
            if (r13 == 0) goto L_0x02c4
            java.util.Map r13 = r4.OooO00o()
            java.util.Set r13 = r13.entrySet()
            java.util.Iterator r13 = r13.iterator()
        L_0x0263:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L_0x02c4
            java.lang.Object r14 = r13.next()
            java.util.Map$Entry r14 = (java.util.Map.Entry) r14
            java.lang.Object r14 = r14.getValue()
            oOOO0O0O.o00oOoo0.OooOOO0 r14 = (oOOO0O0O.o00oOoo0.C3189OooOOO0) r14
            if (r14 != 0) goto L_0x0278
            return r2
        L_0x0278:
            java.lang.String r0 = r14.eyd3OXAZgV()
            android.graphics.BitmapFactory$Options r1 = new android.graphics.BitmapFactory$Options
            r1.<init>()
            r1.inScaled = r5
            r3 = 160(0xa0, float:2.24E-43)
            r1.inDensity = r3
            java.lang.String r3 = "data:"
            boolean r3 = r0.startsWith(r3)
            if (r3 == 0) goto L_0x0263
            java.lang.String r3 = "base64,"
            int r3 = r0.indexOf(r3)
            if (r3 <= 0) goto L_0x0263
            r3 = 44
            int r3 = r0.indexOf(r3)     // Catch:{ IllegalArgumentException -> 0x02bd }
            int r3 = r3 + r5
            java.lang.String r0 = r0.substring(r3)     // Catch:{ IllegalArgumentException -> 0x02bd }
            byte[] r0 = android.util.Base64.decode(r0, r6)     // Catch:{ IllegalArgumentException -> 0x02bd }
            int r3 = r0.length
            android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeByteArray(r0, r6, r3, r1)
            if (r0 == 0) goto L_0x0263
            int r1 = r14.R7N8DF4OVS()
            int r3 = r14.DxDJysLV5r()
            android.graphics.Bitmap r0 = oOOO0O0O.o00ooO00.C3320OooO0OO.R7N8DF4OVS(r0, r1, r3)
            r14.cWbN6pumKk(r0)
            goto L_0x0263
        L_0x02bd:
            r13 = move-exception
            java.lang.String r14 = "data URL did not have correct base64 format."
            oOOO0O0O.o00ooO00.C3316DxDJysLV5r.DxDJysLV5r(r14, r13)
            return r2
        L_0x02c4:
            if (r15 == 0) goto L_0x02cd
            oOOO0O0O.o00oo0O.cWbN6pumKk r13 = oOOO0O0O.o00oo0O.C3261cWbN6pumKk.Wja3o2vx62()
            r13.eyd3OXAZgV(r15, r4)
        L_0x02cd:
            oOOO0O0O.o00oOoo0.OooOOo0 r13 = new oOOO0O0O.o00oOoo0.OooOOo0
            r13.<init>((oOOO0O0O.o00oOoo0.C3203cWbN6pumKk) r4)
            return r13
        L_0x02d3:
            oOOO0O0O.o00oOoo0.OooOOo0 r14 = new oOOO0O0O.o00oOoo0.OooOOo0
            r14.<init>((java.lang.Throwable) r13)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oOoo0.C3178OooO0O0.OooO00o(android.content.Context, java.util.zip.ZipInputStream, java.lang.String):oOOO0O0O.o00oOoo0.OooOOo0");
    }

    public static Boolean OooO0O0(C8794OooOoOO oooOoOO, byte[] bArr) {
        try {
            C8794OooOoOO peek = oooOoOO.peek();
            for (byte b2 : bArr) {
                if (peek.readByte() != b2) {
                    return Boolean.FALSE;
                }
            }
            peek.close();
            return Boolean.TRUE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        } catch (Exception unused2) {
            C3316DxDJysLV5r.Wja3o2vx62();
            return Boolean.FALSE;
        }
    }

    public static void OooO0OO() {
        ArrayList arrayList = new ArrayList(taskIdleListeners);
        if (arrayList.size() > 0) {
            C2371HISPj7KHQ7.OooOo00(arrayList.get(0));
            throw null;
        }
    }

    public static String OooO0Oo(int i, Context context) {
        StringBuilder sb = new StringBuilder("rawRes");
        sb.append((context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }

    public static C3193OooOOo0 OyIbF7L6XB(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return OooO00o(context, zipInputStream, str);
        } finally {
            C3320OooO0OO.Wja3o2vx62(zipInputStream);
        }
    }

    public static C3193OooOOo0 R7N8DF4OVS(InputStream inputStream, String str) {
        C8794OooOoOO OooO0Oo = SJowARcXwM.OooO0Oo(SJowARcXwM.OooOooo(inputStream));
        int i = HISPj7KHQ7.o0000Oo0;
        return cWbN6pumKk(new Wja3o2vx62(OooO0Oo), str, true);
    }

    public static C3193OooOOo0 SJowARcXwM(Context context, int i, String str) {
        C3203cWbN6pumKk HISPj7KHQ72 = str == null ? null : C3261cWbN6pumKk.Wja3o2vx62().HISPj7KHQ7(str);
        if (HISPj7KHQ72 != null) {
            return new C3193OooOOo0(HISPj7KHQ72);
        }
        try {
            C8794OooOoOO OooO0Oo = SJowARcXwM.OooO0Oo(SJowARcXwM.OooOooo(context.getResources().openRawResource(i)));
            if (OooO0O0(OooO0Oo, ZIP_MAGIC).booleanValue()) {
                return OyIbF7L6XB(context, new ZipInputStream(new C3244eyd3OXAZgV(OooO0Oo, 3)), str);
            }
            if (OooO0O0(OooO0Oo, GZIP_MAGIC).booleanValue()) {
                try {
                    return R7N8DF4OVS(new GZIPInputStream(new C3244eyd3OXAZgV(OooO0Oo, 3)), str);
                } catch (IOException e) {
                    return new C3193OooOOo0((Throwable) e);
                }
            } else {
                int i2 = HISPj7KHQ7.o0000Oo0;
                return cWbN6pumKk(new Wja3o2vx62(OooO0Oo), str, true);
            }
        } catch (Resources.NotFoundException e2) {
            return new C3193OooOOo0((Throwable) e2);
        }
    }

    public static /* synthetic */ void Wja3o2vx62(String str, AtomicBoolean atomicBoolean) {
        Map<String, C3194OooOOoo> map = taskCache;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            OooO0OO();
        }
    }

    public static C3193OooOOo0 cWbN6pumKk(Wja3o2vx62 wja3o2vx62, String str, boolean z) {
        C3203cWbN6pumKk cwbn6pumkk;
        if (str == null) {
            cwbn6pumkk = null;
        } else {
            try {
                cwbn6pumkk = C3261cWbN6pumKk.Wja3o2vx62().HISPj7KHQ7(str);
            } catch (Exception e) {
                C3193OooOOo0 oooOOo0 = new C3193OooOOo0((Throwable) e);
                if (z) {
                    C3320OooO0OO.Wja3o2vx62(wja3o2vx62);
                }
                return oooOOo0;
            } catch (Throwable th) {
                if (z) {
                    C3320OooO0OO.Wja3o2vx62(wja3o2vx62);
                }
                throw th;
            }
        }
        if (cwbn6pumkk != null) {
            C3193OooOOo0 oooOOo02 = new C3193OooOOo0(cwbn6pumkk);
            if (z) {
                C3320OooO0OO.Wja3o2vx62(wja3o2vx62);
            }
            return oooOOo02;
        }
        C3203cWbN6pumKk HISPj7KHQ72 = OooOOO0.HISPj7KHQ7(wja3o2vx62);
        if (str != null) {
            C3261cWbN6pumKk.Wja3o2vx62().eyd3OXAZgV(str, HISPj7KHQ72);
        }
        C3193OooOOo0 oooOOo03 = new C3193OooOOo0(HISPj7KHQ72);
        if (z) {
            C3320OooO0OO.Wja3o2vx62(wja3o2vx62);
        }
        return oooOOo03;
    }

    public static C3194OooOOoo eyd3OXAZgV(String str, Callable callable, DxDJysLV5r dxDJysLV5r) {
        C3194OooOOoo oooOOoo = null;
        C3203cWbN6pumKk HISPj7KHQ72 = str == null ? null : C3261cWbN6pumKk.Wja3o2vx62().HISPj7KHQ7(str);
        if (HISPj7KHQ72 != null) {
            oooOOoo = new C3194OooOOoo(HISPj7KHQ72);
        }
        if (str != null) {
            Map<String, C3194OooOOoo> map = taskCache;
            if (map.containsKey(str)) {
                oooOOoo = map.get(str);
            }
        }
        if (oooOOoo != null) {
            if (dxDJysLV5r != null) {
                dxDJysLV5r.run();
            }
            return oooOOoo;
        }
        C3194OooOOoo oooOOoo2 = new C3194OooOOoo(callable, false);
        if (str != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            oooOOoo2.Wja3o2vx62(new C3199OyIbF7L6XB(str, atomicBoolean, 0));
            oooOOoo2.HISPj7KHQ7(new C3199OyIbF7L6XB(str, atomicBoolean, 1));
            if (!atomicBoolean.get()) {
                Map<String, C3194OooOOoo> map2 = taskCache;
                map2.put(str, oooOOoo2);
                if (map2.size() == 1) {
                    OooO0OO();
                }
            }
        }
        return oooOOoo2;
    }
}
