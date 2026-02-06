package oOOO0O0O.oO0oooOo;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import org.bouncycastle.asn1.ASN1ParsingException;

public final class o0OOO0o extends C8827OooOOOo {
    private byte[] encoded;

    public o0OOO0o(byte[] bArr) {
        if (bArr != null) {
            this.encoded = bArr;
            return;
        }
        throw new NullPointerException("'encoded' cannot be null");
    }

    public final C8825OooOOO0 OooO() {
        OooOo0O();
        return super.OooO();
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        byte[] bArr;
        synchronized (this) {
            bArr = this.encoded;
        }
        if (bArr != null) {
            oooOO0o.OooO00o(bArr, 48, z);
        } else {
            super.OooOO0().OooO0O0(oooOO0o, z);
        }
    }

    public final int OooO0o0(boolean z) {
        byte[] bArr;
        synchronized (this) {
            bArr = this.encoded;
        }
        return bArr != null ? C8823OooOO0o.DxDJysLV5r(bArr.length, z) : super.OooOO0().OooO0o0(z);
    }

    public final C8825OooOOO0 OooOO0() {
        OooOo0O();
        return super.OooOO0();
    }

    public final C8877cWbN6pumKk OooOOOO(int i) {
        OooOo0O();
        return this.o0000OO0[i];
    }

    public final Enumeration OooOOOo() {
        byte[] bArr;
        synchronized (this) {
            bArr = this.encoded;
        }
        return bArr != null ? new C8883o0ooOoO(bArr) : new C8826OooOOOO(this);
    }

    public final C8852Oooo0oO OooOOo() {
        return ((C8827OooOOOo) OooOO0()).OooOOo();
    }

    public final C8878eyd3OXAZgV OooOOo0() {
        return ((C8827OooOOOo) OooOO0()).OooOOo0();
    }

    public final C8829OooOOo0 OooOo0() {
        return ((C8827OooOOOo) OooOO0()).OooOo0();
    }

    public final C8821OooOO0 OooOo00() {
        return ((C8827OooOOOo) OooOO0()).OooOo00();
    }

    public final synchronized void OooOo0O() {
        if (this.encoded != null) {
            C8815OooO0OO oooO0OO = new C8815OooO0OO(this.encoded, 0);
            try {
                C8875SJowARcXwM OooOOOo = oooO0OO.OooOOOo();
                oooO0OO.close();
                this.o0000OO0 = OooOOOo.BsUTWEAMAI();
                this.encoded = null;
            } catch (IOException e) {
                throw new ASN1ParsingException("malformed ASN.1: " + e, e);
            }
        }
    }

    public final int hashCode() {
        OooOo0O();
        return super.hashCode();
    }

    public final Iterator iterator() {
        OooOo0O();
        return super.iterator();
    }

    public final int size() {
        OooOo0O();
        return this.o0000OO0.length;
    }
}
