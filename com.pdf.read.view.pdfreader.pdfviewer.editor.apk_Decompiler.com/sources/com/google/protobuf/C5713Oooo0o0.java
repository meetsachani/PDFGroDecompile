package com.google.protobuf;

import java.util.NoSuchElementException;
import oOOO0O0O.o0o00oo0.C6113OooO0Oo;
import oOOO0O0O.o0o00oo0.C6115OooO0oO;

/* renamed from: com.google.protobuf.Oooo0o0  reason: case insensitive filesystem */
public final class C5713Oooo0o0 extends C6113OooO0Oo {
    C6115OooO0oO current = nextPiece();
    final C5714Oooo0oO pieces;
    final /* synthetic */ RopeByteString this$0;

    public C5713Oooo0o0(RopeByteString ropeByteString) {
        this.this$0 = ropeByteString;
        this.pieces = new C5714Oooo0oO(ropeByteString, (C5713Oooo0o0) null);
    }

    private C6115OooO0oO nextPiece() {
        if (this.pieces.hasNext()) {
            return this.pieces.next().iterator();
        }
        return null;
    }

    public boolean hasNext() {
        return this.current != null;
    }

    public byte nextByte() {
        C6115OooO0oO oooO0oO = this.current;
        if (oooO0oO != null) {
            byte nextByte = oooO0oO.nextByte();
            if (!this.current.hasNext()) {
                this.current = nextPiece();
            }
            return nextByte;
        }
        throw new NoSuchElementException();
    }
}
