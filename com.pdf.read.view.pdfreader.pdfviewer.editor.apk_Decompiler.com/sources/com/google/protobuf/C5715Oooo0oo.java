package com.google.protobuf;

import com.google.protobuf.ByteString;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.google.protobuf.Oooo0oo  reason: case insensitive filesystem */
public final class C5715Oooo0oo extends InputStream {
    private ByteString.LeafByteString currentPiece;
    private int currentPieceIndex;
    private int currentPieceOffsetInRope;
    private int currentPieceSize;
    private int mark;
    private C5714Oooo0oO pieceIterator;
    final /* synthetic */ RopeByteString this$0;

    public C5715Oooo0oo(RopeByteString ropeByteString) {
        this.this$0 = ropeByteString;
        initialize();
    }

    private void advanceIfCurrentPieceFullyRead() {
        int i;
        if (this.currentPiece != null && this.currentPieceIndex == (i = this.currentPieceSize)) {
            this.currentPieceOffsetInRope += i;
            this.currentPieceIndex = 0;
            if (this.pieceIterator.hasNext()) {
                ByteString.LeafByteString next = this.pieceIterator.next();
                this.currentPiece = next;
                this.currentPieceSize = next.size();
                return;
            }
            this.currentPiece = null;
            this.currentPieceSize = 0;
        }
    }

    private int availableInternal() {
        return this.this$0.size() - (this.currentPieceOffsetInRope + this.currentPieceIndex);
    }

    private void initialize() {
        C5714Oooo0oO oooo0oO = new C5714Oooo0oO(this.this$0, (C5713Oooo0o0) null);
        this.pieceIterator = oooo0oO;
        ByteString.LeafByteString next = oooo0oO.next();
        this.currentPiece = next;
        this.currentPieceSize = next.size();
        this.currentPieceIndex = 0;
        this.currentPieceOffsetInRope = 0;
    }

    private int readSkipInternal(byte[] bArr, int i, int i2) {
        int i3 = i2;
        while (i3 > 0) {
            advanceIfCurrentPieceFullyRead();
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

    public int available() throws IOException {
        return availableInternal();
    }

    public void mark(int i) {
        this.mark = this.currentPieceOffsetInRope + this.currentPieceIndex;
    }

    public boolean markSupported() {
        return true;
    }

    public int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
            throw new IndexOutOfBoundsException();
        }
        int readSkipInternal = readSkipInternal(bArr, i, i2);
        if (readSkipInternal != 0) {
            return readSkipInternal;
        }
        if (i2 > 0 || availableInternal() == 0) {
            return -1;
        }
        return readSkipInternal;
    }

    public synchronized void reset() {
        initialize();
        readSkipInternal((byte[]) null, 0, this.mark);
    }

    public long skip(long j) {
        if (j >= 0) {
            if (j > 2147483647L) {
                j = 2147483647L;
            }
            return (long) readSkipInternal((byte[]) null, 0, (int) j);
        }
        throw new IndexOutOfBoundsException();
    }

    public int read() throws IOException {
        advanceIfCurrentPieceFullyRead();
        ByteString.LeafByteString leafByteString = this.currentPiece;
        if (leafByteString == null) {
            return -1;
        }
        int i = this.currentPieceIndex;
        this.currentPieceIndex = i + 1;
        return leafByteString.byteAt(i) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }
}
