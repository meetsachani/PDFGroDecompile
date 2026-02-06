package oOOO0O0O.o0Ooo0oo;

/* renamed from: oOOO0O0O.o0Ooo0oo.OooOOO  reason: case insensitive filesystem */
public final class C5412OooOOO extends C5414OooOOOO {
    public C5426OooOoOO o0000Oo;
    public volatile long o0000Oo0;
    public C5426OooOoOO o0000OoO;
    public volatile long o0000o0;
    public C5426OooOoOO o0000o0O;
    public C5426OooOoOO o0000o0o;

    public final long getAccessTime() {
        return this.o0000Oo0;
    }

    public final C5426OooOoOO getNextInAccessQueue() {
        return this.o0000Oo;
    }

    public final C5426OooOoOO getNextInWriteQueue() {
        return this.o0000o0O;
    }

    public final C5426OooOoOO getPreviousInAccessQueue() {
        return this.o0000OoO;
    }

    public final C5426OooOoOO getPreviousInWriteQueue() {
        return this.o0000o0o;
    }

    public final long getWriteTime() {
        return this.o0000o0;
    }

    public final void setAccessTime(long j) {
        this.o0000Oo0 = j;
    }

    public final void setNextInAccessQueue(C5426OooOoOO oooOoOO) {
        this.o0000Oo = oooOoOO;
    }

    public final void setNextInWriteQueue(C5426OooOoOO oooOoOO) {
        this.o0000o0O = oooOoOO;
    }

    public final void setPreviousInAccessQueue(C5426OooOoOO oooOoOO) {
        this.o0000OoO = oooOoOO;
    }

    public final void setPreviousInWriteQueue(C5426OooOoOO oooOoOO) {
        this.o0000o0o = oooOoOO;
    }

    public final void setWriteTime(long j) {
        this.o0000o0 = j;
    }
}
