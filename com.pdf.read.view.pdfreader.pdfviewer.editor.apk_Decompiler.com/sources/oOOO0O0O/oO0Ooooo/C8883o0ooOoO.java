package oOOO0O0O.oO0oooOo;

import java.io.IOException;
import java.util.Enumeration;
import java.util.NoSuchElementException;
import org.bouncycastle.asn1.ASN1ParsingException;

/* renamed from: oOOO0O0O.oO0oooOo.o0ooOoO  reason: case insensitive filesystem */
public final class C8883o0ooOoO implements Enumeration {
    private C8815OooO0OO aIn;
    private Object nextObj = HISPj7KHQ7();

    public C8883o0ooOoO(byte[] bArr) {
        this.aIn = new C8815OooO0OO(bArr, 0);
    }

    public final C8825OooOOO0 HISPj7KHQ7() {
        try {
            return this.aIn.OooO0oo();
        } catch (IOException e) {
            throw new ASN1ParsingException("malformed ASN.1: " + e, e);
        }
    }

    public final boolean hasMoreElements() {
        return this.nextObj != null;
    }

    public final Object nextElement() {
        Object obj = this.nextObj;
        if (obj != null) {
            this.nextObj = HISPj7KHQ7();
            return obj;
        }
        throw new NoSuchElementException();
    }
}
