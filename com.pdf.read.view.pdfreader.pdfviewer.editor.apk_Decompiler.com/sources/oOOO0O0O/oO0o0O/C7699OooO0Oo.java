package oOOO0O0O.oO0O0O;

import com.ironsource.d9;
import com.ironsource.dc;
import java.util.List;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0O0O.OooO0Oo  reason: case insensitive filesystem */
public abstract class C7699OooO0Oo {
    @NotNull
    private final String content;
    @NotNull
    private final List<OooO0OO> parameters;

    public C7699OooO0Oo(String str, List list) {
        C8255OooO0o0.OooOOO0(str, "content");
        C8255OooO0o0.OooOOO0(list, "parameters");
        this.content = str;
        this.parameters = list;
    }

    public final String HISPj7KHQ7() {
        return this.content;
    }

    public final List Wja3o2vx62() {
        return this.parameters;
    }

    public final String eyd3OXAZgV() {
        int o00Oo0 = OooOO0O.o00Oo0(this.parameters);
        if (o00Oo0 < 0) {
            return null;
        }
        int i = 0;
        while (true) {
            OooO0OO oooO0OO = this.parameters.get(i);
            if (C8337OooOOo0.o00Oo0(oooO0OO.HISPj7KHQ7(), dc.M, true)) {
                return oooO0OO.Wja3o2vx62();
            }
            if (i == o00Oo0) {
                return null;
            }
            i++;
        }
    }

    public final String toString() {
        if (this.parameters.isEmpty()) {
            return this.content;
        }
        int length = this.content.length();
        int i = 0;
        int i2 = 0;
        for (OooO0OO oooO0OO : this.parameters) {
            i2 += oooO0OO.Wja3o2vx62().length() + oooO0OO.HISPj7KHQ7().length() + 3;
        }
        StringBuilder sb = new StringBuilder(length + i2);
        sb.append(this.content);
        int o00Oo0 = OooOO0O.o00Oo0(this.parameters);
        if (o00Oo0 >= 0) {
            while (true) {
                OooO0OO oooO0OO2 = this.parameters.get(i);
                sb.append("; ");
                sb.append(oooO0OO2.HISPj7KHQ7());
                sb.append(d9.i.f4696b);
                String Wja3o2vx62 = oooO0OO2.Wja3o2vx62();
                if (C7700OooO0o0.HISPj7KHQ7(Wja3o2vx62)) {
                    StringBuilder sb2 = new StringBuilder("\"");
                    int length2 = Wja3o2vx62.length();
                    for (int i3 = 0; i3 < length2; i3++) {
                        char charAt = Wja3o2vx62.charAt(i3);
                        if (charAt == '\\') {
                            sb2.append("\\\\");
                        } else if (charAt == 10) {
                            sb2.append("\\n");
                        } else if (charAt == 13) {
                            sb2.append("\\r");
                        } else if (charAt == 9) {
                            sb2.append("\\t");
                        } else if (charAt == '\"') {
                            sb2.append("\\\"");
                        } else {
                            sb2.append(charAt);
                        }
                    }
                    sb2.append("\"");
                    String sb3 = sb2.toString();
                    C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
                    sb.append(sb3);
                } else {
                    sb.append(Wja3o2vx62);
                }
                if (i == o00Oo0) {
                    break;
                }
                i++;
            }
        }
        String sb4 = sb.toString();
        C8255OooO0o0.OooOO0o(sb4, "{\n            val size =…   }.toString()\n        }");
        return sb4;
    }
}
