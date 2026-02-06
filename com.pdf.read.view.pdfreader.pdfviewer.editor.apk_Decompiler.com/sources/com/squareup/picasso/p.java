package com.squareup.picasso;

public enum p {
    NO_CACHE(1),
    NO_STORE(2);
    
    final int c;

    private p(int i) {
        this.c = i;
    }

    public static boolean a(int i) {
        return (i & NO_CACHE.c) == 0;
    }

    public static boolean b(int i) {
        return (i & NO_STORE.c) == 0;
    }
}
