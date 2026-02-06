package oOOO0O0O.o000oOoo;

import androidx.datastore.preferences.protobuf.ByteString;
import java.util.Comparator;

/* renamed from: oOOO0O0O.o000oOoo.OooO0O0  reason: case insensitive filesystem */
public final class C1675OooO0O0 implements Comparator {
    public final int compare(Object obj, Object obj2) {
        ByteString byteString = (ByteString) obj;
        ByteString byteString2 = (ByteString) obj2;
        C1678OooO0o it2 = byteString.iterator();
        C1678OooO0o it3 = byteString2.iterator();
        while (it2.hasNext() && it3.hasNext()) {
            int compareTo = Integer.valueOf(ByteString.toInt(it2.nextByte())).compareTo(Integer.valueOf(ByteString.toInt(it3.nextByte())));
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return Integer.valueOf(byteString.size()).compareTo(Integer.valueOf(byteString2.size()));
    }
}
