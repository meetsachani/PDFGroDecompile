package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;

final class Lists$StringAsImmutableList extends ImmutableList<Character> {
    private final String string;

    public Lists$StringAsImmutableList(String str) {
        this.string = str;
    }

    public Character get(int i) {
        C6887OooO0oo.OooOOO0(i, size());
        return Character.valueOf(this.string.charAt(i));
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

    public ImmutableList<Character> subList(int i, int i2) {
        C6887OooO0oo.OooOOOo(i, i2, size());
        String substring = this.string.substring(i, i2);
        substring.getClass();
        return new Lists$StringAsImmutableList(substring);
    }
}
