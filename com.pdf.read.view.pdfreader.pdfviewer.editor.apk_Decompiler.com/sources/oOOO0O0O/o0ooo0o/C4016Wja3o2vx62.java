package oOOO0O0O.o0OOO0O;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Marker;

/* renamed from: oOOO0O0O.o0OOO0O.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C4016Wja3o2vx62 {
    public static final Pattern HISPj7KHQ7 = Pattern.compile("bytes (\\d+)-(\\d+)/.*$");
    public static final Pattern Wja3o2vx62 = Pattern.compile("bytes .+/(\\d+)");

    public static int HISPj7KHQ7(String str, Pattern pattern, int i) {
        if (str == null) {
            return -1;
        }
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return -1;
        }
        String group = matcher.group(i);
        if (group.equals(Marker.ANY_MARKER)) {
            return -1;
        }
        try {
            return Integer.parseInt(group);
        } catch (Exception unused) {
            return -1;
        }
    }
}
