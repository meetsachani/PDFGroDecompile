package oOOO0O0O.oO0oooOo;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.d9;
import java.io.IOException;
import java.util.Iterator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOOO00oO.C9192HISPj7KHQ7;
import okhttp3.HttpUrl;

/* renamed from: oOOO0O0O.oO0oooOo.OooOOo0  reason: case insensitive filesystem */
public abstract class C8829OooOOo0 extends C8825OooOOO0 implements Iterable {
    public static final C8876Wja3o2vx62 o0000OOO = new C8876Wja3o2vx62(C8829OooOOo0.class, 18);
    public final boolean o0000OO;
    public final C8877cWbN6pumKk[] o0000OO0;

    public C8829OooOOo0() {
        this.o0000OO0 = C8875SJowARcXwM.HISPj7KHQ7;
        this.o0000OO = true;
    }

    public static byte[] OooOO0O(C8877cWbN6pumKk cwbn6pumkk) {
        try {
            return cwbn6pumkk.BsUTWEAMAI().SJowARcXwM();
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
    }

    public static C8829OooOOo0 OooOO0o(Object obj) {
        if (obj == null || (obj instanceof C8829OooOOo0)) {
            return (C8829OooOOo0) obj;
        }
        if (obj instanceof C8877cWbN6pumKk) {
            C8825OooOOO0 BsUTWEAMAI = ((C8877cWbN6pumKk) obj).BsUTWEAMAI();
            if (BsUTWEAMAI instanceof C8829OooOOo0) {
                return (C8829OooOOo0) BsUTWEAMAI;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (C8829OooOOo0) o0000OOO.OooO0Oo((byte[]) obj);
            } catch (IOException e) {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.SJowARcXwM(e, new StringBuilder("failed to construct set from byte[]: ")));
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: ".concat(obj.getClass().getName()));
    }

    public static void OooOOO(C8877cWbN6pumKk[] cwbn6pumkkArr) {
        int i;
        int length = cwbn6pumkkArr.length;
        if (length >= 2) {
            C8877cWbN6pumKk cwbn6pumkk = cwbn6pumkkArr[0];
            C8877cWbN6pumKk cwbn6pumkk2 = cwbn6pumkkArr[1];
            byte[] OooOO0O = OooOO0O(cwbn6pumkk);
            byte[] OooOO0O2 = OooOO0O(cwbn6pumkk2);
            if (OooOOO0(OooOO0O2, OooOO0O)) {
                C8877cWbN6pumKk cwbn6pumkk3 = cwbn6pumkk2;
                cwbn6pumkk2 = cwbn6pumkk;
                cwbn6pumkk = cwbn6pumkk3;
                byte[] bArr = OooOO0O2;
                OooOO0O2 = OooOO0O;
                OooOO0O = bArr;
            }
            for (int i2 = 2; i2 < length; i2++) {
                C8877cWbN6pumKk cwbn6pumkk4 = cwbn6pumkkArr[i2];
                byte[] OooOO0O3 = OooOO0O(cwbn6pumkk4);
                if (OooOOO0(OooOO0O2, OooOO0O3)) {
                    cwbn6pumkkArr[i2 - 2] = cwbn6pumkk;
                    cwbn6pumkk = cwbn6pumkk2;
                    OooOO0O = OooOO0O2;
                    cwbn6pumkk2 = cwbn6pumkk4;
                    OooOO0O2 = OooOO0O3;
                } else if (OooOOO0(OooOO0O, OooOO0O3)) {
                    cwbn6pumkkArr[i2 - 2] = cwbn6pumkk;
                    cwbn6pumkk = cwbn6pumkk4;
                    OooOO0O = OooOO0O3;
                } else {
                    int i3 = i2 - 1;
                    while (true) {
                        i = i3 - 1;
                        if (i <= 0) {
                            break;
                        }
                        C8877cWbN6pumKk cwbn6pumkk5 = cwbn6pumkkArr[i3 - 2];
                        if (OooOOO0(OooOO0O(cwbn6pumkk5), OooOO0O3)) {
                            break;
                        }
                        cwbn6pumkkArr[i] = cwbn6pumkk5;
                        i3 = i;
                    }
                    cwbn6pumkkArr[i] = cwbn6pumkk4;
                }
            }
            cwbn6pumkkArr[length - 2] = cwbn6pumkk;
            cwbn6pumkkArr[length - 1] = cwbn6pumkk2;
        }
    }

    public static boolean OooOOO0(byte[] bArr, byte[] bArr2) {
        byte b2 = bArr[0] & -33;
        byte b3 = bArr2[0] & -33;
        if (b2 != b3) {
            return b2 < b3;
        }
        int min = Math.min(bArr.length, bArr2.length) - 1;
        for (int i = 1; i < min; i++) {
            byte b4 = bArr[i];
            byte b5 = bArr2[i];
            if (b4 != b5) {
                return (b4 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) < (b5 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            }
        }
        return (bArr[min] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) <= (bArr2[min] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    public C8825OooOOO0 OooO() {
        boolean z = this.o0000OO;
        C8877cWbN6pumKk[] cwbn6pumkkArr = this.o0000OO0;
        if (!z) {
            cwbn6pumkkArr = (C8877cWbN6pumKk[]) cwbn6pumkkArr.clone();
            OooOOO(cwbn6pumkkArr);
        }
        return new C8863OoooOoo(cwbn6pumkkArr);
    }

    public final boolean OooO00o(C8825OooOOO0 oooOOO0) {
        if (!(oooOOO0 instanceof C8829OooOOo0)) {
            return false;
        }
        C8829OooOOo0 oooOOo0 = (C8829OooOOo0) oooOOO0;
        int length = this.o0000OO0.length;
        if (oooOOo0.o0000OO0.length != length) {
            return false;
        }
        C8863OoooOoo ooooOoo = (C8863OoooOoo) OooO();
        C8863OoooOoo ooooOoo2 = (C8863OoooOoo) oooOOo0.OooO();
        for (int i = 0; i < length; i++) {
            C8825OooOOO0 BsUTWEAMAI = ooooOoo.o0000OO0[i].BsUTWEAMAI();
            C8825OooOOO0 BsUTWEAMAI2 = ooooOoo2.o0000OO0[i].BsUTWEAMAI();
            if (BsUTWEAMAI != BsUTWEAMAI2 && !BsUTWEAMAI.OooO00o(BsUTWEAMAI2)) {
                return false;
            }
        }
        return true;
    }

    public final boolean OooO0OO() {
        return true;
    }

    public C8825OooOOO0 OooOO0() {
        return new o00Ooo(this.o0000OO, this.o0000OO0);
    }

    public final int hashCode() {
        C8877cWbN6pumKk[] cwbn6pumkkArr = this.o0000OO0;
        int length = cwbn6pumkkArr.length;
        int i = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i;
            }
            i += cwbn6pumkkArr[length].BsUTWEAMAI().hashCode();
        }
    }

    public final Iterator iterator() {
        C8877cWbN6pumKk[] cwbn6pumkkArr = this.o0000OO0;
        return new C9192HISPj7KHQ7(cwbn6pumkkArr.length < 1 ? C8875SJowARcXwM.HISPj7KHQ7 : (C8877cWbN6pumKk[]) cwbn6pumkkArr.clone());
    }

    public final String toString() {
        C8877cWbN6pumKk[] cwbn6pumkkArr = this.o0000OO0;
        int length = cwbn6pumkkArr.length;
        if (length == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuffer stringBuffer = new StringBuffer(d9.i.d);
        int i = 0;
        while (true) {
            stringBuffer.append(cwbn6pumkkArr[i]);
            i++;
            if (i >= length) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    public C8829OooOOo0(C8875SJowARcXwM sJowARcXwM, boolean z) {
        C8877cWbN6pumKk[] cwbn6pumkkArr;
        if (sJowARcXwM != null) {
            if (!z || sJowARcXwM.DxDJysLV5r() < 2) {
                cwbn6pumkkArr = sJowARcXwM.BsUTWEAMAI();
            } else {
                cwbn6pumkkArr = sJowARcXwM.Wja3o2vx62();
                OooOOO(cwbn6pumkkArr);
            }
            this.o0000OO0 = cwbn6pumkkArr;
            this.o0000OO = z || cwbn6pumkkArr.length < 2;
            return;
        }
        throw new NullPointerException("'elementVector' cannot be null");
    }

    public C8829OooOOo0(boolean z, C8877cWbN6pumKk[] cwbn6pumkkArr) {
        this.o0000OO0 = cwbn6pumkkArr;
        this.o0000OO = z || cwbn6pumkkArr.length < 2;
    }
}
