package oOOO0O0O.oO0O0O;

import com.ironsource.ko;
import java.util.List;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class OooOOO0 {
    @NotNull
    private static final List<OooOOO0> DefaultMethods;
    @NotNull
    private static final OooOOO0 Delete;
    /* access modifiers changed from: private */
    @NotNull
    public static final OooOOO0 Get;
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    @NotNull
    public static final OooOOO0 Head;
    @NotNull
    private static final OooOOO0 Options;
    @NotNull
    private static final OooOOO0 Patch;
    /* access modifiers changed from: private */
    @NotNull
    public static final OooOOO0 Post;
    @NotNull
    private static final OooOOO0 Put;
    @NotNull
    private final String value;

    static {
        OooOOO0 oooOOO0 = new OooOOO0(ko.a);
        Get = oooOOO0;
        OooOOO0 oooOOO02 = new OooOOO0(ko.f4878b);
        Post = oooOOO02;
        OooOOO0 oooOOO03 = new OooOOO0("PUT");
        Put = oooOOO03;
        OooOOO0 oooOOO04 = new OooOOO0("PATCH");
        Patch = oooOOO04;
        OooOOO0 oooOOO05 = new OooOOO0("DELETE");
        Delete = oooOOO05;
        OooOOO0 oooOOO06 = new OooOOO0("HEAD");
        Head = oooOOO06;
        OooOOO0 oooOOO07 = new OooOOO0("OPTIONS");
        Options = oooOOO07;
        DefaultMethods = OooOO0O.o00Ooo(oooOOO0, oooOOO02, oooOOO03, oooOOO04, oooOOO05, oooOOO06, oooOOO07);
    }

    public OooOOO0(String str) {
        this.value = str;
    }

    public final String DxDJysLV5r() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OooOOO0) && C8255OooO0o0.OooO0o(this.value, ((OooOOO0) obj).value);
    }

    public final int hashCode() {
        return this.value.hashCode();
    }

    public final String toString() {
        return oOOO0O0O.o000ooo0.OooOOO0.OooO0OO(new StringBuilder("HttpMethod(value="), this.value, ')');
    }
}
