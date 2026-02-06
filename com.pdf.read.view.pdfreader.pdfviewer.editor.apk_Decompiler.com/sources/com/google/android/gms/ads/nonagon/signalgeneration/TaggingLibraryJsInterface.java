package com.google.android.gms.ads.nonagon.signalgeneration;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.internal.util.zzaa;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.ads.query.QueryInfo;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.ads.zzavu;
import com.google.android.gms.internal.ads.zzbde;
import com.google.android.gms.internal.ads.zzbfj;
import com.google.android.gms.internal.ads.zzcaf;
import com.google.android.gms.internal.ads.zzdsd;
import com.google.android.gms.internal.ads.zzdso;
import com.google.android.gms.internal.ads.zzfda;
import com.google.android.gms.internal.ads.zzfjy;
import com.google.android.gms.internal.ads.zzgdy;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONException;
import org.json.JSONObject;

public final class TaggingLibraryJsInterface {
    private final Context zza;
    /* access modifiers changed from: private */
    public final WebView zzb;
    private final zzavu zzc;
    private final zzfda zzd;
    private final int zze;
    private final zzdso zzf;
    private final boolean zzg;
    /* access modifiers changed from: private */
    public final zzgdy zzh = zzcaf.zzf;
    private final zzfjy zzi;
    private final zzo zzj;
    /* access modifiers changed from: private */
    public final zzf zzk;
    /* access modifiers changed from: private */
    public final zzj zzl;

    public TaggingLibraryJsInterface(WebView webView, zzavu zzavu, zzdso zzdso, zzfjy zzfjy, zzfda zzfda, zzo zzo, zzf zzf2, zzj zzj2) {
        this.zzb = webView;
        Context context = webView.getContext();
        this.zza = context;
        this.zzc = zzavu;
        this.zzf = zzdso;
        zzbde.zza(context);
        this.zze = ((Integer) zzbd.zzc().zzb(zzbde.zzjZ)).intValue();
        this.zzg = ((Boolean) zzbd.zzc().zzb(zzbde.zzka)).booleanValue();
        this.zzi = zzfjy;
        this.zzd = zzfda;
        this.zzj = zzo;
        this.zzk = zzf2;
        this.zzl = zzj2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0017, code lost:
        r1 = r4.zzd;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ void zze(@androidx.annotation.NonNull com.google.android.gms.ads.nonagon.signalgeneration.TaggingLibraryJsInterface r4, @androidx.annotation.NonNull java.lang.String r5) {
        /*
            android.net.Uri r5 = android.net.Uri.parse(r5)
            r0 = 0
            com.google.android.gms.internal.ads.zzbcv r1 = com.google.android.gms.internal.ads.zzbde.zzmu     // Catch:{ zzavv -> 0x0024 }
            com.google.android.gms.internal.ads.zzbdc r2 = com.google.android.gms.ads.internal.client.zzbd.zzc()     // Catch:{ zzavv -> 0x0024 }
            java.lang.Object r1 = r2.zzb(r1)     // Catch:{ zzavv -> 0x0024 }
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch:{ zzavv -> 0x0024 }
            boolean r1 = r1.booleanValue()     // Catch:{ zzavv -> 0x0024 }
            if (r1 == 0) goto L_0x0026
            com.google.android.gms.internal.ads.zzfda r1 = r4.zzd     // Catch:{ zzavv -> 0x0024 }
            if (r1 == 0) goto L_0x0026
            android.content.Context r2 = r4.zza     // Catch:{ zzavv -> 0x0024 }
            android.webkit.WebView r3 = r4.zzb     // Catch:{ zzavv -> 0x0024 }
            android.net.Uri r5 = r1.zza(r5, r2, r3, r0)     // Catch:{ zzavv -> 0x0024 }
            goto L_0x0041
        L_0x0024:
            r1 = move-exception
            goto L_0x0031
        L_0x0026:
            com.google.android.gms.internal.ads.zzavu r1 = r4.zzc     // Catch:{ zzavv -> 0x0024 }
            android.content.Context r2 = r4.zza     // Catch:{ zzavv -> 0x0024 }
            android.webkit.WebView r3 = r4.zzb     // Catch:{ zzavv -> 0x0024 }
            android.net.Uri r5 = r1.zza(r5, r2, r3, r0)     // Catch:{ zzavv -> 0x0024 }
            goto L_0x0041
        L_0x0031:
            int r2 = com.google.android.gms.ads.internal.util.zze.zza
            java.lang.String r2 = "Failed to append the click signal to URL: "
            com.google.android.gms.ads.internal.util.client.zzo.zzf(r2, r1)
            java.lang.String r2 = "TaggingLibraryJsInterface.recordClick"
            com.google.android.gms.internal.ads.zzbzs r3 = com.google.android.gms.ads.internal.zzv.zzp()
            r3.zzw(r1, r2)
        L_0x0041:
            com.google.android.gms.internal.ads.zzfjy r4 = r4.zzi
            java.lang.String r5 = r5.toString()
            r4.zzd(r5, r0, r0, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.nonagon.signalgeneration.TaggingLibraryJsInterface.zze(com.google.android.gms.ads.nonagon.signalgeneration.TaggingLibraryJsInterface, java.lang.String):void");
    }

    public static /* synthetic */ void zzf(@NonNull TaggingLibraryJsInterface taggingLibraryJsInterface, @NonNull Bundle bundle, @NonNull QueryInfoGenerationCallback queryInfoGenerationCallback) {
        zzaa zzs = zzv.zzs();
        Context context = taggingLibraryJsInterface.zza;
        CookieManager zza2 = zzs.zza(context);
        bundle.putBoolean("accept_3p_cookie", zza2 != null ? zza2.acceptThirdPartyCookies(taggingLibraryJsInterface.zzb) : false);
        QueryInfo.generate(context, AdFormat.BANNER, ((AdRequest.Builder) new AdRequest.Builder().addNetworkExtrasBundle(AdMobAdapter.class, bundle)).build(), queryInfoGenerationCallback);
    }

    @JavascriptInterface
    @NonNull
    @KeepForSdk
    public String getClickSignals(@NonNull String str) {
        try {
            long currentTimeMillis = zzv.zzD().currentTimeMillis();
            String zzd2 = this.zzc.zzc().zzd(this.zza, str, this.zzb);
            if (this.zzg) {
                zzaa.zzd(this.zzf, (zzdsd) null, "csg", new Pair("clat", String.valueOf(zzv.zzD().currentTimeMillis() - currentTimeMillis)));
            }
            return zzd2;
        } catch (RuntimeException e) {
            int i = zze.zza;
            zzo.zzh("Exception getting click signals. ", e);
            zzv.zzp().zzw(e, "TaggingLibraryJsInterface.getClickSignals");
            return "";
        }
    }

    @JavascriptInterface
    @NonNull
    @KeepForSdk
    public String getClickSignalsWithTimeout(@NonNull String str, int i) {
        if (i <= 0) {
            String cWbN6pumKk = C2371HISPj7KHQ7.cWbN6pumKk(i, "Invalid timeout for getting click signals. Timeout=");
            int i2 = zze.zza;
            zzo.zzg(cWbN6pumKk);
            return "";
        }
        try {
            return (String) zzcaf.zza.zzb(new zzbq(this, str)).get((long) Math.min(i, this.zze), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            int i3 = zze.zza;
            zzo.zzh("Exception getting click signals with timeout. ", e);
            zzv.zzp().zzw(e, "TaggingLibraryJsInterface.getClickSignalsWithTimeout");
            return e instanceof TimeoutException ? "17" : "";
        }
    }

    @JavascriptInterface
    @NonNull
    @KeepForSdk
    public String getQueryInfo() {
        zzv.zzr();
        String uuid = UUID.randomUUID().toString();
        Bundle DxDJysLV5r = C3038OoooO.DxDJysLV5r("query_info_type", "requester_type_6");
        zzbu zzbu = new zzbu(this, uuid);
        if (((Boolean) zzbfj.zze.zze()).booleanValue()) {
            this.zzj.zzg(this.zzb, zzbu);
        } else {
            if (((Boolean) zzbd.zzc().zzb(zzbde.zzkc)).booleanValue()) {
                this.zzh.execute(new zzbr(this, DxDJysLV5r, zzbu));
            } else {
                QueryInfo.generate(this.zza, AdFormat.BANNER, ((AdRequest.Builder) new AdRequest.Builder().addNetworkExtrasBundle(AdMobAdapter.class, DxDJysLV5r)).build(), zzbu);
            }
        }
        return uuid;
    }

    @JavascriptInterface
    @NonNull
    @KeepForSdk
    public String getViewSignals() {
        try {
            long currentTimeMillis = zzv.zzD().currentTimeMillis();
            String zzh2 = this.zzc.zzc().zzh(this.zza, this.zzb, (Activity) null);
            if (this.zzg) {
                zzaa.zzd(this.zzf, (zzdsd) null, "vsg", new Pair("vlat", String.valueOf(zzv.zzD().currentTimeMillis() - currentTimeMillis)));
            }
            return zzh2;
        } catch (RuntimeException e) {
            int i = zze.zza;
            zzo.zzh("Exception getting view signals. ", e);
            zzv.zzp().zzw(e, "TaggingLibraryJsInterface.getViewSignals");
            return "";
        }
    }

    @JavascriptInterface
    @NonNull
    @KeepForSdk
    public String getViewSignalsWithTimeout(int i) {
        if (i <= 0) {
            String cWbN6pumKk = C2371HISPj7KHQ7.cWbN6pumKk(i, "Invalid timeout for getting view signals. Timeout=");
            int i2 = zze.zza;
            zzo.zzg(cWbN6pumKk);
            return "";
        }
        try {
            return (String) zzcaf.zza.zzb(new zzbo(this)).get((long) Math.min(i, this.zze), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            int i3 = zze.zza;
            zzo.zzh("Exception getting view signals with timeout. ", e);
            zzv.zzp().zzw(e, "TaggingLibraryJsInterface.getViewSignalsWithTimeout");
            return e instanceof TimeoutException ? "17" : "";
        }
    }

    @JavascriptInterface
    @KeepForSdk
    public void recordClick(@NonNull String str) {
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzke)).booleanValue() && !TextUtils.isEmpty(str)) {
            zzcaf.zza.execute(new zzbp(this, str));
        }
    }

    @JavascriptInterface
    @KeepForSdk
    public void reportTouchEvent(@NonNull String str) {
        int i;
        int i2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i3 = jSONObject.getInt("x");
            int i4 = jSONObject.getInt("y");
            int i5 = jSONObject.getInt("duration_ms");
            float f = (float) jSONObject.getDouble("force");
            int i6 = jSONObject.getInt("type");
            if (i6 != 0) {
                int i7 = 1;
                if (i6 != 1) {
                    i7 = 2;
                    if (i6 != 2) {
                        i7 = 3;
                        if (i6 != 3) {
                            i2 = -1;
                        }
                    }
                }
                i = i7;
                this.zzc.zzd(MotionEvent.obtain(0, (long) i5, i, (float) i3, (float) i4, f, 1.0f, 0, 1.0f, 1.0f, 0, 0));
            }
            i2 = 0;
            i = i2;
            try {
                this.zzc.zzd(MotionEvent.obtain(0, (long) i5, i, (float) i3, (float) i4, f, 1.0f, 0, 1.0f, 1.0f, 0, 0));
            } catch (RuntimeException | JSONException e) {
                e = e;
                int i8 = zze.zza;
                zzo.zzh("Failed to parse the touch string. ", e);
                zzv.zzp().zzw(e, "TaggingLibraryJsInterface.reportTouchEvent");
            }
        } catch (RuntimeException | JSONException e2) {
            e = e2;
            int i82 = zze.zza;
            zzo.zzh("Failed to parse the touch string. ", e);
            zzv.zzp().zzw(e, "TaggingLibraryJsInterface.reportTouchEvent");
        }
    }
}
