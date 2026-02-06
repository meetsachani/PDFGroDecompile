package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import oOOO0O0O.o00oO0o.C3038OoooO;

public final class zzgln {
    public static byte[] zza(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = bArr;
        byte[] bArr4 = bArr2;
        long zzb = zzb(bArr3, 0, 0);
        long zzb2 = zzb(bArr3, 3, 2) & 67108611;
        long zzb3 = zzb(bArr3, 6, 4) & 67092735;
        long zzb4 = zzb(bArr3, 9, 6) & 66076671;
        long zzb5 = zzb(bArr3, 12, 8) & 1048575;
        int i = 17;
        byte[] bArr5 = new byte[17];
        long j = 0;
        int i2 = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        while (true) {
            int length = bArr4.length;
            if (i2 < length) {
                int min = Math.min(16, length - i2);
                System.arraycopy(bArr4, i2, bArr5, 0, min);
                bArr5[min] = 1;
                if (min != 16) {
                    Arrays.fill(bArr5, min + 1, i, (byte) 0);
                }
                long j6 = zzb5 * 5;
                long j7 = zzb4 * 5;
                long j8 = zzb3 * 5;
                long zzb6 = j5 + zzb(bArr5, 0, 0);
                long zzb7 = j2 + zzb(bArr5, 3, 2);
                long zzb8 = j + zzb(bArr5, 6, 4);
                long zzb9 = j3 + zzb(bArr5, 9, 6);
                long zzb10 = j4 + (zzb(bArr5, 12, 8) | ((long) (bArr5[16] << 24)));
                long j9 = zzb7 * zzb;
                long j10 = zzb7 * zzb2;
                long j11 = zzb8 * zzb;
                long j12 = zzb7 * zzb3;
                long j13 = zzb8 * zzb2;
                long j14 = zzb9 * zzb;
                long j15 = zzb7 * zzb4;
                long j16 = zzb8 * zzb3;
                long j17 = zzb9 * zzb2;
                long j18 = zzb10 * zzb;
                long j19 = (zzb2 * 5 * zzb10) + (zzb9 * j8) + (zzb8 * j7) + (zzb7 * j6) + (zzb6 * zzb);
                long j20 = j19 & 67108863;
                long j21 = zzb9 * j7;
                long eyd3OXAZgV = C3038OoooO.eyd3OXAZgV(zzb10, j8, j21 + (zzb8 * j6) + (zzb6 * zzb2) + j9, j19 >> 26);
                long j22 = zzb10;
                long eyd3OXAZgV2 = C3038OoooO.eyd3OXAZgV(j22, j7, (zzb9 * j6) + (zzb6 * zzb3) + j10 + j11, eyd3OXAZgV >> 26);
                long j23 = zzb10;
                long eyd3OXAZgV3 = C3038OoooO.eyd3OXAZgV(j23, j6, (zzb6 * zzb4) + j12 + j13 + j14, eyd3OXAZgV2 >> 26);
                long j24 = (zzb6 * zzb5) + j15 + j16 + j17 + j18 + (eyd3OXAZgV3 >> 26);
                long j25 = ((j24 >> 26) * 5) + j20;
                j2 = (eyd3OXAZgV & 67108863) + (j25 >> 26);
                i2 += 16;
                j = eyd3OXAZgV2 & 67108863;
                i = 17;
                j3 = eyd3OXAZgV3 & 67108863;
                long j26 = j25 & 67108863;
                j4 = j24 & 67108863;
                j5 = j26;
            } else {
                long j27 = j + (j2 >> 26);
                long j28 = j27 & 67108863;
                long j29 = j3 + (j27 >> 26);
                long j30 = j29 & 67108863;
                long j31 = j4 + (j29 >> 26);
                long j32 = j31 & 67108863;
                long j33 = ((j31 >> 26) * 5) + j5;
                long j34 = j33 >> 26;
                long j35 = j33 & 67108863;
                long j36 = j35 + 5;
                long j37 = (j2 & 67108863) + j34;
                long j38 = j37 + (j36 >> 26);
                long j39 = (j38 >> 26) + j28;
                long j40 = j30 + (j39 >> 26);
                long j41 = (j32 + (j40 >> 26)) - 67108864;
                long j42 = j41 >> 63;
                long j43 = ~j42;
                long j44 = (j37 & j42) | (j38 & 67108863 & j43);
                long j45 = (j28 & j42) | (j39 & 67108863 & j43);
                long j46 = (j30 & j42) | (j40 & 67108863 & j43);
                long j47 = (j32 & j42) | (j41 & j43);
                long zzc = (((j35 & j42) | (j36 & 67108863 & j43) | (j44 << 26)) & 4294967295L) + zzc(bArr3, 16);
                long zzc2 = (((j44 >> 6) | (j45 << 20)) & 4294967295L) + zzc(bArr3, 20);
                long zzc3 = (((j46 << 14) | (j45 >> 12)) & 4294967295L) + zzc(bArr3, 24);
                long zzc4 = (((j46 >> 18) | (j47 << 8)) & 4294967295L) + zzc(bArr3, 28);
                byte[] bArr6 = new byte[16];
                zzd(bArr6, zzc & 4294967295L, 0);
                long j48 = zzc2 + (zzc >> 32);
                zzd(bArr6, j48 & 4294967295L, 4);
                long j49 = zzc3 + (j48 >> 32);
                zzd(bArr6, j49 & 4294967295L, 8);
                zzd(bArr6, (zzc4 + (j49 >> 32)) & 4294967295L, 12);
                return bArr6;
            }
        }
    }

    private static long zzb(byte[] bArr, int i, int i2) {
        return (zzc(bArr, i) >> i2) & 67108863;
    }

    private static long zzc(byte[] bArr, int i) {
        byte b2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        byte b3 = bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        byte b4 = bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        return ((long) (((bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (b3 << 8) | b2 | (b4 << 16))) & 4294967295L;
    }

    private static void zzd(byte[] bArr, long j, int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            bArr[i + i2] = (byte) ((int) (255 & j));
            j >>= 8;
        }
    }
}
