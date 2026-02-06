package com.google.android.gms.internal.ads;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.Arrays;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;

public final class zzhby {
    private static final zzhby zza = new zzhby(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzhby(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzhby zzc() {
        return zza;
    }

    public static zzhby zze(zzhby zzhby, zzhby zzhby2) {
        int i = zzhby.zzb + zzhby2.zzb;
        int[] copyOf = Arrays.copyOf(zzhby.zzc, i);
        System.arraycopy(zzhby2.zzc, 0, copyOf, zzhby.zzb, zzhby2.zzb);
        Object[] copyOf2 = Arrays.copyOf(zzhby.zzd, i);
        System.arraycopy(zzhby2.zzd, 0, copyOf2, zzhby.zzb, zzhby2.zzb);
        return new zzhby(i, copyOf, copyOf2, true);
    }

    public static zzhby zzf() {
        return new zzhby();
    }

    private final void zzn(int i) {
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
        if (obj == null || !(obj instanceof zzhby)) {
            return false;
        }
        zzhby zzhby = (zzhby) obj;
        int i = this.zzb;
        if (i == zzhby.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzhby.zzc;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzhby.zzd;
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
        int zzD;
        int zzE;
        int zzD2;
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
                    zzD2 = zzgym.zzD(i5 << 3) + 8;
                } else if (i6 == 2) {
                    int zzD3 = zzgym.zzD(i5 << 3);
                    int zzd2 = ((zzgxz) this.zzd[i3]).zzd();
                    i2 = zzgym.zzD(zzd2) + zzd2 + zzD3 + i2;
                } else if (i6 == 3) {
                    int zzD4 = zzgym.zzD(i5 << 3);
                    zzD = zzD4 + zzD4;
                    zzE = ((zzhby) this.zzd[i3]).zza();
                } else if (i6 == 5) {
                    ((Integer) this.zzd[i3]).getClass();
                    zzD2 = zzgym.zzD(i5 << 3) + 4;
                } else {
                    throw new IllegalStateException(new zzgzv("Protocol message tag had invalid wire type."));
                }
                i2 = zzD2 + i2;
            } else {
                int i7 = i5 << 3;
                long longValue = ((Long) this.zzd[i3]).longValue();
                zzD = zzgym.zzD(i7);
                zzE = zzgym.zzE(longValue);
            }
            i2 = zzE + zzD + i2;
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
            int zzD = zzgym.zzD(8);
            int zzD2 = zzgym.zzD(this.zzc[i3] >>> 3) + zzgym.zzD(16);
            int zzD3 = zzgym.zzD(24);
            int zzd2 = ((zzgxz) this.zzd[i3]).zzd();
            i2 = C2371HISPj7KHQ7.eyd3OXAZgV(zzD + zzD, zzD2, C3038OoooO.OooOOo0(zzd2, zzd2, zzD3), i2);
        }
        this.zze = i2;
        return i2;
    }

    public final zzhby zzd(zzhby zzhby) {
        if (zzhby.equals(zza)) {
            return this;
        }
        zzg();
        int i = this.zzb + zzhby.zzb;
        zzn(i);
        System.arraycopy(zzhby.zzc, 0, this.zzc, this.zzb, zzhby.zzb);
        System.arraycopy(zzhby.zzd, 0, this.zzd, this.zzb, zzhby.zzb);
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
            zzhau.zzb(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }

    public final void zzj(int i, Object obj) {
        zzg();
        zzn(this.zzb + 1);
        int[] iArr = this.zzc;
        int i2 = this.zzb;
        iArr[i2] = i;
        this.zzd[i2] = obj;
        this.zzb = i2 + 1;
    }

    public final void zzk(zzhcm zzhcm) throws IOException {
        for (int i = 0; i < this.zzb; i++) {
            zzhcm.zzw(this.zzc[i] >>> 3, this.zzd[i]);
        }
    }

    public final void zzl(zzhcm zzhcm) throws IOException {
        if (this.zzb != 0) {
            for (int i = 0; i < this.zzb; i++) {
                int i2 = this.zzc[i];
                Object obj = this.zzd[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    zzhcm.zzt(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    zzhcm.zzm(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    zzhcm.zzd(i4, (zzgxz) obj);
                } else if (i3 == 3) {
                    zzhcm.zzF(i4);
                    ((zzhby) obj).zzl(zzhcm);
                    zzhcm.zzh(i4);
                } else if (i3 == 5) {
                    zzhcm.zzk(i4, ((Integer) obj).intValue());
                } else {
                    throw new RuntimeException(new zzgzv("Protocol message tag had invalid wire type."));
                }
            }
        }
    }

    public final boolean zzm(int i, zzgyf zzgyf) throws IOException {
        int zzl;
        zzg();
        int i2 = i & 7;
        if (i2 == 0) {
            zzj(i, Long.valueOf(zzgyf.zzo()));
            return true;
        } else if (i2 == 1) {
            zzj(i, Long.valueOf(zzgyf.zzn()));
            return true;
        } else if (i2 == 2) {
            zzj(i, zzgyf.zzv());
            return true;
        } else if (i2 == 3) {
            zzhby zzhby = new zzhby();
            do {
                zzl = zzgyf.zzl();
                if (zzl == 0 || !zzhby.zzm(zzl, zzgyf)) {
                    zzgyf.zzy(4 | ((i >>> 3) << 3));
                    zzj(i, zzhby);
                }
                zzl = zzgyf.zzl();
                break;
            } while (!zzhby.zzm(zzl, zzgyf));
            zzgyf.zzy(4 | ((i >>> 3) << 3));
            zzj(i, zzhby);
            return true;
        } else if (i2 == 4) {
            zzgyf.zzy(0);
            return false;
        } else if (i2 == 5) {
            zzj(i, Integer.valueOf(zzgyf.zzf()));
            return true;
        } else {
            throw new zzgzv("Protocol message tag had invalid wire type.");
        }
    }

    private zzhby() {
        this(0, new int[8], new Object[8], true);
    }
}
