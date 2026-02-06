package com.moloco.sdk.internal.services.bidtoken.providers;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wja3o2vx62 implements OooO00o {
    public final DxDJysLV5r HISPj7KHQ7;
    public HISPj7KHQ7 Wja3o2vx62 = HISPj7KHQ7();

    public Wja3o2vx62(DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "accessibilityInfoService");
        this.HISPj7KHQ7 = dxDJysLV5r;
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x005c */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0071 A[Catch:{ Exception -> 0x0086 }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x007c A[Catch:{ Exception -> 0x0086 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.moloco.sdk.internal.services.bidtoken.providers.HISPj7KHQ7 HISPj7KHQ7() {
        /*
            r10 = this;
            java.lang.String r0 = "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"
            java.lang.String r1 = "accessibility"
            com.moloco.sdk.internal.services.DxDJysLV5r r2 = r10.HISPj7KHQ7
            com.moloco.sdk.internal.services.bidtoken.providers.HISPj7KHQ7 r3 = new com.moloco.sdk.internal.services.bidtoken.providers.HISPj7KHQ7     // Catch:{ Exception -> 0x0086 }
            r2.getClass()     // Catch:{ Exception -> 0x0086 }
            r4 = 0
            android.content.Context r5 = r2.HISPj7KHQ7     // Catch:{ Exception -> 0x0020 }
            java.lang.String r6 = "captioning"
            java.lang.Object r5 = r5.getSystemService(r6)     // Catch:{ Exception -> 0x0020 }
            java.lang.String r6 = "null cannot be cast to non-null type android.view.accessibility.CaptioningManager"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r5, r6)     // Catch:{ Exception -> 0x0020 }
            android.view.accessibility.CaptioningManager r5 = (android.view.accessibility.CaptioningManager) r5     // Catch:{ Exception -> 0x0020 }
            boolean r5 = r5.isEnabled()     // Catch:{ Exception -> 0x0020 }
            goto L_0x0021
        L_0x0020:
            r5 = r4
        L_0x0021:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch:{ Exception -> 0x0086 }
            android.content.Context r6 = r2.HISPj7KHQ7     // Catch:{ Exception -> 0x0086 }
            java.lang.Object r7 = r6.getSystemService(r1)     // Catch:{ Exception -> 0x0086 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r7, r0)     // Catch:{ Exception -> 0x0086 }
            android.view.accessibility.AccessibilityManager r7 = (android.view.accessibility.AccessibilityManager) r7     // Catch:{ Exception -> 0x0086 }
            boolean r7 = r7.isEnabled()     // Catch:{ Exception -> 0x0086 }
            r8 = 1
            if (r7 == 0) goto L_0x0045
            android.content.ContentResolver r6 = r6.getContentResolver()     // Catch:{ Exception -> 0x0086 }
            java.lang.String r7 = "accessibility_large_pointer_icon"
            int r6 = android.provider.Settings.Secure.getInt(r6, r7, r4)     // Catch:{ Exception -> 0x0086 }
            if (r6 != r8) goto L_0x0045
            r6 = r8
            goto L_0x0046
        L_0x0045:
            r6 = r4
        L_0x0046:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch:{ Exception -> 0x0086 }
            r2.getClass()     // Catch:{ Exception -> 0x0086 }
            android.content.Context r7 = r2.HISPj7KHQ7     // Catch:{ SettingNotFoundException | SecurityException -> 0x005c }
            android.content.ContentResolver r7 = r7.getContentResolver()     // Catch:{ SettingNotFoundException | SecurityException -> 0x005c }
            java.lang.String r9 = "reduce_bright_colors_activated"
            int r7 = android.provider.Settings.Secure.getInt(r7, r9)     // Catch:{ SettingNotFoundException | SecurityException -> 0x005c }
            if (r7 != r8) goto L_0x005c
            r4 = r8
        L_0x005c:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch:{ Exception -> 0x0086 }
            android.content.Context r2 = r2.HISPj7KHQ7     // Catch:{ Exception -> 0x0086 }
            java.lang.Object r1 = r2.getSystemService(r1)     // Catch:{ Exception -> 0x0086 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r1, r0)     // Catch:{ Exception -> 0x0086 }
            android.view.accessibility.AccessibilityManager r1 = (android.view.accessibility.AccessibilityManager) r1     // Catch:{ Exception -> 0x0086 }
            boolean r0 = r1.isEnabled()     // Catch:{ Exception -> 0x0086 }
            if (r0 == 0) goto L_0x007c
            android.content.res.Resources r0 = r2.getResources()     // Catch:{ Exception -> 0x0086 }
            android.content.res.Configuration r0 = r0.getConfiguration()     // Catch:{ Exception -> 0x0086 }
            float r0 = r0.fontScale     // Catch:{ Exception -> 0x0086 }
            goto L_0x007e
        L_0x007c:
            r0 = 1065353216(0x3f800000, float:1.0)
        L_0x007e:
            java.lang.Float r0 = java.lang.Float.valueOf(r0)     // Catch:{ Exception -> 0x0086 }
            r3.<init>(r5, r6, r4, r0)     // Catch:{ Exception -> 0x0086 }
            return r3
        L_0x0086:
            r0 = move-exception
            r4 = r0
            com.moloco.sdk.internal.MolocoLogger r1 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r6 = 8
            r7 = 0
            java.lang.String r2 = "AcSignalProvider"
            java.lang.String r3 = "[CBT] ACS Error"
            r5 = 0
            com.moloco.sdk.internal.MolocoLogger.error$default(r1, r2, r3, r4, r5, r6, r7)
            com.moloco.sdk.internal.services.bidtoken.providers.HISPj7KHQ7 r0 = new com.moloco.sdk.internal.services.bidtoken.providers.HISPj7KHQ7
            r1 = 0
            r0.<init>(r1, r1, r1, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.bidtoken.providers.Wja3o2vx62.HISPj7KHQ7():com.moloco.sdk.internal.services.bidtoken.providers.HISPj7KHQ7");
    }

    public final void a() {
        this.Wja3o2vx62 = HISPj7KHQ7();
    }

    public final boolean b() {
        HISPj7KHQ7 HISPj7KHQ72 = HISPj7KHQ7();
        boolean z = !HISPj7KHQ72.equals(this.Wja3o2vx62);
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "AcSignalProvider", "[CBT] needsRefresh: " + z + ", with current: " + HISPj7KHQ72 + ", cached: " + this.Wja3o2vx62, false, 4, (Object) null);
        return z;
    }

    public final String c() {
        return "AcSignalProvider";
    }
}
