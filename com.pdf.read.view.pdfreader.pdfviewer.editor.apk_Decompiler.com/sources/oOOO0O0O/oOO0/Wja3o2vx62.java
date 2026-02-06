package oOOO0O0O.oOO0;

import java.io.IOException;
import java.io.OutputStream;
import java.security.Signature;
import java.security.SignatureException;

public final class Wja3o2vx62 extends OutputStream {
    private Signature sig;

    public Wja3o2vx62(Signature signature) {
        this.sig = signature;
    }

    public final void write(int i) {
        try {
            this.sig.update((byte) i);
        } catch (SignatureException e) {
            throw new IOException(e.getMessage());
        }
    }

    public final void write(byte[] bArr) {
        try {
            this.sig.update(bArr);
        } catch (SignatureException e) {
            throw new IOException(e.getMessage());
        }
    }

    public final void write(byte[] bArr, int i, int i2) {
        try {
            this.sig.update(bArr, i, i2);
        } catch (SignatureException e) {
            throw new IOException(e.getMessage());
        }
    }
}
