package oOOO0O0O.oO00OOO;

import java.io.IOException;
import java.util.Iterator;

/* renamed from: oOOO0O0O.oO00OOO.OooO0oO  reason: case insensitive filesystem */
public class C7290OooO0oO {
    /* access modifiers changed from: private */
    public final String separator;

    public C7290OooO0oO(String str) {
        str.getClass();
        this.separator = str;
    }

    public CharSequence DxDJysLV5r(Object obj) {
        obj.getClass();
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public final void Wja3o2vx62(StringBuilder sb, Iterator it2) {
        try {
            if (it2.hasNext()) {
                while (true) {
                    sb.append(DxDJysLV5r(it2.next()));
                    if (it2.hasNext()) {
                        sb.append(this.separator);
                    } else {
                        return;
                    }
                }
            }
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public final String eyd3OXAZgV(Iterable iterable) {
        Iterator it2 = iterable.iterator();
        StringBuilder sb = new StringBuilder();
        Wja3o2vx62(sb, it2);
        return sb.toString();
    }

    public C7290OooO0oO(C7290OooO0oO oooO0oO) {
        this.separator = oooO0oO.separator;
    }
}
