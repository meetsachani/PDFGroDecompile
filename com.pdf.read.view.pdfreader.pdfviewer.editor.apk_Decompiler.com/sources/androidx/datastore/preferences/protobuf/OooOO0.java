package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.ByteString;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class OooOO0 implements Iterator {
    private final ArrayDeque<RopeByteString> breadCrumbs;
    private ByteString.LeafByteString next;

    public OooOO0(ByteString byteString) {
        if (byteString instanceof RopeByteString) {
            RopeByteString ropeByteString = (RopeByteString) byteString;
            ArrayDeque<RopeByteString> arrayDeque = new ArrayDeque<>(ropeByteString.getTreeDepth());
            this.breadCrumbs = arrayDeque;
            arrayDeque.push(ropeByteString);
            ByteString access$400 = ropeByteString.left;
            while (access$400 instanceof RopeByteString) {
                RopeByteString ropeByteString2 = (RopeByteString) access$400;
                this.breadCrumbs.push(ropeByteString2);
                access$400 = ropeByteString2.left;
            }
            this.next = (ByteString.LeafByteString) access$400;
            return;
        }
        this.breadCrumbs = null;
        this.next = (ByteString.LeafByteString) byteString;
    }

    /* renamed from: HISPj7KHQ7 */
    public final ByteString.LeafByteString next() {
        ByteString.LeafByteString leafByteString;
        ByteString.LeafByteString leafByteString2 = this.next;
        if (leafByteString2 != null) {
            while (true) {
                ArrayDeque<RopeByteString> arrayDeque = this.breadCrumbs;
                if (arrayDeque != null && !arrayDeque.isEmpty()) {
                    ByteString access$500 = this.breadCrumbs.pop().right;
                    while (access$500 instanceof RopeByteString) {
                        RopeByteString ropeByteString = (RopeByteString) access$500;
                        this.breadCrumbs.push(ropeByteString);
                        access$500 = ropeByteString.left;
                    }
                    leafByteString = (ByteString.LeafByteString) access$500;
                    if (!leafByteString.isEmpty()) {
                        break;
                    }
                } else {
                    leafByteString = null;
                }
            }
            leafByteString = null;
            this.next = leafByteString;
            return leafByteString2;
        }
        throw new NoSuchElementException();
    }

    public final boolean hasNext() {
        return this.next != null;
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
