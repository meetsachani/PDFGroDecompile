package oOOO0O0O.o0O00o0o;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import oOOO0O0O.o0OoO00O.C4730R7N8DF4OVS;

public final class Oooo000 implements C4730R7N8DF4OVS {
    private final ByteBuffer buffer = ByteBuffer.allocate(4);

    public final void Wja3o2vx62(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Integer num = (Integer) obj;
        if (num != null) {
            messageDigest.update(bArr);
            synchronized (this.buffer) {
                this.buffer.position(0);
                messageDigest.update(this.buffer.putInt(num.intValue()).array());
            }
        }
    }
}
