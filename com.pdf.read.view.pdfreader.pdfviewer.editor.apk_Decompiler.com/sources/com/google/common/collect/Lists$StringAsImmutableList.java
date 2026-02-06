package com.google.common.collect;

import oOOO0O0O.o0OoooOo.C5505OooOOO0;

final class Lists$StringAsImmutableList extends ImmutableList<Character> {
    private final String string;

    public Lists$StringAsImmutableList(String str) {
        this.string = str;
    }

    public int indexOf(Object obj) {
        if (obj instanceof Character) {
            return this.string.indexOf(((Character) obj).charValue());
        }
        return -1;
    }

    public boolean isPartialView() {
        return false;
    }

    public int lastIndexOf(Object obj) {
        if (obj instanceof Character) {
            return this.string.lastIndexOf(((Character) obj).charValue());
        }
        return -1;
    }

    public int size() {
        return this.string.length();
    }

    public Object writeReplace() {
        return super.writeReplace();
    }

    public Character get(int i) {
        C5505OooOOO0.OoooO0(i, size());
        return Character.valueOf(this.string.charAt(i));
    }

    public ImmutableList<Character> subList(int i, int i2) {
        C5505OooOOO0.OoooOO0(i, i2, size());
        String substring = this.string.substring(i, i2);
        substring.getClass();
        return new Lists$StringAsImmutableList(substring);
    }
}
