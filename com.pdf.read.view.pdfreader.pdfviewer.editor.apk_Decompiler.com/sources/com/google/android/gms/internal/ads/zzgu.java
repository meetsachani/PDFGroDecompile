package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;
import java.util.Set;

final class zzgu extends zzfyg {
    private final Map zza;

    public zzgu(Map map) {
        this.zza = map;
    }

    public final boolean containsKey(@Nullable Object obj) {
        return obj != null && super.containsKey(obj);
    }

    public final boolean containsValue(@Nullable Object obj) {
        return zzd(obj);
    }

    public final Set entrySet() {
        return zzgas.zzc(this.zza.entrySet(), new zzgs());
    }

    public final boolean equals(@Nullable Object obj) {
        return obj != null && zze(obj);
    }

    @Nullable
    public final /* synthetic */ Object get(@Nullable Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) this.zza.get(obj);
    }

    public final int hashCode() {
        return zzc();
    }

    public final boolean isEmpty() {
        if (this.zza.isEmpty()) {
            return true;
        }
        if (super.size() == 1) {
            return super.containsKey((Object) null);
        }
        return false;
    }

    public final Set keySet() {
        return zzgas.zzc(this.zza.keySet(), new zzgt());
    }

    public final int size() {
        return super.size() - (super.containsKey((Object) null) ? 1 : 0);
    }

    public final /* synthetic */ Object zza() {
        return this.zza;
    }

    public final Map zzb() {
        return this.zza;
    }
}
