package com.inmobi.media;

import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.dc;
import com.ironsource.ko;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.a6  reason: case insensitive filesystem */
public final class C5736a6 extends C5904l9 {
    public final AdQualityResult y;
    public final AdConfig.AdQualityConfig z;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5736a6(AdQualityResult adQualityResult, Kc kc, AdConfig.AdQualityConfig adQualityConfig) {
        super(ko.f4878b, adQualityResult.getBeaconUrl(), kc, false, (C5810f5) null, dc.L, 64);
        C8255OooO0o0.OooOOO0(adQualityResult, "result");
        C8255OooO0o0.OooOOO0(kc, "uidMap");
        C8255OooO0o0.OooOOO0(adQualityConfig, "config");
        this.y = adQualityResult;
        this.z = adQualityConfig;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x007a A[Catch:{ JSONException -> 0x0091 }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00bb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f() {
        /*
            r6 = this;
            java.lang.String r0 = "preparing beacon request"
            java.lang.String r1 = "JsonBeaconRequest"
            android.util.Log.i(r1, r0)
            r0 = 0
            r6.t = r0
            r6.u = r0
            r6.x = r0
            r6.v = r0
            super.f()
            java.lang.String r2 = "getScreenshot"
            android.util.Log.i(r1, r2)
            com.inmobi.adquality.models.AdQualityResult r2 = r6.y
            java.lang.String r2 = r2.getImageLocation()
            int r2 = r2.length()
            if (r2 <= 0) goto L_0x0064
            java.lang.String r2 = "screen shot image found in DB"
            android.util.Log.i(r1, r2)
            com.inmobi.adquality.models.AdQualityResult r2 = r6.y     // Catch:{ FileNotFoundException -> 0x0042 }
            java.lang.String r2 = r2.getImageLocation()     // Catch:{ FileNotFoundException -> 0x0042 }
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeFile(r2)     // Catch:{ FileNotFoundException -> 0x0042 }
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream     // Catch:{ FileNotFoundException -> 0x0042 }
            r3.<init>()     // Catch:{ FileNotFoundException -> 0x0042 }
            if (r2 == 0) goto L_0x0044
            android.graphics.Bitmap$CompressFormat r4 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch:{ FileNotFoundException -> 0x0042 }
            r5 = 100
            r2.compress(r4, r5, r3)     // Catch:{ FileNotFoundException -> 0x0042 }
            goto L_0x0044
        L_0x0042:
            r0 = move-exception
            goto L_0x005f
        L_0x0044:
            byte[] r2 = r3.toByteArray()     // Catch:{ FileNotFoundException -> 0x0042 }
            java.lang.String r3 = "toByteArray(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)     // Catch:{ FileNotFoundException -> 0x0042 }
            int r3 = r2.length     // Catch:{ FileNotFoundException -> 0x0042 }
            if (r3 != 0) goto L_0x0051
            goto L_0x0069
        L_0x0051:
            org.json.JSONObject r3 = r6.l     // Catch:{ FileNotFoundException -> 0x0042 }
            if (r3 == 0) goto L_0x0069
            java.lang.String r4 = "screenshotImageByte"
            java.lang.String r0 = android.util.Base64.encodeToString(r2, r0)     // Catch:{ FileNotFoundException -> 0x0042 }
            r3.put(r4, r0)     // Catch:{ FileNotFoundException -> 0x0042 }
            goto L_0x0069
        L_0x005f:
            java.lang.String r2 = "image file not found..."
            android.util.Log.e(r1, r2, r0)
        L_0x0064:
            java.lang.String r0 = "result produced no screenshot"
            android.util.Log.i(r1, r0)
        L_0x0069:
            java.lang.String r0 = "getExtras"
            android.util.Log.i(r1, r0)
            com.inmobi.adquality.models.AdQualityResult r2 = r6.y     // Catch:{ JSONException -> 0x0091 }
            java.lang.String r2 = r2.getExtras()     // Catch:{ JSONException -> 0x0091 }
            boolean r2 = com.inmobi.media.C6083y2.a((java.lang.String) r2)     // Catch:{ JSONException -> 0x0091 }
            if (r2 == 0) goto L_0x0097
            com.inmobi.adquality.models.AdQualityResult r2 = r6.y     // Catch:{ JSONException -> 0x0091 }
            java.lang.String r2 = r2.getExtras()     // Catch:{ JSONException -> 0x0091 }
            if (r2 == 0) goto L_0x009c
            org.json.JSONObject r3 = r6.l     // Catch:{ JSONException -> 0x0091 }
            if (r3 == 0) goto L_0x009c
            java.lang.String r4 = "templateInfo"
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0091 }
            r5.<init>(r2)     // Catch:{ JSONException -> 0x0091 }
            r3.put(r4, r5)     // Catch:{ JSONException -> 0x0091 }
            goto L_0x009c
        L_0x0091:
            r2 = move-exception
            java.lang.String r3 = "error while adding extras"
            android.util.Log.e(r1, r3, r2)
        L_0x0097:
            java.lang.String r2 = "result has no extras"
            android.util.Log.i(r1, r2)
        L_0x009c:
            android.util.Log.i(r1, r0)
            com.inmobi.adquality.models.AdQualityResult r0 = r6.y
            java.lang.String r0 = r0.getSdkModelResult()
            boolean r0 = com.inmobi.media.C6083y2.a((java.lang.String) r0)
            if (r0 == 0) goto L_0x00bb
            org.json.JSONObject r0 = r6.l
            if (r0 == 0) goto L_0x00c0
            com.inmobi.adquality.models.AdQualityResult r1 = r6.y
            java.lang.String r1 = r1.getSdkModelResult()
            java.lang.String r2 = "sdkModelInfo"
            r0.put(r2, r1)
            goto L_0x00c0
        L_0x00bb:
            java.lang.String r0 = "result has no model info"
            android.util.Log.i(r1, r0)
        L_0x00c0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5736a6.f():void");
    }
}
