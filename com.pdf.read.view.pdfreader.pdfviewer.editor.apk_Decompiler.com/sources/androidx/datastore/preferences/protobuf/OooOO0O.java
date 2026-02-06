package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.ByteString;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.InputStream;

public final class OooOO0O extends InputStream {
    private ByteString.LeafByteString currentPiece;
    private int currentPieceIndex = 0;
    private int currentPieceOffsetInRope = 0;
    private int currentPieceSize;
    private int mark;
    public final /* synthetic */ RopeByteString o0000OO0;
    private OooOO0 pieceIterator;

    public OooOO0O(RopeByteString ropeByteString) {
        this.o0000OO0 = ropeByteString;
        OooOO0 oooOO0 = new OooOO0(ropeByteString);
        this.pieceIterator = oooOO0;
        ByteString.LeafByteString HISPj7KHQ7 = oooOO0.next();
        this.currentPiece = HISPj7KHQ7;
        this.currentPieceSize = HISPj7KHQ7.size();
    }

    public final void Wja3o2vx62() {
        int i;
        if (this.currentPiece != null && this.currentPieceIndex == (i = this.currentPieceSize)) {
            this.currentPieceOffsetInRope += i;
            this.currentPieceIndex = 0;
            if (this.pieceIterator.hasNext()) {
                ByteString.LeafByteString HISPj7KHQ7 = this.pieceIterator.next();
                this.currentPiece = HISPj7KHQ7;
                this.currentPieceSize = HISPj7KHQ7.size();
                return;
            }
            this.currentPiece = null;
            this.currentPieceSize = 0;
        }
    }

    public final int available() {
        return this.o0000OO0.size() - (this.currentPieceOffsetInRope + this.currentPieceIndex);
    }

    public final int eyd3OXAZgV(byte[] bArr, int i, int i2) {
        int i3 = i2;
        while (i3 > 0) {
            Wja3o2vx62();
            if (this.currentPiece == null) {
                break;
            }
            int min = Math.min(this.currentPieceSize - this.currentPieceIndex, i3);
            if (bArr != null) {
                this.currentPiece.copyTo(bArr, this.currentPieceIndex, i, min);
                i += min;
            }
            this.currentPieceIndex += min;
            i3 -= min;
        }
        return i2 - i3;
    }

    public final void mark(int i) {
        this.mark = this.currentPieceOffsetInRope + this.currentPieceIndex;
    }

    public final boolean markSupported() {
        return true;
    }

    public final int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
            throw new IndexOutOfBoundsException();
        }
        int eyd3OXAZgV = eyd3OXAZgV(bArr, i, i2);
        if (eyd3OXAZgV != 0) {
            return eyd3OXAZgV;
        }
        if (i2 <= 0) {
            if (this.o0000OO0.size() - (this.currentPieceOffsetInRope + this.currentPieceIndex) == 0) {
                return -1;
            }
            return eyd3OXAZgV;
        }
        return -1;
    }

    public final synchronized void reset() {
        OooOO0 oooOO0 = new OooOO0(this.o0000OO0);
        this.pieceIterator = oooOO0;
        ByteString.LeafByteString HISPj7KHQ7 = oooOO0.next();
        this.currentPiece = HISPj7KHQ7;
        this.currentPieceSize = HISPj7KHQ7.size();
        this.currentPieceIndex = 0;
        this.currentPieceOffsetInRope = 0;
        eyd3OXAZgV((byte[]) null, 0, this.mark);
    }

    public final long skip(long j) {
        if (j >= 0) {
            if (j > 2147483647L) {
                j = 2147483647L;
            }
            return (long) eyd3OXAZgV((byte[]) null, 0, (int) j);
        }
        throw new IndexOutOfBoundsException();
    }

    public final int read() {
        Wja3o2vx62();
        ByteString.LeafByteString leafByteString = this.currentPiece;
        if (leafByteString == null) {
            return -1;
        }
        int i = this.currentPieceIndex;
        this.currentPieceIndex = i + 1;
        return leafByteString.byteAt(i) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }
}
