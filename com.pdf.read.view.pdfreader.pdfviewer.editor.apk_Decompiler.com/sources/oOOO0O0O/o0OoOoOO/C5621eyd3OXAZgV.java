package oOOO0O0O.o0oOOOoo;

/* renamed from: oOOO0O0O.o0oOOOoo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C5621eyd3OXAZgV implements C5604DxDJysLV5r {
    private static final Object zza = new Object();
    private volatile C5604DxDJysLV5r zzb;
    private volatile Object zzc;

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.o0oOOOoo.eyd3OXAZgV, java.lang.Object, oOOO0O0O.o0oOOOoo.DxDJysLV5r] */
    public static C5604DxDJysLV5r HISPj7KHQ7(C5604DxDJysLV5r dxDJysLV5r) {
        if (dxDJysLV5r instanceof C5621eyd3OXAZgV) {
            return dxDJysLV5r;
        }
        ? obj = new Object();
        obj.zzc = zza;
        obj.zzb = dxDJysLV5r;
        return obj;
    }

    public final Object zza() {
        Object obj = this.zzc;
        Object obj2 = zza;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.zzc;
                    if (obj == obj2) {
                        obj = this.zzb.zza();
                        Object obj3 = this.zzc;
                        if (obj3 != obj2) {
                            if (obj3 != obj) {
                                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                            }
                        }
                        this.zzc = obj;
                        this.zzb = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}
