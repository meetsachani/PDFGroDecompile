package com.google.android.gms.internal.ads;

import java.util.Iterator;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final /* synthetic */ class zzeyq implements zzgcu {
    public final /* synthetic */ zzfes zza;
    public final /* synthetic */ zzcse zzb;

    public /* synthetic */ zzeyq(zzeys zzeys, zzfes zzfes, zzcse zzcse) {
        this.zza = zzfes;
        this.zzb = zzcse;
    }

    public final C5537OooOoOO zza(Object obj) {
        zzfcn zzfcn = (zzfcn) obj;
        this.zza.zzb = zzfcn;
        Iterator it2 = zzfcn.zzb.zza.iterator();
        boolean z = false;
        loop0:
        while (true) {
            if (it2.hasNext()) {
                Iterator it3 = ((zzfca) it2.next()).zza.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (!((String) it3.next()).contains("FirstPartyRenderer")) {
                            break loop0;
                        }
                        z = true;
                    }
                }
            } else if (z) {
                return this.zzb.zzh(zzgdn.zzh(zzfcn));
            }
        }
        return zzgdn.zzh((Object) null);
    }
}
