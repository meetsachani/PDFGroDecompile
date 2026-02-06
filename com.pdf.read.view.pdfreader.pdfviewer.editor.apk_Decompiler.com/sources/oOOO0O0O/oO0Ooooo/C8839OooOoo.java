package oOOO0O0O.oO0oooOo;

import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOOO0.C9185HISPj7KHQ7;
import org.bouncycastle.asn1.ASN1ParsingException;

/* renamed from: oOOO0O0O.oO0oooOo.OooOoo  reason: case insensitive filesystem */
public final class C8839OooOoo implements C8822OooOO0O {
    private C8828OooOOo _parser;

    public C8839OooOoo(C8828OooOOo oooOOo) {
        this._parser = oooOOo;
    }

    public static C8840OooOoo0 eyd3OXAZgV(C8828OooOOo oooOOo) {
        return new C8840OooOoo0(C9185HISPj7KHQ7.HISPj7KHQ7(new C8849Oooo0OO(oooOOo)), (C8821OooOO0[]) null);
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        try {
            return eyd3OXAZgV(this._parser);
        } catch (IOException e) {
            throw new ASN1ParsingException(C2371HISPj7KHQ7.SJowARcXwM(e, new StringBuilder("IOException converting stream to byte array: ")), e);
        }
    }

    public final C8825OooOOO0 DxDJysLV5r() {
        return eyd3OXAZgV(this._parser);
    }

    public final InputStream HISPj7KHQ7() {
        return new C8849Oooo0OO(this._parser);
    }
}
