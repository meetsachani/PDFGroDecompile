package oOOO0O0O.oO00ooOo;

import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class o0OOO0o extends o0ooOOo {
    private final o0Oo0oo marshaller;

    public o0OOO0o(String str, boolean z, o0Oo0oo o0oo0oo) {
        super(o0oo0oo, str, z);
        C5505OooOOO0.OoooO00(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        this.marshaller = o0oo0oo;
    }

    public final byte[] DxDJysLV5r(Object obj) {
        byte[] HISPj7KHQ7 = this.marshaller.HISPj7KHQ7(obj);
        C5505OooOOO0.OoooO0O(HISPj7KHQ7, "null marshaller.toAsciiString()");
        return HISPj7KHQ7;
    }

    public final Object eyd3OXAZgV(byte[] bArr) {
        return this.marshaller.OooO0o0(bArr);
    }
}
