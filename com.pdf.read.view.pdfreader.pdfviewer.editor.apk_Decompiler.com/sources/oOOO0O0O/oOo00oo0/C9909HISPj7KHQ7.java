package oOOO0O0O.oOo00oo0;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import oOOO0O0O.oO0oooOO.C8790OooOo0O;
import oOOO0O0O.oO0oooOO.C8796OooOoo0;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oOo00oo0.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C9909HISPj7KHQ7 {
    @NotNull
    private static final byte[] HEX_DIGIT_BYTES;
    public static final /* synthetic */ int HISPj7KHQ7 = 0;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(eyd3OXAZgV.HISPj7KHQ7);
        C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
        HEX_DIGIT_BYTES = bytes;
    }

    public static final int DxDJysLV5r(C8803OyIbF7L6XB oyIbF7L6XB, C8790OooOo0O oooOo0O, boolean z) {
        byte[] bArr;
        int i;
        int i2;
        int i3;
        byte[] bArr2;
        C8796OooOoo0 oooOoo0;
        int i4;
        C8803OyIbF7L6XB oyIbF7L6XB2 = oyIbF7L6XB;
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "<this>");
        C8255OooO0o0.OooOOO0(oooOo0O, SDKConstants.PARAM_GAME_REQUESTS_OPTIONS);
        C8796OooOoo0 oooOoo02 = oyIbF7L6XB2.o0000OO0;
        if (oooOoo02 == null) {
            return z ? -2 : -1;
        }
        int i5 = oooOoo02.Wja3o2vx62;
        int i6 = oooOoo02.eyd3OXAZgV;
        int[] DxDJysLV5r = oooOo0O.DxDJysLV5r();
        byte[] bArr3 = oooOoo02.HISPj7KHQ7;
        C8796OooOoo0 oooOoo03 = oooOoo02;
        int i7 = -1;
        int i8 = 0;
        loop0:
        while (true) {
            int i9 = i8 + 1;
            int i10 = DxDJysLV5r[i8];
            int i11 = i8 + 2;
            int i12 = DxDJysLV5r[i9];
            if (i12 != -1) {
                i7 = i12;
            }
            if (oooOoo03 == null) {
                break;
            }
            if (i10 < 0) {
                int i13 = (i10 * -1) + i11;
                while (true) {
                    int i14 = i5 + 1;
                    int i15 = i11 + 1;
                    if ((bArr3[i5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != DxDJysLV5r[i11]) {
                        return i7;
                    }
                    boolean z2 = i15 == i13;
                    if (i14 == i6) {
                        C8255OooO0o0.OooOO0(oooOoo03);
                        C8796OooOoo0 oooOoo04 = oooOoo03.R7N8DF4OVS;
                        C8255OooO0o0.OooOO0(oooOoo04);
                        i4 = oooOoo04.Wja3o2vx62;
                        int i16 = oooOoo04.eyd3OXAZgV;
                        bArr2 = oooOoo04.HISPj7KHQ7;
                        if (oooOoo04 == oooOoo02) {
                            if (!z2) {
                                break loop0;
                            }
                            i6 = i16;
                            oooOoo0 = null;
                        } else {
                            int i17 = i16;
                            oooOoo0 = oooOoo04;
                            i6 = i17;
                        }
                    } else {
                        oooOoo0 = oooOoo03;
                        bArr2 = bArr3;
                        i4 = i14;
                    }
                    if (z2) {
                        i3 = DxDJysLV5r[i15];
                        int i18 = i4;
                        i = i6;
                        i2 = i18;
                        byte[] bArr4 = bArr2;
                        oooOoo03 = oooOoo0;
                        bArr = bArr4;
                        break;
                    }
                    i5 = i4;
                    bArr3 = bArr2;
                    oooOoo03 = oooOoo0;
                    i11 = i15;
                }
            } else {
                int i19 = i5 + 1;
                byte b2 = bArr3[i5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                int i20 = i11 + i10;
                while (i11 != i20) {
                    if (b2 == DxDJysLV5r[i11]) {
                        i3 = DxDJysLV5r[i11 + i10];
                        if (i19 == i6) {
                            oooOoo03 = oooOoo03.R7N8DF4OVS;
                            C8255OooO0o0.OooOO0(oooOoo03);
                            i2 = oooOoo03.Wja3o2vx62;
                            i = oooOoo03.eyd3OXAZgV;
                            bArr = oooOoo03.HISPj7KHQ7;
                            if (oooOoo03 == oooOoo02) {
                                oooOoo03 = null;
                            }
                        } else {
                            bArr = bArr3;
                            i = i6;
                            i2 = i19;
                        }
                    } else {
                        i11++;
                    }
                }
                return i7;
            }
            if (i3 >= 0) {
                return i3;
            }
            byte[] bArr5 = bArr;
            i8 = -i3;
            i5 = i2;
            i6 = i;
            bArr3 = bArr5;
        }
        if (z) {
            return -2;
        }
        return i7;
    }

    public static final byte[] HISPj7KHQ7() {
        return HEX_DIGIT_BYTES;
    }

    public static final boolean Wja3o2vx62(C8796OooOoo0 oooOoo0, int i, byte[] bArr, int i2) {
        int i3 = oooOoo0.eyd3OXAZgV;
        byte[] bArr2 = oooOoo0.HISPj7KHQ7;
        for (int i4 = 1; i4 < i2; i4++) {
            if (i == i3) {
                oooOoo0 = oooOoo0.R7N8DF4OVS;
                C8255OooO0o0.OooOO0(oooOoo0);
                i = oooOoo0.Wja3o2vx62;
                i3 = oooOoo0.eyd3OXAZgV;
                bArr2 = oooOoo0.HISPj7KHQ7;
            }
            if (bArr2[i] != bArr[i4]) {
                return false;
            }
            i++;
        }
        return true;
    }

    public static final String eyd3OXAZgV(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "<this>");
        if (j > 0) {
            long j2 = j - 1;
            if (oyIbF7L6XB.OooO0O0(j2) == 13) {
                String OooOoOO = oyIbF7L6XB.OooOoOO(j2, eyd3OXAZgV.HISPj7KHQ7);
                oyIbF7L6XB.skip(2);
                return OooOoOO;
            }
        }
        String OooOoOO2 = oyIbF7L6XB.OooOoOO(j, eyd3OXAZgV.HISPj7KHQ7);
        oyIbF7L6XB.skip(1);
        return OooOoOO2;
    }
}
