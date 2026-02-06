package oOOO0O0O.o0OOo0oO;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0oO.OooOOOo  reason: case insensitive filesystem */
public final class C4326OooOOOo {
    private static final Pattern GAPLESS_COMMENT_PATTERN = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    private static final String GAPLESS_DESCRIPTION = "iTunSMPB";
    private static final String GAPLESS_DOMAIN = "com.apple.iTunes";
    public int HISPj7KHQ7 = -1;
    public int Wja3o2vx62 = -1;

    public final boolean HISPj7KHQ7(String str) {
        Matcher matcher = GAPLESS_COMMENT_PATTERN.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String group = matcher.group(1);
            int i = C4650Oooo0o0.HISPj7KHQ7;
            int parseInt = Integer.parseInt(group, 16);
            int parseInt2 = Integer.parseInt(matcher.group(2), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.HISPj7KHQ7 = parseInt;
            this.Wja3o2vx62 = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final void Wja3o2vx62(Metadata metadata) {
        for (int i = 0; i < metadata.cWbN6pumKk(); i++) {
            Metadata.Entry R7N8DF4OVS = metadata.R7N8DF4OVS(i);
            if (R7N8DF4OVS instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) R7N8DF4OVS;
                if (GAPLESS_DESCRIPTION.equals(commentFrame.o0000OOO) && HISPj7KHQ7(commentFrame.o0000OOo)) {
                    return;
                }
            } else if (R7N8DF4OVS instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) R7N8DF4OVS;
                if (GAPLESS_DOMAIN.equals(internalFrame.o0000OO) && GAPLESS_DESCRIPTION.equals(internalFrame.o0000OOO) && HISPj7KHQ7(internalFrame.o0000OOo)) {
                    return;
                }
            } else {
                continue;
            }
        }
    }
}
