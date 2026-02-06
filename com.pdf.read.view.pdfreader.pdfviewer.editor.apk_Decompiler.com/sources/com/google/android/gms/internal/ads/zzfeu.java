package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.d9;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

public final class zzfeu implements zzfet {
    private final Object[] zza;

    public zzfeu(zzm zzm, String str, int i, String str2, zzx zzx) {
        HashSet hashSet = new HashSet(Arrays.asList(str2.split(",")));
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        arrayList.add(str);
        if (hashSet.contains("networkType")) {
            arrayList.add(Integer.valueOf(i));
        }
        if (hashSet.contains("birthday")) {
            arrayList.add(Long.valueOf(zzm.zzb));
        }
        if (hashSet.contains("extras")) {
            arrayList.add(zza(zzm.zzc));
        } else if (hashSet.contains("npa")) {
            arrayList.add(zzm.zzc.getString("npa"));
        }
        if (hashSet.contains("gender")) {
            arrayList.add(Integer.valueOf(zzm.zzd));
        }
        if (hashSet.contains("keywords")) {
            List list = zzm.zze;
            if (list != null) {
                arrayList.add(list.toString());
            } else {
                arrayList.add((Object) null);
            }
        }
        if (hashSet.contains("isTestDevice")) {
            arrayList.add(Boolean.valueOf(zzm.zzf));
        }
        if (hashSet.contains("tagForChildDirectedTreatment")) {
            arrayList.add(Integer.valueOf(zzm.zzg));
        }
        if (hashSet.contains("manualImpressionsEnabled")) {
            arrayList.add(Boolean.valueOf(zzm.zzh));
        }
        if (hashSet.contains("publisherProvidedId")) {
            arrayList.add(zzm.zzi);
        }
        if (hashSet.contains(FirebaseAnalytics.Param.LOCATION)) {
            Location location = zzm.zzk;
            if (location != null) {
                arrayList.add(location.toString());
            } else {
                arrayList.add((Object) null);
            }
        }
        if (hashSet.contains("contentUrl")) {
            arrayList.add(zzm.zzl);
        }
        if (hashSet.contains("networkExtras")) {
            arrayList.add(zza(zzm.zzm));
        }
        if (hashSet.contains("customTargeting")) {
            arrayList.add(zza(zzm.zzn));
        }
        if (hashSet.contains("categoryExclusions")) {
            List list2 = zzm.zzo;
            if (list2 != null) {
                arrayList.add(list2.toString());
            } else {
                arrayList.add((Object) null);
            }
        }
        if (hashSet.contains("requestAgent")) {
            arrayList.add(zzm.zzp);
        }
        if (hashSet.contains("requestPackage")) {
            arrayList.add(zzm.zzq);
        }
        if (hashSet.contains("isDesignedForFamilies")) {
            arrayList.add(Boolean.valueOf(zzm.zzr));
        }
        if (hashSet.contains("tagForUnderAgeOfConsent")) {
            arrayList.add(Integer.valueOf(zzm.zzt));
        }
        if (hashSet.contains("maxAdContentRating")) {
            arrayList.add(zzm.zzu);
        }
        if (hashSet.contains(d9.h.n)) {
            if (zzx != null) {
                arrayList.add(Integer.valueOf(zzx.zza));
            } else {
                arrayList.add((Object) null);
            }
        }
        this.zza = arrayList.toArray();
    }

    private static String zza(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it2 = new TreeSet(bundle.keySet()).iterator();
        while (it2.hasNext()) {
            Object obj = bundle.get((String) it2.next());
            sb.append(obj == null ? "null" : obj instanceof Bundle ? zza((Bundle) obj) : obj.toString());
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzfeu)) {
            return false;
        }
        return Arrays.equals(this.zza, ((zzfeu) obj).zza);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zza);
    }

    public final String toString() {
        Object[] objArr = this.zza;
        int hashCode = Arrays.hashCode(objArr);
        String arrays = Arrays.toString(objArr);
        return "[PoolKey#" + hashCode + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + arrays + d9.i.e;
    }
}
