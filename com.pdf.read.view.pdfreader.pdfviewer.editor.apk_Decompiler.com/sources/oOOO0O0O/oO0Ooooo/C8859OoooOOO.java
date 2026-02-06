package oOOO0O0O.oO0oooOo;

import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.bouncycastle.asn1.ASN1ParsingException;

/* renamed from: oOOO0O0O.oO0oooOo.OoooOOO  reason: case insensitive filesystem */
public final class C8859OoooOOO implements C8822OooOO0O {
    private o00oO0O stream;

    public C8859OoooOOO(o00oO0O o00oo0o) {
        this.stream = o00oo0o;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        try {
            return DxDJysLV5r();
        } catch (IOException e) {
            throw new ASN1ParsingException(C2371HISPj7KHQ7.SJowARcXwM(e, new StringBuilder("IOException converting stream to byte array: ")), e);
        }
    }

    public final C8825OooOOO0 DxDJysLV5r() {
        return new C8821OooOO0(this.stream.OooO0O0());
    }

    public final InputStream HISPj7KHQ7() {
        return this.stream;
    }
}
