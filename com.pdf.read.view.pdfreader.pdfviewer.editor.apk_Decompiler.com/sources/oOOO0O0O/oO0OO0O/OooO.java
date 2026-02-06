package oOOO0O0O.oO0OO0O;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class OooO {
    @NotNull
    private final String name;
    @NotNull
    private final List<String> parameters;

    public OooO(String str, ArrayList arrayList) {
        C8255OooO0o0.OooOOO0(str, "name");
        this.name = str;
        this.parameters = arrayList;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.name);
        sb.append(' ');
        if (this.parameters.isEmpty()) {
            str = "";
        } else {
            str = ", " + OooOO0.o0000O0O(this.parameters, ",", (String) null, (String) null, (Function1) null, 62);
        }
        sb.append(str);
        return sb.toString();
    }
}
