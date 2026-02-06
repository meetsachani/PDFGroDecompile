package oOOO0O0O.o0ooO0OO;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: oOOO0O0O.o0ooO0OO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6758Wja3o2vx62 {
    private final Pattern regex;

    public C6758Wja3o2vx62(String[] strArr) {
        StringBuilder sb = new StringBuilder(100);
        for (String append : strArr) {
            sb.append("(");
            sb.append(append);
            sb.append(")|");
        }
        sb.setLength(sb.length() - 1);
        this.regex = Pattern.compile(sb.toString());
    }

    public final String[] HISPj7KHQ7(String str) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = this.regex.matcher(str);
        int i = 0;
        while (matcher.find()) {
            String substring = str.substring(i, matcher.start());
            if (substring.length() > 0) {
                arrayList.add(substring);
            }
            arrayList.add(matcher.group());
            i = matcher.end();
        }
        String substring2 = str.substring(i, str.length());
        if (substring2.length() > 0) {
            arrayList.add(substring2);
        }
        return (String[]) arrayList.toArray(new String[0]);
    }
}
