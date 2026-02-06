package oOOO0O0O.o0OOOOOO;

import android.content.Context;
import android.content.SharedPreferences;

public final class Wja3o2vx62 implements SharedPreferences.OnSharedPreferenceChangeListener {
    public HISPj7KHQ7 DxDJysLV5r;
    public final Object HISPj7KHQ7 = new Object();
    public final Context Wja3o2vx62;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62 eyd3OXAZgV;

    public Wja3o2vx62(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62 wja3o2vx62) {
        this.Wja3o2vx62 = context;
        this.eyd3OXAZgV = wja3o2vx62;
        this.DxDJysLV5r = null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0043, code lost:
        r1 = ((oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7) r4.eyd3OXAZgV.R7N8DF4OVS).OooOOOo().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0055, code lost:
        if (r1.hasNext() == false) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0057, code lost:
        ((com.five_corp.ad.internal.hub.global.e) r1.next()).a(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0061, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7() {
        /*
            r4 = this;
            android.content.Context r0 = r4.Wja3o2vx62
            android.content.SharedPreferences r0 = oOOO0O0O.o00OOoo.C2331OooO0OO.HISPj7KHQ7(r0)
            java.lang.String r1 = "IABTCF_TCString"
            boolean r1 = r0.contains(r1)
            r2 = 0
            if (r1 == 0) goto L_0x0018
            java.lang.String r1 = "IABTCF_TCString"
            java.lang.String r3 = ""
            java.lang.String r1 = r0.getString(r1, r3)
            goto L_0x0019
        L_0x0018:
            r1 = r2
        L_0x0019:
            java.lang.String r3 = "IABTCF_gdprApplies"
            boolean r3 = r0.contains(r3)
            if (r3 == 0) goto L_0x002c
            java.lang.String r2 = "IABTCF_gdprApplies"
            r3 = 0
            int r0 = r0.getInt(r2, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L_0x002c:
            oOOO0O0O.o0OOOOOO.HISPj7KHQ7 r0 = new oOOO0O0O.o0OOOOOO.HISPj7KHQ7
            r0.<init>(r1, r2)
            java.lang.Object r1 = r4.HISPj7KHQ7
            monitor-enter(r1)
            oOOO0O0O.o0OOOOOO.HISPj7KHQ7 r2 = r4.DxDJysLV5r     // Catch:{ all -> 0x003e }
            boolean r2 = r0.equals(r2)     // Catch:{ all -> 0x003e }
            if (r2 == 0) goto L_0x0040
            monitor-exit(r1)     // Catch:{ all -> 0x003e }
            return
        L_0x003e:
            r0 = move-exception
            goto L_0x0062
        L_0x0040:
            r4.DxDJysLV5r = r0     // Catch:{ all -> 0x003e }
            monitor-exit(r1)     // Catch:{ all -> 0x003e }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62 r1 = r4.eyd3OXAZgV
            java.lang.Object r1 = r1.R7N8DF4OVS
            oOOO0O0O.o0OOOOOo.HISPj7KHQ7 r1 = (oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7) r1
            java.util.ArrayList r1 = r1.OooOOOo()
            java.util.Iterator r1 = r1.iterator()
        L_0x0051:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0061
            java.lang.Object r2 = r1.next()
            com.five_corp.ad.internal.hub.global.e r2 = (com.five_corp.ad.internal.hub.global.e) r2
            r2.a(r0)
            goto L_0x0051
        L_0x0061:
            return
        L_0x0062:
            monitor-exit(r1)     // Catch:{ all -> 0x003e }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOOOOO.Wja3o2vx62.HISPj7KHQ7():void");
    }

    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str == null || "IABTCF_TCString".equals(str) || "IABTCF_gdprApplies".equals(str)) {
            HISPj7KHQ7();
        }
    }
}
