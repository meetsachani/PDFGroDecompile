package com.google.protobuf;

import java.util.ArrayDeque;
import java.util.Arrays;

/* renamed from: com.google.protobuf.Oooo0o  reason: case insensitive filesystem */
public final class C5712Oooo0o {
    private final ArrayDeque<ByteString> prefixesStack;

    private C5712Oooo0o() {
        this.prefixesStack = new ArrayDeque<>();
    }

    /* access modifiers changed from: private */
    public ByteString balance(ByteString byteString, ByteString byteString2) {
        doBalance(byteString);
        doBalance(byteString2);
        ByteString pop = this.prefixesStack.pop();
        while (!this.prefixesStack.isEmpty()) {
            pop = new RopeByteString(this.prefixesStack.pop(), pop, (C5713Oooo0o0) null);
        }
        return pop;
    }

    private void doBalance(ByteString byteString) {
        if (byteString.isBalanced()) {
            insert(byteString);
        } else if (byteString instanceof RopeByteString) {
            RopeByteString ropeByteString = (RopeByteString) byteString;
            doBalance(ropeByteString.left);
            doBalance(ropeByteString.right);
        } else {
            throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + byteString.getClass());
        }
    }

    private int getDepthBinForLength(int i) {
        int binarySearch = Arrays.binarySearch(RopeByteString.minLengthByDepth, i);
        return binarySearch < 0 ? (-(binarySearch + 1)) - 1 : binarySearch;
    }

    private void insert(ByteString byteString) {
        int depthBinForLength = getDepthBinForLength(byteString.size());
        int minLength = RopeByteString.minLength(depthBinForLength + 1);
        if (this.prefixesStack.isEmpty() || this.prefixesStack.peek().size() >= minLength) {
            this.prefixesStack.push(byteString);
            return;
        }
        int minLength2 = RopeByteString.minLength(depthBinForLength);
        ByteString pop = this.prefixesStack.pop();
        while (!this.prefixesStack.isEmpty() && this.prefixesStack.peek().size() < minLength2) {
            pop = new RopeByteString(this.prefixesStack.pop(), pop, (C5713Oooo0o0) null);
        }
        RopeByteString ropeByteString = new RopeByteString(pop, byteString, (C5713Oooo0o0) null);
        while (!this.prefixesStack.isEmpty() && this.prefixesStack.peek().size() < RopeByteString.minLength(getDepthBinForLength(ropeByteString.size()) + 1)) {
            ropeByteString = new RopeByteString(this.prefixesStack.pop(), ropeByteString, (C5713Oooo0o0) null);
        }
        this.prefixesStack.push(ropeByteString);
    }

    public /* synthetic */ C5712Oooo0o(C5713Oooo0o0 oooo0o0) {
        this();
    }
}
