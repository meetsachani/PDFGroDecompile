package oOOO0O0O.o0O00o0o;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import oOOO0O0O.o0OoO00O.C4730R7N8DF4OVS;

/* renamed from: oOOO0O0O.o0O00o0o.OooOooo  reason: case insensitive filesystem */
public final class C3744OooOooo implements C4730R7N8DF4OVS {
    private final ByteBuffer buffer = ByteBuffer.allocate(8);

    public final void Wja3o2vx62(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Long l = (Long) obj;
        messageDigest.update(bArr);
        synchronized (this.buffer) {
            this.buffer.position(0);
            messageDigest.update(this.buffer.putLong(l.longValue()).array());
        }
    }
}
