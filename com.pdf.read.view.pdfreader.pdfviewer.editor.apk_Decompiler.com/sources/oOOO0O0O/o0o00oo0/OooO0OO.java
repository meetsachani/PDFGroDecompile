package oOOO0O0O.o0o00oo0;

import com.google.protobuf.ByteString;
import java.util.Comparator;

public final class OooO0OO implements Comparator {
    public int compare(ByteString byteString, ByteString byteString2) {
        C6115OooO0oO it2 = byteString.iterator();
        C6115OooO0oO it3 = byteString2.iterator();
        while (it2.hasNext() && it3.hasNext()) {
            int compareTo = Integer.valueOf(ByteString.toInt(it2.nextByte())).compareTo(Integer.valueOf(ByteString.toInt(it3.nextByte())));
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return Integer.valueOf(byteString.size()).compareTo(Integer.valueOf(byteString2.size()));
    }
}
