package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import org.slf4j.Marker;

public abstract class zzgxz implements Iterable<Byte>, Serializable {
    public static final zzgxz zzb = new zzgxw(zzgzu.zzb);
    private int zza = 0;

    static {
        int i = zzgxm.zza;
    }

    private static zzgxz zzc(Iterator it2, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException(OooOOO0.SJowARcXwM("length (", i, ") must be >= 1"));
        } else if (i == 1) {
            return (zzgxz) it2.next();
        } else {
            int i2 = i >>> 1;
            zzgxz zzc = zzc(it2, i2);
            zzgxz zzc2 = zzc(it2, i - i2);
            if (Integer.MAX_VALUE - zzc.zzd() >= zzc2.zzd()) {
                return zzhbk.zzC(zzc, zzc2);
            }
            throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(zzc.zzd(), zzc2.zzd(), "ByteString would be too long: ", Marker.ANY_NON_NULL_MARKER));
        }
    }

    public static int zzq(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException(OooOOO0.SJowARcXwM("Beginning index: ", i, " < 0"));
        } else if (i2 < i) {
            throw new IndexOutOfBoundsException(C8900eyd3OXAZgV.eyd3OXAZgV(i, i2, "Beginning index larger than ending index: ", ", "));
        } else {
            throw new IndexOutOfBoundsException(C8900eyd3OXAZgV.eyd3OXAZgV(i2, i3, "End index: ", " >= "));
        }
    }

    public static zzgxx zzt() {
        return new zzgxx(128);
    }

    public static zzgxz zzu(Iterable iterable) {
        int i;
        if (!(iterable instanceof Collection)) {
            Iterator it2 = iterable.iterator();
            i = 0;
            while (it2.hasNext()) {
                it2.next();
                i++;
            }
        } else {
            i = ((Collection) iterable).size();
        }
        return i == 0 ? zzb : zzc(iterable.iterator(), i);
    }

    public static zzgxz zzv(byte[] bArr, int i, int i2) {
        zzq(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new zzgxw(bArr2);
    }

    public static zzgxz zzw(String str) {
        return new zzgxw(str.getBytes(zzgzu.zza));
    }

    public static void zzy(int i, int i2) {
        if (((i2 - (i + 1)) | i) >= 0) {
            return;
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(C8900eyd3OXAZgV.eyd3OXAZgV(i, i2, "Index > length: ", ", "));
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int i = this.zza;
        if (i == 0) {
            int zzd = zzd();
            i = zzi(zzd, 0, zzd);
            if (i == 0) {
                i = 1;
            }
            this.zza = i;
        }
        return i;
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int zzd = zzd();
        String zza2 = zzd() <= 50 ? zzhbv.zza(this) : zzhbv.zza(zzk(0, 47)).concat("...");
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(zzd);
        sb.append(" contents=\"");
        return C2371HISPj7KHQ7.OooO0oO(sb, zza2, "\">");
    }

    public final byte[] zzA() {
        int zzd = zzd();
        if (zzd == 0) {
            return zzgzu.zzb;
        }
        byte[] bArr = new byte[zzd];
        zze(bArr, 0, 0, zzd);
        return bArr;
    }

    public abstract byte zza(int i);

    public abstract byte zzb(int i);

    public abstract int zzd();

    public abstract void zze(byte[] bArr, int i, int i2, int i3);

    public abstract int zzf();

    public abstract boolean zzh();

    public abstract int zzi(int i, int i2, int i3);

    public abstract int zzj(int i, int i2, int i3);

    public abstract zzgxz zzk(int i, int i2);

    public abstract zzgyf zzl();

    public abstract String zzm(Charset charset);

    public abstract ByteBuffer zzn();

    public abstract void zzo(zzgxq zzgxq) throws IOException;

    public abstract boolean zzp();

    public final int zzr() {
        return this.zza;
    }

    /* renamed from: zzs */
    public zzgxu iterator() {
        return new zzgxr(this);
    }

    public final String zzx() {
        return zzd() == 0 ? "" : zzm(zzgzu.zza);
    }

    @Deprecated
    public final void zzz(byte[] bArr, int i, int i2, int i3) {
        zzq(0, i3, zzd());
        zzq(i2, i2 + i3, bArr.length);
        if (i3 > 0) {
            zze(bArr, 0, i2, i3);
        }
    }
}
