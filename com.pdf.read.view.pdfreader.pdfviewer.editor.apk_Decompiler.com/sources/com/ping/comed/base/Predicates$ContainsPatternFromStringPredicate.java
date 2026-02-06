package com.ping.comed.base;

import java.util.regex.Pattern;

class Predicates$ContainsPatternFromStringPredicate extends Predicates$ContainsPatternPredicate {
    private static final long serialVersionUID = 0;

    public Predicates$ContainsPatternFromStringPredicate(String str) {
        super(Pattern.compile(str));
    }

    public String toString() {
        return "Predicates.containsPattern(" + this.pattern.pattern() + ")";
    }
}
