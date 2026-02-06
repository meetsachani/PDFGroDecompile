package oOOO0O0O.o0Oo0OOo;

import android.text.Html;
import java.util.regex.Pattern;

/* renamed from: oOOO0O0O.o0Oo0OOo.OooO0O0  reason: case insensitive filesystem */
public abstract class C4591OooO0O0 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final Pattern NEWLINE_PATTERN = Pattern.compile("(&#13;)?&#10;");

    public static String HISPj7KHQ7(CharSequence charSequence) {
        return NEWLINE_PATTERN.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }
}
