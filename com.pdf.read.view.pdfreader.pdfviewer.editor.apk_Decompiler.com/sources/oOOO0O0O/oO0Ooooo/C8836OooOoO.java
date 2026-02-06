package oOOO0O0O.oO0oooOo;

import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOOO0.C9185HISPj7KHQ7;
import org.bouncycastle.asn1.ASN1ParsingException;

/* renamed from: oOOO0O0O.oO0oooOo.OooOoO  reason: case insensitive filesystem */
public final class C8836OooOoO implements C8810DxDJysLV5r {
    private C8848Oooo0O0 _bitStream;
    private C8828OooOOo _parser;

    public C8836OooOoO(C8828OooOOo oooOOo) {
        this._parser = oooOOo;
    }

    public static C8837OooOoO0 eyd3OXAZgV(C8828OooOOo oooOOo) {
        C8848Oooo0O0 oooo0O0 = new C8848Oooo0O0(oooOOo);
        return new C8837OooOoO0(C9185HISPj7KHQ7.HISPj7KHQ7(oooo0O0), oooo0O0.eyd3OXAZgV());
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

    public final int Wja3o2vx62() {
        return this._bitStream.eyd3OXAZgV();
    }

    public final InputStream cWbN6pumKk() {
        C8848Oooo0O0 oooo0O0 = new C8848Oooo0O0(this._parser);
        this._bitStream = oooo0O0;
        return oooo0O0;
    }
}
