package oOOO0O0O.oOo000oo;

public final class OooO0O0 {
    /* access modifiers changed from: private */
    public final OooO0O0[] children;
    /* access modifiers changed from: private */
    public final int symbol;
    /* access modifiers changed from: private */
    public final int terminalBits;

    public OooO0O0() {
        this.children = new OooO0O0[256];
        this.symbol = 0;
        this.terminalBits = 0;
    }

    public OooO0O0(int i, int i2) {
        this.children = null;
        this.symbol = i;
        int i3 = i2 & 7;
        this.terminalBits = i3 == 0 ? 8 : i3;
    }
}
