package com.google.android.gms.ads.nonagon.signalgeneration;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Base64;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.ads.zzbcn;
import com.google.android.gms.internal.ads.zzbde;
import com.google.android.gms.internal.ads.zzbfj;
import com.google.android.gms.internal.ads.zzfyv;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00o00o.C2738OooOOO;
import oOOO0O0O.o00o00o0.C2756OooO0OO;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Marker;

public final class zzf {
    private final Context zza;
    @Nullable
    private final ApplicationInfo zzb;
    private final List zzc;
    private final VersionInfoParcel zzd;
    private final JSONObject zze = new JSONObject();
    private final AtomicBoolean zzf = new AtomicBoolean(false);

    public zzf(Context context, zzbcn zzbcn, List list, VersionInfoParcel versionInfoParcel) {
        this.zza = context;
        this.zzb = context.getApplicationInfo();
        this.zzc = list;
        this.zzd = versionInfoParcel;
    }

    public final JSONObject zza() {
        if (!this.zzf.get()) {
            zzb((WebView) null);
        }
        return this.zze;
    }

    public final void zzb(@Nullable WebView webView) {
        if (!this.zzf.getAndSet(true)) {
            PackageInfo packageInfo = null;
            try {
                ApplicationInfo applicationInfo = this.zzb;
                if (applicationInfo != null) {
                    packageInfo = Wrappers.packageManager(this.zza).getPackageInfo(applicationInfo.packageName, 0);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (packageInfo != null) {
                try {
                    JSONObject jSONObject = this.zze;
                    jSONObject.put("vc", packageInfo.versionCode);
                    jSONObject.put("vnm", packageInfo.versionName);
                } catch (JSONException e) {
                    zzv.zzp().zzw(e, "PawAppSignalGenerator.initialize");
                }
            }
            ApplicationInfo applicationInfo2 = this.zzb;
            if (applicationInfo2 != null) {
                this.zze.put("pn", applicationInfo2.packageName);
            }
            JSONObject jSONObject2 = this.zze;
            List list = this.zzc;
            ArrayList arrayList = new ArrayList();
            for (String str : ((String) zzbd.zzc().zzb(zzbde.zzkk)).split(",", -1)) {
                if (list.contains(str)) {
                    arrayList.add(str);
                }
            }
            jSONObject2.put("eid", arrayList);
            jSONObject2.put("js", this.zzd.afmaVersion);
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = jSONObject2.get(next);
                if (obj != null) {
                    jSONObject2.put(next, Base64.encodeToString(obj.toString().getBytes(), 2));
                }
            }
            if (((Boolean) zzbfj.zzb.zze()).booleanValue() && SJowARcXwM.OooOo0O("DOCUMENT_START_SCRIPT") && webView != null) {
                String format = String.format(Locale.getDefault(), (String) zzbd.zzc().zzb(zzbde.zzkj), new Object[]{zza()});
                zzfyv zzo = zzfyv.zzo(Marker.ANY_MARKER);
                int i = C2756OooO0OO.HISPj7KHQ7;
                if (C2738OooOOO.cWbN6pumKk.eyd3OXAZgV()) {
                    ScriptHandlerBoundaryInterface scriptHandlerBoundaryInterface = (ScriptHandlerBoundaryInterface) Wja3o2vx62.OooO0o0(ScriptHandlerBoundaryInterface.class, ((WebViewProviderBoundaryInterface) C2756OooO0OO.Wja3o2vx62(webView).o0000OO).addDocumentStartJavaScript(format, (String[]) zzo.toArray(new String[0])));
                    return;
                }
                throw C2738OooOOO.HISPj7KHQ7();
            }
        }
    }
}
