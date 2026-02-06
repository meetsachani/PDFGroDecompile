package oOOO0O0O.oO0oooOo;

import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.OooO00o;

/* renamed from: oOOO0O0O.oO0oooOo.OooOo0  reason: case insensitive filesystem */
public final class C8832OooOo0 extends C8825OooOOO0 {
    public final byte[] o0000OO0;

    static {
        new C8876Wja3o2vx62(C8832OooOo0.class, 20);
    }

    public C8832OooOo0(byte[] bArr) {
        byte b2;
        byte b3;
        if (bArr.length >= 2) {
            this.o0000OO0 = bArr;
            if (bArr.length <= 0 || (b2 = bArr[0]) < 48 || b2 > 57 || bArr.length <= 1 || (b3 = bArr[1]) < 48 || b3 > 57) {
                throw new IllegalArgumentException("illegal characters in UTCTime string");
            }
            return;
        }
        throw new IllegalArgumentException("UTCTime string too short");
    }

    public final boolean OooO00o(C8825OooOOO0 oooOOO0) {
        if (!(oooOOO0 instanceof C8832OooOo0)) {
            return false;
        }
        return Arrays.equals(this.o0000OO0, ((C8832OooOo0) oooOOO0).o0000OO0);
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        oooOO0o.OooO00o(this.o0000OO0, 23, z);
    }

    public final boolean OooO0OO() {
        return false;
    }

    public final int OooO0o0(boolean z) {
        return C8823OooOO0o.DxDJysLV5r(this.o0000OO0.length, z);
    }

    public final String OooOO0O() {
        StringBuilder sb;
        String substring;
        String HISPj7KHQ7 = OooO00o.HISPj7KHQ7(this.o0000OO0);
        if (HISPj7KHQ7.indexOf(45) >= 0 || HISPj7KHQ7.indexOf(43) >= 0) {
            int indexOf = HISPj7KHQ7.indexOf(45);
            if (indexOf < 0) {
                indexOf = HISPj7KHQ7.indexOf(43);
            }
            if (indexOf == HISPj7KHQ7.length() - 3) {
                HISPj7KHQ7 = HISPj7KHQ7.concat("00");
            }
            if (indexOf == 10) {
                sb = new StringBuilder();
                sb.append(HISPj7KHQ7.substring(0, 10));
                sb.append("00GMT");
                sb.append(HISPj7KHQ7.substring(10, 13));
                sb.append(":");
                substring = HISPj7KHQ7.substring(13, 15);
            } else {
                sb = new StringBuilder();
                sb.append(HISPj7KHQ7.substring(0, 12));
                sb.append("GMT");
                sb.append(HISPj7KHQ7.substring(12, 15));
                sb.append(":");
                substring = HISPj7KHQ7.substring(15, 17);
            }
        } else if (HISPj7KHQ7.length() == 11) {
            sb = new StringBuilder();
            sb.append(HISPj7KHQ7.substring(0, 10));
            substring = "00GMT+00:00";
        } else {
            sb = new StringBuilder();
            sb.append(HISPj7KHQ7.substring(0, 12));
            substring = "GMT+00:00";
        }
        sb.append(substring);
        return sb.toString();
    }

    public final int hashCode() {
        return C3607eyd3OXAZgV.OooOoO(this.o0000OO0);
    }

    public final String toString() {
        return OooO00o.HISPj7KHQ7(this.o0000OO0);
    }
}
