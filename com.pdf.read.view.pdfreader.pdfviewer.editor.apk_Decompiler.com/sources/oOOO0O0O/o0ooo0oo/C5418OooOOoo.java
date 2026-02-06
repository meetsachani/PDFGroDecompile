package oOOO0O0O.o0Ooo0oo;

/* renamed from: oOOO0O0O.o0Ooo0oo.OooOOoo  reason: case insensitive filesystem */
public final class C5418OooOOoo extends C5421OooOo00 {
    public volatile long o0000OOo;
    public C5426OooOoOO o0000Oo;
    public C5426OooOoOO o0000Oo0;
    public volatile long o0000OoO;
    public C5426OooOoOO o0000o0;
    public C5426OooOoOO o0000o0O;

    public final long getAccessTime() {
        return this.o0000OOo;
    }

    public final C5426OooOoOO getNextInAccessQueue() {
        return this.o0000Oo0;
    }

    public final C5426OooOoOO getNextInWriteQueue() {
        return this.o0000o0;
    }

    public final C5426OooOoOO getPreviousInAccessQueue() {
        return this.o0000Oo;
    }

    public final C5426OooOoOO getPreviousInWriteQueue() {
        return this.o0000o0O;
    }

    public final long getWriteTime() {
        return this.o0000OoO;
    }

    public final void setAccessTime(long j) {
        this.o0000OOo = j;
    }

    public final void setNextInAccessQueue(C5426OooOoOO oooOoOO) {
        this.o0000Oo0 = oooOoOO;
    }

    public final void setNextInWriteQueue(C5426OooOoOO oooOoOO) {
        this.o0000o0 = oooOoOO;
    }

    public final void setPreviousInAccessQueue(C5426OooOoOO oooOoOO) {
        this.o0000Oo = oooOoOO;
    }

    public final void setPreviousInWriteQueue(C5426OooOoOO oooOoOO) {
        this.o0000o0O = oooOoOO;
    }

    public final void setWriteTime(long j) {
        this.o0000OoO = j;
    }
}
