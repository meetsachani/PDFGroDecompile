package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.overlay.zzaa;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.client.zzu;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzb;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.a;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import oOOO0O0O.o000oOoO.C1653OooO0O0;

public final class zzbkr implements zzbkf {
    @Nullable
    private final zzb zza;
    @Nullable
    private final zzdsj zzb;
    @Nullable
    private zzu zzc = null;
    @Nullable
    private final zzbso zzd;
    @Nullable
    private final zzeca zze;
    @Nullable
    private final zzcmq zzf;
    private zzaa zzg = null;
    private final zzgdy zzh = zzcaf.zzg;

    public zzbkr(zzb zzb2, zzbso zzbso, zzeca zzeca, zzdsj zzdsj, zzcmq zzcmq) {
        this.zza = zzb2;
        this.zzd = zzbso;
        this.zze = zzeca;
        this.zzb = zzdsj;
        this.zzf = zzcmq;
    }

    public static int zzb(Map map) {
        String str = (String) map.get("o");
        if (str == null) {
            return -1;
        }
        if (TtmlNode.TAG_P.equalsIgnoreCase(str)) {
            return 7;
        }
        if ("l".equalsIgnoreCase(str)) {
            return 6;
        }
        return a.q.equalsIgnoreCase(str) ? 14 : -1;
    }

    public static Uri zzc(Context context, zzavu zzavu, Uri uri, View view, @Nullable Activity activity, @Nullable zzfda zzfda) {
        if (zzavu == null) {
            return uri;
        }
        try {
            return (!((Boolean) zzbd.zzc().zzb(zzbde.zzmu)).booleanValue() || zzfda == null) ? zzavu.zze(uri) ? zzavu.zza(uri, context, view, activity) : uri : zzavu.zze(uri) ? zzfda.zza(uri, context, view, activity) : uri;
        } catch (zzavv unused) {
            return uri;
        } catch (Exception e) {
            zzv.zzp().zzw(e, "OpenGmsgHandler.maybeAddClickSignalsToUri");
            return uri;
        }
    }

    public static Uri zzd(Uri uri) {
        try {
            if (uri.getQueryParameter("aclk_ms") != null) {
                return uri.buildUpon().appendQueryParameter("aclk_upms", String.valueOf(SystemClock.uptimeMillis())).build();
            }
        } catch (UnsupportedOperationException e) {
            String valueOf = String.valueOf(uri.toString());
            int i = zze.zza;
            zzo.zzh("Error adding click uptime parameter to url: ".concat(valueOf), e);
        }
        return uri;
    }

    public static boolean zzf(Map map) {
        return "1".equals(map.get("custom_close"));
    }

    /* access modifiers changed from: private */
    public final void zzh(String str, zza zza2, Map map, String str2) {
        String str3;
        boolean z;
        boolean z2;
        Object obj;
        Object obj2;
        HashMap hashMap;
        boolean z3;
        zza zza3 = zza2;
        Map map2 = map;
        String str4 = str2;
        zzcfg zzcfg = (zzcfg) zza3;
        zzfca zzD = zzcfg.zzD();
        zzfcd zzR = zzcfg.zzR();
        boolean z4 = false;
        if (zzD == null || zzR == null) {
            str3 = "";
            z = false;
        } else {
            String str5 = zzR.zzb;
            z = zzD.zzb();
            str3 = str5;
        }
        boolean z5 = !((Boolean) zzbd.zzc().zzb(zzbde.zzlg)).booleanValue() || !map2.containsKey("sc") || !((String) map2.get("sc")).equals("0");
        boolean z6 = ((Boolean) zzbd.zzc().zzb(zzbde.zzng)).booleanValue() && map2.containsKey("ig_cl") && ((String) map2.get("ig_cl")).equals("true");
        if ("expand".equalsIgnoreCase(str4)) {
            if (zzcfg.zzaF()) {
                int i = zze.zza;
                zzo.zzj("Cannot expand WebView that is already expanded.");
                return;
            }
            zzk(false);
            ((zzcgq) zza3).zzaL(zzf(map), zzb(map), z5);
        } else if ("webapp".equalsIgnoreCase(str4)) {
            zzk(false);
            boolean z7 = ((Boolean) zzbd.zzc().zzb(zzbde.zzmq)).booleanValue() && Objects.equals(map2.get("is_allowed_for_lock_screen"), "1");
            if (str != null) {
                ((zzcgq) zza3).zzaN(zzf(map), zzb(map), str, z5, z7);
            } else {
                ((zzcgq) zza3).zzaM(zzf(map), zzb(map), (String) map2.get("html"), (String) map2.get("baseurl"), z5);
            }
        } else {
            Intent intent = null;
            if ("chrome_custom_tab".equalsIgnoreCase(str4)) {
                Context context = zzcfg.getContext();
                if (((Boolean) zzbd.zzc().zzb(zzbde.zzeY)).booleanValue()) {
                    zze.zza("User opt out chrome custom tab.");
                    zzm(10);
                } else {
                    if (((Boolean) zzbd.zzc().zzb(zzbde.zzeT)).booleanValue()) {
                        String Wja3o2vx62 = C1653OooO0O0.Wja3o2vx62(context, (List) null, false);
                        if (Wja3o2vx62 != null && !context.getPackageName().equals(Wja3o2vx62)) {
                            z4 = true;
                        }
                    } else {
                        z4 = zzbef.zzg(context);
                    }
                    if (!z4) {
                        zzm(4);
                    } else {
                        zzk(true);
                        if (TextUtils.isEmpty(str)) {
                            int i2 = zze.zza;
                            zzo.zzj("Cannot open browser with null or empty url");
                            zzm(7);
                            return;
                        }
                        Uri zzd2 = zzd(zzc(zzcfg.getContext(), zzcfg.zzI(), Uri.parse(str), zzcfg.zzF(), zzcfg.zzi(), zzcfg.zzS()));
                        if (!z || this.zze == null || !zzl(zza3, zzcfg.getContext(), zzd2.toString(), str3)) {
                            this.zzg = new zzbko(this);
                            ((zzcgq) zza3).zzaJ(new zzc((String) null, zzd2.toString(), (String) null, (String) null, (String) null, (String) null, (String) null, (Intent) null, ObjectWrapper.wrap(this.zzg).asBinder(), true), z5, z6, str3);
                            return;
                        }
                        return;
                    }
                }
                map2.put("use_first_package", "true");
                map2.put("use_running_process", "true");
                zzj(zza2, map, z, str3, z5, z6);
            } else if (MBridgeConstans.DYNAMIC_VIEW_WX_APP.equalsIgnoreCase(str4) && "true".equalsIgnoreCase((String) map2.get("system_browser"))) {
                zzj(zza2, map, z, str3, z5, z6);
            } else if ("open_app".equalsIgnoreCase(str4)) {
                if (((Boolean) zzbd.zzc().zzb(zzbde.zziE)).booleanValue()) {
                    zzk(true);
                    String str6 = (String) map2.get(TtmlNode.TAG_P);
                    if (str6 == null) {
                        int i3 = zze.zza;
                        zzo.zzj("Package name missing from open app action.");
                    } else if (!z || this.zze == null || !zzl(zza3, zzcfg.getContext(), str6, str3)) {
                        PackageManager packageManager = zzcfg.getContext().getPackageManager();
                        if (packageManager == null) {
                            int i4 = zze.zza;
                            zzo.zzj("Cannot get package manager from open app action.");
                            return;
                        }
                        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str6);
                        if (launchIntentForPackage != null) {
                            ((zzcgq) zza3).zzaJ(new zzc(launchIntentForPackage, this.zzg), z5, z6, str3);
                        }
                    }
                }
            } else {
                zzk(true);
                String str7 = (String) map2.get("intent_url");
                if (!TextUtils.isEmpty(str7)) {
                    try {
                        intent = Intent.parseUri(str7, 0);
                    } catch (URISyntaxException e) {
                        URISyntaxException uRISyntaxException = e;
                        String valueOf = String.valueOf(str7);
                        int i5 = zze.zza;
                        zzo.zzh("Error parsing the url: ".concat(valueOf), uRISyntaxException);
                    }
                }
                Intent intent2 = intent;
                if (!(intent2 == null || intent2.getData() == null)) {
                    Uri data = intent2.getData();
                    if (!Uri.EMPTY.equals(data)) {
                        Uri zzd3 = zzd(zzc(zzcfg.getContext(), zzcfg.zzI(), data, zzcfg.zzF(), zzcfg.zzi(), zzcfg.zzS()));
                        if (!TextUtils.isEmpty(intent2.getType())) {
                            if (((Boolean) zzbd.zzc().zzb(zzbde.zziF)).booleanValue()) {
                                intent2.setDataAndType(zzd3, intent2.getType());
                            }
                        }
                        intent2.setData(zzd3);
                    }
                }
                boolean z8 = ((Boolean) zzbd.zzc().zzb(zzbde.zzja)).booleanValue() && "intent_async".equalsIgnoreCase(str4) && map2.containsKey("event_id");
                HashMap hashMap2 = new HashMap();
                if (z8) {
                    zzbkp zzbkp = r1;
                    boolean z9 = z5;
                    HashMap hashMap3 = hashMap2;
                    obj = TtmlNode.TAG_P;
                    obj2 = "event_id";
                    z2 = z6;
                    hashMap = hashMap3;
                    zzbkp zzbkp2 = new zzbkp(this, z9, zza2, hashMap3, map);
                    this.zzg = zzbkp;
                    z3 = false;
                } else {
                    z2 = z6;
                    obj = TtmlNode.TAG_P;
                    hashMap = hashMap2;
                    obj2 = "event_id";
                    z3 = z5;
                }
                if (intent2 == null) {
                    boolean z10 = z2;
                    String uri = !TextUtils.isEmpty(str) ? zzd(zzc(zzcfg.getContext(), zzcfg.zzI(), Uri.parse(str), zzcfg.zzF(), zzcfg.zzi(), zzcfg.zzS())).toString() : str;
                    if (!z || this.zze == null || !zzl(zza3, zzcfg.getContext(), uri, str3)) {
                        ((zzcgq) zza3).zzaJ(new zzc((String) map2.get("i"), uri, (String) map2.get("m"), (String) map2.get(obj), (String) map2.get(a.q), (String) map2.get("f"), (String) map2.get("e"), this.zzg), z3, z10, str3);
                    } else if (z8) {
                        hashMap.put((String) map2.get(obj2), Boolean.TRUE);
                        ((zzbna) zza3).zzd("openIntentAsync", hashMap);
                    }
                } else if (!z || this.zze == null || !zzl(zza3, zzcfg.getContext(), intent2.getData().toString(), str3)) {
                    ((zzcgq) zza3).zzaJ(new zzc(intent2, this.zzg), z3, z2, str3);
                } else if (z8) {
                    hashMap.put((String) map2.get(obj2), Boolean.TRUE);
                    ((zzbna) zza3).zzd("openIntentAsync", hashMap);
                }
            }
        }
    }

    private final void zzi(Context context, String str, String str2) {
        zzeca zzeca = this.zze;
        zzeca.zzc(str);
        zzdsj zzdsj = this.zzb;
        if (zzdsj != null) {
            zzecl.zzp(context, zzdsj, zzeca, str, "dialog_not_shown", zzfyt.zze("dialog_not_shown_reason", str2));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v0, resolved type: android.content.Intent} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v2, resolved type: android.content.Intent} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v15, resolved type: android.net.Uri} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v8, resolved type: android.content.Intent} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v9, resolved type: android.content.Intent} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v10, resolved type: android.content.Intent} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v11, resolved type: android.content.Intent} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v12, resolved type: android.content.Intent} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v13, resolved type: android.content.Intent} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v14, resolved type: android.content.Intent} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v15, resolved type: android.content.Intent} */
    /* JADX WARNING: type inference failed for: r17v1, types: [android.net.Uri] */
    /* JADX WARNING: type inference failed for: r17v7, types: [android.net.Uri] */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x010c, code lost:
        if (com.google.android.gms.internal.ads.zzbkq.zzc(r2, r12, r13, r14, r15) == null) goto L_0x010e;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00f6 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void zzj(com.google.android.gms.ads.internal.client.zza r21, java.util.Map r22, boolean r23, java.lang.String r24, boolean r25, boolean r26) {
        /*
            r20 = this;
            r1 = r20
            r0 = r21
            r2 = r22
            r3 = r24
            r4 = 1
            r1.zzk(r4)
            r5 = r0
            com.google.android.gms.internal.ads.zzcfg r5 = (com.google.android.gms.internal.ads.zzcfg) r5
            android.content.Context r12 = r5.getContext()
            com.google.android.gms.internal.ads.zzavu r13 = r5.zzI()
            android.view.View r14 = r5.zzF()
            com.google.android.gms.internal.ads.zzfda r15 = r5.zzS()
            java.lang.String r6 = "activity"
            java.lang.Object r6 = r12.getSystemService(r6)
            r16 = r6
            android.app.ActivityManager r16 = (android.app.ActivityManager) r16
            java.lang.String r6 = "u"
            java.lang.Object r6 = r2.get(r6)
            java.lang.String r6 = (java.lang.String) r6
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            r17 = 0
            if (r7 == 0) goto L_0x003d
        L_0x0039:
            r2 = r17
            goto L_0x0179
        L_0x003d:
            android.net.Uri r8 = android.net.Uri.parse(r6)
            r10 = 0
            r6 = r12
            r7 = r13
            r9 = r14
            r11 = r15
            android.net.Uri r6 = zzc(r6, r7, r8, r9, r10, r11)
            android.net.Uri r6 = zzd(r6)
            java.lang.String r7 = "use_first_package"
            java.lang.Object r7 = r2.get(r7)
            java.lang.String r7 = (java.lang.String) r7
            boolean r18 = java.lang.Boolean.parseBoolean(r7)
            java.lang.String r7 = "use_running_process"
            java.lang.Object r7 = r2.get(r7)
            java.lang.String r7 = (java.lang.String) r7
            boolean r19 = java.lang.Boolean.parseBoolean(r7)
            java.lang.String r7 = "use_custom_tabs"
            java.lang.Object r2 = r2.get(r7)
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = java.lang.Boolean.parseBoolean(r2)
            r11 = 0
            if (r2 != 0) goto L_0x0087
            com.google.android.gms.internal.ads.zzbcv r2 = com.google.android.gms.internal.ads.zzbde.zzeP
            com.google.android.gms.internal.ads.zzbdc r7 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r2 = r7.zzb(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x0089
        L_0x0087:
            r2 = r4
            goto L_0x008a
        L_0x0089:
            r2 = r11
        L_0x008a:
            java.lang.String r7 = r6.getScheme()
            java.lang.String r8 = "http"
            boolean r7 = r8.equalsIgnoreCase(r7)
            java.lang.String r9 = "https"
            if (r7 == 0) goto L_0x00a7
            android.net.Uri$Builder r7 = r6.buildUpon()
            android.net.Uri$Builder r7 = r7.scheme(r9)
            android.net.Uri r17 = r7.build()
        L_0x00a4:
            r7 = r17
            goto L_0x00be
        L_0x00a7:
            java.lang.String r7 = r6.getScheme()
            boolean r7 = r9.equalsIgnoreCase(r7)
            if (r7 == 0) goto L_0x00a4
            android.net.Uri$Builder r7 = r6.buildUpon()
            android.net.Uri$Builder r7 = r7.scheme(r8)
            android.net.Uri r17 = r7.build()
            goto L_0x00a4
        L_0x00be:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            android.content.Intent r9 = com.google.android.gms.internal.ads.zzbkq.zza(r6, r12, r13, r14, r15)
            android.content.Intent r8 = com.google.android.gms.internal.ads.zzbkq.zza(r7, r12, r13, r14, r15)
            if (r2 == 0) goto L_0x00d9
            com.google.android.gms.ads.internal.zzv.zzr()
            com.google.android.gms.ads.internal.util.zzs.zzp(r12, r9)
            com.google.android.gms.ads.internal.zzv.zzr()
            com.google.android.gms.ads.internal.util.zzs.zzp(r12, r8)
        L_0x00d9:
            r6 = r9
            r7 = r10
            r2 = r8
            r8 = r12
            r17 = r9
            r9 = r13
            r22 = r10
            r10 = r14
            r11 = r15
            android.content.pm.ResolveInfo r7 = com.google.android.gms.internal.ads.zzbkq.zzd(r6, r7, r8, r9, r10, r11)
            if (r7 == 0) goto L_0x00f6
            r6 = r17
            r8 = r12
            r9 = r13
            r10 = r14
            r11 = r15
            android.content.Intent r17 = com.google.android.gms.internal.ads.zzbkq.zzb(r6, r7, r8, r9, r10, r11)
            goto L_0x0039
        L_0x00f6:
            if (r2 == 0) goto L_0x010e
            android.content.pm.ResolveInfo r7 = com.google.android.gms.internal.ads.zzbkq.zzc(r2, r12, r13, r14, r15)
            if (r7 == 0) goto L_0x010e
            r6 = r17
            r8 = r12
            r9 = r13
            r10 = r14
            r11 = r15
            android.content.Intent r2 = com.google.android.gms.internal.ads.zzbkq.zzb(r6, r7, r8, r9, r10, r11)
            android.content.pm.ResolveInfo r6 = com.google.android.gms.internal.ads.zzbkq.zzc(r2, r12, r13, r14, r15)
            if (r6 != 0) goto L_0x0179
        L_0x010e:
            boolean r2 = r22.isEmpty()
            if (r2 == 0) goto L_0x0116
            goto L_0x0039
        L_0x0116:
            if (r19 == 0) goto L_0x0161
            if (r16 == 0) goto L_0x0161
            java.util.List r2 = r16.getRunningAppProcesses()
            if (r2 == 0) goto L_0x0161
            int r6 = r22.size()
            r11 = 0
        L_0x0125:
            if (r11 >= r6) goto L_0x0161
            r7 = r22
            java.lang.Object r8 = r7.get(r11)
            android.content.pm.ResolveInfo r8 = (android.content.pm.ResolveInfo) r8
            java.util.Iterator r9 = r2.iterator()
        L_0x0133:
            boolean r10 = r9.hasNext()
            int r16 = r11 + 1
            if (r10 == 0) goto L_0x015c
            java.lang.Object r10 = r9.next()
            android.app.ActivityManager$RunningAppProcessInfo r10 = (android.app.ActivityManager.RunningAppProcessInfo) r10
            java.lang.String r10 = r10.processName
            android.content.pm.ActivityInfo r4 = r8.activityInfo
            java.lang.String r4 = r4.packageName
            boolean r4 = r10.equals(r4)
            if (r4 == 0) goto L_0x015a
            r6 = r17
            r7 = r8
            r8 = r12
            r9 = r13
            r10 = r14
            r11 = r15
            android.content.Intent r17 = com.google.android.gms.internal.ads.zzbkq.zzb(r6, r7, r8, r9, r10, r11)
            goto L_0x0039
        L_0x015a:
            r4 = 1
            goto L_0x0133
        L_0x015c:
            r22 = r7
            r11 = r16
            goto L_0x0125
        L_0x0161:
            r7 = r22
            if (r18 == 0) goto L_0x0039
            r2 = 0
            java.lang.Object r2 = r7.get(r2)
            r7 = r2
            android.content.pm.ResolveInfo r7 = (android.content.pm.ResolveInfo) r7
            r6 = r17
            r8 = r12
            r9 = r13
            r10 = r14
            r11 = r15
            android.content.Intent r17 = com.google.android.gms.internal.ads.zzbkq.zzb(r6, r7, r8, r9, r10, r11)
            goto L_0x0039
        L_0x0179:
            if (r23 == 0) goto L_0x0195
            com.google.android.gms.internal.ads.zzeca r4 = r1.zze
            if (r4 == 0) goto L_0x0195
            if (r2 == 0) goto L_0x0195
            android.content.Context r4 = r5.getContext()
            android.net.Uri r5 = r2.getData()
            java.lang.String r5 = r5.toString()
            boolean r4 = r1.zzl(r0, r4, r5, r3)
            if (r4 != 0) goto L_0x0194
            goto L_0x0195
        L_0x0194:
            return
        L_0x0195:
            com.google.android.gms.internal.ads.zzcgq r0 = (com.google.android.gms.internal.ads.zzcgq) r0     // Catch:{ ActivityNotFoundException -> 0x01a6 }
            com.google.android.gms.ads.internal.overlay.zzc r4 = new com.google.android.gms.ads.internal.overlay.zzc     // Catch:{ ActivityNotFoundException -> 0x01a6 }
            com.google.android.gms.ads.internal.overlay.zzaa r5 = r1.zzg     // Catch:{ ActivityNotFoundException -> 0x01a6 }
            r4.<init>(r2, r5)     // Catch:{ ActivityNotFoundException -> 0x01a6 }
            r2 = r25
            r5 = r26
            r0.zzaJ(r4, r2, r5, r3)     // Catch:{ ActivityNotFoundException -> 0x01a6 }
            return
        L_0x01a6:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            int r2 = com.google.android.gms.ads.internal.util.zze.zza
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbkr.zzj(com.google.android.gms.ads.internal.client.zza, java.util.Map, boolean, java.lang.String, boolean, boolean):void");
    }

    private final void zzk(boolean z) {
        zzbso zzbso = this.zzd;
        if (zzbso != null) {
            zzbso.zzb(z);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0038, code lost:
        r5 = r3.zzay;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x006e, code lost:
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbde.zziU)).booleanValue() != false) goto L_0x0154;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00da, code lost:
        if ((android.os.Build.VERSION.SDK_INT < 33 ? ((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbde.zziP)).booleanValue() : ((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(com.google.android.gms.internal.ads.zzbde.zziO)).booleanValue()) != false) goto L_0x00e3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean zzl(com.google.android.gms.ads.internal.client.zza r10, android.content.Context r11, java.lang.String r12, java.lang.String r13) {
        /*
            r9 = this;
            com.google.android.gms.internal.ads.zzdsj r0 = r9.zzb
            if (r0 == 0) goto L_0x000b
            com.google.android.gms.internal.ads.zzeca r1 = r9.zze
            java.lang.String r2 = "offline_open"
            com.google.android.gms.internal.ads.zzecl.zzo(r11, r0, r1, r13, r2)
        L_0x000b:
            com.google.android.gms.internal.ads.zzbzs r0 = com.google.android.gms.ads.internal.zzv.zzp()
            boolean r0 = r0.zzA(r11)
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L_0x002e
            com.google.android.gms.ads.internal.util.client.zzu r10 = r9.zzc
            if (r10 != 0) goto L_0x0026
            com.google.android.gms.ads.internal.util.client.zzu r10 = new com.google.android.gms.ads.internal.util.client.zzu
            android.content.Context r11 = r11.getApplicationContext()
            r10.<init>(r11, r1)
            r9.zzc = r10
        L_0x0026:
            com.google.android.gms.internal.ads.zzeca r10 = r9.zze
            com.google.android.gms.ads.internal.util.client.zzu r11 = r9.zzc
            r10.zzh(r11, r13)
            return r2
        L_0x002e:
            r0 = r10
            com.google.android.gms.internal.ads.zzcfg r0 = (com.google.android.gms.internal.ads.zzcfg) r0
            com.google.android.gms.internal.ads.zzfca r3 = r0.zzD()
            r4 = 1
            if (r3 == 0) goto L_0x0044
            com.google.android.gms.ads.internal.util.client.zzw r5 = r3.zzay
            if (r5 == 0) goto L_0x0044
            boolean r5 = r5.zzc()
            if (r5 != 0) goto L_0x0044
            r5 = r4
            goto L_0x0045
        L_0x0044:
            r5 = r2
        L_0x0045:
            if (r3 == 0) goto L_0x0059
            com.google.android.gms.internal.ads.zzbtw r3 = r3.zzad
            if (r3 == 0) goto L_0x0059
            boolean r6 = r3.zza
            if (r6 == 0) goto L_0x0059
            java.lang.String r6 = r3.zzb
            if (r6 == 0) goto L_0x0059
            boolean r3 = r3.zzc
            if (r3 == 0) goto L_0x0059
            r3 = r4
            goto L_0x005a
        L_0x0059:
            r3 = r2
        L_0x005a:
            if (r5 != 0) goto L_0x0154
            if (r3 == 0) goto L_0x0072
            com.google.android.gms.internal.ads.zzbcv r3 = com.google.android.gms.internal.ads.zzbde.zziU
            com.google.android.gms.internal.ads.zzbdc r5 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r3 = r5.zzb(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L_0x0072
            goto L_0x0154
        L_0x0072:
            com.google.android.gms.ads.internal.zzv.zzr()
            com.google.android.gms.ads.internal.util.zzbr r3 = com.google.android.gms.ads.internal.util.zzs.zzA(r11)
            com.google.android.gms.ads.internal.zzv.zzr()
            oOOO0O0O.o000OOO.OooOOoo r5 = new oOOO0O0O.o000OOO.OooOOoo
            r5.<init>(r11)
            boolean r5 = r5.HISPj7KHQ7()
            java.lang.String r6 = "offline_notification_channel"
            com.google.android.gms.ads.internal.util.zzaa r7 = com.google.android.gms.ads.internal.zzv.zzs()
            boolean r6 = r7.zzi(r11, r6)
            com.google.android.gms.internal.ads.zzchd r7 = r0.zzO()
            boolean r7 = r7.zzi()
            if (r7 == 0) goto L_0x00a1
            android.app.Activity r7 = r0.zzi()
            if (r7 != 0) goto L_0x00a1
            r7 = r4
            goto L_0x00a2
        L_0x00a1:
            r7 = r2
        L_0x00a2:
            if (r5 != 0) goto L_0x00e3
            com.google.android.gms.ads.internal.zzv.zzr()
            oOOO0O0O.o000OOO.OooOOoo r5 = new oOOO0O0O.o000OOO.OooOOoo
            r5.<init>(r11)
            boolean r5 = r5.HISPj7KHQ7()
            if (r5 == 0) goto L_0x00b3
            goto L_0x00dd
        L_0x00b3:
            int r5 = android.os.Build.VERSION.SDK_INT
            r8 = 33
            if (r5 >= r8) goto L_0x00ca
            com.google.android.gms.internal.ads.zzbcv r5 = com.google.android.gms.internal.ads.zzbde.zziP
            com.google.android.gms.internal.ads.zzbdc r8 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r5 = r8.zzb(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            goto L_0x00da
        L_0x00ca:
            com.google.android.gms.internal.ads.zzbcv r5 = com.google.android.gms.internal.ads.zzbde.zziO
            com.google.android.gms.internal.ads.zzbdc r8 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r5 = r8.zzb(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
        L_0x00da:
            if (r5 == 0) goto L_0x00dd
            goto L_0x00e3
        L_0x00dd:
            java.lang.String r10 = "notifications_disabled"
            r9.zzi(r11, r13, r10)
            return r2
        L_0x00e3:
            if (r6 == 0) goto L_0x00eb
            java.lang.String r10 = "notification_channel_disabled"
            r9.zzi(r11, r13, r10)
            return r2
        L_0x00eb:
            if (r3 != 0) goto L_0x00f3
            java.lang.String r10 = "work_manager_unavailable"
            r9.zzi(r11, r13, r10)
            return r2
        L_0x00f3:
            if (r7 == 0) goto L_0x00fb
            java.lang.String r10 = "ad_no_activity"
            r9.zzi(r11, r13, r10)
            return r2
        L_0x00fb:
            com.google.android.gms.internal.ads.zzbcv r3 = com.google.android.gms.internal.ads.zzbde.zziM
            com.google.android.gms.internal.ads.zzbdc r5 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r3 = r5.zzb(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L_0x0113
            java.lang.String r10 = "notification_flow_disabled"
            r9.zzi(r11, r13, r10)
            return r2
        L_0x0113:
            com.google.android.gms.ads.internal.overlay.zzm r3 = r0.zzL()
            if (r3 == 0) goto L_0x0148
            android.app.Activity r3 = r0.zzi()
            if (r3 == 0) goto L_0x0148
            com.google.android.gms.internal.ads.zzecm r3 = com.google.android.gms.internal.ads.zzecn.zze()
            android.app.Activity r5 = r0.zzi()
            r3.zza(r5)
            r3.zzb(r1)
            r3.zzc(r13)
            r3.zzd(r12)
            com.google.android.gms.internal.ads.zzecn r12 = r3.zze()
            com.google.android.gms.ads.internal.overlay.zzm r0 = r0.zzL()     // Catch:{ Exception -> 0x013f }
            r0.zzf(r12)     // Catch:{ Exception -> 0x013f }
            goto L_0x0150
        L_0x013f:
            r10 = move-exception
            java.lang.String r10 = r10.getMessage()
            r9.zzi(r11, r13, r10)
            return r2
        L_0x0148:
            r11 = r10
            com.google.android.gms.internal.ads.zzcgq r11 = (com.google.android.gms.internal.ads.zzcgq) r11
            r0 = 14
            r11.zzaK(r13, r12, r0)
        L_0x0150:
            r10.onAdClicked()
            return r4
        L_0x0154:
            com.google.android.gms.internal.ads.zzdsj r10 = r9.zzb
            if (r10 == 0) goto L_0x015f
            com.google.android.gms.internal.ads.zzeca r12 = r9.zze
            java.lang.String r0 = "onfs"
            com.google.android.gms.internal.ads.zzecl.zzo(r11, r10, r12, r13, r0)
        L_0x015f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbkr.zzl(com.google.android.gms.ads.internal.client.zza, android.content.Context, java.lang.String, java.lang.String):boolean");
    }

    /* access modifiers changed from: private */
    public final void zzm(int i) {
        zzdsj zzdsj;
        String str;
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzeS)).booleanValue() && (zzdsj = this.zzb) != null) {
            zzdsi zza2 = zzdsj.zza();
            zza2.zzb("action", "cct_action");
            switch (i) {
                case 2:
                    str = "CONTEXT_NOT_AN_ACTIVITY";
                    break;
                case 3:
                    str = "CONTEXT_NULL";
                    break;
                case 4:
                    str = "CCT_NOT_SUPPORTED";
                    break;
                case 5:
                    str = "CCT_READY_TO_OPEN";
                    break;
                case 6:
                    str = "ACTIVITY_NOT_FOUND";
                    break;
                case 7:
                    str = "EMPTY_URL";
                    break;
                case 8:
                    str = "UNKNOWN";
                    break;
                case 9:
                    str = "WRONG_EXP_SETUP";
                    break;
                default:
                    str = "OPT_OUT";
                    break;
            }
            zza2.zzb("cct_open_status", str);
            zza2.zzj();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x005a, code lost:
        r2 = r4.zzf;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final /* bridge */ /* synthetic */ void zza(java.lang.Object r5, java.util.Map r6) {
        /*
            r4 = this;
            com.google.android.gms.ads.internal.client.zza r5 = (com.google.android.gms.ads.internal.client.zza) r5
            java.lang.String r0 = "u"
            java.lang.Object r0 = r6.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r2 = r5
            com.google.android.gms.internal.ads.zzcfg r2 = (com.google.android.gms.internal.ads.zzcfg) r2
            com.google.android.gms.internal.ads.zzfca r3 = r2.zzD()
            if (r3 == 0) goto L_0x001e
            com.google.android.gms.internal.ads.zzfca r1 = r2.zzD()
            java.util.Map r1 = r1.zzaw
        L_0x001e:
            android.content.Context r2 = r2.getContext()
            r3 = 1
            java.lang.String r0 = com.google.android.gms.internal.ads.zzbyq.zzc(r0, r2, r3, r1)
            java.lang.String r1 = "a"
            java.lang.Object r1 = r6.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L_0x0039
            int r5 = com.google.android.gms.ads.internal.util.zze.zza
            java.lang.String r5 = "Action missing from an open GMSG."
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r5)
            return
        L_0x0039:
            com.google.android.gms.ads.internal.zzb r2 = r4.zza
            if (r2 == 0) goto L_0x0048
            boolean r3 = r2.zzc()
            if (r3 == 0) goto L_0x0044
            goto L_0x0048
        L_0x0044:
            r2.zzb(r0)
            return
        L_0x0048:
            com.google.android.gms.internal.ads.zzbcv r2 = com.google.android.gms.internal.ads.zzbde.zzkx
            com.google.android.gms.internal.ads.zzbdc r3 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r2 = r3.zzb(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x006d
            com.google.android.gms.internal.ads.zzcmq r2 = r4.zzf
            if (r2 == 0) goto L_0x006d
            boolean r3 = com.google.android.gms.internal.ads.zzcmq.zzj(r0)
            if (r3 == 0) goto L_0x006d
            java.util.Random r3 = com.google.android.gms.ads.internal.client.zzbb.zze()
            oOOO0O0O.o0Ooooo0.OooOoOO r0 = r2.zze(r0, r3)
            goto L_0x0071
        L_0x006d:
            oOOO0O0O.o0Ooooo0.OooOoOO r0 = com.google.android.gms.internal.ads.zzgdn.zzh(r0)
        L_0x0071:
            com.google.android.gms.internal.ads.zzbkn r2 = new com.google.android.gms.internal.ads.zzbkn
            r2.<init>(r4, r6, r5, r1)
            com.google.android.gms.internal.ads.zzgdy r5 = r4.zzh
            com.google.android.gms.internal.ads.zzgdn.zzr(r0, r2, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbkr.zza(java.lang.Object, java.util.Map):void");
    }
}
