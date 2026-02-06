package com.google.protobuf;

import com.google.protobuf.ByteString;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.protobuf.Oooo0oO  reason: case insensitive filesystem */
public final class C5714Oooo0oO implements Iterator {
    private final ArrayDeque<RopeByteString> breadCrumbs;
    private ByteString.LeafByteString next;

    public /* synthetic */ C5714Oooo0oO(ByteString byteString, C5713Oooo0o0 oooo0o0) {
        this(byteString);
    }

    private ByteString.LeafByteString getLeafByLeft(ByteString byteString) {
        while (byteString instanceof RopeByteString) {
            RopeByteString ropeByteString = (RopeByteString) byteString;
            this.breadCrumbs.push(ropeByteString);
            byteString = ropeByteString.left;
        }
        return (ByteString.LeafByteString) byteString;
    }

    private ByteString.LeafByteString getNextNonEmptyLeaf() {
        ByteString.LeafByteString leafByLeft;
        do {
            ArrayDeque<RopeByteString> arrayDeque = this.breadCrumbs;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                return null;
            }
            leafByLeft = getLeafByLeft(this.breadCrumbs.pop().right);
        } while (leafByLeft.isEmpty());
        return leafByLeft;
    }

    public boolean hasNext() {
        return this.next != null;
    }

    public void remove() {
        throw new UnsupportedOperationException();
    }

    private C5714Oooo0oO(ByteString byteString) {
        if (byteString instanceof RopeByteString) {
            RopeByteString ropeByteString = (RopeByteString) byteString;
            ArrayDeque<RopeByteString> arrayDeque = new ArrayDeque<>(ropeByteString.getTreeDepth());
            this.breadCrumbs = arrayDeque;
            arrayDeque.push(ropeByteString);
            this.next = getLeafByLeft(ropeByteString.left);
            return;
        }
        this.breadCrumbs = null;
        this.next = (ByteString.LeafByteString) byteString;
    }

    public ByteString.LeafByteString next() {
        ByteString.LeafByteString leafByteString = this.next;
        if (leafByteString != null) {
            this.next = getNextNonEmptyLeaf();
            return leafByteString;
        }
        throw new NoSuchElementException();
    }
}
