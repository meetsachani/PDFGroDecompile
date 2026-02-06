package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public final class zzgfk {
    private static final CopyOnWriteArrayList zza = new CopyOnWriteArrayList();

    public static zzgfj zza(String str) throws GeneralSecurityException {
        Iterator it2 = zza.iterator();
        while (it2.hasNext()) {
            zzgfj zzgfj = (zzgfj) it2.next();
            if (zzgfj.zza()) {
                return zzgfj;
            }
        }
        throw new GeneralSecurityException("No KMS client does support: ".concat(String.valueOf(str)));
    }
}
