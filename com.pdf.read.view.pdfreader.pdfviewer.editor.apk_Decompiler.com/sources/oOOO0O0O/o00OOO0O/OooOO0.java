package oOOO0O0O.o00ooO0O;

import com.google.android.gms.internal.play_billing.zzai;

public final class OooOO0 {
    private final String zza;
    private final long zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private final zzai zzg;
    private final Long zzh;
    private final Oooo0 zzi;
    private final C3359Oooo0o zzj;
    private final C3357Oooo0O0 zzk;
    private final C3358Oooo0OO zzl;
    private final C3360Oooo0o0 zzm;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: oOOO0O0O.o00ooO0O.Oooo0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: oOOO0O0O.o00ooO0O.Oooo0o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: oOOO0O0O.o00ooO0O.Oooo0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: oOOO0O0O.o00ooO0O.Oooo0OO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: oOOO0O0O.o00ooO0O.Oooo0OO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v12, resolved type: oOOO0O0O.o00ooO0O.Oooo0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v14, resolved type: oOOO0O0O.o00ooO0O.Oooo0o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v15, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v16, resolved type: oOOO0O0O.o00ooO0O.Oooo0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v17, resolved type: oOOO0O0O.o00ooO0O.Oooo0OO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v18, resolved type: oOOO0O0O.o00ooO0O.Oooo0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v19, resolved type: oOOO0O0O.o00ooO0O.Oooo0o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v20, resolved type: oOOO0O0O.o00ooO0O.Oooo0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OooOO0(org.json.JSONObject r6) {
        /*
            r5 = this;
            r5.<init>()
            java.lang.String r0 = "formattedPrice"
            java.lang.String r0 = r6.optString(r0)
            r5.zza = r0
            java.lang.String r0 = "priceAmountMicros"
            long r0 = r6.optLong(r0)
            r5.zzb = r0
            java.lang.String r0 = "priceCurrencyCode"
            java.lang.String r0 = r6.optString(r0)
            r5.zzc = r0
            java.lang.String r0 = "offerIdToken"
            java.lang.String r0 = r6.optString(r0)
            boolean r1 = r0.isEmpty()
            r2 = 0
            r3 = 1
            if (r3 != r1) goto L_0x002a
            r0 = r2
        L_0x002a:
            r5.zzd = r0
            java.lang.String r0 = "offerId"
            java.lang.String r0 = r6.optString(r0)
            boolean r1 = r0.isEmpty()
            if (r3 != r1) goto L_0x0039
            r0 = r2
        L_0x0039:
            r5.zze = r0
            java.lang.String r0 = "purchaseOptionId"
            java.lang.String r0 = r6.optString(r0)
            boolean r1 = r0.isEmpty()
            if (r3 != r1) goto L_0x0048
            r0 = r2
        L_0x0048:
            r5.zzf = r0
            java.lang.String r0 = "offerType"
            r6.optInt(r0)
            java.lang.String r0 = "offerTags"
            org.json.JSONArray r0 = r6.optJSONArray(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            if (r0 == 0) goto L_0x006d
            r3 = 0
        L_0x005d:
            int r4 = r0.length()
            if (r3 >= r4) goto L_0x006d
            java.lang.String r4 = r0.getString(r3)
            r1.add(r4)
            int r3 = r3 + 1
            goto L_0x005d
        L_0x006d:
            com.google.android.gms.internal.play_billing.zzai r0 = com.google.android.gms.internal.play_billing.zzai.zzj(r1)
            r5.zzg = r0
            java.lang.String r0 = "fullPriceMicros"
            boolean r1 = r6.has(r0)
            if (r1 == 0) goto L_0x0084
            long r0 = r6.optLong(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            goto L_0x0085
        L_0x0084:
            r0 = r2
        L_0x0085:
            r5.zzh = r0
            java.lang.String r0 = "discountDisplayInfo"
            org.json.JSONObject r0 = r6.optJSONObject(r0)
            if (r0 != 0) goto L_0x0091
            r1 = r2
            goto L_0x009b
        L_0x0091:
            oOOO0O0O.o00ooO0O.Oooo0 r1 = new oOOO0O0O.o00ooO0O.Oooo0
            r1.<init>()
            java.lang.String r3 = "percentageDiscount"
            r0.getInt(r3)
        L_0x009b:
            r5.zzi = r1
            java.lang.String r0 = "validTimeWindow"
            org.json.JSONObject r0 = r6.optJSONObject(r0)
            if (r0 != 0) goto L_0x00a7
            r1 = r2
            goto L_0x00b6
        L_0x00a7:
            oOOO0O0O.o00ooO0O.Oooo0o r1 = new oOOO0O0O.o00ooO0O.Oooo0o
            r1.<init>()
            java.lang.String r3 = "startTimeMillis"
            r0.getLong(r3)
            java.lang.String r3 = "endTimeMillis"
            r0.getLong(r3)
        L_0x00b6:
            r5.zzj = r1
            java.lang.String r0 = "limitedQuantityInfo"
            org.json.JSONObject r0 = r6.optJSONObject(r0)
            if (r0 != 0) goto L_0x00c2
            r1 = r2
            goto L_0x00d1
        L_0x00c2:
            oOOO0O0O.o00ooO0O.Oooo0O0 r1 = new oOOO0O0O.o00ooO0O.Oooo0O0
            r1.<init>()
            java.lang.String r3 = "maximumQuantity"
            r0.getInt(r3)
            java.lang.String r3 = "remainingQuantity"
            r0.getInt(r3)
        L_0x00d1:
            r5.zzk = r1
            java.lang.String r0 = "preorderDetails"
            org.json.JSONObject r0 = r6.optJSONObject(r0)
            if (r0 != 0) goto L_0x00dd
            r1 = r2
            goto L_0x00ec
        L_0x00dd:
            oOOO0O0O.o00ooO0O.Oooo0OO r1 = new oOOO0O0O.o00ooO0O.Oooo0OO
            r1.<init>()
            java.lang.String r3 = "preorderReleaseTimeMillis"
            r0.getLong(r3)
            java.lang.String r3 = "preorderPresaleEndTimeMillis"
            r0.getLong(r3)
        L_0x00ec:
            r5.zzl = r1
            java.lang.String r0 = "rentalDetails"
            org.json.JSONObject r6 = r6.optJSONObject(r0)
            if (r6 != 0) goto L_0x00f7
            goto L_0x00fc
        L_0x00f7:
            oOOO0O0O.o00ooO0O.Oooo0o0 r2 = new oOOO0O0O.o00ooO0O.Oooo0o0
            r2.<init>(r6)
        L_0x00fc:
            r5.zzm = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00ooO0O.OooOO0.<init>(org.json.JSONObject):void");
    }

    public final String DxDJysLV5r() {
        return this.zzd;
    }

    public final String HISPj7KHQ7() {
        return this.zza;
    }

    public final long Wja3o2vx62() {
        return this.zzb;
    }

    public final String eyd3OXAZgV() {
        return this.zzc;
    }
}
