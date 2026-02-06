package oOOO0O0O.oO0O0O;

import com.ironsource.dc;
import java.util.NoSuchElementException;
import java.util.Set;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0O0O.OooO0o0  reason: case insensitive filesystem */
public abstract class C7700OooO0o0 {
    @NotNull
    private static final Set<Character> HeaderFieldValueSeparators = C8179OooO0oO.o00000O0(new Character[]{'(', ')', '<', '>', '@', ',', ';', ':', '\\', '\"', '/', '[', ']', '?', Character.valueOf(dc.T), '{', '}', ' ', 9, 10, 13});

    public static final boolean HISPj7KHQ7(String str) {
        if (str.length() == 0) {
            return true;
        }
        if (str.length() >= 2) {
            if (str.length() == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            } else if (str.charAt(0) == '\"' && OooOO0.o00000oO(str) == '\"') {
                int i = 1;
                do {
                    int o00000OO = OooOO0.o00000OO(str, '\"', i, false, 4);
                    if (o00000OO == OooOO0.o00000(str)) {
                        break;
                    }
                    int i2 = 0;
                    for (int i3 = o00000OO - 1; str.charAt(i3) == '\\'; i3--) {
                        i2++;
                    }
                    if (i2 % 2 != 0) {
                        i = o00000OO + 1;
                    }
                } while (i < str.length());
                return false;
            }
        }
        int length = str.length();
        for (int i4 = 0; i4 < length; i4++) {
            if (HeaderFieldValueSeparators.contains(Character.valueOf(str.charAt(i4)))) {
                return true;
            }
        }
        return false;
    }
}
