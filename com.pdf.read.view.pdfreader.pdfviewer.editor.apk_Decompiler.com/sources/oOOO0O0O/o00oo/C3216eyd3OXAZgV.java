package oOOO0O0O.o00oo;

/* renamed from: oOOO0O0O.o00oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3216eyd3OXAZgV {
    private C3212BsUTWEAMAI stackTop;

    public final C3212BsUTWEAMAI HISPj7KHQ7() {
        C3212BsUTWEAMAI bsUTWEAMAI = this.stackTop;
        if (bsUTWEAMAI == null) {
            return null;
        }
        C3212BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI.o0000OO0;
        bsUTWEAMAI.o0000OO0 = null;
        C3212BsUTWEAMAI bsUTWEAMAI3 = bsUTWEAMAI.o0000OOO;
        while (true) {
            C3212BsUTWEAMAI bsUTWEAMAI4 = bsUTWEAMAI2;
            bsUTWEAMAI2 = bsUTWEAMAI3;
            C3212BsUTWEAMAI bsUTWEAMAI5 = bsUTWEAMAI4;
            if (bsUTWEAMAI2 != null) {
                bsUTWEAMAI2.o0000OO0 = bsUTWEAMAI5;
                bsUTWEAMAI3 = bsUTWEAMAI2.o0000OO;
            } else {
                this.stackTop = bsUTWEAMAI5;
                return bsUTWEAMAI;
            }
        }
    }

    public final void Wja3o2vx62(C3212BsUTWEAMAI bsUTWEAMAI) {
        C3212BsUTWEAMAI bsUTWEAMAI2 = null;
        while (bsUTWEAMAI != null) {
            bsUTWEAMAI.o0000OO0 = bsUTWEAMAI2;
            bsUTWEAMAI2 = bsUTWEAMAI;
            bsUTWEAMAI = bsUTWEAMAI.o0000OO;
        }
        this.stackTop = bsUTWEAMAI2;
    }
}
