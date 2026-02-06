package oOOO0O0O.oO0oOo00;

import java.util.List;
import java.util.regex.Matcher;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooO0o implements OooO0OO {
    @Nullable
    private List<String> groupValues_;
    @NotNull
    private final OooO0O0 groups = new C8331OooO0o0(this);
    @NotNull
    private final CharSequence input;
    @NotNull
    private final Matcher matcher;

    public OooO0o(Matcher matcher2, CharSequence charSequence) {
        C8255OooO0o0.OooOOO0(charSequence, "input");
        this.matcher = matcher2;
        this.input = charSequence;
    }

    public static final Matcher HISPj7KHQ7(OooO0o oooO0o) {
        return oooO0o.matcher;
    }

    public final String BsUTWEAMAI() {
        String group = this.matcher.group();
        C8255OooO0o0.OooOO0o(group, "group(...)");
        return group;
    }

    public final C8302SJowARcXwM DxDJysLV5r() {
        Matcher matcher2 = this.matcher;
        return C6676OooO0o.o0000oo(matcher2.start(), matcher2.end());
    }

    public final OooO0o R7N8DF4OVS() {
        int end = this.matcher.end() + (this.matcher.end() == this.matcher.start() ? 1 : 0);
        if (end > this.input.length()) {
            return null;
        }
        Matcher matcher2 = this.matcher.pattern().matcher(this.input);
        C8255OooO0o0.OooOO0o(matcher2, "matcher(...)");
        CharSequence charSequence = this.input;
        if (!matcher2.find(end)) {
            return null;
        }
        return new OooO0o(matcher2, charSequence);
    }

    public final List Wja3o2vx62() {
        if (this.groupValues_ == null) {
            this.groupValues_ = new C8330OooO0Oo(this);
        }
        List<String> list = this.groupValues_;
        C8255OooO0o0.OooOO0(list);
        return list;
    }

    public final OooO0O0 eyd3OXAZgV() {
        return this.groups;
    }
}
