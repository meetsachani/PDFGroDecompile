package oOOO0O0O.o00oo;

/* renamed from: oOOO0O0O.o00oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3215Wja3o2vx62 {
    private int leavesSkipped;
    private int leavesToSkip;
    private int size;
    private C3212BsUTWEAMAI stack;

    public final void HISPj7KHQ7(C3212BsUTWEAMAI bsUTWEAMAI) {
        bsUTWEAMAI.o0000OOO = null;
        bsUTWEAMAI.o0000OO0 = null;
        bsUTWEAMAI.o0000OO = null;
        bsUTWEAMAI.o0000o0O = 1;
        int i = this.leavesToSkip;
        if (i > 0) {
            int i2 = this.size;
            if ((i2 & 1) == 0) {
                this.size = i2 + 1;
                this.leavesToSkip = i - 1;
                this.leavesSkipped++;
            }
        }
        bsUTWEAMAI.o0000OO0 = this.stack;
        this.stack = bsUTWEAMAI;
        int i3 = this.size;
        int i4 = i3 + 1;
        this.size = i4;
        int i5 = this.leavesToSkip;
        if (i5 > 0 && (i4 & 1) == 0) {
            this.size = i3 + 2;
            this.leavesToSkip = i5 - 1;
            this.leavesSkipped++;
        }
        int i6 = 4;
        while (true) {
            int i7 = i6 - 1;
            if ((this.size & i7) == i7) {
                int i8 = this.leavesSkipped;
                if (i8 == 0) {
                    C3212BsUTWEAMAI bsUTWEAMAI2 = this.stack;
                    C3212BsUTWEAMAI bsUTWEAMAI3 = bsUTWEAMAI2.o0000OO0;
                    C3212BsUTWEAMAI bsUTWEAMAI4 = bsUTWEAMAI3.o0000OO0;
                    bsUTWEAMAI3.o0000OO0 = bsUTWEAMAI4.o0000OO0;
                    this.stack = bsUTWEAMAI3;
                    bsUTWEAMAI3.o0000OO = bsUTWEAMAI4;
                    bsUTWEAMAI3.o0000OOO = bsUTWEAMAI2;
                    bsUTWEAMAI3.o0000o0O = bsUTWEAMAI2.o0000o0O + 1;
                    bsUTWEAMAI4.o0000OO0 = bsUTWEAMAI3;
                    bsUTWEAMAI2.o0000OO0 = bsUTWEAMAI3;
                } else if (i8 == 1) {
                    C3212BsUTWEAMAI bsUTWEAMAI5 = this.stack;
                    C3212BsUTWEAMAI bsUTWEAMAI6 = bsUTWEAMAI5.o0000OO0;
                    this.stack = bsUTWEAMAI6;
                    bsUTWEAMAI6.o0000OOO = bsUTWEAMAI5;
                    bsUTWEAMAI6.o0000o0O = bsUTWEAMAI5.o0000o0O + 1;
                    bsUTWEAMAI5.o0000OO0 = bsUTWEAMAI6;
                    this.leavesSkipped = 0;
                } else if (i8 == 2) {
                    this.leavesSkipped = 0;
                }
                i6 *= 2;
            } else {
                return;
            }
        }
    }

    public final void Wja3o2vx62(int i) {
        this.leavesToSkip = ((Integer.highestOneBit(i) * 2) - 1) - i;
        this.size = 0;
        this.leavesSkipped = 0;
        this.stack = null;
    }

    public final C3212BsUTWEAMAI eyd3OXAZgV() {
        C3212BsUTWEAMAI bsUTWEAMAI = this.stack;
        if (bsUTWEAMAI.o0000OO0 == null) {
            return bsUTWEAMAI;
        }
        throw new IllegalStateException();
    }
}
