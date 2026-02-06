package oOOO0O0O.oO0O0O;

import java.util.Locale;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;

public final class OooO0OO {
    private final boolean escapeValue = false;
    @NotNull
    private final String name;
    @NotNull
    private final String value;

    public OooO0OO(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(str2, "value");
        this.name = str;
        this.value = str2;
    }

    public final String HISPj7KHQ7() {
        return this.name;
    }

    public final String Wja3o2vx62() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof OooO0OO) {
            OooO0OO oooO0OO = (OooO0OO) obj;
            return C8337OooOOo0.o00Oo0(oooO0OO.name, this.name, true) && C8337OooOOo0.o00Oo0(oooO0OO.value, this.value, true);
        }
    }

    public final int hashCode() {
        String str = this.name;
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        int hashCode = lowerCase.hashCode();
        String lowerCase2 = this.value.toLowerCase(locale);
        C8255OooO0o0.OooOO0o(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase2.hashCode() + (hashCode * 31) + hashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HeaderValueParam(name=");
        sb.append(this.name);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(", escapeValue=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.escapeValue, ')');
    }
}
