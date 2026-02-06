package oOOO0O0O.o000OOoO;

import android.content.Context;
import android.graphics.Typeface;
import android.util.SparseArray;
import android.util.TypedValue;
import java.util.WeakHashMap;

/* renamed from: oOOO0O0O.o000OOoO.OooO0oO  reason: case insensitive filesystem */
public abstract class C1447OooO0oO {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final String TAG = "ResourcesCompat";
    private static final Object sColorStateCacheLock = new Object();
    private static final WeakHashMap<OooO0O0, SparseArray<OooO00o>> sColorStateCaches = new WeakHashMap<>(0);
    private static final ThreadLocal<TypedValue> sTempTypedValue = new ThreadLocal<>();

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003f, code lost:
        if (r4.eyd3OXAZgV == r8.hashCode()) goto L_0x0041;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.content.res.ColorStateList HISPj7KHQ7(int r7, android.content.res.Resources.Theme r8, android.content.res.Resources r9) {
        /*
            oOOO0O0O.o000OOoO.OooO0O0 r0 = new oOOO0O0O.o000OOoO.OooO0O0
            r0.<init>(r9, r8)
            java.lang.Object r1 = sColorStateCacheLock
            monitor-enter(r1)
            java.util.WeakHashMap<oOOO0O0O.o000OOoO.OooO0O0, android.util.SparseArray<oOOO0O0O.o000OOoO.OooO00o>> r2 = sColorStateCaches     // Catch:{ all -> 0x0034 }
            java.lang.Object r2 = r2.get(r0)     // Catch:{ all -> 0x0034 }
            android.util.SparseArray r2 = (android.util.SparseArray) r2     // Catch:{ all -> 0x0034 }
            r3 = 0
            if (r2 == 0) goto L_0x0048
            int r4 = r2.size()     // Catch:{ all -> 0x0034 }
            if (r4 <= 0) goto L_0x0048
            java.lang.Object r4 = r2.get(r7)     // Catch:{ all -> 0x0034 }
            oOOO0O0O.o000OOoO.OooO00o r4 = (oOOO0O0O.o000OOoO.OooO00o) r4     // Catch:{ all -> 0x0034 }
            if (r4 == 0) goto L_0x0048
            android.content.res.Configuration r5 = r4.Wja3o2vx62     // Catch:{ all -> 0x0034 }
            android.content.res.Configuration r6 = r9.getConfiguration()     // Catch:{ all -> 0x0034 }
            boolean r5 = r5.equals(r6)     // Catch:{ all -> 0x0034 }
            if (r5 == 0) goto L_0x0045
            if (r8 != 0) goto L_0x0037
            int r5 = r4.eyd3OXAZgV     // Catch:{ all -> 0x0034 }
            if (r5 == 0) goto L_0x0041
            goto L_0x0037
        L_0x0034:
            r7 = move-exception
            goto L_0x00b0
        L_0x0037:
            if (r8 == 0) goto L_0x0045
            int r5 = r4.eyd3OXAZgV     // Catch:{ all -> 0x0034 }
            int r6 = r8.hashCode()     // Catch:{ all -> 0x0034 }
            if (r5 != r6) goto L_0x0045
        L_0x0041:
            android.content.res.ColorStateList r2 = r4.HISPj7KHQ7     // Catch:{ all -> 0x0034 }
            monitor-exit(r1)     // Catch:{ all -> 0x0034 }
            goto L_0x004a
        L_0x0045:
            r2.remove(r7)     // Catch:{ all -> 0x0034 }
        L_0x0048:
            monitor-exit(r1)     // Catch:{ all -> 0x0034 }
            r2 = r3
        L_0x004a:
            if (r2 == 0) goto L_0x004d
            return r2
        L_0x004d:
            java.lang.ThreadLocal<android.util.TypedValue> r1 = sTempTypedValue
            java.lang.Object r2 = r1.get()
            android.util.TypedValue r2 = (android.util.TypedValue) r2
            if (r2 != 0) goto L_0x005f
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            r1.set(r2)
        L_0x005f:
            r1 = 1
            r9.getValue(r7, r2, r1)
            int r1 = r2.type
            r2 = 28
            if (r1 < r2) goto L_0x006e
            r2 = 31
            if (r1 > r2) goto L_0x006e
            goto L_0x007f
        L_0x006e:
            android.content.res.XmlResourceParser r1 = r9.getXml(r7)
            android.content.res.ColorStateList r3 = oOOO0O0O.o000OOoO.eyd3OXAZgV.HISPj7KHQ7(r9, r1, r8)     // Catch:{ Exception -> 0x0077 }
            goto L_0x007f
        L_0x0077:
            r1 = move-exception
            java.lang.String r2 = "ResourcesCompat"
            java.lang.String r4 = "Failed to inflate ColorStateList, leaving it to the framework"
            android.util.Log.w(r2, r4, r1)
        L_0x007f:
            if (r3 == 0) goto L_0x00ab
            java.lang.Object r1 = sColorStateCacheLock
            monitor-enter(r1)
            java.util.WeakHashMap<oOOO0O0O.o000OOoO.OooO0O0, android.util.SparseArray<oOOO0O0O.o000OOoO.OooO00o>> r9 = sColorStateCaches     // Catch:{ all -> 0x0097 }
            java.lang.Object r2 = r9.get(r0)     // Catch:{ all -> 0x0097 }
            android.util.SparseArray r2 = (android.util.SparseArray) r2     // Catch:{ all -> 0x0097 }
            if (r2 != 0) goto L_0x0099
            android.util.SparseArray r2 = new android.util.SparseArray     // Catch:{ all -> 0x0097 }
            r2.<init>()     // Catch:{ all -> 0x0097 }
            r9.put(r0, r2)     // Catch:{ all -> 0x0097 }
            goto L_0x0099
        L_0x0097:
            r7 = move-exception
            goto L_0x00a9
        L_0x0099:
            oOOO0O0O.o000OOoO.OooO00o r9 = new oOOO0O0O.o000OOoO.OooO00o     // Catch:{ all -> 0x0097 }
            android.content.res.Resources r0 = r0.HISPj7KHQ7     // Catch:{ all -> 0x0097 }
            android.content.res.Configuration r0 = r0.getConfiguration()     // Catch:{ all -> 0x0097 }
            r9.<init>(r3, r0, r8)     // Catch:{ all -> 0x0097 }
            r2.append(r7, r9)     // Catch:{ all -> 0x0097 }
            monitor-exit(r1)     // Catch:{ all -> 0x0097 }
            return r3
        L_0x00a9:
            monitor-exit(r1)     // Catch:{ all -> 0x0097 }
            throw r7
        L_0x00ab:
            android.content.res.ColorStateList r7 = r9.getColorStateList(r7, r8)
            return r7
        L_0x00b0:
            monitor-exit(r1)     // Catch:{ all -> 0x0034 }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000OOoO.C1447OooO0oO.HISPj7KHQ7(int, android.content.res.Resources$Theme, android.content.res.Resources):android.content.res.ColorStateList");
    }

    public static Typeface Wja3o2vx62(int i, Context context) {
        if (context.isRestricted()) {
            return null;
        }
        return eyd3OXAZgV(context, i, new TypedValue(), 0, (C1445OooO0Oo) null, false, false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x00c6  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00cb A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Typeface eyd3OXAZgV(android.content.Context r16, int r17, android.util.TypedValue r18, int r19, oOOO0O0O.o000OOoO.C1445OooO0Oo r20, boolean r21, boolean r22) {
        /*
            r10 = r17
            r0 = r18
            r11 = r20
            android.content.res.Resources r3 = r16.getResources()
            r1 = 1
            r3.getValue(r10, r0, r1)
            java.lang.String r12 = "ResourcesCompat"
            java.lang.CharSequence r1 = r0.string
            if (r1 == 0) goto L_0x00ee
            java.lang.String r13 = r1.toString()
            java.lang.String r1 = "res/"
            boolean r1 = r13.startsWith(r1)
            r14 = 0
            r15 = -3
            if (r1 != 0) goto L_0x0029
            if (r11 == 0) goto L_0x00c9
            r11.HISPj7KHQ7(r15)
            goto L_0x00c9
        L_0x0029:
            int r1 = r0.assetCookie
            r7 = r19
            android.graphics.Typeface r1 = oOOO0O0O.o000Oo00.SJowARcXwM.R7N8DF4OVS(r3, r10, r13, r1, r7)
            if (r1 == 0) goto L_0x004b
            if (r11 == 0) goto L_0x0048
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r0.<init>(r2)
            com.facebook.HISPj7KHQ7 r2 = new com.facebook.HISPj7KHQ7
            r3 = 14
            r2.<init>(r3, r11, r1)
            r0.post(r2)
        L_0x0048:
            r14 = r1
            goto L_0x00c9
        L_0x004b:
            if (r22 == 0) goto L_0x004f
            goto L_0x00c9
        L_0x004f:
            java.lang.String r1 = r13.toLowerCase()     // Catch:{ XmlPullParserException -> 0x0072, IOException -> 0x0070 }
            java.lang.String r2 = ".xml"
            boolean r1 = r1.endsWith(r2)     // Catch:{ XmlPullParserException -> 0x0072, IOException -> 0x0070 }
            if (r1 == 0) goto L_0x0086
            android.content.res.XmlResourceParser r1 = r3.getXml(r10)     // Catch:{ XmlPullParserException -> 0x0072, IOException -> 0x0070 }
            oOOO0O0O.o000OOoO.BsUTWEAMAI r2 = oOOO0O0O.o000OOoO.OyIbF7L6XB.HISPj7KHQ7(r1, r3)     // Catch:{ XmlPullParserException -> 0x0072, IOException -> 0x0070 }
            if (r2 != 0) goto L_0x0074
            java.lang.String r0 = "Failed to find font-family tag"
            android.util.Log.e(r12, r0)     // Catch:{ XmlPullParserException -> 0x0072, IOException -> 0x0070 }
            if (r11 == 0) goto L_0x00c9
            r11.HISPj7KHQ7(r15)     // Catch:{ XmlPullParserException -> 0x0072, IOException -> 0x0070 }
            goto L_0x00c9
        L_0x0070:
            r0 = move-exception
            goto L_0x00b1
        L_0x0072:
            r0 = move-exception
            goto L_0x00bb
        L_0x0074:
            int r6 = r0.assetCookie     // Catch:{ XmlPullParserException -> 0x0072, IOException -> 0x0070 }
            r1 = r16
            r4 = r17
            r5 = r13
            r7 = r19
            r8 = r20
            r9 = r21
            android.graphics.Typeface r14 = oOOO0O0O.o000Oo00.SJowARcXwM.eyd3OXAZgV(r1, r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ XmlPullParserException -> 0x0072, IOException -> 0x0070 }
            goto L_0x00c9
        L_0x0086:
            int r5 = r0.assetCookie     // Catch:{ XmlPullParserException -> 0x0072, IOException -> 0x0070 }
            r1 = r16
            r2 = r3
            r3 = r17
            r4 = r13
            r6 = r19
            android.graphics.Typeface r0 = oOOO0O0O.o000Oo00.SJowARcXwM.DxDJysLV5r(r1, r2, r3, r4, r5, r6)     // Catch:{ XmlPullParserException -> 0x0072, IOException -> 0x0070 }
            if (r11 == 0) goto L_0x00af
            if (r0 == 0) goto L_0x00ac
            android.os.Handler r1 = new android.os.Handler     // Catch:{ XmlPullParserException -> 0x0072, IOException -> 0x0070 }
            android.os.Looper r2 = android.os.Looper.getMainLooper()     // Catch:{ XmlPullParserException -> 0x0072, IOException -> 0x0070 }
            r1.<init>(r2)     // Catch:{ XmlPullParserException -> 0x0072, IOException -> 0x0070 }
            com.facebook.HISPj7KHQ7 r2 = new com.facebook.HISPj7KHQ7     // Catch:{ XmlPullParserException -> 0x0072, IOException -> 0x0070 }
            r3 = 14
            r2.<init>(r3, r11, r0)     // Catch:{ XmlPullParserException -> 0x0072, IOException -> 0x0070 }
            r1.post(r2)     // Catch:{ XmlPullParserException -> 0x0072, IOException -> 0x0070 }
            goto L_0x00af
        L_0x00ac:
            r11.HISPj7KHQ7(r15)     // Catch:{ XmlPullParserException -> 0x0072, IOException -> 0x0070 }
        L_0x00af:
            r14 = r0
            goto L_0x00c9
        L_0x00b1:
            java.lang.String r1 = "Failed to read xml resource "
            java.lang.String r1 = r1.concat(r13)
            android.util.Log.e(r12, r1, r0)
            goto L_0x00c4
        L_0x00bb:
            java.lang.String r1 = "Failed to parse xml resource "
            java.lang.String r1 = r1.concat(r13)
            android.util.Log.e(r12, r1, r0)
        L_0x00c4:
            if (r11 == 0) goto L_0x00c9
            r11.HISPj7KHQ7(r15)
        L_0x00c9:
            if (r14 != 0) goto L_0x00ed
            if (r11 != 0) goto L_0x00ed
            if (r22 == 0) goto L_0x00d0
            goto L_0x00ed
        L_0x00d0:
            android.content.res.Resources$NotFoundException r0 = new android.content.res.Resources$NotFoundException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Font resource ID #0x"
            r1.<init>(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r17)
            r1.append(r2)
            java.lang.String r2 = " could not be retrieved."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x00ed:
            return r14
        L_0x00ee:
            android.content.res.Resources$NotFoundException r1 = new android.content.res.Resources$NotFoundException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "Resource \""
            r2.<init>(r4)
            java.lang.String r3 = r3.getResourceName(r10)
            r2.append(r3)
            java.lang.String r3 = "\" ("
            r2.append(r3)
            java.lang.String r3 = java.lang.Integer.toHexString(r17)
            r2.append(r3)
            java.lang.String r3 = ") is not a Font: "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000OOoO.C1447OooO0oO.eyd3OXAZgV(android.content.Context, int, android.util.TypedValue, int, oOOO0O0O.o000OOoO.OooO0Oo, boolean, boolean):android.graphics.Typeface");
    }
}
