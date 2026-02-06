package com.google.android.gms.internal.play_billing;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

final class zzbj extends zzbn {
    private final int zzc;

    public zzbj(byte[] bArr, int i, int i2) {
        super(bArr);
        zzbq.zzj(0, i2, bArr.length);
        this.zzc = i2;
    }

    public final byte zza(int i) {
        int i2 = this.zzc;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.zza[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(C8900eyd3OXAZgV.eyd3OXAZgV(i, i2, "Index > length: ", ", "));
    }

    public final byte zzb(int i) {
        return this.zza[i];
    }

    public final int zzc() {
        return 0;
    }

    public final int zzd() {
        return this.zzc;
    }
}
