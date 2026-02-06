package com.bytedance.adsdk.vDE;

import android.content.Context;
import android.content.res.Resources;
import android.util.JsonReader;
import com.bytedance.adsdk.vDE.Eq.eV;
import com.bytedance.adsdk.vDE.eV.iEF;
import com.bytedance.adsdk.vDE.rJU.rJU;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipInputStream;

public class Da {
    private static final byte[] Eq = {80, 75, 3, 4};
    /* access modifiers changed from: private */
    public static final Map<String, vZ<bTR>> Is = new HashMap();
    private static final Set<Object> vDE = new HashSet();

    public static eAq<bTR> Eq(Context context, String str) {
        return Eq(context, str, "asset_".concat(String.valueOf(str)));
    }

    public static vZ<bTR> vDE(Context context, String str) {
        return vDE(context, str, "asset_".concat(String.valueOf(str)));
    }

    public static eAq<bTR> Eq(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip")) {
                if (!str.endsWith(".lottie")) {
                    return vDE(context.getAssets().open(str), str2);
                }
            }
            return Is(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e) {
            return new eAq<>((Throwable) e);
        }
    }

    public static vZ<bTR> Is(Context context, String str) {
        return Is(context, str, "url_".concat(String.valueOf(str)));
    }

    public static vZ<bTR> vDE(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return Is(str2, (Callable<eAq<bTR>>) new Callable<eAq<bTR>>() {
            /* renamed from: Is */
            public eAq<bTR> call() throws Exception {
                return Da.Eq(applicationContext, str, str2);
            }
        });
    }

    public static vZ<bTR> Is(final Context context, final String str, final String str2) {
        return Is(str2, (Callable<eAq<bTR>>) new Callable<eAq<bTR>>() {
            /* renamed from: Is */
            public eAq<bTR> call() throws Exception {
                eAq<bTR> Is2 = eV.Is(context).Is(context, str, str2);
                if (!(str2 == null || Is2.Is() == null)) {
                    eV.Is().Is(str2, Is2.Is());
                }
                return Is2;
            }
        });
    }

    public static vZ<bTR> Is(Context context, int i) {
        return Is(context, i, Eq(context, i));
    }

    public static eAq<bTR> vDE(Context context, int i) {
        return vDE(context, i, Eq(context, i));
    }

    public static vZ<bTR> Is(Context context, final int i, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return Is(str, (Callable<eAq<bTR>>) new Callable<eAq<bTR>>() {
            /* renamed from: Is */
            public eAq<bTR> call() throws Exception {
                Context context = (Context) weakReference.get();
                if (context == null) {
                    context = applicationContext;
                }
                return Da.vDE(context, i, str);
            }
        });
    }

    public static eAq<bTR> vDE(Context context, int i, String str) {
        try {
            return vDE(context.getResources().openRawResource(i), Eq(context, i));
        } catch (Resources.NotFoundException e) {
            return new eAq<>((Throwable) e);
        }
    }

    private static String Eq(Context context, int i) {
        StringBuilder sb = new StringBuilder("rawRes");
        sb.append(Is(context) ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }

    public static eAq<bTR> vDE(InputStream inputStream, String str) {
        return Is(inputStream, str, true);
    }

    private static boolean Is(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:60:0x00ed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.bytedance.adsdk.vDE.eAq<com.bytedance.adsdk.vDE.bTR> vDE(android.content.Context r11, java.util.zip.ZipInputStream r12, java.lang.String r13) {
        /*
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.zip.ZipEntry r2 = r12.getNextEntry()     // Catch:{ IOException -> 0x0025 }
            r3 = 0
            r4 = r3
        L_0x0010:
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L_0x0122
            java.lang.String r7 = r2.getName()     // Catch:{ IOException -> 0x0025 }
            java.lang.String r8 = "__MACOSX"
            boolean r8 = r7.contains(r8)     // Catch:{ IOException -> 0x0025 }
            if (r8 == 0) goto L_0x0028
            r12.closeEntry()     // Catch:{ IOException -> 0x0025 }
            goto L_0x011c
        L_0x0025:
            r11 = move-exception
            goto L_0x026b
        L_0x0028:
            java.lang.String r8 = r2.getName()     // Catch:{ IOException -> 0x0025 }
            java.lang.String r9 = "manifest.json"
            boolean r8 = r8.equalsIgnoreCase(r9)     // Catch:{ IOException -> 0x0025 }
            if (r8 == 0) goto L_0x0039
            r12.closeEntry()     // Catch:{ IOException -> 0x0025 }
            goto L_0x011c
        L_0x0039:
            java.lang.String r2 = r2.getName()     // Catch:{ IOException -> 0x0025 }
            java.lang.String r8 = ".json"
            boolean r2 = r2.endsWith(r8)     // Catch:{ IOException -> 0x0025 }
            if (r2 == 0) goto L_0x005c
            android.util.JsonReader r2 = new android.util.JsonReader     // Catch:{ IOException -> 0x0025 }
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x0025 }
            r4.<init>(r12)     // Catch:{ IOException -> 0x0025 }
            r2.<init>(r4)     // Catch:{ IOException -> 0x0025 }
            com.bytedance.adsdk.vDE.eAq r2 = Is((android.util.JsonReader) r2, (java.lang.String) r3, (boolean) r6)     // Catch:{ IOException -> 0x0025 }
            java.lang.Object r2 = r2.Is()     // Catch:{ IOException -> 0x0025 }
            com.bytedance.adsdk.vDE.bTR r2 = (com.bytedance.adsdk.vDE.bTR) r2     // Catch:{ IOException -> 0x0025 }
            r4 = r2
            goto L_0x011c
        L_0x005c:
            java.lang.String r2 = ".png"
            boolean r2 = r7.endsWith(r2)     // Catch:{ IOException -> 0x0025 }
            java.lang.String r8 = "/"
            java.lang.String r9 = "../"
            if (r2 != 0) goto L_0x00fe
            java.lang.String r2 = ".webp"
            boolean r2 = r7.endsWith(r2)     // Catch:{ IOException -> 0x0025 }
            if (r2 != 0) goto L_0x00fe
            java.lang.String r2 = ".jpg"
            boolean r2 = r7.endsWith(r2)     // Catch:{ IOException -> 0x0025 }
            if (r2 != 0) goto L_0x00fe
            java.lang.String r2 = ".jpeg"
            boolean r2 = r7.endsWith(r2)     // Catch:{ IOException -> 0x0025 }
            if (r2 == 0) goto L_0x0082
            goto L_0x00fe
        L_0x0082:
            java.lang.String r2 = ".ttf"
            boolean r2 = r7.endsWith(r2)     // Catch:{ IOException -> 0x0025 }
            if (r2 != 0) goto L_0x0098
            java.lang.String r2 = ".otf"
            boolean r2 = r7.endsWith(r2)     // Catch:{ IOException -> 0x0025 }
            if (r2 == 0) goto L_0x0093
            goto L_0x0098
        L_0x0093:
            r12.closeEntry()     // Catch:{ IOException -> 0x0025 }
            goto L_0x011c
        L_0x0098:
            boolean r2 = r7.contains(r9)     // Catch:{ IOException -> 0x0025 }
            if (r2 == 0) goto L_0x00a7
            r12.closeEntry()     // Catch:{ IOException -> 0x0025 }
            java.util.zip.ZipEntry r2 = r12.getNextEntry()     // Catch:{ IOException -> 0x0025 }
            goto L_0x0010
        L_0x00a7:
            java.lang.String[] r2 = r7.split(r8)     // Catch:{ IOException -> 0x0025 }
            int r7 = r2.length     // Catch:{ IOException -> 0x0025 }
            int r7 = r7 - r5
            r2 = r2[r7]     // Catch:{ IOException -> 0x0025 }
            java.lang.String r5 = "\\."
            java.lang.String[] r5 = r2.split(r5)     // Catch:{ IOException -> 0x0025 }
            r5 = r5[r6]     // Catch:{ IOException -> 0x0025 }
            java.io.File r7 = new java.io.File     // Catch:{ IOException -> 0x0025 }
            java.io.File r8 = r11.getCacheDir()     // Catch:{ IOException -> 0x0025 }
            r7.<init>(r8, r2)     // Catch:{ IOException -> 0x0025 }
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x0025 }
            r2.<init>(r7)     // Catch:{ IOException -> 0x0025 }
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch:{ all -> 0x00ed }
            r2.<init>(r7)     // Catch:{ all -> 0x00ed }
            r8 = 4096(0x1000, float:5.74E-42)
            byte[] r8 = new byte[r8]     // Catch:{ all -> 0x00d9 }
        L_0x00ce:
            int r9 = r12.read(r8)     // Catch:{ all -> 0x00d9 }
            r10 = -1
            if (r9 == r10) goto L_0x00db
            r2.write(r8, r6, r9)     // Catch:{ all -> 0x00d9 }
            goto L_0x00ce
        L_0x00d9:
            r6 = move-exception
            goto L_0x00e2
        L_0x00db:
            r2.flush()     // Catch:{ all -> 0x00d9 }
            r2.close()     // Catch:{ all -> 0x00ed }
            goto L_0x00ed
        L_0x00e2:
            throw r6     // Catch:{ all -> 0x00e3 }
        L_0x00e3:
            r8 = move-exception
            r2.close()     // Catch:{ all -> 0x00e8 }
            goto L_0x00ec
        L_0x00e8:
            r2 = move-exception
            r6.addSuppressed(r2)     // Catch:{ all -> 0x00ed }
        L_0x00ec:
            throw r8     // Catch:{ all -> 0x00ed }
        L_0x00ed:
            android.graphics.Typeface r2 = android.graphics.Typeface.createFromFile(r7)     // Catch:{ IOException -> 0x0025 }
            boolean r6 = r7.delete()     // Catch:{ IOException -> 0x0025 }
            if (r6 != 0) goto L_0x00fa
            r7.getAbsolutePath()     // Catch:{ IOException -> 0x0025 }
        L_0x00fa:
            r1.put(r5, r2)     // Catch:{ IOException -> 0x0025 }
            goto L_0x011c
        L_0x00fe:
            boolean r2 = r7.contains(r9)     // Catch:{ IOException -> 0x0025 }
            if (r2 == 0) goto L_0x010d
            r12.closeEntry()     // Catch:{ IOException -> 0x0025 }
            java.util.zip.ZipEntry r2 = r12.getNextEntry()     // Catch:{ IOException -> 0x0025 }
            goto L_0x0010
        L_0x010d:
            java.lang.String[] r2 = r7.split(r8)     // Catch:{ IOException -> 0x0025 }
            int r6 = r2.length     // Catch:{ IOException -> 0x0025 }
            int r6 = r6 - r5
            r2 = r2[r6]     // Catch:{ IOException -> 0x0025 }
            android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeStream(r12)     // Catch:{ IOException -> 0x0025 }
            r0.put(r2, r5)     // Catch:{ IOException -> 0x0025 }
        L_0x011c:
            java.util.zip.ZipEntry r2 = r12.getNextEntry()     // Catch:{ IOException -> 0x0025 }
            goto L_0x0010
        L_0x0122:
            if (r4 != 0) goto L_0x0131
            com.bytedance.adsdk.vDE.eAq r11 = new com.bytedance.adsdk.vDE.eAq
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r13 = "Unable to parse composition"
            r12.<init>(r13)
            r11.<init>((java.lang.Throwable) r12)
            return r11
        L_0x0131:
            java.util.Set r11 = r0.entrySet()
            java.util.Iterator r11 = r11.iterator()
        L_0x0139:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L_0x0167
            java.lang.Object r12 = r11.next()
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.lang.Object r2 = r12.getKey()
            java.lang.String r2 = (java.lang.String) r2
            com.bytedance.adsdk.vDE.nO r2 = Is((com.bytedance.adsdk.vDE.bTR) r4, (java.lang.String) r2)
            if (r2 == 0) goto L_0x0139
            java.lang.Object r12 = r12.getValue()
            android.graphics.Bitmap r12 = (android.graphics.Bitmap) r12
            int r7 = r2.Is()
            int r8 = r2.vDE()
            android.graphics.Bitmap r12 = com.bytedance.adsdk.vDE.rJU.rJU.Is((android.graphics.Bitmap) r12, (int) r7, (int) r8)
            r2.Is(r12)
            goto L_0x0139
        L_0x0167:
            java.util.Set r11 = r1.entrySet()
            java.util.Iterator r11 = r11.iterator()
        L_0x016f:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L_0x01b6
            java.lang.Object r12 = r11.next()
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.util.Map r1 = r4.sWS()
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
            r2 = r6
        L_0x0188:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L_0x01ad
            java.lang.Object r7 = r1.next()
            com.bytedance.adsdk.vDE.Eq.Eq r7 = (com.bytedance.adsdk.vDE.Eq.Eq) r7
            java.lang.String r8 = r7.Is()
            java.lang.Object r9 = r12.getKey()
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L_0x0188
            java.lang.Object r2 = r12.getValue()
            android.graphics.Typeface r2 = (android.graphics.Typeface) r2
            r7.Is(r2)
            r2 = r5
            goto L_0x0188
        L_0x01ad:
            if (r2 != 0) goto L_0x016f
            java.lang.Object r12 = r12.getKey()
            java.lang.String r12 = (java.lang.String) r12
            goto L_0x016f
        L_0x01b6:
            boolean r11 = r0.isEmpty()
            if (r11 == 0) goto L_0x0215
            java.util.Map r11 = r4.YWK()
            java.util.Set r11 = r11.entrySet()
            java.util.Iterator r11 = r11.iterator()
        L_0x01c8:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L_0x0215
            java.lang.Object r12 = r11.next()
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.lang.Object r12 = r12.getValue()
            com.bytedance.adsdk.vDE.nO r12 = (com.bytedance.adsdk.vDE.nO) r12
            if (r12 != 0) goto L_0x01dd
            return r3
        L_0x01dd:
            java.lang.String r0 = r12.VH()
            android.graphics.BitmapFactory$Options r1 = new android.graphics.BitmapFactory$Options
            r1.<init>()
            r1.inScaled = r5
            r2 = 160(0xa0, float:2.24E-43)
            r1.inDensity = r2
            java.lang.String r2 = "data:"
            boolean r2 = r0.startsWith(r2)
            if (r2 == 0) goto L_0x01c8
            java.lang.String r2 = "base64,"
            int r2 = r0.indexOf(r2)
            if (r2 <= 0) goto L_0x01c8
            r2 = 44
            int r2 = r0.indexOf(r2)     // Catch:{ IllegalArgumentException -> 0x0214 }
            int r2 = r2 + r5
            java.lang.String r0 = r0.substring(r2)     // Catch:{ IllegalArgumentException -> 0x0214 }
            byte[] r0 = android.util.Base64.decode(r0, r6)     // Catch:{ IllegalArgumentException -> 0x0214 }
            int r2 = r0.length
            android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeByteArray(r0, r6, r2, r1)
            r12.Is(r0)
            goto L_0x01c8
        L_0x0214:
            return r3
        L_0x0215:
            java.util.Map r11 = r4.YWK()
            java.util.Set r11 = r11.entrySet()
            java.util.Iterator r11 = r11.iterator()
        L_0x0221:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L_0x025c
            java.lang.Object r12 = r11.next()
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.lang.Object r0 = r12.getValue()
            com.bytedance.adsdk.vDE.nO r0 = (com.bytedance.adsdk.vDE.nO) r0
            android.graphics.Bitmap r0 = r0.PLq()
            if (r0 != 0) goto L_0x0221
            com.bytedance.adsdk.vDE.eAq r11 = new com.bytedance.adsdk.vDE.eAq
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "There is no image for "
            r0.<init>(r1)
            java.lang.Object r12 = r12.getValue()
            com.bytedance.adsdk.vDE.nO r12 = (com.bytedance.adsdk.vDE.nO) r12
            java.lang.String r12 = r12.VH()
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            r13.<init>(r12)
            r11.<init>((java.lang.Throwable) r13)
            return r11
        L_0x025c:
            if (r13 == 0) goto L_0x0265
            com.bytedance.adsdk.vDE.Eq.eV r11 = com.bytedance.adsdk.vDE.Eq.eV.Is()
            r11.Is(r13, r4)
        L_0x0265:
            com.bytedance.adsdk.vDE.eAq r11 = new com.bytedance.adsdk.vDE.eAq
            r11.<init>(r4)
            return r11
        L_0x026b:
            com.bytedance.adsdk.vDE.eAq r12 = new com.bytedance.adsdk.vDE.eAq
            r12.<init>((java.lang.Throwable) r11)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.Da.vDE(android.content.Context, java.util.zip.ZipInputStream, java.lang.String):com.bytedance.adsdk.vDE.eAq");
    }

    public static vZ<bTR> Is(final InputStream inputStream, final String str) {
        return Is(str, (Callable<eAq<bTR>>) new Callable<eAq<bTR>>() {
            /* renamed from: Is */
            public eAq<bTR> call() throws Exception {
                return Da.vDE(inputStream, str);
            }
        });
    }

    private static eAq<bTR> Is(InputStream inputStream, String str, boolean z) {
        try {
            return Is(new JsonReader(new InputStreamReader(inputStream)), str);
        } finally {
            if (z) {
                rJU.Is((Closeable) inputStream);
            }
        }
    }

    public static eAq<bTR> Is(JsonReader jsonReader, String str) {
        return Is(jsonReader, str, true);
    }

    private static eAq<bTR> Is(JsonReader jsonReader, String str, boolean z) {
        try {
            bTR Is2 = iEF.Is(jsonReader);
            eV.Is().Is(str, Is2);
            eAq<bTR> eaq = new eAq<>(Is2);
            if (z) {
                Is((Closeable) jsonReader);
            }
            return eaq;
        } catch (Exception e) {
            eAq<bTR> eaq2 = new eAq<>((Throwable) e);
            if (z) {
                Is((Closeable) jsonReader);
            }
            return eaq2;
        } catch (Throwable th) {
            if (z) {
                Is((Closeable) jsonReader);
            }
            throw th;
        }
    }

    public static void Is(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static eAq<bTR> Is(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return vDE(context, zipInputStream, str);
        } finally {
            rJU.Is((Closeable) zipInputStream);
        }
    }

    private static nO Is(bTR btr, String str) {
        for (nO next : btr.YWK().values()) {
            if (next.VH().equals(str)) {
                return next;
            }
        }
        return null;
    }

    private static vZ<bTR> Is(final String str, Callable<eAq<bTR>> callable) {
        final bTR Is2 = str == null ? null : eV.Is().Is(str);
        if (Is2 != null) {
            return new vZ<>(new Callable<eAq<bTR>>() {
                /* renamed from: Is */
                public eAq<bTR> call() throws Exception {
                    return new eAq<>(Is2);
                }
            });
        }
        if (str != null) {
            Map<String, vZ<bTR>> map = Is;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        vZ<bTR> vZVar = new vZ<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            vZVar.Is((PLq<bTR>) new PLq<bTR>() {
                public void Is(bTR btr) {
                    Da.Is.remove(str);
                    atomicBoolean.set(true);
                    if (Da.Is.size() == 0) {
                        Da.vDE(true);
                    }
                }
            });
            vZVar.Eq(new PLq<Throwable>() {
                public void Is(Throwable th) {
                    Da.Is.remove(str);
                    atomicBoolean.set(true);
                    if (Da.Is.size() == 0) {
                        Da.vDE(true);
                    }
                }
            });
            if (!atomicBoolean.get()) {
                Map<String, vZ<bTR>> map2 = Is;
                map2.put(str, vZVar);
                if (map2.size() == 1) {
                    vDE(false);
                }
            }
        }
        return vZVar;
    }

    /* access modifiers changed from: private */
    public static void vDE(boolean z) {
        ArrayList arrayList = new ArrayList(vDE);
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList.get(i);
        }
    }
}
