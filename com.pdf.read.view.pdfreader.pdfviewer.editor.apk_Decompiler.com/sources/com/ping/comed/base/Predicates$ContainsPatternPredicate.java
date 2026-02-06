package com.ping.comed.base;

import java.io.Serializable;
import java.util.Arrays;
import java.util.regex.Pattern;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO00OOO.OooO;
import oOOO0O0O.oO00OOO.OooOO0O;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

class Predicates$ContainsPatternPredicate implements OooOO0O, Serializable {
    private static final long serialVersionUID = 0;
    final Pattern pattern;

    public Predicates$ContainsPatternPredicate(Pattern pattern2) {
        pattern2.getClass();
        this.pattern = pattern2;
    }

    public boolean apply(CharSequence charSequence) {
        return this.pattern.matcher(charSequence).find();
    }

    public boolean equals(Object obj) {
        if (obj instanceof Predicates$ContainsPatternPredicate) {
            Predicates$ContainsPatternPredicate predicates$ContainsPatternPredicate = (Predicates$ContainsPatternPredicate) obj;
            return C9591OooOO0o.OooO0oo(this.pattern.pattern(), predicates$ContainsPatternPredicate.pattern.pattern()) && C9591OooOO0o.OooO0oo(Integer.valueOf(this.pattern.flags()), Integer.valueOf(predicates$ContainsPatternPredicate.pattern.flags()));
        }
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.pattern.pattern(), Integer.valueOf(this.pattern.flags())});
    }

    public String toString() {
        OooO OoooO00 = C9591OooOO0o.OoooO00(this.pattern);
        OoooO00.Wja3o2vx62("pattern", this.pattern.pattern());
        OoooO00.Wja3o2vx62("pattern.flags", String.valueOf(this.pattern.flags()));
        return OooOOO0.OooO00o("Predicates.contains(", OoooO00.toString(), ")");
    }
}
