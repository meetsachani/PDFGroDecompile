package oOOO0O0O.o0Ooo0oO;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;

/* renamed from: oOOO0O0O.o0Ooo0oO.OooOO0  reason: case insensitive filesystem */
public class C5372OooOO0 {
    private final String separator;

    public C5372OooOO0(String str) {
        str.getClass();
        this.separator = str;
    }

    public static C5372OooOO0 eyd3OXAZgV(char c) {
        return new C5372OooOO0(String.valueOf(c));
    }

    public CharSequence DxDJysLV5r(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public final void HISPj7KHQ7(StringBuilder sb, Iterator it2) {
        try {
            if (it2.hasNext()) {
                sb.append(DxDJysLV5r(it2.next()));
                while (it2.hasNext()) {
                    sb.append(this.separator);
                    sb.append(DxDJysLV5r(it2.next()));
                }
            }
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public final String Wja3o2vx62(Iterable iterable) {
        Iterator it2 = iterable.iterator();
        StringBuilder sb = new StringBuilder();
        HISPj7KHQ7(sb, it2);
        return sb.toString();
    }

    public C5372OooOO0(C5372OooOO0 oooOO0) {
        this.separator = oooOO0.separator;
    }
}
