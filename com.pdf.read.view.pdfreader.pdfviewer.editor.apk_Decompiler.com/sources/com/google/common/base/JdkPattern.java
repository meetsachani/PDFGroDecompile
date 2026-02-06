package com.google.common.base;

import java.io.Serializable;
import java.util.regex.Pattern;
import oOOO0O0O.o0Ooo0oO.C5364OooO00o;
import oOOO0O0O.o0Ooo0oO.C5365OooO0O0;
import oOOO0O0O.o0Ooo0oO.C5371OooO0oo;

final class JdkPattern extends C5365OooO0O0 implements Serializable {
    private static final long serialVersionUID = 0;
    private final Pattern pattern;

    public JdkPattern(Pattern pattern2) {
        pattern2.getClass();
        this.pattern = pattern2;
    }

    public int flags() {
        return this.pattern.flags();
    }

    public C5364OooO00o matcher(CharSequence charSequence) {
        return new C5371OooO0oo(this.pattern.matcher(charSequence));
    }

    public String pattern() {
        return this.pattern.pattern();
    }

    public String toString() {
        return this.pattern.toString();
    }
}
