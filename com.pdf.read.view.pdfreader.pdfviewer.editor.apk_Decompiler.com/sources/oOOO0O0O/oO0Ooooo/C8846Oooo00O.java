package oOOO0O0O.oO0oooOo;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1ParsingException;

/* renamed from: oOOO0O0O.oO0oooOo.Oooo00O  reason: case insensitive filesystem */
public final class C8846Oooo00O implements C8877cWbN6pumKk, C8882o0ooOO0 {
    private C8828OooOOo _parser;

    public C8846Oooo00O(C8828OooOOo oooOOo) {
        this._parser = oooOOo;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        try {
            return new C8829OooOOo0(this._parser.BsUTWEAMAI(), false);
        } catch (IOException e) {
            throw new ASN1ParsingException(e.getMessage(), e);
        }
    }

    public final C8825OooOOO0 DxDJysLV5r() {
        return new C8829OooOOo0(this._parser.BsUTWEAMAI(), false);
    }
}
