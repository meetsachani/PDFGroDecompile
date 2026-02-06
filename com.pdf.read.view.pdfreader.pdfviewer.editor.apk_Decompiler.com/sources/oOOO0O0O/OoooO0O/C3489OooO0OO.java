package oOOO0O0O.oOooo0o;

import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.EmptyList;
import kotlin.text.Regex;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oOooo0o.OooO0OO  reason: case insensitive filesystem */
public final class C3489OooO0OO implements Comparable {
    private String subType;
    private String type;

    public C3489OooO0OO(String str) {
        List list;
        C8255OooO0o0.OooOOO0(str, "mimeType");
        List<String> split = new Regex(RemoteSettings.FORWARD_SLASH_STRING).split(str, 0);
        if (!split.isEmpty()) {
            ListIterator<String> listIterator = split.listIterator(split.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        list = OooOO0.o0000o(split, listIterator.nextIndex() + 1);
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        list = EmptyList.INSTANCE;
        this.type = (String) list.get(0);
        this.subType = (String) list.get(1);
    }

    /* renamed from: HISPj7KHQ7 */
    public final int compareTo(C3489OooO0OO oooO0OO) {
        C8255OooO0o0.OooOOO0(oooO0OO, "other");
        int i = C8255OooO0o0.OooO0o(this.type, oooO0OO.type) ? 2 : 0;
        return C8255OooO0o0.OooO0o(this.subType, oooO0OO.subType) ? i + 1 : i;
    }

    public final String Wja3o2vx62() {
        return this.subType;
    }

    public final String eyd3OXAZgV() {
        return this.type;
    }
}
