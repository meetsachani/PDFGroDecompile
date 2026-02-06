package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5365OooO0O0;
import oOOO0O0O.o0Ooo0oO.C5371OooO0oo;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;

class Predicates$ContainsPatternPredicate implements C5380OooOOo0, Serializable {
    private static final long serialVersionUID = 0;
    final C5365OooO0O0 pattern;

    public Predicates$ContainsPatternPredicate(C5365OooO0O0 oooO0O0) {
        oooO0O0.getClass();
        this.pattern = oooO0O0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Predicates$ContainsPatternPredicate)) {
            return false;
        }
        Predicates$ContainsPatternPredicate predicates$ContainsPatternPredicate = (Predicates$ContainsPatternPredicate) obj;
        return C4651Wja3o2vx62.OooOo00(this.pattern.pattern(), predicates$ContainsPatternPredicate.pattern.pattern()) && this.pattern.flags() == predicates$ContainsPatternPredicate.pattern.flags();
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.pattern.pattern(), Integer.valueOf(this.pattern.flags())});
    }

    public String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this.pattern);
        o000oOoO.eyd3OXAZgV(this.pattern.pattern(), "pattern");
        o000oOoO.HISPj7KHQ7(this.pattern.flags(), "pattern.flags");
        return OooOOO0.OooO00o("Predicates.contains(", o000oOoO.toString(), ")");
    }

    public boolean apply(CharSequence charSequence) {
        return ((C5371OooO0oo) this.pattern.matcher(charSequence)).HISPj7KHQ7.find();
    }
}
