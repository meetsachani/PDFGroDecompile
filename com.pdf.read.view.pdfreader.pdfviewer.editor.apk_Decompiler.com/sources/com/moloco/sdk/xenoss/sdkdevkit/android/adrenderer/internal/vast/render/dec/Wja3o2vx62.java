package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec;

import android.os.Handler;
import android.os.HandlerThread;
import com.five_corp.ad.internal.hub.global.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6940OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o0O00Ooo.C3711cWbN6pumKk;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OO0o0.C3974DxDJysLV5r;
import oOOO0O0O.o0OO0o0.C3979cWbN6pumKk;
import oOOO0O0O.o0OO0o00.C3983OooO0oO;
import oOOO0O0O.o0OO0o00.DxDJysLV5r;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OO0o0o.C3993Wja3o2vx62;
import oOOO0O0O.o0OO0oo0.C3998HISPj7KHQ7;
import oOOO0O0O.o0OO0oo0.C4000eyd3OXAZgV;
import oOOO0O0O.o0OO0oo0.R7N8DF4OVS;
import oOOO0O0O.o0OO0ooO.C4001BsUTWEAMAI;
import oOOO0O0O.o0OO0ooO.C4006eyd3OXAZgV;
import oOOO0O0O.o0OO0ooo.C4007BsUTWEAMAI;
import oOOO0O0O.o0OO0ooo.C4008DxDJysLV5r;
import oOOO0O0O.o0OOO0O.C4015HISPj7KHQ7;
import oOOO0O0O.o0OOO0O0.BsUTWEAMAI;
import oOOO0O0O.o0OOOO.C4019HISPj7KHQ7;
import oOOO0O0O.o0OOOO.C4020Wja3o2vx62;
import oOOO0O0O.o0OOOOOO.HISPj7KHQ7;
import oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wja3o2vx62 {
    public final Object BsUTWEAMAI;
    public Object DxDJysLV5r;
    public final Object HISPj7KHQ7;
    public Object R7N8DF4OVS;
    public Object Wja3o2vx62;
    public Object eyd3OXAZgV;

    public Wja3o2vx62() {
        this.HISPj7KHQ7 = new C4022HISPj7KHQ7(0);
        this.Wja3o2vx62 = new C4022HISPj7KHQ7(0);
        this.eyd3OXAZgV = new C4022HISPj7KHQ7(0);
        this.DxDJysLV5r = new C4022HISPj7KHQ7(0);
        this.BsUTWEAMAI = new C4022HISPj7KHQ7(0);
        this.R7N8DF4OVS = new C4022HISPj7KHQ7(0);
        new R7N8DF4OVS();
    }

    public void BsUTWEAMAI(HashSet hashSet) {
        HashSet hashSet2 = new HashSet();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            Pattern pattern = C4020Wja3o2vx62.Wja3o2vx62;
            hashSet2.add(eyd3OXAZgV.eyd3OXAZgV(((C3979cWbN6pumKk) it2.next()).HISPj7KHQ7));
        }
        synchronized (this.BsUTWEAMAI) {
            Iterator it3 = ((HashMap) this.R7N8DF4OVS).entrySet().iterator();
            while (it3.hasNext()) {
                Map.Entry entry = (Map.Entry) it3.next();
                if (!hashSet2.contains(entry.getKey())) {
                    C4007BsUTWEAMAI bsUTWEAMAI = (C4007BsUTWEAMAI) entry.getValue();
                    synchronized (bsUTWEAMAI.HISPj7KHQ7) {
                        try {
                            if (!bsUTWEAMAI.BsUTWEAMAI) {
                                bsUTWEAMAI.BsUTWEAMAI = true;
                                bsUTWEAMAI.Wja3o2vx62.post(new C4008DxDJysLV5r(bsUTWEAMAI, 2));
                            }
                        } catch (Throwable th) {
                            while (true) {
                                throw th;
                            }
                        }
                    }
                    it3.remove();
                }
            }
        }
    }

    public void DxDJysLV5r(String str) {
        Iterator it2 = ((C4022HISPj7KHQ7) this.DxDJysLV5r).OooOOOo().iterator();
        while (it2.hasNext()) {
            C3983OooO0oO oooO0oO = (C3983OooO0oO) ((c) it2.next());
            oooO0oO.DxDJysLV5r.OooO0o0(new C4001BsUTWEAMAI(str, oooO0oO.Wja3o2vx62));
        }
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [oOOO0O0O.o0OOOOOo.eyd3OXAZgV, oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.o0OOOOOo.eyd3OXAZgV, oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r6v8, types: [oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r6v14, types: [oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r7v6, types: [oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r7v8, types: [oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r7v10, types: [oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r7v11 */
    /* JADX WARNING: type inference failed for: r7v13, types: [oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r6v20, types: [oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public oOOO0O0O.o0OOOOOo.eyd3OXAZgV HISPj7KHQ7() {
        /*
            r10 = this;
            java.lang.String r0 = "Data directory path: "
            java.lang.Object r1 = r10.HISPj7KHQ7
            oOOO0O0O.o0OO.SJowARcXwM r1 = (oOOO0O0O.o0OO.SJowARcXwM) r1
            java.lang.Object r2 = r1.o0000OO
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r2 = (com.moloco.sdk.acm.eventprocessing.Wja3o2vx62) r2
            java.lang.Object r2 = r2.o0000OO
            java.io.File r2 = (java.io.File) r2
            r3 = 1
            r4 = 0
            r5 = 0
            boolean r6 = r2.exists()     // Catch:{ SecurityException -> 0x001e }
            if (r6 == 0) goto L_0x0021
            oOOO0O0O.o0OOOOOo.eyd3OXAZgV r6 = new oOOO0O0O.o0OOOOOo.eyd3OXAZgV     // Catch:{ SecurityException -> 0x001e }
            r6.<init>(r3, r5, r5)     // Catch:{ SecurityException -> 0x001e }
            goto L_0x00d1
        L_0x001e:
            r6 = move-exception
            goto L_0x00b5
        L_0x0021:
            boolean r6 = r2.mkdirs()     // Catch:{ SecurityException -> 0x001e }
            if (r6 != 0) goto L_0x0046
            oOOO0O0O.o0OO0o00.cWbN6pumKk r6 = new oOOO0O0O.o0OO0o00.cWbN6pumKk     // Catch:{ SecurityException -> 0x001e }
            com.five_corp.ad.internal.n r7 = com.five_corp.ad.internal.n.FIVE_DIRECTORY_INITIALIZE_MKDIRS_FAILED     // Catch:{ SecurityException -> 0x001e }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ SecurityException -> 0x001e }
            r8.<init>(r0)     // Catch:{ SecurityException -> 0x001e }
            java.lang.String r9 = r2.getAbsolutePath()     // Catch:{ SecurityException -> 0x001e }
            r8.append(r9)     // Catch:{ SecurityException -> 0x001e }
            java.lang.String r8 = r8.toString()     // Catch:{ SecurityException -> 0x001e }
            r6.<init>(r7, r8, r5)     // Catch:{ SecurityException -> 0x001e }
            oOOO0O0O.o0OOOOOo.eyd3OXAZgV r7 = new oOOO0O0O.o0OOOOOo.eyd3OXAZgV     // Catch:{ SecurityException -> 0x001e }
            r7.<init>(r4, r6, r5)     // Catch:{ SecurityException -> 0x001e }
        L_0x0043:
            r6 = r7
            goto L_0x00d1
        L_0x0046:
            boolean r6 = r2.setReadable(r3, r4)     // Catch:{ SecurityException -> 0x001e }
            if (r6 != 0) goto L_0x0069
            oOOO0O0O.o0OO0o00.cWbN6pumKk r6 = new oOOO0O0O.o0OO0o00.cWbN6pumKk     // Catch:{ SecurityException -> 0x001e }
            com.five_corp.ad.internal.n r7 = com.five_corp.ad.internal.n.FIVE_DIRECTORY_INITIALIZE_SET_READABLE_FAILED     // Catch:{ SecurityException -> 0x001e }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ SecurityException -> 0x001e }
            r8.<init>(r0)     // Catch:{ SecurityException -> 0x001e }
            java.lang.String r9 = r2.getAbsolutePath()     // Catch:{ SecurityException -> 0x001e }
            r8.append(r9)     // Catch:{ SecurityException -> 0x001e }
            java.lang.String r8 = r8.toString()     // Catch:{ SecurityException -> 0x001e }
            r6.<init>(r7, r8, r5)     // Catch:{ SecurityException -> 0x001e }
            oOOO0O0O.o0OOOOOo.eyd3OXAZgV r7 = new oOOO0O0O.o0OOOOOo.eyd3OXAZgV     // Catch:{ SecurityException -> 0x001e }
            r7.<init>(r4, r6, r5)     // Catch:{ SecurityException -> 0x001e }
            goto L_0x0043
        L_0x0069:
            boolean r6 = r2.setWritable(r3, r4)     // Catch:{ SecurityException -> 0x001e }
            if (r6 != 0) goto L_0x008c
            oOOO0O0O.o0OO0o00.cWbN6pumKk r6 = new oOOO0O0O.o0OO0o00.cWbN6pumKk     // Catch:{ SecurityException -> 0x001e }
            com.five_corp.ad.internal.n r7 = com.five_corp.ad.internal.n.FIVE_DIRECTORY_INITIALIZE_SET_WRITABLE_FAILED     // Catch:{ SecurityException -> 0x001e }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ SecurityException -> 0x001e }
            r8.<init>(r0)     // Catch:{ SecurityException -> 0x001e }
            java.lang.String r9 = r2.getAbsolutePath()     // Catch:{ SecurityException -> 0x001e }
            r8.append(r9)     // Catch:{ SecurityException -> 0x001e }
            java.lang.String r8 = r8.toString()     // Catch:{ SecurityException -> 0x001e }
            r6.<init>(r7, r8, r5)     // Catch:{ SecurityException -> 0x001e }
            oOOO0O0O.o0OOOOOo.eyd3OXAZgV r7 = new oOOO0O0O.o0OOOOOo.eyd3OXAZgV     // Catch:{ SecurityException -> 0x001e }
            r7.<init>(r4, r6, r5)     // Catch:{ SecurityException -> 0x001e }
            goto L_0x0043
        L_0x008c:
            boolean r6 = r2.setExecutable(r3, r4)     // Catch:{ SecurityException -> 0x001e }
            if (r6 != 0) goto L_0x00af
            oOOO0O0O.o0OO0o00.cWbN6pumKk r6 = new oOOO0O0O.o0OO0o00.cWbN6pumKk     // Catch:{ SecurityException -> 0x001e }
            com.five_corp.ad.internal.n r7 = com.five_corp.ad.internal.n.FIVE_DIRECTORY_INITIALIZE_SET_EXECUTABLE_FAILED     // Catch:{ SecurityException -> 0x001e }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ SecurityException -> 0x001e }
            r8.<init>(r0)     // Catch:{ SecurityException -> 0x001e }
            java.lang.String r9 = r2.getAbsolutePath()     // Catch:{ SecurityException -> 0x001e }
            r8.append(r9)     // Catch:{ SecurityException -> 0x001e }
            java.lang.String r8 = r8.toString()     // Catch:{ SecurityException -> 0x001e }
            r6.<init>(r7, r8, r5)     // Catch:{ SecurityException -> 0x001e }
            oOOO0O0O.o0OOOOOo.eyd3OXAZgV r7 = new oOOO0O0O.o0OOOOOo.eyd3OXAZgV     // Catch:{ SecurityException -> 0x001e }
            r7.<init>(r4, r6, r5)     // Catch:{ SecurityException -> 0x001e }
            goto L_0x0043
        L_0x00af:
            oOOO0O0O.o0OOOOOo.eyd3OXAZgV r6 = new oOOO0O0O.o0OOOOOo.eyd3OXAZgV     // Catch:{ SecurityException -> 0x001e }
            r6.<init>(r3, r5, r5)     // Catch:{ SecurityException -> 0x001e }
            goto L_0x00d1
        L_0x00b5:
            oOOO0O0O.o0OO0o00.cWbN6pumKk r7 = new oOOO0O0O.o0OO0o00.cWbN6pumKk
            com.five_corp.ad.internal.n r8 = com.five_corp.ad.internal.n.FIVE_DIRECTORY_INITIALIZE_SECURITY_EXCEPTION
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r0)
            java.lang.String r2 = r2.getAbsolutePath()
            r9.append(r2)
            java.lang.String r2 = r9.toString()
            r7.<init>(r8, r2, r6)
            oOOO0O0O.o0OOOOOo.eyd3OXAZgV r6 = new oOOO0O0O.o0OOOOOo.eyd3OXAZgV
            r6.<init>(r4, r7, r5)
        L_0x00d1:
            boolean r2 = r6.o0000OO0
            if (r2 != 0) goto L_0x00d6
            return r6
        L_0x00d6:
            java.lang.Object r2 = r1.o0000OO
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r2 = (com.moloco.sdk.acm.eventprocessing.Wja3o2vx62) r2
            r2.getClass()
            java.lang.Object r2 = r2.o0000OO
            java.io.File r2 = (java.io.File) r2
            java.io.File[] r0 = r2.listFiles()     // Catch:{ SecurityException -> 0x0100 }
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r6 = r0.length
            r7 = r4
        L_0x00ec:
            if (r7 >= r6) goto L_0x00fa
            r8 = r0[r7]
            java.lang.String r8 = r8.getName()
            r2.add(r8)
            int r7 = r7 + 1
            goto L_0x00ec
        L_0x00fa:
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r0 = new oOOO0O0O.o0OOOOOo.Wja3o2vx62
            r0.<init>(r3, r5, r2)
            goto L_0x011d
        L_0x0100:
            r6 = move-exception
            oOOO0O0O.o0OO0o00.cWbN6pumKk r7 = new oOOO0O0O.o0OO0o00.cWbN6pumKk
            com.five_corp.ad.internal.n r8 = com.five_corp.ad.internal.n.FIVE_DIRECTORY_FILE_LIST_FILES_EXCEPTION
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r0)
            java.lang.String r0 = r2.getAbsolutePath()
            r9.append(r0)
            java.lang.String r0 = r9.toString()
            r7.<init>(r8, r0, r6)
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r0 = new oOOO0O0O.o0OOOOOo.Wja3o2vx62
            r0.<init>(r4, r7, r5)
        L_0x011d:
            boolean r2 = r0.o0000OO0
            if (r2 != 0) goto L_0x012b
            oOOO0O0O.o0OOOOOo.eyd3OXAZgV r1 = new oOOO0O0O.o0OOOOOo.eyd3OXAZgV
            java.lang.Object r0 = r0.o0000OO
            oOOO0O0O.o0OO0o00.cWbN6pumKk r0 = (oOOO0O0O.o0OO0o00.cWbN6pumKk) r0
            r1.<init>(r4, r0, r5)
            return r1
        L_0x012b:
            java.lang.Object r0 = r0.o0000OOO
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0133:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0160
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r4 = r1.o0000OO
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r4 = (com.moloco.sdk.acm.eventprocessing.Wja3o2vx62) r4
            oOOO0O0O.o0OOOOOo.eyd3OXAZgV r2 = r4.OooO0OO(r2)
            boolean r4 = r2.o0000OO0
            if (r4 != 0) goto L_0x0133
            java.lang.Object r2 = r2.o0000OO
            oOOO0O0O.o0OO0o00.cWbN6pumKk r2 = (oOOO0O0O.o0OO0o00.cWbN6pumKk) r2
            java.lang.String r2 = r2.HISPj7KHQ7()
            r4 = 5
            java.lang.Object r6 = r10.DxDJysLV5r
            oOOO0O0O.o0OO.SJowARcXwM r6 = (oOOO0O0O.o0OO.SJowARcXwM) r6
            java.lang.Object r6 = r6.o0000OO
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62 r6 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62) r6
            oOOO0O0O.o0OO0Ooo.C3968OooO0oO.Wja3o2vx62(r4, r5, r2, r6)
            goto L_0x0133
        L_0x0160:
            oOOO0O0O.o0OOOOOo.eyd3OXAZgV r0 = new oOOO0O0O.o0OOOOOo.eyd3OXAZgV
            r0.<init>(r3, r5, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62.HISPj7KHQ7():oOOO0O0O.o0OOOOOo.eyd3OXAZgV");
    }

    public void OooO00o(C4000eyd3OXAZgV eyd3oxazgv) {
        Iterator it2 = ((C4022HISPj7KHQ7) this.DxDJysLV5r).OooOOOo().iterator();
        while (it2.hasNext()) {
            C3983OooO0oO oooO0oO = (C3983OooO0oO) ((c) it2.next());
            synchronized (oooO0oO.R7N8DF4OVS) {
                try {
                    HISPj7KHQ7 hISPj7KHQ7 = oooO0oO.SJowARcXwM;
                    if (hISPj7KHQ7 == null || !hISPj7KHQ7.HISPj7KHQ7()) {
                        if (!oooO0oO.cWbN6pumKk.contains(Integer.valueOf(eyd3oxazgv.DxDJysLV5r.HISPj7KHQ7.a))) {
                            oooO0oO.eyd3OXAZgV.OooO0o0(new C4006eyd3OXAZgV(eyd3oxazgv, oooO0oO.HISPj7KHQ7, oooO0oO.Wja3o2vx62));
                        }
                    }
                } finally {
                    while (true) {
                    }
                }
            }
        }
    }

    public void OooO0O0() {
        oOOO0O0O.o0OOO0OO.HISPj7KHQ7 hISPj7KHQ7 = (oOOO0O0O.o0OOO0OO.HISPj7KHQ7) this.R7N8DF4OVS;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.DxDJysLV5r();
            this.R7N8DF4OVS = null;
        }
        HandlerThread handlerThread = (HandlerThread) this.eyd3OXAZgV;
        if (handlerThread != null) {
            handlerThread.quit();
            this.eyd3OXAZgV = null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0096  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public oOOO0O0O.o0OO0ooo.C4007BsUTWEAMAI OyIbF7L6XB(oOOO0O0O.o0OO0o0.C3979cWbN6pumKk r9) {
        /*
            r8 = this;
            r0 = 1
            java.util.regex.Pattern r1 = oOOO0O0O.o0OOOO.C4020Wja3o2vx62.Wja3o2vx62
            java.lang.String r1 = r9.HISPj7KHQ7
            java.lang.String r1 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.eyd3OXAZgV(r1)
            java.lang.Object r2 = r8.R7N8DF4OVS
            java.util.HashMap r2 = (java.util.HashMap) r2
            java.lang.Object r3 = r2.get(r1)
            oOOO0O0O.o0OO0ooo.BsUTWEAMAI r3 = (oOOO0O0O.o0OO0ooo.C4007BsUTWEAMAI) r3
            if (r3 != 0) goto L_0x00ab
            java.lang.Object r3 = r8.Wja3o2vx62
            oOOO0O0O.o0OOOO.Wja3o2vx62 r3 = (oOOO0O0O.o0OOOO.C4020Wja3o2vx62) r3
            java.util.Random r3 = r3.HISPj7KHQ7
            r4 = 1073741824(0x40000000, float:2.0)
            int r3 = r3.nextInt(r4)
            java.lang.String r9 = r9.HISPj7KHQ7
            java.lang.String r4 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.eyd3OXAZgV(r9)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r5 = "%08X"
            java.lang.String r3 = java.lang.String.format(r5, r3)
            java.util.regex.Pattern r5 = oOOO0O0O.o0OOOO.C4020Wja3o2vx62.Wja3o2vx62
            java.util.regex.Matcher r9 = r5.matcher(r9)
            boolean r5 = r9.find()
            if (r5 != 0) goto L_0x0044
            java.lang.String r9 = ""
            goto L_0x0048
        L_0x0044:
            java.lang.String r9 = r9.group(r0)
        L_0x0048:
            java.lang.String r5 = "res6="
            java.lang.String r6 = "="
            java.lang.String r9 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO00o(r5, r4, r6, r3, r9)
            java.lang.Object r3 = r8.HISPj7KHQ7
            oOOO0O0O.o0OO.SJowARcXwM r3 = (oOOO0O0O.o0OO.SJowARcXwM) r3
            java.lang.Object r3 = r3.o0000OO
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r3 = (com.moloco.sdk.acm.eventprocessing.Wja3o2vx62) r3
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r4 = new com.moloco.sdk.internal.publisher.R7N8DF4OVS
            java.lang.Object r5 = r3.o0000OOO
            oOOO0O0O.o0OO.SJowARcXwM r5 = (oOOO0O0O.o0OO.SJowARcXwM) r5
            r6 = 7
            r4.<init>((java.lang.Object) r3, (int) r6, (java.lang.Object) r9, (java.lang.Object) r5)
            java.lang.Object r9 = r8.eyd3OXAZgV
            oOOO0O0O.o0OO0o0.DxDJysLV5r r9 = (oOOO0O0O.o0OO0o0.C3974DxDJysLV5r) r9
            int r3 = r9.HISPj7KHQ7
            java.util.ArrayList r5 = r9.Wja3o2vx62
            int r6 = r5.size()
            r7 = 0
            if (r3 >= r6) goto L_0x0083
            int r3 = r9.HISPj7KHQ7
            java.lang.Object r3 = r5.get(r3)
            android.os.HandlerThread r3 = (android.os.HandlerThread) r3
            int r5 = r9.HISPj7KHQ7
            int r5 = r5 + r0
            r9.HISPj7KHQ7 = r5
        L_0x007e:
            android.os.Looper r9 = r3.getLooper()
            goto L_0x0094
        L_0x0083:
            boolean r3 = r5.isEmpty()
            if (r3 != 0) goto L_0x0093
            r3 = 0
            java.lang.Object r3 = r5.get(r3)
            android.os.HandlerThread r3 = (android.os.HandlerThread) r3
            r9.HISPj7KHQ7 = r0
            goto L_0x007e
        L_0x0093:
            r9 = r7
        L_0x0094:
            if (r9 == 0) goto L_0x009b
            android.os.Handler r7 = new android.os.Handler
            r7.<init>(r9)
        L_0x009b:
            oOOO0O0O.o0OOO0O0.Wja3o2vx62 r9 = new oOOO0O0O.o0OOO0O0.Wja3o2vx62
            r9.<init>(r4, r0)
            r7.post(r9)
            oOOO0O0O.o0OO0ooo.BsUTWEAMAI r3 = new oOOO0O0O.o0OO0ooo.BsUTWEAMAI
            r3.<init>(r7, r4)
            r2.put(r1, r3)
        L_0x00ab:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62.OyIbF7L6XB(oOOO0O0O.o0OO0o0.cWbN6pumKk):oOOO0O0O.o0OO0ooo.BsUTWEAMAI");
    }

    public void R7N8DF4OVS(cWbN6pumKk cwbn6pumkk) {
        C4019HISPj7KHQ7 hISPj7KHQ7;
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) this.Wja3o2vx62;
        synchronized (bsUTWEAMAI.R7N8DF4OVS) {
            bsUTWEAMAI.cWbN6pumKk = null;
            hISPj7KHQ7 = bsUTWEAMAI.SJowARcXwM;
            bsUTWEAMAI.SJowARcXwM = null;
        }
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.DxDJysLV5r.post(new oOOO0O0O.o0OOO0O0.Wja3o2vx62(hISPj7KHQ7, 2));
        }
        bsUTWEAMAI.eyd3OXAZgV(cwbn6pumkk);
        OooO0O0();
    }

    public void SJowARcXwM() {
        ((Handler) this.DxDJysLV5r).postAtFrontOfQueue(new C4015HISPj7KHQ7(this, 0));
    }

    public void Wja3o2vx62(int i) {
        Iterator it2 = ((C4022HISPj7KHQ7) this.HISPj7KHQ7).OooOOOo().iterator();
        while (it2.hasNext()) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) it2.next();
            synchronized (dxDJysLV5r.cWbN6pumKk) {
                try {
                    if (!dxDJysLV5r.SJowARcXwM) {
                        dxDJysLV5r.SJowARcXwM = true;
                        dxDJysLV5r.eyd3OXAZgV.OooO0o0(new oOOO0O0O.o0OO0o00.eyd3OXAZgV(dxDJysLV5r.HISPj7KHQ7, dxDJysLV5r.Wja3o2vx62, dxDJysLV5r.DxDJysLV5r, dxDJysLV5r.BsUTWEAMAI, dxDJysLV5r.R7N8DF4OVS, i, dxDJysLV5r));
                    }
                } finally {
                    while (true) {
                    }
                }
            }
        }
    }

    public void cWbN6pumKk(C3998HISPj7KHQ7 hISPj7KHQ7) {
        Iterator it2 = ((C4022HISPj7KHQ7) this.DxDJysLV5r).OooOOOo().iterator();
        while (it2.hasNext()) {
            C3983OooO0oO oooO0oO = (C3983OooO0oO) ((c) it2.next());
            synchronized (oooO0oO.R7N8DF4OVS) {
                try {
                    HISPj7KHQ7 hISPj7KHQ72 = oooO0oO.SJowARcXwM;
                    if (hISPj7KHQ72 == null || !hISPj7KHQ72.HISPj7KHQ7()) {
                        oooO0oO.eyd3OXAZgV.OooO0o0(new C4006eyd3OXAZgV(hISPj7KHQ7, oooO0oO.HISPj7KHQ7, oooO0oO.Wja3o2vx62));
                    }
                } finally {
                    while (true) {
                    }
                }
            }
        }
    }

    public void eyd3OXAZgV(OyIbF7L6XB oyIbF7L6XB) {
        Iterator it2 = ((C4022HISPj7KHQ7) this.DxDJysLV5r).OooOOOo().iterator();
        while (it2.hasNext()) {
            C3983OooO0oO oooO0oO = (C3983OooO0oO) ((c) it2.next());
            synchronized (oooO0oO.R7N8DF4OVS) {
                try {
                    HISPj7KHQ7 hISPj7KHQ7 = oooO0oO.SJowARcXwM;
                    if (hISPj7KHQ7 == null || !hISPj7KHQ7.HISPj7KHQ7()) {
                        oooO0oO.eyd3OXAZgV.OooO0o0(new C4006eyd3OXAZgV(oyIbF7L6XB, oooO0oO.HISPj7KHQ7, oooO0oO.Wja3o2vx62));
                    }
                } finally {
                    while (true) {
                    }
                }
            }
        }
    }

    public /* synthetic */ Wja3o2vx62(Object obj, Object obj2, Object obj3, String str, Object obj4, Object obj5) {
        this.HISPj7KHQ7 = obj;
        this.Wja3o2vx62 = obj2;
        this.eyd3OXAZgV = obj3;
        this.DxDJysLV5r = str;
        this.BsUTWEAMAI = obj4;
        this.R7N8DF4OVS = obj5;
    }

    public Wja3o2vx62(SJowARcXwM sJowARcXwM, C4020Wja3o2vx62 wja3o2vx62, C3974DxDJysLV5r dxDJysLV5r, SJowARcXwM sJowARcXwM2) {
        this.BsUTWEAMAI = new Object();
        this.R7N8DF4OVS = new HashMap();
        this.HISPj7KHQ7 = sJowARcXwM;
        this.Wja3o2vx62 = wja3o2vx62;
        this.eyd3OXAZgV = dxDJysLV5r;
        this.DxDJysLV5r = sJowARcXwM2;
    }

    public Wja3o2vx62(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB oyIbF7L6XB, List list, List list2, List list3) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.SJowARcXwM sJowARcXwM = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.SJowARcXwM();
        C6940OooO0oo HISPj7KHQ72 = OooO.HISPj7KHQ7();
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "customUserEventBuilderService");
        C8255OooO0o0.OooOOO0(HISPj7KHQ72, "vastTracker");
        this.HISPj7KHQ7 = oyIbF7L6XB;
        this.Wja3o2vx62 = list;
        this.eyd3OXAZgV = list2;
        this.DxDJysLV5r = list3;
        this.BsUTWEAMAI = sJowARcXwM;
        this.R7N8DF4OVS = HISPj7KHQ72;
    }

    public Wja3o2vx62(C3979cWbN6pumKk cwbn6pumkk, BsUTWEAMAI bsUTWEAMAI, C3711cWbN6pumKk cwbn6pumkk2) {
        this.HISPj7KHQ7 = cwbn6pumkk;
        this.Wja3o2vx62 = bsUTWEAMAI;
        this.BsUTWEAMAI = cwbn6pumkk2;
        HandlerThread handlerThread = new HandlerThread("HttpDownloadClient for " + cwbn6pumkk.HISPj7KHQ7);
        this.eyd3OXAZgV = handlerThread;
        handlerThread.start();
        this.DxDJysLV5r = new Handler(((HandlerThread) this.eyd3OXAZgV).getLooper());
    }

    public Wja3o2vx62(oOOO0O0O.o0OO0oO0.eyd3OXAZgV eyd3oxazgv) {
        this.HISPj7KHQ7 = Boolean.valueOf(eyd3oxazgv.Wja3o2vx62);
        this.Wja3o2vx62 = eyd3oxazgv.eyd3OXAZgV;
        C3993Wja3o2vx62 wja3o2vx62 = eyd3oxazgv.BsUTWEAMAI;
        this.eyd3OXAZgV = wja3o2vx62;
        C3993Wja3o2vx62 wja3o2vx622 = eyd3oxazgv.cWbN6pumKk;
        this.DxDJysLV5r = wja3o2vx622 != null ? wja3o2vx622 : wja3o2vx62;
        C3979cWbN6pumKk cwbn6pumkk = eyd3oxazgv.DxDJysLV5r;
        this.BsUTWEAMAI = cwbn6pumkk;
        C3979cWbN6pumKk cwbn6pumkk2 = eyd3oxazgv.R7N8DF4OVS;
        this.R7N8DF4OVS = cwbn6pumkk2 != null ? cwbn6pumkk2 : cwbn6pumkk;
    }

    public Wja3o2vx62(oOOO0O0O.o0OO0oO0.DxDJysLV5r dxDJysLV5r) {
        this.HISPj7KHQ7 = Boolean.valueOf(dxDJysLV5r.HISPj7KHQ7);
        this.Wja3o2vx62 = dxDJysLV5r.eyd3OXAZgV;
        C3993Wja3o2vx62 wja3o2vx62 = dxDJysLV5r.BsUTWEAMAI;
        this.eyd3OXAZgV = wja3o2vx62;
        C3993Wja3o2vx62 wja3o2vx622 = dxDJysLV5r.cWbN6pumKk;
        this.DxDJysLV5r = wja3o2vx622 != null ? wja3o2vx622 : wja3o2vx62;
        C3979cWbN6pumKk cwbn6pumkk = dxDJysLV5r.DxDJysLV5r;
        this.BsUTWEAMAI = cwbn6pumkk;
        C3979cWbN6pumKk cwbn6pumkk2 = dxDJysLV5r.R7N8DF4OVS;
        this.R7N8DF4OVS = cwbn6pumkk2 != null ? cwbn6pumkk2 : cwbn6pumkk;
    }
}
