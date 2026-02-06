package oOOO0O0O.o0OO0O0;

import com.fasterxml.jackson.core.JsonEncoding;
import oOOO0O0O.o0OOooO0.C4494HISPj7KHQ7;

public final class Wja3o2vx62 {
    public byte[] BsUTWEAMAI;
    public final boolean DxDJysLV5r;
    public final C4494HISPj7KHQ7 HISPj7KHQ7;
    public final Object R7N8DF4OVS;
    public byte[] SJowARcXwM;
    public char[] Wja3o2vx62;
    public char[] cWbN6pumKk;
    public JsonEncoding eyd3OXAZgV;

    public Wja3o2vx62(C4494HISPj7KHQ7 hISPj7KHQ7, Object obj, boolean z) {
        this.HISPj7KHQ7 = hISPj7KHQ7;
        this.R7N8DF4OVS = obj;
        this.DxDJysLV5r = z;
    }

    public final void HISPj7KHQ7(byte[] bArr) {
        if (bArr != null) {
            byte[] bArr2 = this.BsUTWEAMAI;
            if (bArr == bArr2 || bArr.length > bArr2.length) {
                this.BsUTWEAMAI = null;
                this.HISPj7KHQ7.HISPj7KHQ7[0] = bArr;
                return;
            }
            throw new IllegalArgumentException("Trying to release buffer not owned by the context");
        }
    }
}
