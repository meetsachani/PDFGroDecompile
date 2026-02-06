package oOOO0O0O.oOo000oo;

import io.grpc.okhttp.internal.framed.ErrorCode;
import java.io.Closeable;
import java.util.List;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;

/* renamed from: oOOO0O0O.oOo000oo.HISPj7KHQ7  reason: case insensitive filesystem */
public interface C9747HISPj7KHQ7 extends Closeable {
    void OooOOOO(C9748OooO0Oo oooO0Oo);

    void OooOoo(int i, List list, boolean z);

    void Oooo0oo(C9748OooO0Oo oooO0Oo);

    void Ooooooo(ErrorCode errorCode, byte[] bArr);

    void connectionPreface();

    void data(boolean z, int i, C8803OyIbF7L6XB oyIbF7L6XB, int i2);

    void flush();

    int maxDataLength();

    void o0000oo(int i, ErrorCode errorCode);

    void ping(boolean z, int i, int i2);

    void windowUpdate(int i, long j);
}
