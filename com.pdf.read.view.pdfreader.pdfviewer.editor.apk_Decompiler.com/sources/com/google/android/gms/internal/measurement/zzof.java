package com.google.android.gms.internal.measurement;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.Arrays;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;

public final class zzof {
    private static final zzof zza = new zzof(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzof(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzof zzc() {
        return zza;
    }

    public static zzof zze(zzof zzof, zzof zzof2) {
        int i = zzof.zzb + zzof2.zzb;
        int[] copyOf = Arrays.copyOf(zzof.zzc, i);
        System.arraycopy(zzof2.zzc, 0, copyOf, zzof.zzb, zzof2.zzb);
        Object[] copyOf2 = Arrays.copyOf(zzof.zzd, i);
        System.arraycopy(zzof2.zzd, 0, copyOf2, zzof.zzb, zzof2.zzb);
        return new zzof(i, copyOf, copyOf2, true);
    }

    public static zzof zzf() {
        return new zzof(0, new int[8], new Object[8], true);
    }

    private final void zzm(int i) {
        int[] iArr = this.zzc;
        if (i > iArr.length) {
            int i2 = this.zzb;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i);
            this.zzd = Arrays.copyOf(this.zzd, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzof)) {
            return false;
        }
        zzof zzof = (zzof) obj;
        int i = this.zzb;
        if (i == zzof.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzof.zzc;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzof.zzd;
                    int i3 = this.zzb;
                    int i4 = 0;
                    while (i4 < i3) {
                        if (objArr[i4].equals(objArr2[i4])) {
                            i4++;
                        }
                    }
                    return true;
                } else if (iArr[i2] != iArr2[i2]) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzb;
        int i2 = i + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        int[] iArr = this.zzc;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = ((i2 * 31) + i4) * 31;
        Object[] objArr = this.zzd;
        int i7 = this.zzb;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }

    public final int zza() {
        int zzz;
        int zzA;
        int zzz2;
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.zzd[i3]).getClass();
                    zzz2 = zzlk.zzz(i5 << 3) + 8;
                } else if (i6 == 2) {
                    int zzz3 = zzlk.zzz(i5 << 3);
                    int zzd2 = ((zzld) this.zzd[i3]).zzd();
                    i2 = zzlk.zzz(zzd2) + zzd2 + zzz3 + i2;
                } else if (i6 == 3) {
                    int zzz4 = zzlk.zzz(i5 << 3);
                    zzz = zzz4 + zzz4;
                    zzA = ((zzof) this.zzd[i3]).zza();
                } else if (i6 == 5) {
                    ((Integer) this.zzd[i3]).getClass();
                    zzz2 = zzlk.zzz(i5 << 3) + 4;
                } else {
                    throw new IllegalStateException(new zzml("Protocol message tag had invalid wire type."));
                }
                i2 = zzz2 + i2;
            } else {
                int i7 = i5 << 3;
                long longValue = ((Long) this.zzd[i3]).longValue();
                zzz = zzlk.zzz(i7);
                zzA = zzlk.zzA(longValue);
            }
            i2 = zzA + zzz + i2;
        }
        this.zze = i2;
        return i2;
    }

    public final int zzb() {
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int zzz = zzlk.zzz(8);
            int zzz2 = zzlk.zzz(this.zzc[i3] >>> 3) + zzlk.zzz(16);
            int zzz3 = zzlk.zzz(24);
            int zzd2 = ((zzld) this.zzd[i3]).zzd();
            i2 = C2371HISPj7KHQ7.eyd3OXAZgV(zzz + zzz, zzz2, C3038OoooO.OooOo00(zzd2, zzd2, zzz3), i2);
        }
        this.zze = i2;
        return i2;
    }

    public final zzof zzd(zzof zzof) {
        if (zzof.equals(zza)) {
            return this;
        }
        zzg();
        int i = this.zzb + zzof.zzb;
        zzm(i);
        System.arraycopy(zzof.zzc, 0, this.zzc, this.zzb, zzof.zzb);
        System.arraycopy(zzof.zzd, 0, this.zzd, this.zzb, zzof.zzb);
        this.zzb = i;
        return this;
    }

    public final void zzg() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zzh() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    public final void zzi(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zznj.zzb(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }

    public final void zzj(int i, Object obj) {
        zzg();
        zzm(this.zzb + 1);
        int[] iArr = this.zzc;
        int i2 = this.zzb;
        iArr[i2] = i;
        this.zzd[i2] = obj;
        this.zzb = i2 + 1;
    }

    public final void zzk(zzor zzor) throws IOException {
        for (int i = 0; i < this.zzb; i++) {
            zzor.zzw(this.zzc[i] >>> 3, this.zzd[i]);
        }
    }

    public final void zzl(zzor zzor) throws IOException {
        if (this.zzb != 0) {
            for (int i = 0; i < this.zzb; i++) {
                int i2 = this.zzc[i];
                Object obj = this.zzd[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    zzor.zzt(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    zzor.zzm(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    zzor.zzd(i4, (zzld) obj);
                } else if (i3 == 3) {
                    zzor.zzF(i4);
                    ((zzof) obj).zzl(zzor);
                    zzor.zzh(i4);
                } else if (i3 == 5) {
                    zzor.zzk(i4, ((Integer) obj).intValue());
                } else {
                    throw new RuntimeException(new zzml("Protocol message tag had invalid wire type."));
                }
            }
        }
    }

    private zzof() {
        this(0, new int[8], new Object[8], true);
    }
}
