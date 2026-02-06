package oOOO0O0O.o0Ooo0oo;

/* renamed from: oOOO0O0O.o0Ooo0oo.OooOOO0  reason: case insensitive filesystem */
public final class C5413OooOOO0 extends C5414OooOOOO {
    public volatile long o0000Oo;
    public final /* synthetic */ int o0000Oo0;
    public C5426OooOoOO o0000OoO;
    public C5426OooOoOO o0000o0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5413OooOOO0(Object obj, int i, C5426OooOoOO oooOoOO, int i2) {
        super(obj, i, oooOoOO);
        this.o0000Oo0 = i2;
    }

    public long getAccessTime() {
        switch (this.o0000Oo0) {
            case 0:
                return this.o0000Oo;
            default:
                return super.getAccessTime();
        }
    }

    public C5426OooOoOO getNextInAccessQueue() {
        switch (this.o0000Oo0) {
            case 0:
                return this.o0000OoO;
            default:
                return super.getNextInAccessQueue();
        }
    }

    public C5426OooOoOO getNextInWriteQueue() {
        switch (this.o0000Oo0) {
            case 1:
                return this.o0000OoO;
            default:
                return super.getNextInWriteQueue();
        }
    }

    public C5426OooOoOO getPreviousInAccessQueue() {
        switch (this.o0000Oo0) {
            case 0:
                return this.o0000o0;
            default:
                return super.getPreviousInAccessQueue();
        }
    }

    public C5426OooOoOO getPreviousInWriteQueue() {
        switch (this.o0000Oo0) {
            case 1:
                return this.o0000o0;
            default:
                return super.getPreviousInWriteQueue();
        }
    }

    public long getWriteTime() {
        switch (this.o0000Oo0) {
            case 1:
                return this.o0000Oo;
            default:
                return super.getWriteTime();
        }
    }

    public void setAccessTime(long j) {
        switch (this.o0000Oo0) {
            case 0:
                this.o0000Oo = j;
                return;
            default:
                super.setAccessTime(j);
                return;
        }
    }

    public void setNextInAccessQueue(C5426OooOoOO oooOoOO) {
        switch (this.o0000Oo0) {
            case 0:
                this.o0000OoO = oooOoOO;
                return;
            default:
                super.setNextInAccessQueue(oooOoOO);
                return;
        }
    }

    public void setNextInWriteQueue(C5426OooOoOO oooOoOO) {
        switch (this.o0000Oo0) {
            case 1:
                this.o0000OoO = oooOoOO;
                return;
            default:
                super.setNextInWriteQueue(oooOoOO);
                return;
        }
    }

    public void setPreviousInAccessQueue(C5426OooOoOO oooOoOO) {
        switch (this.o0000Oo0) {
            case 0:
                this.o0000o0 = oooOoOO;
                return;
            default:
                super.setPreviousInAccessQueue(oooOoOO);
                return;
        }
    }

    public void setPreviousInWriteQueue(C5426OooOoOO oooOoOO) {
        switch (this.o0000Oo0) {
            case 1:
                this.o0000o0 = oooOoOO;
                return;
            default:
                super.setPreviousInWriteQueue(oooOoOO);
                return;
        }
    }

    public void setWriteTime(long j) {
        switch (this.o0000Oo0) {
            case 1:
                this.o0000Oo = j;
                return;
            default:
                super.setWriteTime(j);
                return;
        }
    }
}
