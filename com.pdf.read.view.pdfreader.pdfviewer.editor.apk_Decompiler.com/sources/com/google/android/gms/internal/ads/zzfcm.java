package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.util.JsonReader;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.IOUtils;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.util.List;
import org.json.JSONException;

public final class zzfcm {
    public final List zza;
    public final zzfcd zzb;
    public final List zzc;
    @Nullable
    public final Bundle zzd;

    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0048, code lost:
        r0 = r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public zzfcm(android.util.JsonReader r9, @androidx.annotation.Nullable android.os.Bundle r10) throws java.lang.IllegalStateException, java.io.IOException, org.json.JSONException, java.lang.NumberFormatException, java.lang.AssertionError {
        /*
            r8 = this;
            r8.<init>()
            r8.zzd = r10
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zzcq
            com.google.android.gms.internal.ads.zzbdc r1 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r0 = r1.zzb(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0022
            if (r10 == 0) goto L_0x0022
            com.google.android.gms.internal.ads.zzdrr r0 = com.google.android.gms.internal.ads.zzdrr.SERVER_RESPONSE_PARSE_START
            java.lang.String r0 = r0.zza()
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0O(r10, r0)
        L_0x0022:
            java.util.List r0 = java.util.Collections.emptyList()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r9.beginObject()
            r2 = 0
            r3 = r2
        L_0x0030:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L_0x010a
            java.lang.String r4 = r9.nextName()
            java.lang.String r5 = "responses"
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto L_0x00b9
            r9.beginArray()
            r9.beginObject()
        L_0x0048:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L_0x00b1
            java.lang.String r4 = r9.nextName()
            java.lang.String r5 = "ad_configs"
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto L_0x0075
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r9.beginArray()
        L_0x0062:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L_0x0071
            com.google.android.gms.internal.ads.zzfca r4 = new com.google.android.gms.internal.ads.zzfca
            r4.<init>(r9)
            r0.add(r4)
            goto L_0x0062
        L_0x0071:
            r9.endArray()
            goto L_0x0048
        L_0x0075:
            java.lang.String r5 = "common"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x00ad
            com.google.android.gms.internal.ads.zzfcd r3 = new com.google.android.gms.internal.ads.zzfcd
            r3.<init>(r9)
            com.google.android.gms.internal.ads.zzbcv r4 = com.google.android.gms.internal.ads.zzbde.zzcr
            com.google.android.gms.internal.ads.zzbdc r5 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r4 = r5.zzb(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x0048
            if (r10 == 0) goto L_0x0048
            com.google.android.gms.internal.ads.zzdrr r4 = com.google.android.gms.internal.ads.zzdrr.NORMALIZATION_AD_RESPONSE_START
            java.lang.String r4 = r4.zza()
            long r5 = r3.zzs
            r10.putLong(r4, r5)
            com.google.android.gms.internal.ads.zzdrr r4 = com.google.android.gms.internal.ads.zzdrr.NORMALIZATION_AD_RESPONSE_END
            java.lang.String r4 = r4.zza()
            long r5 = r3.zzt
            r10.putLong(r4, r5)
            goto L_0x0048
        L_0x00ad:
            r9.skipValue()
            goto L_0x0048
        L_0x00b1:
            r9.endObject()
            r9.endArray()
            goto L_0x0030
        L_0x00b9:
            java.lang.String r5 = "actions"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x0030
            r9.beginArray()
        L_0x00c4:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L_0x0105
            r9.beginObject()
            r4 = r2
            r5 = r4
        L_0x00cf:
            boolean r6 = r9.hasNext()
            if (r6 == 0) goto L_0x00f7
            java.lang.String r6 = r9.nextName()
            java.lang.String r7 = "name"
            boolean r7 = r7.equals(r6)
            if (r7 == 0) goto L_0x00e6
            java.lang.String r4 = r9.nextString()
            goto L_0x00cf
        L_0x00e6:
            java.lang.String r7 = "info"
            boolean r6 = r7.equals(r6)
            if (r6 == 0) goto L_0x00f3
            org.json.JSONObject r5 = com.google.android.gms.ads.internal.util.zzbs.zzi(r9)
            goto L_0x00cf
        L_0x00f3:
            r9.skipValue()
            goto L_0x00cf
        L_0x00f7:
            if (r4 == 0) goto L_0x0101
            com.google.android.gms.internal.ads.zzfcl r6 = new com.google.android.gms.internal.ads.zzfcl
            r6.<init>(r4, r5)
            r1.add(r6)
        L_0x0101:
            r9.endObject()
            goto L_0x00c4
        L_0x0105:
            r9.endArray()
            goto L_0x0030
        L_0x010a:
            r8.zzc = r1
            r8.zza = r0
            if (r3 != 0) goto L_0x0121
            com.google.android.gms.internal.ads.zzfcd r3 = new com.google.android.gms.internal.ads.zzfcd
            android.util.JsonReader r9 = new android.util.JsonReader
            java.io.StringReader r10 = new java.io.StringReader
            java.lang.String r0 = "{}"
            r10.<init>(r0)
            r9.<init>(r10)
            r3.<init>(r9)
        L_0x0121:
            r8.zzb = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfcm.<init>(android.util.JsonReader, android.os.Bundle):void");
    }

    public static zzfcm zza(Reader reader, @Nullable Bundle bundle) throws zzfce {
        try {
            zzfcm zzfcm = new zzfcm(new JsonReader(reader), bundle);
            IOUtils.closeQuietly((Closeable) reader);
            return zzfcm;
        } catch (IOException | AssertionError | IllegalStateException | NumberFormatException | JSONException e) {
            throw new zzfce("unable to parse ServerResponse", e);
        } catch (Throwable th) {
            IOUtils.closeQuietly((Closeable) reader);
            throw th;
        }
    }
}
