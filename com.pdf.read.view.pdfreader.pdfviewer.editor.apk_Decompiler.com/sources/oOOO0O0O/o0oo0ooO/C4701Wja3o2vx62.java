package oOOO0O0O.o0Oo0OoO;

import android.os.Bundle;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OOo0O.C4143OooO0O0;

/* renamed from: oOOO0O0O.o0Oo0OoO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4701Wja3o2vx62 implements C4143OooO0O0 {
    private static final int FIELD_COLOR_RANGE = 1;
    private static final int FIELD_COLOR_SPACE = 0;
    private static final int FIELD_COLOR_TRANSFER = 2;
    private static final int FIELD_HDR_STATIC_INFO = 3;
    private int hashCode;
    public final int o0000OO;
    public final int o0000OO0;
    public final int o0000OOO;
    public final byte[] o0000OOo;

    public C4701Wja3o2vx62(int i, int i2, int i3, byte[] bArr) {
        this.o0000OO0 = i;
        this.o0000OO = i2;
        this.o0000OOO = i3;
        this.o0000OOo = bArr;
    }

    public static int HISPj7KHQ7(int i) {
        if (i == 1) {
            return 1;
        }
        if (i != 9) {
            return (i == 4 || i == 5 || i == 6 || i == 7) ? 2 : -1;
        }
        return 6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4701Wja3o2vx62.class != obj.getClass()) {
            return false;
        }
        C4701Wja3o2vx62 wja3o2vx62 = (C4701Wja3o2vx62) obj;
        return this.o0000OO0 == wja3o2vx62.o0000OO0 && this.o0000OO == wja3o2vx62.o0000OO && this.o0000OOO == wja3o2vx62.o0000OOO && Arrays.equals(this.o0000OOo, wja3o2vx62.o0000OOo);
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = Arrays.hashCode(this.o0000OOo) + ((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.o0000OO0) * 31) + this.o0000OO) * 31) + this.o0000OOO) * 31);
        }
        return this.hashCode;
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Integer.toString(0, 36), this.o0000OO0);
        bundle.putInt(Integer.toString(1, 36), this.o0000OO);
        bundle.putInt(Integer.toString(2, 36), this.o0000OOO);
        bundle.putByteArray(Integer.toString(3, 36), this.o0000OOo);
        return bundle;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ColorInfo(");
        sb.append(this.o0000OO0);
        sb.append(", ");
        sb.append(this.o0000OO);
        sb.append(", ");
        sb.append(this.o0000OOO);
        sb.append(", ");
        return C2371HISPj7KHQ7.OooO0O0(")", sb, this.o0000OOo != null);
    }
}
