package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00oO0o.C3038OoooO;

public final class zzant implements zzaoo {
    private final zzamz zza;
    private final zzem zzb = new zzem(new byte[10], 10);
    private int zzc = 0;
    private int zzd;
    private zzeu zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    public zzant(zzamz zzamz) {
        this.zza = zzamz;
    }

    private final void zze(int i) {
        this.zzc = i;
        this.zzd = 0;
    }

    private final boolean zzf(zzen zzen, @Nullable byte[] bArr, int i) {
        int min = Math.min(zzen.zza(), i - this.zzd);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            zzen.zzM(min);
        } else {
            zzen.zzH(bArr, this.zzd, min);
        }
        int i2 = this.zzd + min;
        this.zzd = i2;
        return i2 == i;
    }

    public final void zza(zzen zzen, int i) throws zzaz {
        int i2;
        int i3;
        int i4;
        zzen zzen2;
        boolean z;
        int i5;
        int i6;
        long j;
        zzen zzen3 = zzen;
        zzdd.zzb(this.zze);
        int i7 = -1;
        int i8 = 2;
        boolean z2 = false;
        int i9 = 1;
        if ((i & 1) != 0) {
            int i10 = this.zzc;
            if (!(i10 == 0 || i10 == 1)) {
                if (i10 != 2) {
                    int i11 = this.zzj;
                    if (i11 != -1) {
                        zzea.zzf("PesReader", "Unexpected start indicator: expected " + i11 + " more bytes");
                    }
                    this.zza.zzc(zzen.zzd() == 0);
                } else {
                    zzea.zzf("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            zze(1);
        }
        int i12 = i;
        while (zzen.zza() > 0) {
            int i13 = this.zzc;
            if (i13 == 0) {
                i2 = i12;
                i3 = i8;
                z = z2;
                i4 = i9;
                zzen2 = zzen3;
                zzen2.zzM(zzen.zza());
            } else if (i13 == i9) {
                i2 = i12;
                zzem zzem = this.zzb;
                zzen2 = zzen;
                if (zzf(zzen2, zzem.zza, 9)) {
                    z = false;
                    zzem.zzl(0);
                    int zzd2 = zzem.zzd(24);
                    i4 = 1;
                    if (zzd2 != 1) {
                        C3038OoooO.OooOOo(zzd2, "Unexpected start code prefix: ", "PesReader");
                        this.zzj = -1;
                        i7 = -1;
                        i5 = 0;
                        i3 = 2;
                    } else {
                        zzem.zzn(8);
                        int zzd3 = zzem.zzd(16);
                        zzem.zzn(5);
                        this.zzk = zzem.zzp();
                        i3 = 2;
                        zzem.zzn(2);
                        this.zzf = zzem.zzp();
                        this.zzg = zzem.zzp();
                        zzem.zzn(6);
                        int zzd4 = zzem.zzd(8);
                        this.zzi = zzd4;
                        i7 = -1;
                        if (zzd3 == 0) {
                            this.zzj = -1;
                        } else {
                            int i14 = (zzd3 - 3) - zzd4;
                            this.zzj = i14;
                            if (i14 < 0) {
                                C3038OoooO.OooOOo(i14, "Found negative packet payload size: ", "PesReader");
                                this.zzj = -1;
                            }
                        }
                        i5 = 2;
                    }
                    zze(i5);
                } else {
                    z = false;
                    i7 = -1;
                    i4 = 1;
                    i3 = 2;
                }
            } else if (i13 != i8) {
                int zza2 = zzen.zza();
                int i15 = this.zzj;
                int i16 = i15 == i7 ? z2 : zza2 - i15;
                if (i16 > 0) {
                    zza2 -= i16;
                    zzen3.zzK(zzen.zzc() + zza2);
                }
                zzamz zzamz = this.zza;
                zzamz.zza(zzen3);
                int i17 = this.zzj;
                if (i17 != i7) {
                    int i18 = i17 - zza2;
                    this.zzj = i18;
                    if (i18 == 0) {
                        zzamz.zzc(z2);
                        zze(i9);
                    }
                }
                i2 = i12;
                i3 = i8;
                z = z2;
                i4 = i9;
                zzen2 = zzen3;
            } else {
                int min = Math.min(10, this.zzi);
                zzem zzem2 = this.zzb;
                if (!zzf(zzen3, zzem2.zza, min) || !zzf(zzen3, (byte[]) null, this.zzi)) {
                    i2 = i12;
                    i3 = i8;
                    z = z2;
                    i4 = i9;
                    zzen2 = zzen;
                } else {
                    zzem2.zzl(z2 ? 1 : 0);
                    if (this.zzf) {
                        zzem2.zzn(4);
                        long zzd5 = (long) zzem2.zzd(3);
                        zzem2.zzn(i9);
                        int zzd6 = zzem2.zzd(15) << 15;
                        zzem2.zzn(i9);
                        long zzd7 = (long) zzem2.zzd(15);
                        zzem2.zzn(i9);
                        if (this.zzh || !this.zzg) {
                            i6 = i12;
                        } else {
                            zzem2.zzn(4);
                            zzem2.zzn(i9);
                            zzem2.zzn(i9);
                            i6 = i12;
                            long zzd8 = (long) zzem2.zzd(15);
                            zzem2.zzn(i9);
                            this.zze.zzb(zzd8 | ((long) (zzem2.zzd(15) << 15)) | (((long) zzem2.zzd(3)) << 30));
                            this.zzh = true;
                        }
                        j = this.zze.zzb((zzd5 << 30) | ((long) zzd6) | zzd7);
                    } else {
                        i6 = i12;
                        j = C.TIME_UNSET;
                    }
                    int i19 = i6 | (true != this.zzk ? 0 : 4);
                    this.zza.zzd(j, i19);
                    zze(3);
                    zzen3 = zzen;
                    i12 = i19;
                    i7 = -1;
                    i8 = 2;
                    z2 = false;
                    i9 = 1;
                }
            }
            zzen3 = zzen2;
            i9 = i4;
            i8 = i3;
            z2 = z;
            i12 = i2;
        }
    }

    public final void zzb(zzeu zzeu, zzady zzady, zzaon zzaon) {
        this.zze = zzeu;
        this.zza.zzb(zzady, zzaon);
    }

    public final void zzc() {
        this.zzc = 0;
        this.zzd = 0;
        this.zzh = false;
        this.zza.zze();
    }

    public final boolean zzd(boolean z) {
        return this.zzc == 3 && this.zzj == -1;
    }
}
