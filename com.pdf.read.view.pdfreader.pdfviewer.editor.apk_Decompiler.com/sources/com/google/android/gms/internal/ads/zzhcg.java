package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

abstract class zzhcg {
    public static final String zzc(ByteBuffer byteBuffer, int i, int i2) throws zzgzw {
        int i3;
        if ((((byteBuffer.limit() - i) - i2) | i | i2) >= 0) {
            int i4 = i + i2;
            char[] cArr = new char[i2];
            int i5 = 0;
            while (r10 < i4) {
                byte b2 = byteBuffer.get(r10);
                if (!zzhcf.zzd(b2)) {
                    break;
                }
                i = r10 + 1;
                cArr[i5] = (char) b2;
                i5++;
            }
            int i6 = i5;
            while (r10 < i4) {
                int i7 = r10 + 1;
                byte b3 = byteBuffer.get(r10);
                if (zzhcf.zzd(b3)) {
                    cArr[i6] = (char) b3;
                    i6++;
                    r10 = i7;
                    while (r10 < i4) {
                        byte b4 = byteBuffer.get(r10);
                        if (!zzhcf.zzd(b4)) {
                            break;
                        }
                        r10++;
                        cArr[i6] = (char) b4;
                        i6++;
                    }
                } else {
                    if (zzhcf.zzf(b3)) {
                        if (i7 < i4) {
                            i3 = i6 + 1;
                            r10 = r10 + 2;
                            zzhcf.zzc(b3, byteBuffer.get(i7), cArr, i6);
                        } else {
                            throw new zzgzw("Protocol message had invalid UTF-8.");
                        }
                    } else if (zzhcf.zze(b3)) {
                        if (i7 < i4 - 1) {
                            i3 = i6 + 1;
                            int i8 = r10 + 2;
                            r10 = r10 + 3;
                            zzhcf.zzb(b3, byteBuffer.get(i7), byteBuffer.get(i8), cArr, i6);
                        } else {
                            throw new zzgzw("Protocol message had invalid UTF-8.");
                        }
                    } else if (i7 < i4 - 2) {
                        byte b5 = byteBuffer.get(i7);
                        int i9 = r10 + 3;
                        byte b6 = byteBuffer.get(r10 + 2);
                        r10 += 4;
                        zzhcf.zza(b3, b5, b6, byteBuffer.get(i9), cArr, i6);
                        i6 += 2;
                    } else {
                        throw new zzgzw("Protocol message had invalid UTF-8.");
                    }
                    i6 = i3;
                }
            }
            return new String(cArr, 0, i6);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)}));
    }

    public abstract int zza(int i, byte[] bArr, int i2, int i3);

    public abstract String zzb(byte[] bArr, int i, int i2) throws zzgzw;
}
