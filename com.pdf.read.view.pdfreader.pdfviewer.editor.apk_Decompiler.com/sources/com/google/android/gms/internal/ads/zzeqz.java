package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.zzv;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzeqz implements zzeuc {
    private final Context zza;
    private final zzgdy zzb;

    public zzeqz(Context context, zzgdy zzgdy) {
        this.zza = context;
        this.zzb = zzgdy;
    }

    public static /* synthetic */ zzeqx zzc(zzeqz zzeqz) {
        Bundle bundle;
        zzv.zzr();
        String str = "";
        String string = !((Boolean) zzbd.zzc().zzb(zzbde.zzgo)).booleanValue() ? str : zzeqz.zza.getSharedPreferences("mobileads_consent", 0).getString("consent_string", str);
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzgq)).booleanValue()) {
            str = zzeqz.zza.getSharedPreferences("mobileads_consent", 0).getString("fc_consent", str);
        }
        zzv.zzr();
        Context context = zzeqz.zza;
        if (!((Boolean) zzbd.zzc().zzb(zzbde.zzgp)).booleanValue()) {
            bundle = null;
        } else {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            bundle = new Bundle();
            if (defaultSharedPreferences.contains("IABConsent_CMPPresent")) {
                bundle.putBoolean("IABConsent_CMPPresent", defaultSharedPreferences.getBoolean("IABConsent_CMPPresent", false));
            }
            String[] strArr = {"IABConsent_SubjectToGDPR", "IABConsent_ConsentString", "IABConsent_ParsedPurposeConsents", "IABConsent_ParsedVendorConsents"};
            for (int i = 0; i < 4; i++) {
                String str2 = strArr[i];
                if (defaultSharedPreferences.contains(str2)) {
                    bundle.putString(str2, defaultSharedPreferences.getString(str2, (String) null));
                }
            }
        }
        return new zzeqx(string, str, bundle, (zzeqy) null);
    }

    public final int zza() {
        return 18;
    }

    public final C5537OooOoOO zzb() {
        return this.zzb.zzb(new zzeqw(this));
    }
}
