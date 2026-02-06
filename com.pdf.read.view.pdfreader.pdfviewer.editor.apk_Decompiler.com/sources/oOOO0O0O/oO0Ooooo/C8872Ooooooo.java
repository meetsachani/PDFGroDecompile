package oOOO0O0O.oO0oooOo;

import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.bouncycastle.asn1.ASN1ParsingException;

/* renamed from: oOOO0O0O.oO0oooOo.Ooooooo  reason: case insensitive filesystem */
public final class C8872Ooooooo implements C8810DxDJysLV5r {
    private int padBits = 0;
    private final o00oO0O stream;

    public C8872Ooooooo(o00oO0O o00oo0o) {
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
        return C8878eyd3OXAZgV.OooOO0O(this.stream.OooO0O0());
    }

    public final int Wja3o2vx62() {
        return this.padBits;
    }

    public final InputStream cWbN6pumKk() {
        int DxDJysLV5r = this.stream.DxDJysLV5r();
        if (DxDJysLV5r >= 1) {
            int read = this.stream.read();
            this.padBits = read;
            if (read > 0) {
                if (DxDJysLV5r < 2) {
                    throw new IllegalStateException("zero length data with non-zero pad bits");
                } else if (read > 7) {
                    throw new IllegalStateException("pad bits cannot be greater than 7 or less than 0");
                }
            }
            return this.stream;
        }
        throw new IllegalStateException("content octets cannot be empty");
    }
}
