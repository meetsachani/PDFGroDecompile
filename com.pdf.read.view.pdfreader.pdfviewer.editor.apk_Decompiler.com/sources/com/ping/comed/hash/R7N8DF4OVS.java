package com.ping.comed.hash;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import oOOO0O0O.ooOOoOOo.C9985Wja3o2vx62;

public final class R7N8DF4OVS extends C9985Wja3o2vx62 {
    private static final int CHUNK_SIZE = 4;
    private int h1;
    private int length = 0;

    public R7N8DF4OVS(int i) {
        super(4);
        this.h1 = i;
    }

    public final void o00Ooo(ByteBuffer byteBuffer) {
        this.h1 = Murmur3_32HashFunction.mixH1(this.h1, Murmur3_32HashFunction.mixK1(byteBuffer.getInt()));
        this.length += 4;
    }

    public final void o00o0O(ByteBuffer byteBuffer) {
        this.length = byteBuffer.remaining() + this.length;
        int i = 0;
        int i2 = 0;
        while (byteBuffer.hasRemaining()) {
            i ^= (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << i2;
            i2 += 8;
        }
        this.h1 ^= Murmur3_32HashFunction.mixK1(i);
    }

    public final Wja3o2vx62 ooOO() {
        return Murmur3_32HashFunction.fmix(this.h1, this.length);
    }
}
