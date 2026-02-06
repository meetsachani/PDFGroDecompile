package oOOO0O0O.o00o00o0;

import java.util.Objects;
import oOOO0O0O.OoooOoo.C0810OooO0o;

/* renamed from: oOOO0O0O.o00o00o0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2762eyd3OXAZgV {
    private final byte[] mArrayBuffer;
    private final C2751BsUTWEAMAI[] mPorts;
    private final String mString;
    private final int mType;

    public C2762eyd3OXAZgV(String str, C2751BsUTWEAMAI[] bsUTWEAMAIArr) {
        this.mString = str;
        this.mArrayBuffer = null;
        this.mPorts = bsUTWEAMAIArr;
        this.mType = 0;
    }

    public final String HISPj7KHQ7() {
        if (this.mType == 0) {
            return this.mString;
        }
        StringBuilder sb = new StringBuilder("Wrong data accessor type detected. ");
        int i = this.mType;
        throw new IllegalStateException(C0810OooO0o.OooOO0O(sb, i != 0 ? i != 1 ? "Unknown" : "ArrayBuffer" : "String", " expected, but got ", "String"));
    }

    public final C2751BsUTWEAMAI[] Wja3o2vx62() {
        return this.mPorts;
    }

    public C2762eyd3OXAZgV(byte[] bArr, C2751BsUTWEAMAI[] bsUTWEAMAIArr) {
        Objects.requireNonNull(bArr);
        this.mArrayBuffer = bArr;
        this.mString = null;
        this.mPorts = bsUTWEAMAIArr;
        this.mType = 1;
    }
}
