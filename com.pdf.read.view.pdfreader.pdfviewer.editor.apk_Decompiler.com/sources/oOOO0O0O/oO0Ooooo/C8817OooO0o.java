package oOOO0O0O.oO0oooOo;

import java.io.ByteArrayOutputStream;
import oOOO0O0O.oOOO00oO.C9191DxDJysLV5r;

/* renamed from: oOOO0O0O.oO0oooOo.OooO0o  reason: case insensitive filesystem */
public abstract class C8817OooO0o implements C8877cWbN6pumKk, C9191DxDJysLV5r {
    public abstract C8825OooOOO0 BsUTWEAMAI();

    public final byte[] SJowARcXwM() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BsUTWEAMAI().OooO0Oo(byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8877cWbN6pumKk)) {
            return false;
        }
        return BsUTWEAMAI().OooO0oO(((C8877cWbN6pumKk) obj).BsUTWEAMAI());
    }

    public byte[] getEncoded() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C8825OooOOO0 BsUTWEAMAI = BsUTWEAMAI();
        BsUTWEAMAI.getClass();
        BsUTWEAMAI.OooO0O0(new C8823OooOO0o(byteArrayOutputStream), true);
        return byteArrayOutputStream.toByteArray();
    }

    public String getName() {
        return toString();
    }

    public int hashCode() {
        return BsUTWEAMAI().hashCode();
    }
}
