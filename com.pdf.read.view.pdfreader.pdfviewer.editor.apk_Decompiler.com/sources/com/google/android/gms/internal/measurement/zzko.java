package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzkn;
import com.google.android.gms.internal.measurement.zzko;
import java.io.IOException;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;

public abstract class zzko<MessageType extends zzko<MessageType, BuilderType>, BuilderType extends zzkn<MessageType, BuilderType>> implements zznh {
    protected int zza = 0;

    public static void zzcc(Iterable iterable, List list) {
        zzkn.zzaW(iterable, list);
    }

    public int zzca(zzns zzns) {
        throw null;
    }

    public final zzld zzcb() {
        try {
            int zzcf = zzcf();
            zzld zzld = zzld.zzb;
            byte[] bArr = new byte[zzcf];
            int i = zzlk.zzb;
            zzlh zzlh = new zzlh(bArr, 0, zzcf);
            zzcB(zzlh);
            zzlh.zzB();
            return new zzlb(bArr);
        } catch (IOException e) {
            throw new RuntimeException(OooOOO0.OooO00o("Serializing ", getClass().getName(), " to a ByteString threw an IOException (should never happen)."), e);
        }
    }

    public final byte[] zzcd() {
        try {
            int zzcf = zzcf();
            byte[] bArr = new byte[zzcf];
            int i = zzlk.zzb;
            zzlh zzlh = new zzlh(bArr, 0, zzcf);
            zzcB(zzlh);
            zzlh.zzB();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException(OooOOO0.OooO00o("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e);
        }
    }
}
