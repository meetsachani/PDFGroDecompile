package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public abstract class zzgaq extends AbstractSet {
    private zzgaq() {
        throw null;
    }

    public static int zzd(Set set) {
        return set instanceof zzgaq ? ((zzgaq) set).zza() : set.size();
    }

    @Deprecated
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public final boolean equals(Object obj) {
        Set set;
        int zzd;
        int i;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set) || (zzd = zzd(set)) < 0) {
            return false;
        }
        if ((set = (Set) obj) instanceof zzgaq) {
            ((zzgaq) set).zzb();
            i = 0;
        } else {
            i = set.size();
        }
        if (zza() < i) {
            return false;
        }
        zzgaw zzc = iterator();
        int i2 = 0;
        while (zzc.hasNext()) {
            try {
                if (!set.contains(zzc.next())) {
                    return false;
                }
                i2++;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        if (i2 == zzd) {
            return true;
        }
        if (i2 < i) {
            return false;
        }
        Iterator it2 = set.iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            it2.next();
            i3++;
            if (i3 > i2) {
                return false;
            }
        }
        return true;
    }

    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    public abstract int zza();

    public abstract int zzb();

    /* renamed from: zzc */
    public abstract zzgaw iterator();

    public /* synthetic */ zzgaq(zzgar zzgar) {
    }
}
