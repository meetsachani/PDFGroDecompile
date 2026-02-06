package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzv;
import com.google.android.gms.ads.nonagon.signalgeneration.zzaa;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o000oOoO.C1669eyd3OXAZgV;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzbeg extends C1669eyd3OXAZgV {
    private final AtomicBoolean zza = new AtomicBoolean(false);
    private final List zzb;
    private final zzbej zzc;
    @Nullable
    private final C1669eyd3OXAZgV zzd;
    private final zzdso zze;

    public zzbeg(@NonNull zzbej zzbej, @Nullable C1669eyd3OXAZgV eyd3oxazgv, zzdso zzdso) {
        this.zzd = eyd3oxazgv;
        this.zzc = zzbej;
        this.zze = zzdso;
        this.zzb = Arrays.asList(((String) zzbd.zzc().zzb(zzbde.zzkp)).split(","));
    }

    private final void zzb(String str) {
        zzaa.zzd(this.zze, (zzdsd) null, "pact_action", new Pair("pe", str));
    }

    public final void extraCallback(String str, @Nullable Bundle bundle) {
        C1669eyd3OXAZgV eyd3oxazgv = this.zzd;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.extraCallback(str, bundle);
        }
    }

    @Nullable
    public final Bundle extraCallbackWithResult(String str, @Nullable Bundle bundle) {
        C1669eyd3OXAZgV eyd3oxazgv = this.zzd;
        if (eyd3oxazgv != null) {
            return eyd3oxazgv.extraCallbackWithResult(str, bundle);
        }
        return null;
    }

    public final void onActivityResized(int i, int i2, Bundle bundle) {
        C1669eyd3OXAZgV eyd3oxazgv = this.zzd;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.onActivityResized(i, i2, bundle);
        }
    }

    public final void onMessageChannelReady(@Nullable Bundle bundle) {
        this.zza.set(false);
        C1669eyd3OXAZgV eyd3oxazgv = this.zzd;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.onMessageChannelReady(bundle);
        }
    }

    public final void onNavigationEvent(int i, @Nullable Bundle bundle) {
        this.zza.set(false);
        C1669eyd3OXAZgV eyd3oxazgv = this.zzd;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.onNavigationEvent(i, bundle);
        }
        zzbej zzbej = this.zzc;
        zzbej.zzi(zzv.zzD().currentTimeMillis());
        List list = this.zzb;
        if (list != null && list.contains(String.valueOf(i))) {
            zzbej.zzf();
            zzb("pact_reqpmc");
        }
    }

    public final void onPostMessage(String str, @Nullable Bundle bundle) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("gpa", -1) == 0) {
                this.zza.set(true);
                zzb("pact_con");
                this.zzc.zzh(jSONObject.getString("paw_id"));
            }
        } catch (JSONException e) {
            zze.zzb("Message is not in JSON format: ", e);
        }
        C1669eyd3OXAZgV eyd3oxazgv = this.zzd;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.onPostMessage(str, bundle);
        }
    }

    public final void onRelationshipValidationResult(int i, Uri uri, boolean z, @Nullable Bundle bundle) {
        C1669eyd3OXAZgV eyd3oxazgv = this.zzd;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.onRelationshipValidationResult(i, uri, z, bundle);
        }
    }

    public final Boolean zza() {
        return Boolean.valueOf(this.zza.get());
    }
}
