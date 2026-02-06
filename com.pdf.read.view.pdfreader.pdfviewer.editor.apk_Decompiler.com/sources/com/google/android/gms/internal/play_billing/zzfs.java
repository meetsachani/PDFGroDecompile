package com.google.android.gms.internal.play_billing;

final class zzfs extends zzfr {
    public final int zza(int i, byte[] bArr, int i2, int i3) {
        while (r10 < i3 && bArr[r10] >= 0) {
            i2 = r10 + 1;
        }
        if (r10 >= i3) {
            return 0;
        }
        while (r10 < i3) {
            int i4 = r10 + 1;
            byte b2 = bArr[r10];
            if (b2 < 0) {
                if (b2 < -32) {
                    if (i4 >= i3) {
                        return b2;
                    }
                    if (b2 >= -62) {
                        r10 += 2;
                        if (bArr[i4] > -65) {
                        }
                    }
                } else if (b2 < -16) {
                    if (i4 >= i3 - 1) {
                        return zzfu.zza(bArr, i4, i3);
                    }
                    int i5 = r10 + 2;
                    byte b3 = bArr[i4];
                    if (b3 <= -65 && ((b2 != -32 || b3 >= -96) && (b2 != -19 || b3 < -96))) {
                        r10 += 3;
                        if (bArr[i5] > -65) {
                        }
                    }
                } else if (i4 >= i3 - 2) {
                    return zzfu.zza(bArr, i4, i3);
                } else {
                    int i6 = r10 + 2;
                    byte b4 = bArr[i4];
                    if (b4 <= -65) {
                        if ((((b4 + 112) + (b2 << 28)) >> 30) == 0) {
                            int i7 = r10 + 3;
                            if (bArr[i6] <= -65) {
                                r10 += 4;
                                if (bArr[i7] > -65) {
                                }
                            }
                        }
                    }
                }
                return -1;
            }
            r10 = i4;
        }
        return 0;
    }
}
