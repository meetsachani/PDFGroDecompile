package com.ping.comed.hash;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.security.MessageDigest;
import oOOO0O0O.ooOOoOOo.C9979HISPj7KHQ7;

public final class BsUTWEAMAI extends C9979HISPj7KHQ7 {
    private final int bytes;
    private final MessageDigest digest;
    private boolean done;

    public BsUTWEAMAI(MessageDigest messageDigest, int i) {
        this.digest = messageDigest;
        this.bytes = i;
    }

    public final Wja3o2vx62 BsUTWEAMAI() {
        C6887OooO0oo.OooOOo(!this.done, "Cannot re-use a Hasher after calling hash() on it");
        this.done = true;
        return Wja3o2vx62.fromBytesNoCopy(this.bytes == this.digest.getDigestLength() ? this.digest.digest() : MessageDigestHashFunction.copyOf(this.digest.digest(), this.bytes));
    }

    public final void o00O0O(int i, int i2, byte[] bArr) {
        C6887OooO0oo.OooOOo(!this.done, "Cannot re-use a Hasher after calling hash() on it");
        this.digest.update(bArr, i, i2);
    }

    public final void o00Oo0(byte[] bArr) {
        C6887OooO0oo.OooOOo(!this.done, "Cannot re-use a Hasher after calling hash() on it");
        this.digest.update(bArr);
    }
}
