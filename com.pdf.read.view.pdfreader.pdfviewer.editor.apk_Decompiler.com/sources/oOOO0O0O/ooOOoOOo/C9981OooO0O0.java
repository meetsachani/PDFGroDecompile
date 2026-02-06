package oOOO0O0O.ooOOoOOo;

import com.ping.comed.hash.Wja3o2vx62;
import java.nio.ByteBuffer;

/* renamed from: oOOO0O0O.ooOOoOOo.OooO0O0  reason: case insensitive filesystem */
public final class C9981OooO0O0 extends C9985Wja3o2vx62 {
    private static final int CHUNK_SIZE = 8;

    /* renamed from: b  reason: collision with root package name */
    private long f6926b = 0;
    private final int c;
    private final int d;
    private long finalM = 0;
    private long v0;
    private long v1;
    private long v2;
    private long v3;

    public C9981OooO0O0(int i, int i2, long j, long j2) {
        super(8);
        this.c = i;
        this.d = i2;
        this.v0 = 8317987319222330741L ^ j;
        this.v1 = 7237128888997146477L ^ j2;
        this.v2 = 7816392313619706465L ^ j;
        this.v3 = 8387220255154660723L ^ j2;
    }

    public final void o00Ooo(ByteBuffer byteBuffer) {
        this.f6926b += 8;
        long j = byteBuffer.getLong();
        this.v3 ^= j;
        o00ooo(this.c);
        this.v0 = j ^ this.v0;
    }

    public final void o00o0O(ByteBuffer byteBuffer) {
        this.f6926b += (long) byteBuffer.remaining();
        int i = 0;
        while (byteBuffer.hasRemaining()) {
            this.finalM ^= (((long) byteBuffer.get()) & 255) << i;
            i += 8;
        }
    }

    public final void o00ooo(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            long j = this.v0;
            long j2 = this.v1;
            this.v0 = j + j2;
            this.v2 += this.v3;
            this.v1 = Long.rotateLeft(j2, 13);
            long rotateLeft = Long.rotateLeft(this.v3, 16);
            long j3 = this.v1;
            long j4 = this.v0;
            this.v1 = j3 ^ j4;
            this.v3 = rotateLeft ^ this.v2;
            long rotateLeft2 = Long.rotateLeft(j4, 32);
            long j5 = this.v2;
            long j6 = this.v1;
            this.v2 = j5 + j6;
            this.v0 = rotateLeft2 + this.v3;
            this.v1 = Long.rotateLeft(j6, 17);
            long rotateLeft3 = Long.rotateLeft(this.v3, 21);
            long j7 = this.v1;
            long j8 = this.v2;
            this.v1 = j7 ^ j8;
            this.v3 = rotateLeft3 ^ this.v0;
            this.v2 = Long.rotateLeft(j8, 32);
        }
    }

    public final Wja3o2vx62 ooOO() {
        long j = this.finalM ^ (this.f6926b << 56);
        this.finalM = j;
        this.v3 ^= j;
        o00ooo(this.c);
        this.v0 = j ^ this.v0;
        this.v2 ^= 255;
        o00ooo(this.d);
        return Wja3o2vx62.fromLong(((this.v0 ^ this.v1) ^ this.v2) ^ this.v3);
    }
}
