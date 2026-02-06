package oOOO0O0O.o0Oooo0o;

import com.google.common.hash.Wja3o2vx62;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o0Oooo0o.OooO0o0  reason: case insensitive filesystem */
public final class C5454OooO0o0 extends C5447HISPj7KHQ7 {
    private final int bytes;
    private final MessageDigest digest;
    private boolean done;

    public C5454OooO0o0(MessageDigest messageDigest, int i) {
        this.digest = messageDigest;
        this.bytes = i;
    }

    public final Wja3o2vx62 BsUTWEAMAI() {
        C5505OooOOO0.OoooOoO(!this.done, "Cannot re-use a Hasher after calling hash() on it");
        this.done = true;
        return this.bytes == this.digest.getDigestLength() ? Wja3o2vx62.fromBytesNoCopy(this.digest.digest()) : Wja3o2vx62.fromBytesNoCopy(Arrays.copyOf(this.digest.digest(), this.bytes));
    }

    public final void Oooo(byte b2) {
        C5505OooOOO0.OoooOoO(!this.done, "Cannot re-use a Hasher after calling hash() on it");
        this.digest.update(b2);
    }

    public final void OoooO0(int i, int i2, byte[] bArr) {
        C5505OooOOO0.OoooOoO(!this.done, "Cannot re-use a Hasher after calling hash() on it");
        this.digest.update(bArr, i, i2);
    }

    public final void OoooO0O(ByteBuffer byteBuffer) {
        C5505OooOOO0.OoooOoO(!this.done, "Cannot re-use a Hasher after calling hash() on it");
        this.digest.update(byteBuffer);
    }
}
