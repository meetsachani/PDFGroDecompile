package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzbb;
import com.google.android.gms.ads.internal.util.client.zzf;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zze;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzcdb implements zzbkf {
    private boolean zza;

    private static int zzb(Context context, Map map, String str, int i) {
        String str2 = (String) map.get(str);
        if (str2 != null) {
            try {
                zzbb.zzb();
                i = zzf.zzC(context, Integer.parseInt(str2));
            } catch (NumberFormatException unused) {
                String OooO0O0 = OooOOO0.OooO0O0("Could not parse ", str, " in a video GMSG: ", str2);
                int i2 = zze.zza;
                zzo.zzj(OooO0O0);
            }
        }
        if (zze.zzc()) {
            StringBuilder OooO0oo = OooOOO0.OooO0oo("Parse pixels for ", str, ", got string ", str2, ", int ");
            OooO0oo.append(i);
            OooO0oo.append(".");
            zze.zza(OooO0oo.toString());
        }
        return i;
    }

    private static void zzc(zzcbp zzcbp, Map map) {
        String str = (String) map.get("minBufferMs");
        String str2 = (String) map.get("maxBufferMs");
        String str3 = (String) map.get("bufferForPlaybackMs");
        String str4 = (String) map.get("bufferForPlaybackAfterRebufferMs");
        String str5 = (String) map.get("socketReceiveBufferSize");
        if (str != null) {
            try {
                zzcbp.zzB(Integer.parseInt(str));
            } catch (NumberFormatException unused) {
                String OooO00o = C2371HISPj7KHQ7.OooO00o("Could not parse buffer parameters in loadControl video GMSG: (", str, ", ", str2, ")");
                int i = zze.zza;
                zzo.zzj(OooO00o);
                return;
            }
        }
        if (str2 != null) {
            zzcbp.zzA(Integer.parseInt(str2));
        }
        if (str3 != null) {
            zzcbp.zzy(Integer.parseInt(str3));
        }
        if (str4 != null) {
            zzcbp.zzz(Integer.parseInt(str4));
        }
        if (str5 != null) {
            zzcbp.zzD(Integer.parseInt(str5));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:157:0x02f4 A[SYNTHETIC, Splitter:B:157:0x02f4] */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x036f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final /* bridge */ /* synthetic */ void zza(java.lang.Object r21, java.util.Map r22) {
        /*
            r20 = this;
            r0 = r20
            r1 = r22
            r2 = 1
            r3 = r21
            com.google.android.gms.internal.ads.zzccb r3 = (com.google.android.gms.internal.ads.zzccb) r3
            java.lang.String r4 = "action"
            java.lang.Object r4 = r1.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L_0x001b
            int r1 = com.google.android.gms.ads.internal.util.zze.zza
            java.lang.String r1 = "Action missing from video GMSG."
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r1)
            return
        L_0x001b:
            java.lang.String r5 = "playerId"
            boolean r6 = r1.containsKey(r5)
            if (r6 == 0) goto L_0x0032
            java.lang.Object r5 = r1.get(r5)
            java.lang.String r5 = (java.lang.String) r5
            int r5 = java.lang.Integer.parseInt(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L_0x0033
        L_0x0032:
            r5 = 0
        L_0x0033:
            com.google.android.gms.internal.ads.zzcbq r6 = r3.zzn()
            if (r6 == 0) goto L_0x0042
            com.google.android.gms.internal.ads.zzcbq r6 = r3.zzn()
            java.lang.Integer r6 = r6.zzb()
            goto L_0x0043
        L_0x0042:
            r6 = 0
        L_0x0043:
            java.lang.String r8 = "load"
            if (r5 == 0) goto L_0x0079
            if (r6 == 0) goto L_0x0079
            boolean r9 = r5.equals(r6)
            if (r9 != 0) goto L_0x0079
            boolean r9 = r4.equals(r8)
            if (r9 == 0) goto L_0x0056
            goto L_0x0079
        L_0x0056:
            java.util.Locale r1 = java.util.Locale.US
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Event intended for player "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r2 = ", but sent to player "
            r1.append(r2)
            r1.append(r6)
            java.lang.String r2 = " - event ignored"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            int r2 = com.google.android.gms.ads.internal.util.zze.zza
            com.google.android.gms.ads.internal.util.client.zzo.zzi(r1)
            return
        L_0x0079:
            r6 = 3
            boolean r6 = com.google.android.gms.ads.internal.util.client.zzo.zzm(r6)
            if (r6 == 0) goto L_0x00a7
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>(r1)
            java.lang.String r9 = "google.afma.Notify_dt"
            r6.remove(r9)
            java.lang.String r6 = r6.toString()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Video GMSG: "
            r9.<init>(r10)
            r9.append(r4)
            java.lang.String r10 = " "
            r9.append(r10)
            r9.append(r6)
            java.lang.String r6 = r9.toString()
            com.google.android.gms.ads.internal.util.client.zzo.zze(r6)
        L_0x00a7:
            java.lang.String r6 = "background"
            boolean r6 = r4.equals(r6)
            java.lang.String r9 = "color"
            if (r6 == 0) goto L_0x00d1
            java.lang.Object r1 = r1.get(r9)
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L_0x00c3
            java.lang.String r1 = "Color parameter missing from background video GMSG."
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r1)
            return
        L_0x00c3:
            int r1 = android.graphics.Color.parseColor(r1)     // Catch:{ IllegalArgumentException -> 0x00cb }
            r3.setBackgroundColor(r1)     // Catch:{ IllegalArgumentException -> 0x00cb }
            return
        L_0x00cb:
            java.lang.String r1 = "Invalid color parameter in background video GMSG."
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r1)
            return
        L_0x00d1:
            java.lang.String r6 = "playerBackground"
            boolean r6 = r4.equals(r6)
            if (r6 == 0) goto L_0x00f9
            java.lang.Object r1 = r1.get(r9)
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L_0x00eb
            java.lang.String r1 = "Color parameter missing from playerBackground video GMSG."
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r1)
            return
        L_0x00eb:
            int r1 = android.graphics.Color.parseColor(r1)     // Catch:{ IllegalArgumentException -> 0x00f3 }
            r3.zzB(r1)     // Catch:{ IllegalArgumentException -> 0x00f3 }
            return
        L_0x00f3:
            java.lang.String r1 = "Invalid color parameter in playerBackground video GMSG."
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r1)
            return
        L_0x00f9:
            java.lang.String r6 = "decoderProps"
            boolean r9 = r4.equals(r6)
            java.lang.String r10 = "onVideoEvent"
            java.lang.String r11 = "event"
            r12 = 0
            if (r9 == 0) goto L_0x0154
            java.lang.String r4 = "mimeTypes"
            java.lang.Object r1 = r1.get(r4)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L_0x0128
            java.lang.String r1 = "No MIME types specified for decoder properties inspection."
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r1)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r1.put(r11, r6)
            java.lang.String r2 = "error"
            java.lang.String r4 = "missingMimeTypes"
            r1.put(r2, r4)
            r3.zzd(r10, r1)
            return
        L_0x0128:
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.lang.String r7 = ","
            java.lang.String[] r1 = r1.split(r7)
            int r7 = r1.length
        L_0x0134:
            if (r12 >= r7) goto L_0x0145
            r8 = r1[r12]
            java.lang.String r9 = r8.trim()
            java.util.List r9 = com.google.android.gms.ads.internal.util.zzcj.zza(r9)
            r5.put(r8, r9)
            int r12 = r12 + r2
            goto L_0x0134
        L_0x0145:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r1.put(r11, r6)
            r1.put(r4, r5)
            r3.zzd(r10, r1)
            return
        L_0x0154:
            com.google.android.gms.internal.ads.zzcbq r6 = r3.zzn()
            if (r6 != 0) goto L_0x0160
            java.lang.String r1 = "Could not get underlay container for a video GMSG."
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r1)
            return
        L_0x0160:
            java.lang.String r9 = "new"
            boolean r9 = r4.equals(r9)
            java.lang.String r13 = "position"
            boolean r13 = r4.equals(r13)
            java.lang.String r14 = "y"
            java.lang.String r15 = "x"
            if (r9 != 0) goto L_0x03df
            if (r13 == 0) goto L_0x0176
            goto L_0x03df
        L_0x0176:
            com.google.android.gms.internal.ads.zzcgi r9 = r3.zzq()
            java.lang.String r13 = "currentTime"
            if (r9 == 0) goto L_0x01b3
            java.lang.String r7 = "timeupdate"
            boolean r7 = r4.equals(r7)
            if (r7 == 0) goto L_0x01a6
            java.lang.Object r1 = r1.get(r13)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L_0x0194
            java.lang.String r1 = "currentTime parameter missing from timeupdate video GMSG."
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r1)
            return
        L_0x0194:
            float r2 = java.lang.Float.parseFloat(r1)     // Catch:{ NumberFormatException -> 0x019c }
            r9.zzt(r2)     // Catch:{ NumberFormatException -> 0x019c }
            return
        L_0x019c:
            java.lang.String r2 = "Could not parse currentTime parameter from timeupdate video GMSG: "
            java.lang.String r1 = r2.concat(r1)
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r1)
            return
        L_0x01a6:
            java.lang.String r7 = "skip"
            boolean r7 = r4.equals(r7)
            if (r7 != 0) goto L_0x01af
            goto L_0x01b3
        L_0x01af:
            r9.zzu()
            return
        L_0x01b3:
            com.google.android.gms.internal.ads.zzcbp r6 = r6.zza()
            if (r6 != 0) goto L_0x01c7
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r2 = "no_video_view"
            r1.put(r11, r2)
            r3.zzd(r10, r1)
            return
        L_0x01c7:
            java.lang.String r7 = "click"
            boolean r7 = r4.equals(r7)
            if (r7 == 0) goto L_0x01ef
            android.content.Context r2 = r3.getContext()
            int r3 = zzb(r2, r1, r15, r12)
            int r1 = zzb(r2, r1, r14, r12)
            float r12 = (float) r3
            float r13 = (float) r1
            long r9 = android.os.SystemClock.uptimeMillis()
            r11 = 0
            r14 = 0
            r7 = r9
            android.view.MotionEvent r1 = android.view.MotionEvent.obtain(r7, r9, r11, r12, r13, r14)
            r6.zzx(r1)
            r1.recycle()
            return
        L_0x01ef:
            boolean r7 = r4.equals(r13)
            if (r7 == 0) goto L_0x021b
            java.lang.String r2 = "time"
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L_0x0205
            java.lang.String r1 = "Time parameter missing from currentTime video GMSG."
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r1)
            return
        L_0x0205:
            float r2 = java.lang.Float.parseFloat(r1)     // Catch:{ NumberFormatException -> 0x0211 }
            r3 = 1148846080(0x447a0000, float:1000.0)
            float r2 = r2 * r3
            int r2 = (int) r2     // Catch:{ NumberFormatException -> 0x0211 }
            r6.zzw(r2)     // Catch:{ NumberFormatException -> 0x0211 }
            return
        L_0x0211:
            java.lang.String r2 = "Could not parse time parameter from currentTime video GMSG: "
            java.lang.String r1 = r2.concat(r1)
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r1)
            return
        L_0x021b:
            java.lang.String r7 = "hide"
            boolean r7 = r4.equals(r7)
            if (r7 == 0) goto L_0x0228
            r1 = 4
            r6.setVisibility(r1)
            return
        L_0x0228:
            java.lang.String r7 = "remove"
            boolean r7 = r4.equals(r7)
            if (r7 == 0) goto L_0x0236
            r1 = 8
            r6.setVisibility(r1)
            return
        L_0x0236:
            boolean r7 = r4.equals(r8)
            if (r7 == 0) goto L_0x0240
            r6.zzr(r5)
            return
        L_0x0240:
            java.lang.String r5 = "loadControl"
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L_0x024c
            zzc(r6, r1)
            return
        L_0x024c:
            java.lang.String r5 = "muted"
            boolean r7 = r4.equals(r5)
            if (r7 == 0) goto L_0x0268
            java.lang.Object r1 = r1.get(r5)
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = java.lang.Boolean.parseBoolean(r1)
            if (r1 == 0) goto L_0x0264
            r6.zzs()
            return
        L_0x0264:
            r6.zzI()
            return
        L_0x0268:
            java.lang.String r5 = "pause"
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L_0x0274
            r6.zzu()
            return
        L_0x0274:
            java.lang.String r5 = "play"
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L_0x0280
            r6.zzv()
            return
        L_0x0280:
            java.lang.String r5 = "show"
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L_0x028c
            r6.setVisibility(r12)
            return
        L_0x028c:
            java.lang.String r5 = "src"
            boolean r7 = r4.equals(r5)
            if (r7 == 0) goto L_0x037a
            java.lang.Object r4 = r1.get(r5)
            java.lang.String r4 = (java.lang.String) r4
            com.google.android.gms.internal.ads.zzbcv r5 = com.google.android.gms.internal.ads.zzbde.zzcn
            com.google.android.gms.internal.ads.zzbdc r7 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r5 = r7.zzb(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x02b9
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 != 0) goto L_0x02b3
            goto L_0x02b9
        L_0x02b3:
            java.lang.String r1 = "Src parameter missing from src video GMSG."
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r1)
            return
        L_0x02b9:
            java.lang.String r5 = "periodicReportIntervalMs"
            boolean r7 = r1.containsKey(r5)
            if (r7 != 0) goto L_0x02c3
        L_0x02c1:
            r7 = 0
            goto L_0x02e6
        L_0x02c3:
            java.lang.Object r7 = r1.get(r5)     // Catch:{ NumberFormatException -> 0x02d2 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ NumberFormatException -> 0x02d2 }
            int r7 = java.lang.Integer.parseInt(r7)     // Catch:{ NumberFormatException -> 0x02d2 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ NumberFormatException -> 0x02d2 }
            goto L_0x02e6
        L_0x02d2:
            java.lang.Object r5 = r1.get(r5)
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.String r7 = "Video gmsg invalid numeric parameter 'periodicReportIntervalMs': "
            java.lang.String r5 = r7.concat(r5)
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r5)
            goto L_0x02c1
        L_0x02e6:
            java.lang.String[] r5 = new java.lang.String[r2]
            r5[r12] = r4
            java.lang.String r8 = "demuxed"
            java.lang.Object r1 = r1.get(r8)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L_0x036d
            org.json.JSONArray r5 = new org.json.JSONArray     // Catch:{ JSONException -> 0x0360 }
            r5.<init>(r1)     // Catch:{ JSONException -> 0x0360 }
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch:{ JSONException -> 0x0360 }
            r8.<init>()     // Catch:{ JSONException -> 0x0360 }
            r9 = r12
        L_0x02ff:
            int r10 = r5.length()     // Catch:{ JSONException -> 0x0360 }
            if (r9 >= r10) goto L_0x0326
            java.lang.String r10 = r5.getString(r9)     // Catch:{ JSONException -> 0x0360 }
            com.google.android.gms.internal.ads.zzbcv r11 = com.google.android.gms.internal.ads.zzbde.zzcn     // Catch:{ JSONException -> 0x0360 }
            com.google.android.gms.internal.ads.zzbdc r13 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ JSONException -> 0x0360 }
            java.lang.Object r11 = r13.zzb(r11)     // Catch:{ JSONException -> 0x0360 }
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch:{ JSONException -> 0x0360 }
            boolean r11 = r11.booleanValue()     // Catch:{ JSONException -> 0x0360 }
            if (r11 == 0) goto L_0x0321
            boolean r11 = android.text.TextUtils.isEmpty(r10)     // Catch:{ JSONException -> 0x0360 }
            if (r11 != 0) goto L_0x0324
        L_0x0321:
            r8.add(r10)     // Catch:{ JSONException -> 0x0360 }
        L_0x0324:
            int r9 = r9 + r2
            goto L_0x02ff
        L_0x0326:
            com.google.android.gms.internal.ads.zzbcv r5 = com.google.android.gms.internal.ads.zzbde.zzcn     // Catch:{ JSONException -> 0x0360 }
            com.google.android.gms.internal.ads.zzbdc r9 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ JSONException -> 0x0360 }
            java.lang.Object r5 = r9.zzb(r5)     // Catch:{ JSONException -> 0x0360 }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ JSONException -> 0x0360 }
            boolean r5 = r5.booleanValue()     // Catch:{ JSONException -> 0x0360 }
            if (r5 == 0) goto L_0x0353
            boolean r5 = r8.isEmpty()     // Catch:{ JSONException -> 0x0360 }
            if (r5 == 0) goto L_0x0353
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0360 }
            r5.<init>()     // Catch:{ JSONException -> 0x0360 }
            java.lang.String r8 = "All demuxed URLs are empty for playback: "
            r5.append(r8)     // Catch:{ JSONException -> 0x0360 }
            r5.append(r1)     // Catch:{ JSONException -> 0x0360 }
            java.lang.String r5 = r5.toString()     // Catch:{ JSONException -> 0x0360 }
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r5)     // Catch:{ JSONException -> 0x0360 }
            return
        L_0x0353:
            int r5 = r8.size()     // Catch:{ JSONException -> 0x0360 }
            java.lang.String[] r5 = new java.lang.String[r5]     // Catch:{ JSONException -> 0x0360 }
            java.lang.Object[] r5 = r8.toArray(r5)     // Catch:{ JSONException -> 0x0360 }
            java.lang.String[] r5 = (java.lang.String[]) r5     // Catch:{ JSONException -> 0x0360 }
            goto L_0x036d
        L_0x0360:
            java.lang.String r5 = "Malformed demuxed URL list for playback: "
            java.lang.String r1 = r5.concat(r1)
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r1)
            java.lang.String[] r5 = new java.lang.String[r2]
            r5[r12] = r4
        L_0x036d:
            if (r7 == 0) goto L_0x0376
            int r1 = r7.intValue()
            r3.zzA(r1)
        L_0x0376:
            r6.zzE(r4, r5)
            return
        L_0x037a:
            java.lang.String r5 = "touchMove"
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L_0x03a1
            android.content.Context r4 = r3.getContext()
            java.lang.String r5 = "dx"
            int r5 = zzb(r4, r1, r5, r12)
            java.lang.String r7 = "dy"
            int r1 = zzb(r4, r1, r7, r12)
            float r4 = (float) r5
            float r1 = (float) r1
            r6.zzH(r4, r1)
            boolean r1 = r0.zza
            if (r1 != 0) goto L_0x04d5
            r3.zzdi()
            r0.zza = r2
            return
        L_0x03a1:
            java.lang.String r2 = "volume"
            boolean r3 = r4.equals(r2)
            if (r3 == 0) goto L_0x03c9
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L_0x03b7
            java.lang.String r1 = "Level parameter missing from volume video GMSG."
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r1)
            return
        L_0x03b7:
            float r2 = java.lang.Float.parseFloat(r1)     // Catch:{ NumberFormatException -> 0x03bf }
            r6.zzG(r2)     // Catch:{ NumberFormatException -> 0x03bf }
            return
        L_0x03bf:
            java.lang.String r2 = "Could not parse volume parameter from volume video GMSG: "
            java.lang.String r1 = r2.concat(r1)
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r1)
            return
        L_0x03c9:
            java.lang.String r1 = "watermark"
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L_0x03d5
            r6.zzp()
            return
        L_0x03d5:
            java.lang.String r1 = "Unknown video action: "
            java.lang.String r1 = r1.concat(r4)
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r1)
            return
        L_0x03df:
            android.content.Context r2 = r3.getContext()
            int r13 = zzb(r2, r1, r15, r12)
            int r14 = zzb(r2, r1, r14, r12)
            java.lang.String r4 = "w"
            r5 = -1
            int r4 = zzb(r2, r1, r4, r5)
            com.google.android.gms.internal.ads.zzbcv r7 = com.google.android.gms.internal.ads.zzbde.zzeg
            com.google.android.gms.internal.ads.zzbdc r8 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r8 = r8.zzb(r7)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            java.lang.String r10 = "."
            if (r8 == 0) goto L_0x0417
            if (r4 != r5) goto L_0x040e
            int r4 = r3.zzh()
        L_0x040c:
            r15 = r4
            goto L_0x0442
        L_0x040e:
            int r8 = r3.zzh()
            int r4 = java.lang.Math.min(r4, r8)
            goto L_0x040c
        L_0x0417:
            boolean r8 = com.google.android.gms.ads.internal.util.zze.zzc()
            if (r8 == 0) goto L_0x0438
            int r8 = r3.zzh()
            java.lang.String r11 = "Calculate width with original width "
            java.lang.String r15 = ", videoHost.getVideoBoundingWidth() "
            java.lang.String r12 = ", x "
            java.lang.StringBuilder r8 = oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.BsUTWEAMAI(r4, r8, r11, r15, r12)
            r8.append(r13)
            r8.append(r10)
            java.lang.String r8 = r8.toString()
            com.google.android.gms.ads.internal.util.zze.zza(r8)
        L_0x0438:
            int r8 = r3.zzh()
            int r8 = r8 - r13
            int r4 = java.lang.Math.min(r4, r8)
            goto L_0x040c
        L_0x0442:
            java.lang.String r4 = "h"
            int r2 = zzb(r2, r1, r4, r5)
            com.google.android.gms.internal.ads.zzbdc r4 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r4 = r4.zzb(r7)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x0468
            if (r2 != r5) goto L_0x045f
            int r2 = r3.zzg()
            goto L_0x0492
        L_0x045f:
            int r3 = r3.zzg()
            int r2 = java.lang.Math.min(r2, r3)
            goto L_0x0492
        L_0x0468:
            boolean r4 = com.google.android.gms.ads.internal.util.zze.zzc()
            if (r4 == 0) goto L_0x0489
            int r4 = r3.zzg()
            java.lang.String r5 = "Calculate height with original height "
            java.lang.String r7 = ", videoHost.getVideoBoundingHeight() "
            java.lang.String r8 = ", y "
            java.lang.StringBuilder r4 = oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.BsUTWEAMAI(r2, r4, r5, r7, r8)
            r4.append(r14)
            r4.append(r10)
            java.lang.String r4 = r4.toString()
            com.google.android.gms.ads.internal.util.zze.zza(r4)
        L_0x0489:
            int r3 = r3.zzg()
            int r3 = r3 - r14
            int r2 = java.lang.Math.min(r2, r3)
        L_0x0492:
            java.lang.String r3 = "player"
            java.lang.Object r3 = r1.get(r3)     // Catch:{ NumberFormatException -> 0x04a1 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ NumberFormatException -> 0x04a1 }
            int r12 = java.lang.Integer.parseInt(r3)     // Catch:{ NumberFormatException -> 0x04a1 }
            r17 = r12
            goto L_0x04a3
        L_0x04a1:
            r17 = 0
        L_0x04a3:
            java.lang.String r3 = "spherical"
            java.lang.Object r3 = r1.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            boolean r18 = java.lang.Boolean.parseBoolean(r3)
            if (r9 == 0) goto L_0x04d6
            com.google.android.gms.internal.ads.zzcbp r3 = r6.zza()
            if (r3 != 0) goto L_0x04d6
            com.google.android.gms.internal.ads.zzcca r3 = new com.google.android.gms.internal.ads.zzcca
            java.lang.String r4 = "flags"
            java.lang.Object r4 = r1.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            r3.<init>(r4)
            r12 = r6
            r16 = r2
            r19 = r3
            r12.zzd(r13, r14, r15, r16, r17, r18, r19)
            com.google.android.gms.internal.ads.zzcbp r2 = r6.zza()
            if (r2 == 0) goto L_0x04d5
            zzc(r2, r1)
        L_0x04d5:
            return
        L_0x04d6:
            r6.zzc(r13, r14, r15, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcdb.zza(java.lang.Object, java.util.Map):void");
    }
}
