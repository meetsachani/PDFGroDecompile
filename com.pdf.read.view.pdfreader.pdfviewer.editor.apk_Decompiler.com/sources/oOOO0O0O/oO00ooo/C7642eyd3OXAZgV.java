package oOOO0O0O.oO00ooo;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* renamed from: oOOO0O0O.oO00ooo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7642eyd3OXAZgV {
    /* access modifiers changed from: private */
    public final List<String> namesAndValues = new ArrayList(20);

    public final void Wja3o2vx62(String str, String str2) {
        if (!str.isEmpty()) {
            int length = str.length();
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                char charAt = str.charAt(i2);
                if (charAt <= 31 || charAt >= 127) {
                    throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header name: %s", new Object[]{Integer.valueOf(charAt), Integer.valueOf(i2), str}));
                }
            }
            if (str2 != null) {
                int length2 = str2.length();
                for (int i3 = 0; i3 < length2; i3++) {
                    char charAt2 = str2.charAt(i3);
                    if (charAt2 <= 31 || charAt2 >= 127) {
                        throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header value: %s", new Object[]{Integer.valueOf(charAt2), Integer.valueOf(i3), str2}));
                    }
                }
                while (i < this.namesAndValues.size()) {
                    if (str.equalsIgnoreCase(this.namesAndValues.get(i))) {
                        this.namesAndValues.remove(i);
                        this.namesAndValues.remove(i);
                        i -= 2;
                    }
                    i += 2;
                }
                this.namesAndValues.add(str);
                this.namesAndValues.add(str2.trim());
                return;
            }
            throw new IllegalArgumentException("value == null");
        }
        throw new IllegalArgumentException("name is empty");
    }
}
