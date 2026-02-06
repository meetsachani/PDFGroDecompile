package oOOO0O0O.oO0O0o0O;

import java.util.Locale;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class DxDJysLV5r {
    @NotNull
    private final String content;
    private final int hash;

    public DxDJysLV5r(String str) {
        C8255OooO0o0.OooOOO0(str, "content");
        this.content = str;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        this.hash = lowerCase.hashCode();
    }

    public final String HISPj7KHQ7() {
        return this.content;
    }

    public final boolean equals(Object obj) {
        String str;
        DxDJysLV5r dxDJysLV5r = obj instanceof DxDJysLV5r ? (DxDJysLV5r) obj : null;
        return (dxDJysLV5r == null || (str = dxDJysLV5r.content) == null || !str.equalsIgnoreCase(this.content)) ? false : true;
    }

    public final int hashCode() {
        return this.hash;
    }

    public final String toString() {
        return this.content;
    }
}
