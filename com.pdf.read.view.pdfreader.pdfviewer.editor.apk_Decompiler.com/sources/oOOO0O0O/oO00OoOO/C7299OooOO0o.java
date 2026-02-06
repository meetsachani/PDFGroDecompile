package oOOO0O0O.oO00OOOo;

/* renamed from: oOOO0O0O.oO00OOOo.OooOO0o  reason: case insensitive filesystem */
public final class C7299OooOO0o extends OooOOO0 {
    public OooO o0000Oo;
    public volatile long o0000Oo0;
    public OooO o0000OoO;
    public OooO o0000o0;
    public OooO o0000o0O;
    public volatile long o0000o0o;

    public final long getAccessTime() {
        return this.o0000Oo0;
    }

    public final OooO getNextInAccessQueue() {
        return this.o0000Oo;
    }

    public final OooO getNextInWriteQueue() {
        return this.o0000OoO;
    }

    public final OooO getPreviousInAccessQueue() {
        return this.o0000o0;
    }

    public final OooO getPreviousInWriteQueue() {
        return this.o0000o0O;
    }

    public final long getWriteTime() {
        return this.o0000o0o;
    }

    public final void setAccessTime(long j) {
        this.o0000Oo0 = j;
    }

    public final void setNextInAccessQueue(OooO oooO) {
        this.o0000Oo = oooO;
    }

    public final void setNextInWriteQueue(OooO oooO) {
        this.o0000OoO = oooO;
    }

    public final void setPreviousInAccessQueue(OooO oooO) {
        this.o0000o0 = oooO;
    }

    public final void setPreviousInWriteQueue(OooO oooO) {
        this.o0000o0O = oooO;
    }

    public final void setWriteTime(long j) {
        this.o0000o0o = j;
    }
}
