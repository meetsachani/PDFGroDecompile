package oOOO0O0O.oO00OOO;

import com.ironsource.d9;
import java.util.Iterator;
import java.util.Map;

public final class OooO0o {
    private final C7290OooO0oO joiner;
    private final String keyValueSeparator = d9.i.f4696b;

    public OooO0o(C7289OooO0o0 oooO0o0) {
        this.joiner = oooO0o0;
    }

    public final void HISPj7KHQ7(StringBuilder sb, Iterator it2) {
        if (it2.hasNext()) {
            while (true) {
                Map.Entry entry = (Map.Entry) it2.next();
                sb.append(this.joiner.DxDJysLV5r(entry.getKey()));
                sb.append(this.keyValueSeparator);
                sb.append(this.joiner.DxDJysLV5r(entry.getValue()));
                if (it2.hasNext()) {
                    sb.append(this.joiner.separator);
                } else {
                    return;
                }
            }
        }
    }
}
