package oOOO0O0O.o0O00Ooo;

import oOOO0O0O.o0O0OO0.DxDJysLV5r;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0O00Ooo.OooO0o  reason: case insensitive filesystem */
public final class C3663OooO0o implements C3681OooOooO {
    private static final String BASE64_TAG = ";base64";
    private static final String DATA_SCHEME_IMAGE = "data:image";
    private final C3661OooO0OO dataDecoder;

    public C3663OooO0o(C3661OooO0OO oooO0OO) {
        this.dataDecoder = oooO0OO;
    }

    public final boolean HISPj7KHQ7(Object obj) {
        return obj.toString().startsWith(DATA_SCHEME_IMAGE);
    }

    public final C3679OooOoo Wja3o2vx62(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        return new C3679OooOoo(new DxDJysLV5r(obj), new C3662OooO0Oo(obj.toString(), this.dataDecoder));
    }
}
