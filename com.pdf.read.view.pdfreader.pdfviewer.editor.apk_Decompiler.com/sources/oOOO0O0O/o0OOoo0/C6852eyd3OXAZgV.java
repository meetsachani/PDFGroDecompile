package oOOO0O0O.o0oooO0;

import com.itextpdf.xmp.XMPException;

/* renamed from: oOOO0O0O.o0oooO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C6852eyd3OXAZgV extends C6851Wja3o2vx62 {
    public final void HISPj7KHQ7(int i) {
        if ((i & 256) > 0 && (i & 512) > 0) {
            throw new XMPException("IsStruct and IsArray options are mutually exclusive", 103);
        } else if ((i & 2) > 0 && (i & 768) > 0) {
            throw new XMPException("Structs and arrays can't have \"value\" options", 103);
        }
    }

    public final void OooO00o(C6852eyd3OXAZgV eyd3oxazgv) {
        if (eyd3oxazgv != null) {
            SJowARcXwM(eyd3oxazgv.BsUTWEAMAI() | BsUTWEAMAI());
        }
    }

    public final void OooO0O0(boolean z) {
        cWbN6pumKk(256, z);
    }

    public final boolean OyIbF7L6XB() {
        return (BsUTWEAMAI() & 768) > 0;
    }

    public final int R7N8DF4OVS() {
        return -1073733646;
    }
}
