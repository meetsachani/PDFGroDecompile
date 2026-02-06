package oOOO0O0O.oOOoOOO0;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import oOOO0O0O.o0O0oOOO.C3932Wja3o2vx62;
import oOOO0O0O.oO0oOOOo.C8284SJowARcXwM;

/* renamed from: oOOO0O0O.oOOoOOO0.OooO0oO  reason: case insensitive filesystem */
public final class C9565OooO0oO extends FilterOutputStream {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9565OooO0oO(Object obj, OutputStream outputStream, int i) {
        super(outputStream);
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void close() {
        switch (this.o0000OO0) {
            case 0:
                super.close();
                C9559OooO00o oooO00o = C9559OooO00o.o000ooo0;
                C9566OooO0oo oooO0oo = (C9566OooO0oo) this.o0000OO;
                oooO0oo.o0000O0(oooO00o, (int) ((C8284SJowARcXwM) oooO0oo.randomAccess).length());
                oooO0oo.isWriting = false;
                return;
            case 1:
                super.close();
                C9559OooO00o oooO00o2 = C9559OooO00o.o000ooo0;
                C9566OooO0oo oooO0oo2 = (C9566OooO0oo) this.o0000OO;
                oooO0oo2.o0000O0(oooO00o2, (int) ((C8284SJowARcXwM) oooO0oo2.randomAccess).length());
                oooO0oo2.isWriting = false;
                return;
            default:
                try {
                    this.out.close();
                    return;
                } catch (IOException unused) {
                    ((C3932Wja3o2vx62) this.o0000OO).d = true;
                    return;
                }
        }
    }

    public void flush() {
        switch (this.o0000OO0) {
            case 2:
                try {
                    this.out.flush();
                    return;
                } catch (IOException unused) {
                    ((C3932Wja3o2vx62) this.o0000OO).d = true;
                    return;
                }
            default:
                super.flush();
                return;
        }
    }

    public void write(int i) {
        switch (this.o0000OO0) {
            case 2:
                try {
                    this.out.write(i);
                    return;
                } catch (IOException unused) {
                    ((C3932Wja3o2vx62) this.o0000OO).d = true;
                    return;
                }
            default:
                super.write(i);
                return;
        }
    }

    public final void write(byte[] bArr, int i, int i2) {
        switch (this.o0000OO0) {
            case 0:
                this.out.write(bArr, i, i2);
                return;
            case 1:
                this.out.write(bArr, i, i2);
                return;
            default:
                try {
                    this.out.write(bArr, i, i2);
                    return;
                } catch (IOException unused) {
                    ((C3932Wja3o2vx62) this.o0000OO).d = true;
                    return;
                }
        }
    }
}
