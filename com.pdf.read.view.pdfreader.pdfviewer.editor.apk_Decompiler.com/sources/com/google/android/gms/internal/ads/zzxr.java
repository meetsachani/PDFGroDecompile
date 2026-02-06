package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class zzxr extends zzxt {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public zzxr(zzbm zzbm, int[] iArr, int i, zzzl zzzl, long j, long j2, long j3, int i2, int i3, float f, float f2, List list, zzdj zzdj) {
        super(zzbm, iArr, 0);
        zzbm zzbm2 = zzbm;
        int[] iArr2 = iArr;
        zzfyq.zzl(list);
    }

    public static /* bridge */ /* synthetic */ zzfyq zzd(zzyv[] zzyvArr) {
        long j;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (int i2 = 0; i2 < 2; i2++) {
            zzyv zzyv = zzyvArr[i2];
            if (zzyv == null || zzyv.zzb.length <= 1) {
                arrayList.add((Object) null);
            } else {
                int i3 = zzfyq.zzd;
                zzfyn zzfyn = new zzfyn();
                zzfyn.zzf(new zzxp(0, 0));
                arrayList.add(zzfyn);
            }
        }
        long[][] jArr = new long[2][];
        int i4 = 0;
        while (true) {
            j = -1;
            if (i4 >= 2) {
                break;
            }
            zzyv zzyv2 = zzyvArr[i4];
            if (zzyv2 == null) {
                jArr[i4] = new long[0];
            } else {
                int[] iArr = zzyv2.zzb;
                jArr[i4] = new long[iArr.length];
                for (int i5 = 0; i5 < iArr.length; i5++) {
                    long j2 = (long) zzyv2.zza.zzb(iArr[i5]).zzj;
                    long[] jArr2 = jArr[i4];
                    if (j2 == -1) {
                        j2 = 0;
                    }
                    jArr2[i5] = j2;
                }
                Arrays.sort(jArr[i4]);
            }
            i4++;
        }
        int[] iArr2 = new int[2];
        long[] jArr3 = new long[2];
        for (int i6 = 0; i6 < 2; i6++) {
            long[] jArr4 = jArr[i6];
            jArr3[i6] = jArr4.length == 0 ? 0 : jArr4[0];
        }
        zzi(arrayList, jArr3);
        zzfzb zza = zzfzw.zzc(zzgab.zzc()).zzb(2).zza();
        int i7 = 0;
        while (i7 < 2) {
            int length = jArr[i7].length;
            if (length > 1) {
                double[] dArr = new double[length];
                int i8 = i;
                while (true) {
                    long[] jArr5 = jArr[i7];
                    double d = 0.0d;
                    if (i8 >= jArr5.length) {
                        break;
                    }
                    long j3 = jArr5[i8];
                    if (j3 != j) {
                        d = Math.log((double) j3);
                    }
                    dArr[i8] = d;
                    i8++;
                }
                int i9 = length - 1;
                double d2 = dArr[i9] - dArr[i];
                int i10 = i;
                while (i10 < i9) {
                    double d3 = dArr[i10];
                    i10++;
                    zza.zzq(Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i10]) * 0.5d) - dArr[i]) / d2), Integer.valueOf(i7));
                    i = 0;
                }
            }
            i7++;
            i = 0;
            j = -1;
        }
        zzfyq zzl = zzfyq.zzl(zza.zzr());
        for (int i11 = 0; i11 < zzl.size(); i11++) {
            int intValue = ((Integer) zzl.get(i11)).intValue();
            int i12 = iArr2[intValue] + 1;
            iArr2[intValue] = i12;
            jArr3[intValue] = jArr[intValue][i12];
            zzi(arrayList, jArr3);
        }
        for (int i13 = 0; i13 < 2; i13++) {
            if (arrayList.get(i13) != null) {
                long j4 = jArr3[i13];
                jArr3[i13] = j4 + j4;
            }
        }
        zzi(arrayList, jArr3);
        zzfyn zzfyn2 = new zzfyn();
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            zzfyn zzfyn3 = (zzfyn) arrayList.get(i14);
            zzfyn2.zzf(zzfyn3 == null ? zzfyq.zzn() : zzfyn3.zzi());
        }
        return zzfyn2.zzi();
    }

    private static void zzi(List list, long[] jArr) {
        long j = 0;
        for (int i = 0; i < 2; i++) {
            j += jArr[i];
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzfyn zzfyn = (zzfyn) list.get(i2);
            if (zzfyn != null) {
                zzfyn.zzf(new zzxp(j, jArr[i2]));
            }
        }
    }
}
