package oOOO0O0O.oO00ooo0;

import io.grpc.okhttp.internal.framed.ErrorCode;
import java.util.List;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oOo000oo.C9747HISPj7KHQ7;
import oOOO0O0O.oOo000oo.C9748OooO0Oo;
import oOOO0O0O.oOo000oo.C9750OyIbF7L6XB;

/* renamed from: oOOO0O0O.oO00ooo0.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C7643BsUTWEAMAI implements C9747HISPj7KHQ7 {
    private final C9747HISPj7KHQ7 delegate;

    public C7643BsUTWEAMAI(C9750OyIbF7L6XB oyIbF7L6XB) {
        this.delegate = oyIbF7L6XB;
    }

    public void OooOOOO(C9748OooO0Oo oooO0Oo) {
        this.delegate.OooOOOO(oooO0Oo);
    }

    public final void OooOoo(int i, List list, boolean z) {
        this.delegate.OooOoo(i, list, z);
    }

    public final void Oooo0oo(C9748OooO0Oo oooO0Oo) {
        this.delegate.Oooo0oo(oooO0Oo);
    }

    public final void Ooooooo(ErrorCode errorCode, byte[] bArr) {
        this.delegate.Ooooooo(errorCode, bArr);
    }

    public final void close() {
        this.delegate.close();
    }

    public final void connectionPreface() {
        this.delegate.connectionPreface();
    }

    public final void data(boolean z, int i, C8803OyIbF7L6XB oyIbF7L6XB, int i2) {
        this.delegate.data(z, i, oyIbF7L6XB, i2);
    }

    public final void flush() {
        this.delegate.flush();
    }

    public final int maxDataLength() {
        return this.delegate.maxDataLength();
    }

    public void o0000oo(int i, ErrorCode errorCode) {
        this.delegate.o0000oo(i, errorCode);
    }

    public void ping(boolean z, int i, int i2) {
        this.delegate.ping(z, i, i2);
    }

    public final void windowUpdate(int i, long j) {
        this.delegate.windowUpdate(i, j);
    }
}
