package oOOO0O0O.o0Ooo0oO;

import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o0Ooo0oO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5394Wja3o2vx62 extends C5392R7N8DF4OVS {
    public static final C5394Wja3o2vx62 o0000OO = new C5394Wja3o2vx62("CharMatcher.ascii()", 0);
    public static final C5394Wja3o2vx62 o0000OOO = new C5394Wja3o2vx62("CharMatcher.none()", 1);
    public final /* synthetic */ int o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5394Wja3o2vx62(String str, int i) {
        super(str);
        this.o0000OO0 = i;
    }

    public int Wja3o2vx62(CharSequence charSequence, int i) {
        switch (this.o0000OO0) {
            case 1:
                C5505OooOOO0.OoooO(i, charSequence.length());
                return -1;
            default:
                return super.Wja3o2vx62(charSequence, i);
        }
    }

    public final boolean eyd3OXAZgV(char c) {
        switch (this.o0000OO0) {
            case 0:
                return c <= 127;
            default:
                return false;
        }
    }
}
