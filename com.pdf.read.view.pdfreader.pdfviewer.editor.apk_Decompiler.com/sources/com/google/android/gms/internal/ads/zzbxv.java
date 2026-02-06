package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzbxv implements zzbya {
    public static final /* synthetic */ int zzb = 0;
    /* access modifiers changed from: private */
    public static final List zzc = Collections.synchronizedList(new ArrayList());
    boolean zza;
    private final zzhdk zzd;
    private final LinkedHashMap zze;
    private final List zzf = new ArrayList();
    private final List zzg = new ArrayList();
    private final Context zzh;
    private final zzbxx zzi;
    private final Object zzj = new Object();
    private HashSet zzk = new HashSet();
    private boolean zzl = false;
    private boolean zzm = false;

    public zzbxv(Context context, VersionInfoParcel versionInfoParcel, zzbxx zzbxx, @Nullable String str, zzbxw zzbxw) {
        Preconditions.checkNotNull(zzbxx, "SafeBrowsing config is not present.");
        this.zzh = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.zze = new LinkedHashMap();
        this.zzi = zzbxx;
        for (String lowerCase : zzbxx.zze) {
            this.zzk.add(lowerCase.toLowerCase(Locale.ENGLISH));
        }
        this.zzk.remove("cookie".toLowerCase(Locale.ENGLISH));
        zzhdk zzc2 = zzhfm.zzc();
        zzc2.zzn(9);
        if (str != null) {
            zzc2.zzj(str);
            zzc2.zzh(str);
        }
        zzhdl zzc3 = zzhdm.zzc();
        String str2 = this.zzi.zza;
        if (str2 != null) {
            zzc3.zza(str2);
        }
        zzc2.zzg((zzhdm) zzc3.zzbr());
        zzhfa zzc4 = zzhfb.zzc();
        zzc4.zzc(Wrappers.packageManager(this.zzh).isCallerInstantApp());
        String str3 = versionInfoParcel.afmaVersion;
        if (str3 != null) {
            zzc4.zza(str3);
        }
        long apkVersion = (long) GoogleApiAvailabilityLight.getInstance().getApkVersion(this.zzh);
        if (apkVersion > 0) {
            zzc4.zzb(apkVersion);
        }
        zzc2.zzf((zzhfb) zzc4.zzbr());
        this.zzd = zzc2;
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:225)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public static /* synthetic */ oOOO0O0O.o0Ooooo0.C5537OooOoOO zzb(com.google.android.gms.internal.ads.zzbxv r10, java.util.Map r11) {
        /*
            r0 = 1
            if (r11 != 0) goto L_0x0005
            goto L_0x007c
        L_0x0005:
            java.util.Set r1 = r11.keySet()     // Catch:{ JSONException -> 0x0079 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ JSONException -> 0x0079 }
        L_0x000d:
            boolean r2 = r1.hasNext()     // Catch:{ JSONException -> 0x0079 }
            if (r2 == 0) goto L_0x007c
            java.lang.Object r2 = r1.next()     // Catch:{ JSONException -> 0x0079 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ JSONException -> 0x0079 }
            java.lang.Object r3 = r11.get(r2)     // Catch:{ JSONException -> 0x0079 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ JSONException -> 0x0079 }
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0079 }
            r4.<init>(r3)     // Catch:{ JSONException -> 0x0079 }
            java.lang.String r3 = "matches"
            org.json.JSONArray r3 = r4.optJSONArray(r3)     // Catch:{ JSONException -> 0x0079 }
            if (r3 == 0) goto L_0x000d
            java.lang.Object r4 = r10.zzj     // Catch:{ JSONException -> 0x0079 }
            monitor-enter(r4)     // Catch:{ JSONException -> 0x0079 }
            int r5 = r3.length()     // Catch:{ all -> 0x0055 }
            monitor-enter(r4)     // Catch:{ all -> 0x0055 }
            java.util.LinkedHashMap r6 = r10.zze     // Catch:{ all -> 0x0074 }
            java.lang.Object r6 = r6.get(r2)     // Catch:{ all -> 0x0074 }
            com.google.android.gms.internal.ads.zzhey r6 = (com.google.android.gms.internal.ads.zzhey) r6     // Catch:{ all -> 0x0074 }
            monitor-exit(r4)     // Catch:{ all -> 0x0074 }
            if (r6 != 0) goto L_0x0057
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0055 }
            r3.<init>()     // Catch:{ all -> 0x0055 }
            java.lang.String r5 = "Cannot find the corresponding resource object for "
            r3.append(r5)     // Catch:{ all -> 0x0055 }
            r3.append(r2)     // Catch:{ all -> 0x0055 }
            java.lang.String r2 = r3.toString()     // Catch:{ all -> 0x0055 }
            com.google.android.gms.internal.ads.zzbxz.zza(r2)     // Catch:{ all -> 0x0055 }
            monitor-exit(r4)     // Catch:{ all -> 0x0055 }
            goto L_0x000d
        L_0x0055:
            r10 = move-exception
            goto L_0x0077
        L_0x0057:
            r2 = 0
            r7 = r2
        L_0x0059:
            if (r7 >= r5) goto L_0x006a
            org.json.JSONObject r8 = r3.getJSONObject(r7)     // Catch:{ all -> 0x0055 }
            java.lang.String r9 = "threat_type"
            java.lang.String r8 = r8.getString(r9)     // Catch:{ all -> 0x0055 }
            r6.zza(r8)     // Catch:{ all -> 0x0055 }
            int r7 = r7 + r0
            goto L_0x0059
        L_0x006a:
            boolean r3 = r10.zza     // Catch:{ all -> 0x0055 }
            if (r5 <= 0) goto L_0x006f
            r2 = r0
        L_0x006f:
            r2 = r2 | r3
            r10.zza = r2     // Catch:{ all -> 0x0055 }
            monitor-exit(r4)     // Catch:{ all -> 0x0055 }
            goto L_0x000d
        L_0x0074:
            r10 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x0074 }
            throw r10     // Catch:{ all -> 0x0055 }
        L_0x0077:
            monitor-exit(r4)     // Catch:{ all -> 0x0055 }
            throw r10     // Catch:{ JSONException -> 0x0079 }
        L_0x0079:
            r10 = move-exception
            goto L_0x0182
        L_0x007c:
            boolean r11 = r10.zza     // Catch:{ JSONException -> 0x0079 }
            if (r11 == 0) goto L_0x008f
            java.lang.Object r11 = r10.zzj     // Catch:{ JSONException -> 0x0079 }
            monitor-enter(r11)     // Catch:{ JSONException -> 0x0079 }
            com.google.android.gms.internal.ads.zzhdk r1 = r10.zzd     // Catch:{ all -> 0x008c }
            r2 = 10
            r1.zzn(r2)     // Catch:{ all -> 0x008c }
            monitor-exit(r11)     // Catch:{ all -> 0x008c }
            goto L_0x008f
        L_0x008c:
            r10 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x008c }
            throw r10     // Catch:{ JSONException -> 0x0079 }
        L_0x008f:
            boolean r11 = r10.zza     // Catch:{ JSONException -> 0x0079 }
            r1 = 0
            if (r11 == 0) goto L_0x009a
            com.google.android.gms.internal.ads.zzbxx r2 = r10.zzi     // Catch:{ JSONException -> 0x0079 }
            boolean r2 = r2.zzg     // Catch:{ JSONException -> 0x0079 }
            if (r2 != 0) goto L_0x00ac
        L_0x009a:
            boolean r2 = r10.zzm     // Catch:{ JSONException -> 0x0079 }
            if (r2 == 0) goto L_0x00a4
            com.google.android.gms.internal.ads.zzbxx r2 = r10.zzi     // Catch:{ JSONException -> 0x0079 }
            boolean r2 = r2.zzf     // Catch:{ JSONException -> 0x0079 }
            if (r2 != 0) goto L_0x00ac
        L_0x00a4:
            if (r11 != 0) goto L_0x017d
            com.google.android.gms.internal.ads.zzbxx r11 = r10.zzi     // Catch:{ JSONException -> 0x0079 }
            boolean r11 = r11.zzd     // Catch:{ JSONException -> 0x0079 }
            if (r11 == 0) goto L_0x017d
        L_0x00ac:
            java.lang.Object r11 = r10.zzj     // Catch:{ JSONException -> 0x0079 }
            monitor-enter(r11)     // Catch:{ JSONException -> 0x0079 }
            java.util.LinkedHashMap r2 = r10.zze     // Catch:{ all -> 0x00d1 }
            java.util.Collection r2 = r2.values()     // Catch:{ all -> 0x00d1 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x00d1 }
        L_0x00b9:
            boolean r3 = r2.hasNext()     // Catch:{ all -> 0x00d1 }
            if (r3 == 0) goto L_0x00d4
            java.lang.Object r3 = r2.next()     // Catch:{ all -> 0x00d1 }
            com.google.android.gms.internal.ads.zzhey r3 = (com.google.android.gms.internal.ads.zzhey) r3     // Catch:{ all -> 0x00d1 }
            com.google.android.gms.internal.ads.zzhdk r4 = r10.zzd     // Catch:{ all -> 0x00d1 }
            com.google.android.gms.internal.ads.zzgzh r3 = r3.zzbr()     // Catch:{ all -> 0x00d1 }
            com.google.android.gms.internal.ads.zzhez r3 = (com.google.android.gms.internal.ads.zzhez) r3     // Catch:{ all -> 0x00d1 }
            r4.zzc(r3)     // Catch:{ all -> 0x00d1 }
            goto L_0x00b9
        L_0x00d1:
            r10 = move-exception
            goto L_0x017b
        L_0x00d4:
            com.google.android.gms.internal.ads.zzhdk r2 = r10.zzd     // Catch:{ all -> 0x00d1 }
            java.util.List r3 = r10.zzf     // Catch:{ all -> 0x00d1 }
            r2.zza(r3)     // Catch:{ all -> 0x00d1 }
            java.util.List r3 = r10.zzg     // Catch:{ all -> 0x00d1 }
            r2.zzb(r3)     // Catch:{ all -> 0x00d1 }
            boolean r3 = com.google.android.gms.internal.ads.zzbxz.zzb()     // Catch:{ all -> 0x00d1 }
            if (r3 == 0) goto L_0x0145
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x00d1 }
            java.lang.String r4 = r2.zzl()     // Catch:{ all -> 0x00d1 }
            java.lang.String r5 = r2.zzk()     // Catch:{ all -> 0x00d1 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x00d1 }
            r6.<init>()     // Catch:{ all -> 0x00d1 }
            java.lang.String r7 = "Sending SB report\n  url: "
            r6.append(r7)     // Catch:{ all -> 0x00d1 }
            r6.append(r4)     // Catch:{ all -> 0x00d1 }
            java.lang.String r4 = "\n  clickUrl: "
            r6.append(r4)     // Catch:{ all -> 0x00d1 }
            r6.append(r5)     // Catch:{ all -> 0x00d1 }
            java.lang.String r4 = "\n  resources: \n"
            r6.append(r4)     // Catch:{ all -> 0x00d1 }
            java.lang.String r4 = r6.toString()     // Catch:{ all -> 0x00d1 }
            r3.<init>(r4)     // Catch:{ all -> 0x00d1 }
            java.util.List r4 = r2.zzm()     // Catch:{ all -> 0x00d1 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ all -> 0x00d1 }
        L_0x0119:
            boolean r5 = r4.hasNext()     // Catch:{ all -> 0x00d1 }
            if (r5 == 0) goto L_0x013e
            java.lang.Object r5 = r4.next()     // Catch:{ all -> 0x00d1 }
            com.google.android.gms.internal.ads.zzhez r5 = (com.google.android.gms.internal.ads.zzhez) r5     // Catch:{ all -> 0x00d1 }
            java.lang.String r6 = "    ["
            r3.append(r6)     // Catch:{ all -> 0x00d1 }
            int r6 = r5.zzc()     // Catch:{ all -> 0x00d1 }
            r3.append(r6)     // Catch:{ all -> 0x00d1 }
            java.lang.String r6 = "] "
            r3.append(r6)     // Catch:{ all -> 0x00d1 }
            java.lang.String r5 = r5.zzg()     // Catch:{ all -> 0x00d1 }
            r3.append(r5)     // Catch:{ all -> 0x00d1 }
            goto L_0x0119
        L_0x013e:
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x00d1 }
            com.google.android.gms.internal.ads.zzbxz.zza(r3)     // Catch:{ all -> 0x00d1 }
        L_0x0145:
            com.google.android.gms.internal.ads.zzgzh r2 = r2.zzbr()     // Catch:{ all -> 0x00d1 }
            com.google.android.gms.internal.ads.zzhfm r2 = (com.google.android.gms.internal.ads.zzhfm) r2     // Catch:{ all -> 0x00d1 }
            byte[] r2 = r2.zzaV()     // Catch:{ all -> 0x00d1 }
            com.google.android.gms.internal.ads.zzbxx r3 = r10.zzi     // Catch:{ all -> 0x00d1 }
            java.lang.String r3 = r3.zzb     // Catch:{ all -> 0x00d1 }
            com.google.android.gms.ads.internal.util.zzbo r4 = new com.google.android.gms.ads.internal.util.zzbo     // Catch:{ all -> 0x00d1 }
            android.content.Context r10 = r10.zzh     // Catch:{ all -> 0x00d1 }
            r4.<init>(r10)     // Catch:{ all -> 0x00d1 }
            oOOO0O0O.o0Ooooo0.OooOoOO r10 = r4.zzb(r0, r3, r1, r2)     // Catch:{ all -> 0x00d1 }
            boolean r0 = com.google.android.gms.internal.ads.zzbxz.zzb()     // Catch:{ all -> 0x00d1 }
            if (r0 == 0) goto L_0x016e
            com.google.android.gms.internal.ads.zzbxs r0 = new com.google.android.gms.internal.ads.zzbxs     // Catch:{ all -> 0x00d1 }
            r0.<init>()     // Catch:{ all -> 0x00d1 }
            com.google.android.gms.internal.ads.zzgdy r1 = com.google.android.gms.internal.ads.zzcaf.zza     // Catch:{ all -> 0x00d1 }
            r10.addListener(r0, r1)     // Catch:{ all -> 0x00d1 }
        L_0x016e:
            com.google.android.gms.internal.ads.zzbxt r0 = new com.google.android.gms.internal.ads.zzbxt     // Catch:{ all -> 0x00d1 }
            r0.<init>()     // Catch:{ all -> 0x00d1 }
            com.google.android.gms.internal.ads.zzgdy r1 = com.google.android.gms.internal.ads.zzcaf.zzg     // Catch:{ all -> 0x00d1 }
            oOOO0O0O.o0Ooooo0.OooOoOO r10 = com.google.android.gms.internal.ads.zzgdn.zzm(r10, r0, r1)     // Catch:{ all -> 0x00d1 }
            monitor-exit(r11)     // Catch:{ all -> 0x00d1 }
            goto L_0x01a2
        L_0x017b:
            monitor-exit(r11)     // Catch:{ all -> 0x00d1 }
            throw r10     // Catch:{ JSONException -> 0x0079 }
        L_0x017d:
            oOOO0O0O.o0Ooooo0.OooOoOO r10 = com.google.android.gms.internal.ads.zzgdn.zzh(r1)     // Catch:{ JSONException -> 0x0079 }
            goto L_0x01a2
        L_0x0182:
            com.google.android.gms.internal.ads.zzbeo r11 = com.google.android.gms.internal.ads.zzbfm.zza
            java.lang.Object r11 = r11.zze()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L_0x0197
            int r11 = com.google.android.gms.ads.internal.util.zze.zza
            java.lang.String r11 = "Failed to get SafeBrowsing metadata"
            com.google.android.gms.ads.internal.util.client.zzo.zzf(r11, r10)
        L_0x0197:
            java.lang.Exception r10 = new java.lang.Exception
            java.lang.String r11 = "Safebrowsing report transmission failed."
            r10.<init>(r11)
            oOOO0O0O.o0Ooooo0.OooOoOO r10 = com.google.android.gms.internal.ads.zzgdn.zzg(r10)
        L_0x01a2:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbxv.zzb(com.google.android.gms.internal.ads.zzbxv, java.util.Map):oOOO0O0O.o0Ooooo0.OooOoOO");
    }

    public static /* synthetic */ void zzd(zzbxv zzbxv, Bitmap bitmap) {
        zzgxx zzt = zzgxz.zzt();
        bitmap.compress(Bitmap.CompressFormat.PNG, 0, zzt);
        synchronized (zzbxv.zzj) {
            zzhdk zzhdk = zzbxv.zzd;
            zzhes zzc2 = zzheu.zzc();
            zzc2.zza(zzt.zzb());
            zzc2.zzb("image/png");
            zzc2.zzc(2);
            zzhdk.zzi((zzheu) zzc2.zzbr());
        }
    }

    public final zzbxx zza() {
        return this.zzi;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0022, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zze(java.lang.String r8, java.util.Map r9, int r10) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.zzj
            monitor-enter(r0)
            r1 = 3
            if (r10 != r1) goto L_0x000d
            r2 = 1
            r7.zzm = r2     // Catch:{ all -> 0x000a }
            goto L_0x000d
        L_0x000a:
            r8 = move-exception
            goto L_0x00b2
        L_0x000d:
            java.util.LinkedHashMap r2 = r7.zze     // Catch:{ all -> 0x000a }
            boolean r3 = r2.containsKey(r8)     // Catch:{ all -> 0x000a }
            if (r3 == 0) goto L_0x0023
            if (r10 != r1) goto L_0x0021
            java.lang.Object r8 = r2.get(r8)     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.zzhey r8 = (com.google.android.gms.internal.ads.zzhey) r8     // Catch:{ all -> 0x000a }
            r9 = 4
            r8.zze(r9)     // Catch:{ all -> 0x000a }
        L_0x0021:
            monitor-exit(r0)     // Catch:{ all -> 0x000a }
            return
        L_0x0023:
            com.google.android.gms.internal.ads.zzhey r1 = com.google.android.gms.internal.ads.zzhez.zzd()     // Catch:{ all -> 0x000a }
            int r10 = com.google.android.gms.internal.ads.zzhex.zza(r10)     // Catch:{ all -> 0x000a }
            if (r10 == 0) goto L_0x0030
            r1.zze(r10)     // Catch:{ all -> 0x000a }
        L_0x0030:
            int r10 = r2.size()     // Catch:{ all -> 0x000a }
            r1.zzb(r10)     // Catch:{ all -> 0x000a }
            r1.zzd(r8)     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.zzhdx r10 = com.google.android.gms.internal.ads.zzhea.zzc()     // Catch:{ all -> 0x000a }
            java.util.HashSet r3 = r7.zzk     // Catch:{ all -> 0x000a }
            boolean r3 = r3.isEmpty()     // Catch:{ all -> 0x000a }
            if (r3 != 0) goto L_0x00a4
            if (r9 == 0) goto L_0x00a4
            java.util.Set r9 = r9.entrySet()     // Catch:{ all -> 0x000a }
            java.util.Iterator r9 = r9.iterator()     // Catch:{ all -> 0x000a }
        L_0x0050:
            boolean r3 = r9.hasNext()     // Catch:{ all -> 0x000a }
            if (r3 == 0) goto L_0x00a4
            java.lang.Object r3 = r9.next()     // Catch:{ all -> 0x000a }
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch:{ all -> 0x000a }
            java.lang.Object r4 = r3.getKey()     // Catch:{ all -> 0x000a }
            if (r4 == 0) goto L_0x0069
            java.lang.Object r4 = r3.getKey()     // Catch:{ all -> 0x000a }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x000a }
            goto L_0x006b
        L_0x0069:
            java.lang.String r4 = ""
        L_0x006b:
            java.lang.Object r5 = r3.getValue()     // Catch:{ all -> 0x000a }
            if (r5 == 0) goto L_0x0078
            java.lang.Object r3 = r3.getValue()     // Catch:{ all -> 0x000a }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x000a }
            goto L_0x007a
        L_0x0078:
            java.lang.String r3 = ""
        L_0x007a:
            java.util.Locale r5 = java.util.Locale.ENGLISH     // Catch:{ all -> 0x000a }
            java.lang.String r5 = r4.toLowerCase(r5)     // Catch:{ all -> 0x000a }
            java.util.HashSet r6 = r7.zzk     // Catch:{ all -> 0x000a }
            boolean r5 = r6.contains(r5)     // Catch:{ all -> 0x000a }
            if (r5 == 0) goto L_0x0050
            com.google.android.gms.internal.ads.zzhdv r5 = com.google.android.gms.internal.ads.zzhdw.zzc()     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.zzgxz r4 = com.google.android.gms.internal.ads.zzgxz.zzw(r4)     // Catch:{ all -> 0x000a }
            r5.zza(r4)     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.zzgxz r3 = com.google.android.gms.internal.ads.zzgxz.zzw(r3)     // Catch:{ all -> 0x000a }
            r5.zzb(r3)     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.zzgzh r3 = r5.zzbr()     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.zzhdw r3 = (com.google.android.gms.internal.ads.zzhdw) r3     // Catch:{ all -> 0x000a }
            r10.zza(r3)     // Catch:{ all -> 0x000a }
            goto L_0x0050
        L_0x00a4:
            com.google.android.gms.internal.ads.zzgzh r9 = r10.zzbr()     // Catch:{ all -> 0x000a }
            com.google.android.gms.internal.ads.zzhea r9 = (com.google.android.gms.internal.ads.zzhea) r9     // Catch:{ all -> 0x000a }
            r1.zzc(r9)     // Catch:{ all -> 0x000a }
            r2.put(r8, r1)     // Catch:{ all -> 0x000a }
            monitor-exit(r0)     // Catch:{ all -> 0x000a }
            return
        L_0x00b2:
            monitor-exit(r0)     // Catch:{ all -> 0x000a }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbxv.zze(java.lang.String, java.util.Map, int):void");
    }

    public final void zzf() {
        synchronized (this.zzj) {
            this.zze.keySet();
            C5537OooOoOO zzh2 = zzgdn.zzh(Collections.emptyMap());
            zzbxq zzbxq = new zzbxq(this);
            zzgdy zzgdy = zzcaf.zzg;
            C5537OooOoOO zzn = zzgdn.zzn(zzh2, zzbxq, zzgdy);
            C5537OooOoOO zzo = zzgdn.zzo(zzn, 10, TimeUnit.SECONDS, zzcaf.zzd);
            zzgdn.zzr(zzn, new zzbxu(this, zzo), zzgdy);
            zzc.add(zzo);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x003a A[SYNTHETIC, Splitter:B:18:0x003a] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x007e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zzg(android.view.View r8) {
        /*
            r7 = this;
            com.google.android.gms.internal.ads.zzbxx r0 = r7.zzi
            boolean r0 = r0.zzc
            if (r0 != 0) goto L_0x0008
            goto L_0x0088
        L_0x0008:
            boolean r0 = r7.zzl
            if (r0 != 0) goto L_0x0088
            com.google.android.gms.ads.internal.zzv.zzr()
            r0 = 1
            r1 = 0
            if (r8 != 0) goto L_0x0015
            goto L_0x0076
        L_0x0015:
            boolean r2 = r8.isDrawingCacheEnabled()     // Catch:{ RuntimeException -> 0x0027 }
            r8.setDrawingCacheEnabled(r0)     // Catch:{ RuntimeException -> 0x0027 }
            android.graphics.Bitmap r3 = r8.getDrawingCache()     // Catch:{ RuntimeException -> 0x0027 }
            if (r3 == 0) goto L_0x0029
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r3)     // Catch:{ RuntimeException -> 0x0027 }
            goto L_0x002a
        L_0x0027:
            r2 = move-exception
            goto L_0x0030
        L_0x0029:
            r3 = r1
        L_0x002a:
            r8.setDrawingCacheEnabled(r2)     // Catch:{ RuntimeException -> 0x002e }
            goto L_0x0038
        L_0x002e:
            r2 = move-exception
            goto L_0x0031
        L_0x0030:
            r3 = r1
        L_0x0031:
            int r4 = com.google.android.gms.ads.internal.util.zze.zza
            java.lang.String r4 = "Fail to capture the web view"
            com.google.android.gms.ads.internal.util.client.zzo.zzh(r4, r2)
        L_0x0038:
            if (r3 != 0) goto L_0x0075
            int r2 = r8.getWidth()     // Catch:{ RuntimeException -> 0x0063 }
            int r3 = r8.getHeight()     // Catch:{ RuntimeException -> 0x0063 }
            if (r2 == 0) goto L_0x0065
            if (r3 != 0) goto L_0x0047
            goto L_0x0065
        L_0x0047:
            int r4 = r8.getWidth()     // Catch:{ RuntimeException -> 0x0063 }
            int r5 = r8.getHeight()     // Catch:{ RuntimeException -> 0x0063 }
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.RGB_565     // Catch:{ RuntimeException -> 0x0063 }
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createBitmap(r4, r5, r6)     // Catch:{ RuntimeException -> 0x0063 }
            android.graphics.Canvas r5 = new android.graphics.Canvas     // Catch:{ RuntimeException -> 0x0063 }
            r5.<init>(r4)     // Catch:{ RuntimeException -> 0x0063 }
            r6 = 0
            r8.layout(r6, r6, r2, r3)     // Catch:{ RuntimeException -> 0x0063 }
            r8.draw(r5)     // Catch:{ RuntimeException -> 0x0063 }
            r1 = r4
            goto L_0x0076
        L_0x0063:
            r8 = move-exception
            goto L_0x006d
        L_0x0065:
            java.lang.String r8 = "Width or height of view is zero"
            int r2 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ RuntimeException -> 0x0063 }
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r8)     // Catch:{ RuntimeException -> 0x0063 }
            goto L_0x0076
        L_0x006d:
            int r2 = com.google.android.gms.ads.internal.util.zze.zza
            java.lang.String r2 = "Fail to capture the webview"
            com.google.android.gms.ads.internal.util.client.zzo.zzh(r2, r8)
            goto L_0x0076
        L_0x0075:
            r1 = r3
        L_0x0076:
            if (r1 != 0) goto L_0x007e
            java.lang.String r8 = "Failed to capture the webview bitmap."
            com.google.android.gms.internal.ads.zzbxz.zza(r8)
            return
        L_0x007e:
            r7.zzl = r0
            com.google.android.gms.internal.ads.zzbxr r8 = new com.google.android.gms.internal.ads.zzbxr
            r8.<init>(r7, r1)
            com.google.android.gms.ads.internal.util.zzs.zzh(r8)
        L_0x0088:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbxv.zzg(android.view.View):void");
    }

    public final void zzh(String str) {
        synchronized (this.zzj) {
            if (str == null) {
                try {
                    this.zzd.zzd();
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                this.zzd.zze(str);
            }
        }
    }

    public final boolean zzi() {
        return PlatformVersion.isAtLeastKitKat() && this.zzi.zzc && !this.zzl;
    }
}
