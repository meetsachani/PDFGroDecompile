package oOOO0O0O.oO0oooOo;

import java.io.IOException;
import java.io.OutputStream;

/* renamed from: oOOO0O0O.oO0oooOo.OooOOO0  reason: case insensitive filesystem */
public abstract class C8825OooOOO0 extends C8817OooO0o {
    public static C8825OooOOO0 OooO0oo(byte[] bArr) {
        C8815OooO0OO oooO0OO = new C8815OooO0OO(bArr);
        try {
            C8825OooOOO0 OooO0oo = oooO0OO.OooO0oo();
            if (oooO0OO.available() == 0) {
                return OooO0oo;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException unused) {
            throw new IOException("cannot recognise object in stream");
        }
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        return this;
    }

    public C8825OooOOO0 OooO() {
        return this;
    }

    public abstract boolean OooO00o(C8825OooOOO0 oooOOO0);

    public abstract void OooO0O0(C8823OooOO0o oooOO0o, boolean z);

    public abstract boolean OooO0OO();

    public final void OooO0Oo(OutputStream outputStream) {
        OooO().OooO0O0(new C8823OooOO0o(outputStream), true);
    }

    public final boolean OooO0o(C8877cWbN6pumKk cwbn6pumkk) {
        return this == cwbn6pumkk || (cwbn6pumkk != null && OooO00o(cwbn6pumkk.BsUTWEAMAI()));
    }

    public abstract int OooO0o0(boolean z);

    public final boolean OooO0oO(C8825OooOOO0 oooOOO0) {
        return this == oooOOO0 || OooO00o(oooOOO0);
    }

    public C8825OooOOO0 OooOO0() {
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8877cWbN6pumKk) && OooO00o(((C8877cWbN6pumKk) obj).BsUTWEAMAI());
    }

    public abstract int hashCode();
}
