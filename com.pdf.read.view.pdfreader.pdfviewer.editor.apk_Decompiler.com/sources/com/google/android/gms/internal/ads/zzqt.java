package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzqt extends zzco {
    @Nullable
    private int[] zzd;
    @Nullable
    private int[] zze;

    public final void zze(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2 = byteBuffer;
        int[] iArr = this.zze;
        iArr.getClass();
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer zzj = zzj(((limit - position) / this.zzb.zze) * this.zzc.zze);
        while (position < limit) {
            for (int zzk : iArr) {
                int zzk2 = (zzex.zzk(this.zzb.zzd) * zzk) + position;
                int i = this.zzb.zzd;
                if (i != 2) {
                    if (i == 3) {
                        zzj.put(byteBuffer2.get(zzk2));
                    } else if (i != 4) {
                        if (i != 21) {
                            if (i != 22) {
                                if (i != 268435456) {
                                    if (i != 1342177280) {
                                        if (i != 1610612736) {
                                            throw new IllegalStateException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Unexpected encoding: "));
                                        }
                                    }
                                }
                            }
                            zzj.putInt(byteBuffer2.getInt(zzk2));
                        }
                        ByteOrder order = byteBuffer.order();
                        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                        byte b2 = byteBuffer2.get(order == byteOrder ? zzk2 : zzk2 + 2);
                        byte b3 = byteBuffer2.get(zzk2 + 1);
                        if (byteBuffer.order() == byteOrder) {
                            zzk2 += 2;
                        }
                        int i2 = ((b2 << 24) & -16777216) | ((b3 << 16) & 16711680) | ((byteBuffer2.get(zzk2) << 8) & 65280);
                        int i3 = i2 >> 8;
                        boolean z = true;
                        zzdd.zze((i3 & -16777216) == 0 || (i3 & -8388608) == -8388608, "Value out of range of 24-bit integer: ".concat(String.valueOf(Integer.toHexString(i3))));
                        if (zzj.remaining() < 3) {
                            z = false;
                        }
                        zzdd.zzd(z);
                        zzj.put((byte) (zzj.order() == byteOrder ? (i2 >> 24) & 255 : i3 & 255)).put((byte) ((i2 >> 16) & 255)).put((byte) (zzj.order() == byteOrder ? i3 & 255 : (i2 >> 24) & 255));
                    } else {
                        zzj.putFloat(byteBuffer2.getFloat(zzk2));
                    }
                }
                zzj.putShort(byteBuffer2.getShort(zzk2));
            }
            position += this.zzb.zze;
        }
        byteBuffer2.position(limit);
        zzj.flip();
    }

    public final zzcl zzi(zzcl zzcl) throws zzcm {
        int[] iArr = this.zzd;
        if (iArr == null) {
            return zzcl.zza;
        }
        int i = zzcl.zzd;
        if (zzex.zzK(i)) {
            int i2 = zzcl.zzc;
            boolean z = i2 != iArr.length;
            int i3 = 0;
            while (true) {
                int length = iArr.length;
                if (i3 >= length) {
                    return z ? new zzcl(zzcl.zzb, length, i) : zzcl.zza;
                }
                int i4 = iArr[i3];
                if (i4 < i2) {
                    z |= i4 != i3;
                    i3++;
                } else {
                    throw new zzcm(OooOOO0.OooO00o("Channel map (", Arrays.toString(iArr), ") trying to access non-existent input channel."), zzcl);
                }
            }
        } else {
            throw new zzcm("Unhandled input format:", zzcl);
        }
    }

    public final void zzk() {
        this.zze = this.zzd;
    }

    public final void zzm() {
        this.zze = null;
        this.zzd = null;
    }

    public final void zzo(@Nullable int[] iArr) {
        this.zzd = iArr;
    }
}
