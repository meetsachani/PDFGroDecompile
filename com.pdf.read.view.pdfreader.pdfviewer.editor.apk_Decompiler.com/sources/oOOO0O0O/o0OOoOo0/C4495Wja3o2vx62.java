package oOOO0O0O.o0OOooO0;

import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedList;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0OOooO0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4495Wja3o2vx62 extends OutputStream {
    private static final int INITIAL_BLOCK_SIZE = 500;
    private static final int MAX_BLOCK_SIZE = 262144;
    public static final byte[] o0000OO0 = new byte[0];
    private final C4494HISPj7KHQ7 _bufferRecycler = null;
    private byte[] _currBlock = new byte[500];
    private int _currBlockPtr;
    private final LinkedList<byte[]> _pastBlocks = new LinkedList<>();
    private int _pastLen;

    public final void DxDJysLV5r(int i) {
        int i2 = this._currBlockPtr;
        byte[] bArr = this._currBlock;
        int i3 = i2 + 2;
        if (i3 < bArr.length) {
            int i4 = i2 + 1;
            this._currBlockPtr = i4;
            bArr[i2] = (byte) ((byte) ((byte) ((byte) ((byte) (i >> 16)))));
            this._currBlockPtr = i3;
            bArr[i4] = (byte) ((byte) ((byte) ((byte) ((byte) (i >> 8)))));
            this._currBlockPtr = i2 + 3;
            bArr[i3] = (byte) ((byte) ((byte) ((byte) ((byte) i))));
            return;
        }
        eyd3OXAZgV(i >> 16);
        eyd3OXAZgV(i >> 8);
        eyd3OXAZgV(i);
    }

    public final byte[] OooO0O0(int i) {
        this._currBlockPtr = i;
        return OooOoOO();
    }

    public final byte[] OooO0oo() {
        Wja3o2vx62();
        return this._currBlock;
    }

    public final byte[] OooOOO() {
        return this._currBlock;
    }

    public final int OooOOOo() {
        return this._currBlockPtr;
    }

    public final byte[] OooOOoo() {
        this._pastLen = 0;
        this._currBlockPtr = 0;
        if (!this._pastBlocks.isEmpty()) {
            this._pastBlocks.clear();
        }
        return this._currBlock;
    }

    public final void OooOo0o(int i) {
        this._currBlockPtr = i;
    }

    public final byte[] OooOoOO() {
        int i = this._pastLen + this._currBlockPtr;
        if (i == 0) {
            return o0000OO0;
        }
        byte[] bArr = new byte[i];
        Iterator<byte[]> it2 = this._pastBlocks.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            byte[] next = it2.next();
            int length = next.length;
            System.arraycopy(next, 0, bArr, i2, length);
            i2 += length;
        }
        System.arraycopy(this._currBlock, 0, bArr, i2, this._currBlockPtr);
        int i3 = i2 + this._currBlockPtr;
        if (i3 == i) {
            if (!this._pastBlocks.isEmpty()) {
                this._pastLen = 0;
                this._currBlockPtr = 0;
                if (!this._pastBlocks.isEmpty()) {
                    this._pastBlocks.clear();
                }
            }
            return bArr;
        }
        throw new RuntimeException(C8900eyd3OXAZgV.BsUTWEAMAI(i, i3, "Internal error: total len assumed to be ", ", copied ", " bytes").toString());
    }

    public final void OyIbF7L6XB(int i) {
        int i2 = this._currBlockPtr;
        byte[] bArr = this._currBlock;
        int i3 = i2 + 1;
        if (i3 < bArr.length) {
            this._currBlockPtr = i3;
            bArr[i2] = (byte) ((byte) ((byte) ((byte) ((byte) (i >> 8)))));
            this._currBlockPtr = i2 + 2;
            bArr[i3] = (byte) ((byte) ((byte) ((byte) ((byte) i))));
            return;
        }
        eyd3OXAZgV(i >> 8);
        eyd3OXAZgV(i);
    }

    public final void Wja3o2vx62() {
        int length = this._pastLen + this._currBlock.length;
        this._pastLen = length;
        int max = Math.max(length >> 1, 1000);
        if (max > 262144) {
            max = 262144;
        }
        this._pastBlocks.add(this._currBlock);
        this._currBlock = new byte[max];
        this._currBlockPtr = 0;
    }

    public final void close() {
    }

    public final void eyd3OXAZgV(int i) {
        if (this._currBlockPtr >= this._currBlock.length) {
            Wja3o2vx62();
        }
        byte[] bArr = this._currBlock;
        int i2 = this._currBlockPtr;
        this._currBlockPtr = i2 + 1;
        bArr[i2] = (byte) ((byte) ((byte) ((byte) ((byte) i))));
    }

    public final void flush() {
    }

    public final void write(int i) {
        eyd3OXAZgV(i);
    }

    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    public final void write(byte[] bArr, int i, int i2) {
        while (true) {
            int min = Math.min(this._currBlock.length - this._currBlockPtr, i2);
            if (min > 0) {
                System.arraycopy(bArr, i, this._currBlock, this._currBlockPtr, min);
                i += min;
                this._currBlockPtr += min;
                i2 -= min;
            }
            if (i2 > 0) {
                Wja3o2vx62();
            } else {
                return;
            }
        }
    }
}
