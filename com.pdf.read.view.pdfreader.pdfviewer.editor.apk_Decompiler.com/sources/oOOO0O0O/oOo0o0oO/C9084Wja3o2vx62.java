package oOOO0O0O.oOO0o0oo;

import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0o0oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C9084Wja3o2vx62 implements C8949eyd3OXAZgV {
    public static final C9084Wja3o2vx62 o0000OO = new C9084Wja3o2vx62("falcon-1024", 10);
    public static final C9084Wja3o2vx62 o0000OO0 = new C9084Wja3o2vx62("falcon-512", 9);
    private final int logn;
    private final String name;
    private final int nonce_length;

    public C9084Wja3o2vx62(String str, int i) {
        if (i < 1 || i > 10) {
            throw new IllegalArgumentException("Log N degree should be between 1 and 10");
        }
        this.name = str;
        this.logn = i;
        this.nonce_length = 40;
    }

    public final int HISPj7KHQ7() {
        return this.logn;
    }

    public final String Wja3o2vx62() {
        return this.name;
    }
}
