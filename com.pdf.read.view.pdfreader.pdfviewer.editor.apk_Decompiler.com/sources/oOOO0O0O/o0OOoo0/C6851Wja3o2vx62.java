package oOOO0O0O.o0oooO0;

import com.itextpdf.xmp.XMPException;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;

/* renamed from: oOOO0O0O.o0oooO0.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C6851Wja3o2vx62 {
    private Map optionNames = null;
    private int options = 0;

    public C6851Wja3o2vx62() {
    }

    public final int BsUTWEAMAI() {
        return this.options;
    }

    public final boolean DxDJysLV5r(int i) {
        return (i & this.options) != 0;
    }

    public void HISPj7KHQ7(int i) {
    }

    public abstract int R7N8DF4OVS();

    public final void SJowARcXwM(int i) {
        Wja3o2vx62(i);
        this.options = i;
    }

    public final void Wja3o2vx62(int i) {
        int i2 = (~R7N8DF4OVS()) & i;
        if (i2 == 0) {
            HISPj7KHQ7(i);
            return;
        }
        throw new XMPException("The option bit(s) 0x" + Integer.toHexString(i2) + " are invalid!", 103);
    }

    public final void cWbN6pumKk(int i, boolean z) {
        int i2;
        if (z) {
            i2 = i | this.options;
        } else {
            i2 = (~i) & this.options;
        }
        this.options = i2;
    }

    public final boolean equals(Object obj) {
        return this.options == ((C6851Wja3o2vx62) obj).options;
    }

    public final boolean eyd3OXAZgV() {
        return (this.options & 1073741824) != 0;
    }

    public final int hashCode() {
        return this.options;
    }

    public final String toString() {
        return C0810OooO0o.OyIbF7L6XB(this.options, new StringBuilder("0x"));
    }

    public C6851Wja3o2vx62(int i) {
        Wja3o2vx62(i);
        SJowARcXwM(i);
    }
}
