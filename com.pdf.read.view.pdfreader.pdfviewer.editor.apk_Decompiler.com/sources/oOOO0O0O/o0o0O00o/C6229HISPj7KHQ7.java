package oOOO0O0O.o0o0O00o;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0o0O00o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6229HISPj7KHQ7 {
    public static final C6229HISPj7KHQ7 BsUTWEAMAI = new C6229HISPj7KHQ7(285, 256, 0);
    public static final C6229HISPj7KHQ7 DxDJysLV5r = new C6229HISPj7KHQ7(19, 16, 1);
    public static final C6229HISPj7KHQ7 HISPj7KHQ7 = new C6229HISPj7KHQ7(4201, 4096, 1);
    public static final C6229HISPj7KHQ7 R7N8DF4OVS = new C6229HISPj7KHQ7(Sdk$SDKError.Reason.MRAID_ERROR_VALUE, 256, 1);
    public static final C6229HISPj7KHQ7 Wja3o2vx62 = new C6229HISPj7KHQ7(IronSourceError.ERROR_RV_LOAD_FAIL_DUE_TO_INIT, 1024, 1);
    public static final C6229HISPj7KHQ7 eyd3OXAZgV = new C6229HISPj7KHQ7(67, 64, 1);
    private final int[] expTable;
    private final int generatorBase;
    private final int[] logTable;
    private final C6230Wja3o2vx62 one;
    private final int primitive;
    private final int size;
    private final C6230Wja3o2vx62 zero;

    public C6229HISPj7KHQ7(int i, int i2, int i3) {
        this.primitive = i;
        this.size = i2;
        this.generatorBase = i3;
        this.expTable = new int[i2];
        this.logTable = new int[i2];
        int i4 = 1;
        for (int i5 = 0; i5 < i2; i5++) {
            this.expTable[i5] = i4;
            i4 <<= 1;
            if (i4 >= i2) {
                i4 = (i4 ^ i) & (i2 - 1);
            }
        }
        for (int i6 = 0; i6 < i2 - 1; i6++) {
            this.logTable[this.expTable[i6]] = i6;
        }
        this.zero = new C6230Wja3o2vx62(this, new int[]{0});
        this.one = new C6230Wja3o2vx62(this, new int[]{1});
    }

    public final int BsUTWEAMAI(int i) {
        if (i != 0) {
            return this.expTable[(this.size - this.logTable[i]) - 1];
        }
        throw new ArithmeticException();
    }

    public final C6230Wja3o2vx62 DxDJysLV5r() {
        return this.zero;
    }

    public final C6230Wja3o2vx62 HISPj7KHQ7(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.zero;
        } else {
            int[] iArr = new int[(i + 1)];
            iArr[0] = i2;
            return new C6230Wja3o2vx62(this, iArr);
        }
    }

    public final int R7N8DF4OVS(int i) {
        if (i != 0) {
            return this.logTable[i];
        }
        throw new IllegalArgumentException();
    }

    public final int Wja3o2vx62(int i) {
        return this.expTable[i];
    }

    public final int cWbN6pumKk(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.expTable;
        int[] iArr2 = this.logTable;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.size - 1)];
    }

    public final int eyd3OXAZgV() {
        return this.generatorBase;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GF(0x");
        sb.append(Integer.toHexString(this.primitive));
        sb.append(',');
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.size, ')');
    }
}
