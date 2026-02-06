package oOOO0O0O.o000oOoo;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;

/* renamed from: oOOO0O0O.o000oOoo.Oooo000  reason: case insensitive filesystem */
public final class C1706Oooo000 extends InputStream {
    private long currentAddress;
    private byte[] currentArray;
    private int currentArrayOffset;
    private ByteBuffer currentByteBuffer;
    private int currentByteBufferPos;
    private int currentIndex;
    private int dataSize = 0;
    private boolean hasArray;
    private Iterator<ByteBuffer> iterator;

    public C1706Oooo000(List list) {
        this.iterator = list.iterator();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ByteBuffer byteBuffer = (ByteBuffer) it2.next();
            this.dataSize++;
        }
        this.currentIndex = -1;
        if (!Wja3o2vx62()) {
            this.currentByteBuffer = C1703OooOooo.eyd3OXAZgV;
            this.currentIndex = 0;
            this.currentByteBufferPos = 0;
            this.currentAddress = 0;
        }
    }

    public final boolean Wja3o2vx62() {
        this.currentIndex++;
        if (!this.iterator.hasNext()) {
            return false;
        }
        ByteBuffer next = this.iterator.next();
        this.currentByteBuffer = next;
        this.currentByteBufferPos = next.position();
        if (this.currentByteBuffer.hasArray()) {
            this.hasArray = true;
            this.currentArray = this.currentByteBuffer.array();
            this.currentArrayOffset = this.currentByteBuffer.arrayOffset();
        } else {
            this.hasArray = false;
            this.currentAddress = C1745o00oO0O.Wja3o2vx62(this.currentByteBuffer);
            this.currentArray = null;
        }
        return true;
    }

    public final void eyd3OXAZgV(int i) {
        int i2 = this.currentByteBufferPos + i;
        this.currentByteBufferPos = i2;
        if (i2 == this.currentByteBuffer.limit()) {
            Wja3o2vx62();
        }
    }

    public final int read() {
        if (this.currentIndex == this.dataSize) {
            return -1;
        }
        if (this.hasArray) {
            byte b2 = this.currentArray[this.currentByteBufferPos + this.currentArrayOffset] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            eyd3OXAZgV(1);
            return b2;
        }
        byte OooO00o = C1745o00oO0O.OooO00o(((long) this.currentByteBufferPos) + this.currentAddress) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        eyd3OXAZgV(1);
        return OooO00o;
    }

    public final int read(byte[] bArr, int i, int i2) {
        if (this.currentIndex == this.dataSize) {
            return -1;
        }
        int limit = this.currentByteBuffer.limit();
        int i3 = this.currentByteBufferPos;
        int i4 = limit - i3;
        if (i2 > i4) {
            i2 = i4;
        }
        if (this.hasArray) {
            System.arraycopy(this.currentArray, i3 + this.currentArrayOffset, bArr, i, i2);
            eyd3OXAZgV(i2);
        } else {
            int position = this.currentByteBuffer.position();
            this.currentByteBuffer.position(this.currentByteBufferPos);
            this.currentByteBuffer.get(bArr, i, i2);
            this.currentByteBuffer.position(position);
            eyd3OXAZgV(i2);
        }
        return i2;
    }
}
