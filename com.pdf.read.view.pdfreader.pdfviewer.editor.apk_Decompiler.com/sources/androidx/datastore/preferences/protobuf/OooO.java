package androidx.datastore.preferences.protobuf;

import java.util.ArrayDeque;
import java.util.Arrays;

public final class OooO {
    private final ArrayDeque<ByteString> prefixesStack = new ArrayDeque<>();

    public static ByteString HISPj7KHQ7(OooO oooO, ByteString byteString, ByteString byteString2) {
        oooO.Wja3o2vx62(byteString);
        oooO.Wja3o2vx62(byteString2);
        ByteString pop = oooO.prefixesStack.pop();
        while (!oooO.prefixesStack.isEmpty()) {
            pop = new RopeByteString(oooO.prefixesStack.pop(), pop, (C0356OooO0oo) null);
        }
        return pop;
    }

    public final void Wja3o2vx62(ByteString byteString) {
        if (byteString.isBalanced()) {
            int binarySearch = Arrays.binarySearch(RopeByteString.minLengthByDepth, byteString.size());
            if (binarySearch < 0) {
                binarySearch = (-(binarySearch + 1)) - 1;
            }
            int minLength = RopeByteString.minLength(binarySearch + 1);
            if (this.prefixesStack.isEmpty() || this.prefixesStack.peek().size() >= minLength) {
                this.prefixesStack.push(byteString);
                return;
            }
            int minLength2 = RopeByteString.minLength(binarySearch);
            ByteString pop = this.prefixesStack.pop();
            while (!this.prefixesStack.isEmpty() && this.prefixesStack.peek().size() < minLength2) {
                pop = new RopeByteString(this.prefixesStack.pop(), pop, (C0356OooO0oo) null);
            }
            RopeByteString ropeByteString = new RopeByteString(pop, byteString, (C0356OooO0oo) null);
            while (!this.prefixesStack.isEmpty()) {
                int binarySearch2 = Arrays.binarySearch(RopeByteString.minLengthByDepth, ropeByteString.size());
                if (binarySearch2 < 0) {
                    binarySearch2 = (-(binarySearch2 + 1)) - 1;
                }
                if (this.prefixesStack.peek().size() >= RopeByteString.minLength(binarySearch2 + 1)) {
                    break;
                }
                ropeByteString = new RopeByteString(this.prefixesStack.pop(), ropeByteString, (C0356OooO0oo) null);
            }
            this.prefixesStack.push(ropeByteString);
        } else if (byteString instanceof RopeByteString) {
            RopeByteString ropeByteString2 = (RopeByteString) byteString;
            Wja3o2vx62(ropeByteString2.left);
            Wja3o2vx62(ropeByteString2.right);
        } else {
            throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + byteString.getClass());
        }
    }
}
