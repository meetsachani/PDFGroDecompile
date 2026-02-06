package oOOO0O0O.oO00ooOo;

import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class o00oO0O extends o0ooOOo {
    private final C7627o0ooOO0 marshaller;

    public o00oO0O(String str, C7627o0ooOO0 o0oooo0) {
        super(o0oooo0, str, false);
        C5505OooOOO0.OoooO00(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        C5505OooOOO0.OoooO0O(o0oooo0, "marshaller");
        this.marshaller = o0oooo0;
    }

    public final byte[] DxDJysLV5r(Object obj) {
        String HISPj7KHQ7 = this.marshaller.HISPj7KHQ7(obj);
        C5505OooOOO0.OoooO0O(HISPj7KHQ7, "null marshaller.toAsciiString()");
        return HISPj7KHQ7.getBytes(C5391OyIbF7L6XB.HISPj7KHQ7);
    }

    public final Object eyd3OXAZgV(byte[] bArr) {
        return this.marshaller.OyIbF7L6XB(new String(bArr, C5391OyIbF7L6XB.HISPj7KHQ7));
    }
}
