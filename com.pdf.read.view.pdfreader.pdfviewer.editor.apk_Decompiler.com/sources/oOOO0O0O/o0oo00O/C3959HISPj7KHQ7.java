package oOOO0O0O.o0OO00o;

import com.fasterxml.jackson.core.JsonGenerator$Feature;
import oOOO0O0O.o0OO0O0O.DxDJysLV5r;
import oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0OO00o.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C3959HISPj7KHQ7 extends C4741eyd3OXAZgV {
    public boolean o0000OO;
    public int o0000OOO;
    public DxDJysLV5r o0000OOo;

    static {
        JsonGenerator$Feature.WRITE_NUMBERS_AS_STRINGS.getMask();
        JsonGenerator$Feature.ESCAPE_NON_ASCII.getMask();
        JsonGenerator$Feature.STRICT_DUPLICATE_DETECTION.getMask();
    }

    public final boolean OoooO00(JsonGenerator$Feature jsonGenerator$Feature) {
        return (jsonGenerator$Feature.getMask() & this.o0000OOO) != 0;
    }
}
