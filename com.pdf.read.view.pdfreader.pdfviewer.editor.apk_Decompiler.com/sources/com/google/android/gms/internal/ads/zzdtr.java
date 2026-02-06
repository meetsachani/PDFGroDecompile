package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;

public final class zzdtr extends zzblg {
    private final zzdtu zza;
    private final zzdtp zzb;
    private final Map zzc = new HashMap();

    public zzdtr(zzdtu zzdtu, zzdtp zzdtp) {
        this.zza = zzdtu;
        this.zzb = zzdtp;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.google.android.gms.ads.internal.client.zzm zzc(java.util.Map r32) {
        /*
            com.google.android.gms.ads.internal.client.zzn r0 = new com.google.android.gms.ads.internal.client.zzn
            r0.<init>()
            java.lang.String r1 = "ad_request"
            r2 = r32
            java.lang.Object r1 = r2.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L_0x0016
            com.google.android.gms.ads.internal.client.zzm r0 = r0.zza()
            return r0
        L_0x0016:
            java.lang.String r1 = android.net.Uri.decode(r1)
            android.util.JsonReader r2 = new android.util.JsonReader
            java.io.StringReader r3 = new java.io.StringReader
            r3.<init>(r1)
            r2.<init>(r3)
            r2.beginObject()     // Catch:{ IOException -> 0x010e }
        L_0x0027:
            boolean r1 = r2.hasNext()     // Catch:{ IOException -> 0x010e }
            if (r1 == 0) goto L_0x010a
            java.lang.String r1 = r2.nextName()     // Catch:{ IOException -> 0x010e }
            int r3 = r1.hashCode()     // Catch:{ IOException -> 0x010e }
            r4 = 0
            r5 = 1
            switch(r3) {
                case -1289032093: goto L_0x0077;
                case -839117230: goto L_0x006d;
                case -733436947: goto L_0x0063;
                case -99890337: goto L_0x0059;
                case 523149226: goto L_0x004f;
                case 597632527: goto L_0x0045;
                case 1411582723: goto L_0x003b;
                default: goto L_0x003a;
            }
        L_0x003a:
            goto L_0x0081
        L_0x003b:
            java.lang.String r3 = "tagForChildDirectedTreatment"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0081
            r1 = 3
            goto L_0x0082
        L_0x0045:
            java.lang.String r3 = "maxAdContentRating"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0081
            r1 = 5
            goto L_0x0082
        L_0x004f:
            java.lang.String r3 = "keywords"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0081
            r1 = r5
            goto L_0x0082
        L_0x0059:
            java.lang.String r3 = "httpTimeoutMillis"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0081
            r1 = 6
            goto L_0x0082
        L_0x0063:
            java.lang.String r3 = "tagForUnderAgeOfConsent"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0081
            r1 = 4
            goto L_0x0082
        L_0x006d:
            java.lang.String r3 = "isTestDevice"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0081
            r1 = 2
            goto L_0x0082
        L_0x0077:
            java.lang.String r3 = "extras"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0081
            r1 = r4
            goto L_0x0082
        L_0x0081:
            r1 = -1
        L_0x0082:
            switch(r1) {
                case 0: goto L_0x00e8;
                case 1: goto L_0x00ca;
                case 2: goto L_0x00c1;
                case 3: goto L_0x00b1;
                case 4: goto L_0x00a1;
                case 5: goto L_0x0091;
                case 6: goto L_0x0089;
                default: goto L_0x0085;
            }
        L_0x0085:
            r2.skipValue()     // Catch:{ IOException -> 0x010e }
            goto L_0x0027
        L_0x0089:
            int r1 = r2.nextInt()     // Catch:{ IOException -> 0x010e }
            r0.zzc(r1)     // Catch:{ IOException -> 0x010e }
            goto L_0x0027
        L_0x0091:
            java.lang.String r1 = r2.nextString()     // Catch:{ IOException -> 0x010e }
            java.util.List r3 = com.google.android.gms.ads.RequestConfiguration.zza     // Catch:{ IOException -> 0x010e }
            boolean r3 = r3.contains(r1)     // Catch:{ IOException -> 0x010e }
            if (r3 == 0) goto L_0x0027
            r0.zzf(r1)     // Catch:{ IOException -> 0x010e }
            goto L_0x0027
        L_0x00a1:
            boolean r1 = r2.nextBoolean()     // Catch:{ IOException -> 0x010e }
            if (r1 == 0) goto L_0x00ac
            r0.zzi(r5)     // Catch:{ IOException -> 0x010e }
            goto L_0x0027
        L_0x00ac:
            r0.zzi(r4)     // Catch:{ IOException -> 0x010e }
            goto L_0x0027
        L_0x00b1:
            boolean r1 = r2.nextBoolean()     // Catch:{ IOException -> 0x010e }
            if (r1 == 0) goto L_0x00bc
            r0.zzh(r5)     // Catch:{ IOException -> 0x010e }
            goto L_0x0027
        L_0x00bc:
            r0.zzh(r4)     // Catch:{ IOException -> 0x010e }
            goto L_0x0027
        L_0x00c1:
            boolean r1 = r2.nextBoolean()     // Catch:{ IOException -> 0x010e }
            r0.zzd(r1)     // Catch:{ IOException -> 0x010e }
            goto L_0x0027
        L_0x00ca:
            r2.beginArray()     // Catch:{ IOException -> 0x010e }
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ IOException -> 0x010e }
            r1.<init>()     // Catch:{ IOException -> 0x010e }
        L_0x00d2:
            boolean r3 = r2.hasNext()     // Catch:{ IOException -> 0x010e }
            if (r3 == 0) goto L_0x00e0
            java.lang.String r3 = r2.nextString()     // Catch:{ IOException -> 0x010e }
            r1.add(r3)     // Catch:{ IOException -> 0x010e }
            goto L_0x00d2
        L_0x00e0:
            r2.endArray()     // Catch:{ IOException -> 0x010e }
            r0.zze(r1)     // Catch:{ IOException -> 0x010e }
            goto L_0x0027
        L_0x00e8:
            r2.beginObject()     // Catch:{ IOException -> 0x010e }
            android.os.Bundle r1 = new android.os.Bundle     // Catch:{ IOException -> 0x010e }
            r1.<init>()     // Catch:{ IOException -> 0x010e }
        L_0x00f0:
            boolean r3 = r2.hasNext()     // Catch:{ IOException -> 0x010e }
            if (r3 == 0) goto L_0x0102
            java.lang.String r3 = r2.nextName()     // Catch:{ IOException -> 0x010e }
            java.lang.String r4 = r2.nextString()     // Catch:{ IOException -> 0x010e }
            r1.putString(r3, r4)     // Catch:{ IOException -> 0x010e }
            goto L_0x00f0
        L_0x0102:
            r2.endObject()     // Catch:{ IOException -> 0x010e }
            r0.zzb(r1)     // Catch:{ IOException -> 0x010e }
            goto L_0x0027
        L_0x010a:
            r2.endObject()     // Catch:{ IOException -> 0x010e }
            goto L_0x0115
        L_0x010e:
            int r1 = com.google.android.gms.ads.internal.util.zze.zza
            java.lang.String r1 = "Ad Request json was malformed, parsing ended early."
            com.google.android.gms.ads.internal.util.client.zzo.zze(r1)
        L_0x0115:
            com.google.android.gms.ads.internal.client.zzm r0 = r0.zza()
            android.os.Bundle r15 = r0.zzm
            java.lang.String r1 = "com.google.ads.mediation.admob.AdMobAdapter"
            android.os.Bundle r2 = r15.getBundle(r1)
            if (r2 != 0) goto L_0x0128
            android.os.Bundle r2 = r0.zzc
            r15.putBundle(r1, r2)
        L_0x0128:
            r5 = r2
            int r2 = r0.zza
            long r3 = r0.zzb
            int r6 = r0.zzd
            java.util.List r7 = r0.zze
            boolean r8 = r0.zzf
            int r9 = r0.zzg
            boolean r10 = r0.zzh
            java.lang.String r11 = r0.zzi
            com.google.android.gms.ads.internal.client.zzfz r12 = r0.zzj
            android.location.Location r13 = r0.zzk
            java.lang.String r14 = r0.zzl
            android.os.Bundle r1 = r0.zzn
            r16 = r1
            java.util.List r1 = r0.zzo
            r17 = r1
            java.lang.String r1 = r0.zzp
            r18 = r1
            java.lang.String r1 = r0.zzq
            r19 = r1
            boolean r1 = r0.zzr
            r20 = r1
            com.google.android.gms.ads.internal.client.zzc r1 = r0.zzs
            r21 = r1
            int r1 = r0.zzt
            r22 = r1
            java.lang.String r1 = r0.zzu
            r23 = r1
            java.util.List r1 = r0.zzv
            r24 = r1
            int r1 = r0.zzw
            r25 = r1
            java.lang.String r1 = r0.zzx
            r26 = r1
            int r1 = r0.zzy
            r27 = r1
            r32 = r2
            long r1 = r0.zzz
            r28 = r1
            long r0 = r0.zzA
            r30 = r0
            com.google.android.gms.ads.internal.client.zzm r0 = new com.google.android.gms.ads.internal.client.zzm
            r1 = r0
            r2 = r32
            r1.<init>(r2, r3, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r30)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdtr.zzc(java.util.Map):com.google.android.gms.ads.internal.client.zzm");
    }

    public final void zze() {
        this.zzc.clear();
    }

    /* JADX WARNING: Removed duplicated region for block: B:117:0x02a7  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0068  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzf(java.lang.String r12) throws android.os.RemoteException {
        /*
            r11 = this;
            com.google.android.gms.internal.ads.zzbcv r0 = com.google.android.gms.internal.ads.zzbde.zzkr
            com.google.android.gms.internal.ads.zzbdc r1 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r0 = r1.zzb(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x0013
            return
        L_0x0013:
            java.lang.String r0 = java.lang.String.valueOf(r12)
            java.lang.String r1 = "Received H5 gmsg: "
            java.lang.String r0 = r1.concat(r0)
            com.google.android.gms.ads.internal.util.zze.zza(r0)
            android.net.Uri r12 = android.net.Uri.parse(r12)
            com.google.android.gms.ads.internal.zzv.zzr()
            java.util.Map r12 = com.google.android.gms.ads.internal.util.zzs.zzQ(r12)
            java.lang.String r0 = "action"
            java.lang.Object r0 = r12.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L_0x003f
            java.lang.String r12 = "H5 gmsg did not contain an action"
            com.google.android.gms.ads.internal.util.client.zzo.zze(r12)
            return
        L_0x003f:
            int r1 = r0.hashCode()
            r2 = 579053441(0x2283a781, float:3.5684973E-18)
            r3 = -1
            r4 = 0
            r5 = 1
            if (r1 == r2) goto L_0x005b
            r2 = 871091088(0x33ebcb90, float:1.0980068E-7)
            if (r1 == r2) goto L_0x0051
            goto L_0x0065
        L_0x0051:
            java.lang.String r1 = "initialize"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0065
            r1 = r4
            goto L_0x0066
        L_0x005b:
            java.lang.String r1 = "dispose_all"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0065
            r1 = r5
            goto L_0x0066
        L_0x0065:
            r1 = r3
        L_0x0066:
            if (r1 == 0) goto L_0x02a7
            if (r1 == r5) goto L_0x0289
            java.lang.String r1 = "obj_id"
            java.lang.Object r1 = r12.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            java.util.Objects.requireNonNull(r1)     // Catch:{ NullPointerException | NumberFormatException -> 0x027b }
            long r1 = java.lang.Long.parseLong(r1)     // Catch:{ NullPointerException | NumberFormatException -> 0x027b }
            int r6 = r0.hashCode()
            switch(r6) {
                case -1790951212: goto L_0x00bd;
                case -1266374734: goto L_0x00b3;
                case -257098725: goto L_0x00a9;
                case 393881811: goto L_0x009f;
                case 585513149: goto L_0x0095;
                case 1671767583: goto L_0x008b;
                case 2109237041: goto L_0x0081;
                default: goto L_0x0080;
            }
        L_0x0080:
            goto L_0x00c6
        L_0x0081:
            java.lang.String r4 = "create_rewarded_ad"
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x00c6
            r3 = 3
            goto L_0x00c6
        L_0x008b:
            java.lang.String r4 = "dispose"
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x00c6
            r3 = 6
            goto L_0x00c6
        L_0x0095:
            java.lang.String r4 = "load_interstitial_ad"
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x00c6
            r3 = r5
            goto L_0x00c6
        L_0x009f:
            java.lang.String r5 = "create_interstitial_ad"
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L_0x00c6
            r3 = r4
            goto L_0x00c6
        L_0x00a9:
            java.lang.String r4 = "load_rewarded_ad"
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x00c6
            r3 = 4
            goto L_0x00c6
        L_0x00b3:
            java.lang.String r4 = "show_rewarded_ad"
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x00c6
            r3 = 5
            goto L_0x00c6
        L_0x00bd:
            java.lang.String r4 = "show_interstitial_ad"
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x00c6
            r3 = 2
        L_0x00c6:
            java.lang.String r4 = " with ad unit "
            java.lang.String r5 = "Could not create H5 ad, missing ad unit id"
            java.lang.String r6 = "ad_unit"
            java.lang.String r7 = "Could not create H5 ad, object ID already exists"
            java.lang.String r8 = "Could not create H5 ad, too many existing objects"
            java.lang.String r9 = "Could not load H5 ad, object ID does not exist"
            java.lang.String r10 = "Could not show H5 ad, object ID does not exist"
            switch(r3) {
                case 0: goto L_0x01fe;
                case 1: goto L_0x01df;
                case 2: goto L_0x01c4;
                case 3: goto L_0x0147;
                case 4: goto L_0x0128;
                case 5: goto L_0x010d;
                case 6: goto L_0x00e1;
                default: goto L_0x00d7;
            }
        L_0x00d7:
            java.lang.String r12 = "H5 gmsg contained invalid action: "
            java.lang.String r12 = r12.concat(r0)
            com.google.android.gms.ads.internal.util.client.zzo.zze(r12)
            return
        L_0x00e1:
            java.util.Map r12 = r11.zzc
            java.lang.Long r0 = java.lang.Long.valueOf(r1)
            java.lang.Object r3 = r12.get(r0)
            com.google.android.gms.internal.ads.zzdtk r3 = (com.google.android.gms.internal.ads.zzdtk) r3
            if (r3 != 0) goto L_0x00f5
            java.lang.String r12 = "Could not dispose H5 ad, object ID does not exist"
            com.google.android.gms.ads.internal.util.client.zzo.zze(r12)
            return
        L_0x00f5:
            r3.zza()
            r12.remove(r0)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "Disposed H5 ad #"
            r12.<init>(r0)
            r12.append(r1)
            java.lang.String r12 = r12.toString()
            com.google.android.gms.ads.internal.util.zze.zza(r12)
            return
        L_0x010d:
            java.util.Map r12 = r11.zzc
            java.lang.Long r0 = java.lang.Long.valueOf(r1)
            java.lang.Object r12 = r12.get(r0)
            com.google.android.gms.internal.ads.zzdtk r12 = (com.google.android.gms.internal.ads.zzdtk) r12
            if (r12 != 0) goto L_0x0124
            com.google.android.gms.ads.internal.util.client.zzo.zze(r10)
            com.google.android.gms.internal.ads.zzdtp r12 = r11.zzb
            r12.zzq(r1)
            return
        L_0x0124:
            r12.zzc()
            return
        L_0x0128:
            java.util.Map r0 = r11.zzc
            java.lang.Long r3 = java.lang.Long.valueOf(r1)
            java.lang.Object r0 = r0.get(r3)
            com.google.android.gms.internal.ads.zzdtk r0 = (com.google.android.gms.internal.ads.zzdtk) r0
            if (r0 != 0) goto L_0x013f
            com.google.android.gms.ads.internal.util.client.zzo.zze(r9)
            com.google.android.gms.internal.ads.zzdtp r12 = r11.zzb
            r12.zzq(r1)
            return
        L_0x013f:
            com.google.android.gms.ads.internal.client.zzm r12 = zzc(r12)
            r0.zzb(r12)
            return
        L_0x0147:
            java.util.Map r0 = r11.zzc
            int r3 = r0.size()
            com.google.android.gms.internal.ads.zzbcv r9 = com.google.android.gms.internal.ads.zzbde.zzks
            com.google.android.gms.internal.ads.zzbdc r10 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r9 = r10.zzb(r9)
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            if (r3 < r9) goto L_0x0168
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r8)
            com.google.android.gms.internal.ads.zzdtp r12 = r11.zzb
            r12.zzi(r1)
            return
        L_0x0168:
            java.lang.Long r3 = java.lang.Long.valueOf(r1)
            boolean r8 = r0.containsKey(r3)
            if (r8 == 0) goto L_0x017b
            com.google.android.gms.ads.internal.util.client.zzo.zze(r7)
            com.google.android.gms.internal.ads.zzdtp r12 = r11.zzb
            r12.zzi(r1)
            return
        L_0x017b:
            java.lang.Object r12 = r12.get(r6)
            java.lang.String r12 = (java.lang.String) r12
            boolean r6 = android.text.TextUtils.isEmpty(r12)
            if (r6 == 0) goto L_0x0190
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r5)
            com.google.android.gms.internal.ads.zzdtp r12 = r11.zzb
            r12.zzi(r1)
            return
        L_0x0190:
            com.google.android.gms.internal.ads.zzdtu r5 = r11.zza
            com.google.android.gms.internal.ads.zzdtl r5 = r5.zzb()
            r5.zzb(r1)
            r5.zza(r12)
            com.google.android.gms.internal.ads.zzdtm r5 = r5.zzc()
            com.google.android.gms.internal.ads.zzdua r5 = r5.zzb()
            r0.put(r3, r5)
            com.google.android.gms.internal.ads.zzdtp r0 = r11.zzb
            r0.zzh(r1)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "Created H5 rewarded #"
            r0.<init>(r3)
            r0.append(r1)
            r0.append(r4)
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            com.google.android.gms.ads.internal.util.zze.zza(r12)
            return
        L_0x01c4:
            java.util.Map r12 = r11.zzc
            java.lang.Long r0 = java.lang.Long.valueOf(r1)
            java.lang.Object r12 = r12.get(r0)
            com.google.android.gms.internal.ads.zzdtk r12 = (com.google.android.gms.internal.ads.zzdtk) r12
            if (r12 != 0) goto L_0x01db
            com.google.android.gms.ads.internal.util.client.zzo.zze(r10)
            com.google.android.gms.internal.ads.zzdtp r12 = r11.zzb
            r12.zzf(r1)
            return
        L_0x01db:
            r12.zzc()
            return
        L_0x01df:
            java.util.Map r0 = r11.zzc
            java.lang.Long r3 = java.lang.Long.valueOf(r1)
            java.lang.Object r0 = r0.get(r3)
            com.google.android.gms.internal.ads.zzdtk r0 = (com.google.android.gms.internal.ads.zzdtk) r0
            if (r0 != 0) goto L_0x01f6
            com.google.android.gms.ads.internal.util.client.zzo.zze(r9)
            com.google.android.gms.internal.ads.zzdtp r12 = r11.zzb
            r12.zzf(r1)
            return
        L_0x01f6:
            com.google.android.gms.ads.internal.client.zzm r12 = zzc(r12)
            r0.zzb(r12)
            return
        L_0x01fe:
            java.util.Map r0 = r11.zzc
            int r3 = r0.size()
            com.google.android.gms.internal.ads.zzbcv r9 = com.google.android.gms.internal.ads.zzbde.zzks
            com.google.android.gms.internal.ads.zzbdc r10 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r9 = r10.zzb(r9)
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            if (r3 < r9) goto L_0x021f
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r8)
            com.google.android.gms.internal.ads.zzdtp r12 = r11.zzb
            r12.zzi(r1)
            return
        L_0x021f:
            java.lang.Long r3 = java.lang.Long.valueOf(r1)
            boolean r8 = r0.containsKey(r3)
            if (r8 == 0) goto L_0x0232
            com.google.android.gms.ads.internal.util.client.zzo.zze(r7)
            com.google.android.gms.internal.ads.zzdtp r12 = r11.zzb
            r12.zzi(r1)
            return
        L_0x0232:
            java.lang.Object r12 = r12.get(r6)
            java.lang.String r12 = (java.lang.String) r12
            boolean r6 = android.text.TextUtils.isEmpty(r12)
            if (r6 == 0) goto L_0x0247
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r5)
            com.google.android.gms.internal.ads.zzdtp r12 = r11.zzb
            r12.zzi(r1)
            return
        L_0x0247:
            com.google.android.gms.internal.ads.zzdtu r5 = r11.zza
            com.google.android.gms.internal.ads.zzdtl r5 = r5.zzb()
            r5.zzb(r1)
            r5.zza(r12)
            com.google.android.gms.internal.ads.zzdtm r5 = r5.zzc()
            com.google.android.gms.internal.ads.zzdtw r5 = r5.zza()
            r0.put(r3, r5)
            com.google.android.gms.internal.ads.zzdtp r0 = r11.zzb
            r0.zzh(r1)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "Created H5 interstitial #"
            r0.<init>(r3)
            r0.append(r1)
            r0.append(r4)
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            com.google.android.gms.ads.internal.util.zze.zza(r12)
            return
        L_0x027b:
            java.lang.String r12 = java.lang.String.valueOf(r1)
            java.lang.String r0 = "H5 gmsg did not contain a valid object id: "
            java.lang.String r12 = r0.concat(r12)
            com.google.android.gms.ads.internal.util.client.zzo.zze(r12)
            return
        L_0x0289:
            java.util.Map r12 = r11.zzc
            java.util.Collection r0 = r12.values()
            java.util.Iterator r0 = r0.iterator()
        L_0x0293:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x02a3
            java.lang.Object r1 = r0.next()
            com.google.android.gms.internal.ads.zzdtk r1 = (com.google.android.gms.internal.ads.zzdtk) r1
            r1.zza()
            goto L_0x0293
        L_0x02a3:
            r12.clear()
            return
        L_0x02a7:
            java.util.Map r12 = r11.zzc
            r12.clear()
            com.google.android.gms.internal.ads.zzdtp r12 = r11.zzb
            r12.zza()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdtr.zzf(java.lang.String):void");
    }
}
