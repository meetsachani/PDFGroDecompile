package oOOO0O0O.oO0oooOo;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Exception;
import org.bouncycastle.asn1.ASN1ParsingException;

/* renamed from: oOOO0O0O.oO0oooOo.Oooo0oo  reason: case insensitive filesystem */
public final class C8853Oooo0oo implements C8877cWbN6pumKk, C8882o0ooOO0 {
    private C8828OooOOo _parser;

    public C8853Oooo0oo(C8828OooOOo oooOOo) {
        this._parser = oooOOo;
    }

    public static C8852Oooo0oO eyd3OXAZgV(C8828OooOOo oooOOo) {
        try {
            return new C8852Oooo0oO(o0OoOo0.HISPj7KHQ7(oooOOo.BsUTWEAMAI()), 1);
        } catch (IllegalArgumentException e) {
            throw new ASN1Exception(e.getMessage(), e);
        }
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        try {
            return eyd3OXAZgV(this._parser);
        } catch (IOException e) {
            throw new ASN1ParsingException("unable to get DER object", e);
        } catch (IllegalArgumentException e2) {
            throw new ASN1ParsingException("unable to get DER object", e2);
        }
    }

    public final C8825OooOOO0 DxDJysLV5r() {
        return eyd3OXAZgV(this._parser);
    }
}
