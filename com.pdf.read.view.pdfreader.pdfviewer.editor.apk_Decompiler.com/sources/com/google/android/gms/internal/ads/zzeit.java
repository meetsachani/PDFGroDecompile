package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.Iterator;
import java.util.Objects;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzeit implements zzedm {
    private final zzedo zza;
    private final zzeds zzb;
    private final zzfha zzc;
    private final zzgdy zzd;

    public zzeit(zzfha zzfha, zzgdy zzgdy, zzedo zzedo, zzeds zzeds) {
        this.zzc = zzfha;
        this.zzd = zzgdy;
        this.zzb = zzeds;
        this.zza = zzedo;
    }

    public static final String zze(String str, int i) {
        return "Error from: " + str + ", code: " + i;
    }

    public final C5537OooOoOO zza(zzfcn zzfcn, zzfca zzfca) {
        zzedp zzedp;
        Iterator it2 = zzfca.zzt.iterator();
        while (true) {
            if (!it2.hasNext()) {
                zzedp = null;
                break;
            }
            try {
                zzedp = this.zza.zza((String) it2.next(), zzfca.zzv);
                break;
            } catch (zzfdd unused) {
            }
        }
        if (zzedp == null) {
            return zzgdn.zzg(new zzegj("Unable to instantiate mediation adapter class."));
        }
        zzcak zzcak = new zzcak();
        zzedp.zzc.zza(new zzeis(this, zzedp, zzcak));
        if (zzfca.zzM) {
            Bundle bundle = zzfcn.zza.zza.zzd.zzm;
            Class<AdMobAdapter> cls = AdMobAdapter.class;
            Bundle bundle2 = bundle.getBundle(cls.getName());
            if (bundle2 == null) {
                bundle2 = new Bundle();
                bundle.putBundle(cls.getName(), bundle2);
            }
            bundle2.putBoolean("render_test_ad_label", true);
        }
        zzfha zzfha = this.zzc;
        zzfgu zzfgu = zzfgu.ADAPTER_LOAD_AD_SYN;
        Objects.requireNonNull(zzfha);
        return zzfgk.zzd(new zzeiq(this, zzfcn, zzfca, zzedp), this.zzd, zzfgu, zzfha).zzb(zzfgu.ADAPTER_LOAD_AD_ACK).zzd(zzcak).zzb(zzfgu.ADAPTER_WRAP_ADAPTER).zze(new zzeir(this, zzfcn, zzfca, zzedp)).zza();
    }

    public final boolean zzb(zzfcn zzfcn, zzfca zzfca) {
        return !zzfca.zzt.isEmpty();
    }
}
