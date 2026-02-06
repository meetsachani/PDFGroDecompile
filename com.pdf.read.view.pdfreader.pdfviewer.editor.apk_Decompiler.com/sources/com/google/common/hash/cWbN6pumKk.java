package com.google.common.hash;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.o0Oooo0o.C5455OooO0oO;
import oOOO0O0O.o0Oooo0o.C5461cWbN6pumKk;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class cWbN6pumKk extends C8253OooO0Oo {
    private long buffer;
    private int h1;
    private boolean isDone = false;
    private int length = 0;
    private int shift;

    public cWbN6pumKk(int i) {
        this.h1 = i;
    }

    public final Wja3o2vx62 BsUTWEAMAI() {
        C5505OooOOO0.OoooOo0(!this.isDone);
        this.isDone = true;
        int access$000 = this.h1 ^ Murmur3_32HashFunction.mixK1((int) this.buffer);
        this.h1 = access$000;
        return Murmur3_32HashFunction.fmix(access$000, this.length);
    }

    public final C5461cWbN6pumKk DxDJysLV5r(int i, int i2, byte[] bArr) {
        C5505OooOOO0.OoooOO0(i, i + i2, bArr.length);
        int i3 = 0;
        while (true) {
            int i4 = i3 + 4;
            if (i4 > i2) {
                break;
            }
            Oooo(4, (long) Murmur3_32HashFunction.getIntLittleEndian(bArr, i3 + i));
            i3 = i4;
        }
        while (i3 < i2) {
            Oooo(1, (long) (bArr[i + i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
            i3++;
        }
        return this;
    }

    /* renamed from: HISPj7KHQ7  reason: collision with other method in class */
    public final C5461cWbN6pumKk m261HISPj7KHQ7(int i) {
        Oooo(4, (long) i);
        return this;
    }

    public final C5461cWbN6pumKk OooOooo(char c) {
        Oooo(2, (long) c);
        return this;
    }

    public final void Oooo(int i, long j) {
        long j2 = this.buffer;
        int i2 = this.shift;
        long j3 = ((j & 4294967295L) << i2) | j2;
        this.buffer = j3;
        int i3 = (i * 8) + i2;
        this.shift = i3;
        this.length += i;
        if (i3 >= 32) {
            this.h1 = Murmur3_32HashFunction.mixH1(this.h1, Murmur3_32HashFunction.mixK1((int) j3));
            this.buffer >>>= 32;
            this.shift -= 32;
        }
    }

    /* renamed from: SJowARcXwM */
    public final C5461cWbN6pumKk R7N8DF4OVS(CharSequence charSequence, Charset charset) {
        if (!C5391OyIbF7L6XB.eyd3OXAZgV.equals(charset)) {
            return super.R7N8DF4OVS(charSequence, charset);
        }
        int length2 = charSequence.length();
        int i = 0;
        while (true) {
            int i2 = i + 4;
            if (i2 > length2) {
                break;
            }
            char charAt = charSequence.charAt(i);
            char charAt2 = charSequence.charAt(i + 1);
            char charAt3 = charSequence.charAt(i + 2);
            char charAt4 = charSequence.charAt(i + 3);
            if (charAt >= 128 || charAt2 >= 128 || charAt3 >= 128 || charAt4 >= 128) {
                break;
            }
            Oooo(4, (long) ((charAt2 << 8) | charAt | (charAt3 << 16) | (charAt4 << 24)));
            i = i2;
        }
        while (i < length2) {
            char charAt5 = charSequence.charAt(i);
            if (charAt5 < 128) {
                Oooo(1, (long) charAt5);
            } else if (charAt5 < 2048) {
                Oooo(2, Murmur3_32HashFunction.charToTwoUtf8Bytes(charAt5));
            } else if (charAt5 < 55296 || charAt5 > 57343) {
                Oooo(3, Murmur3_32HashFunction.charToThreeUtf8Bytes(charAt5));
            } else {
                int codePointAt = Character.codePointAt(charSequence, i);
                if (codePointAt == charAt5) {
                    eyd3OXAZgV(charSequence.subSequence(i, length2).toString().getBytes(charset));
                    return this;
                }
                i++;
                Oooo(4, Murmur3_32HashFunction.codePointToFourUtf8Bytes(codePointAt));
            }
            i++;
        }
        return this;
    }

    public final C5461cWbN6pumKk cWbN6pumKk(ByteBuffer byteBuffer) {
        ByteOrder order = byteBuffer.order();
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        while (byteBuffer.remaining() >= 4) {
            HISPj7KHQ7(byteBuffer.getInt());
        }
        while (byteBuffer.hasRemaining()) {
            Oooo(1, (long) (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        }
        byteBuffer.order(order);
        return this;
    }

    public final C5455OooO0oO HISPj7KHQ7(int i) {
        Oooo(4, (long) i);
        return this;
    }

    public final C5461cWbN6pumKk Wja3o2vx62(long j) {
        Oooo(4, (long) ((int) j));
        Oooo(4, j >>> 32);
        return this;
    }
}
