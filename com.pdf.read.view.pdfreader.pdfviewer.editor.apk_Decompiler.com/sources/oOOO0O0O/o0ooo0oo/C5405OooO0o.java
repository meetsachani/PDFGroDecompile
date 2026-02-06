package oOOO0O0O.o0Ooo0oo;

/* renamed from: oOOO0O0O.o0Ooo0oo.OooO0o  reason: case insensitive filesystem */
public final class C5405OooO0o extends C5406OooO0o0 {
    public C5426OooOoOO o0000OO;
    public final /* synthetic */ int o0000OO0;
    public C5426OooOoOO o0000OOO;

    public /* synthetic */ C5405OooO0o(int i) {
        this.o0000OO0 = i;
    }

    private final void HISPj7KHQ7(long j) {
    }

    private final void Wja3o2vx62(long j) {
    }

    public long getAccessTime() {
        switch (this.o0000OO0) {
            case 0:
                return Long.MAX_VALUE;
            default:
                return super.getAccessTime();
        }
    }

    public C5426OooOoOO getNextInAccessQueue() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO;
            default:
                return super.getNextInAccessQueue();
        }
    }

    public C5426OooOoOO getNextInWriteQueue() {
        switch (this.o0000OO0) {
            case 1:
                return this.o0000OO;
            default:
                return super.getNextInWriteQueue();
        }
    }

    public C5426OooOoOO getPreviousInAccessQueue() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OOO;
            default:
                return super.getPreviousInAccessQueue();
        }
    }

    public C5426OooOoOO getPreviousInWriteQueue() {
        switch (this.o0000OO0) {
            case 1:
                return this.o0000OOO;
            default:
                return super.getPreviousInWriteQueue();
        }
    }

    public long getWriteTime() {
        switch (this.o0000OO0) {
            case 1:
                return Long.MAX_VALUE;
            default:
                return super.getWriteTime();
        }
    }

    public void setAccessTime(long j) {
        switch (this.o0000OO0) {
            case 0:
                return;
            default:
                super.setAccessTime(j);
                return;
        }
    }

    public void setNextInAccessQueue(C5426OooOoOO oooOoOO) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO = oooOoOO;
                return;
            default:
                super.setNextInAccessQueue(oooOoOO);
                return;
        }
    }

    public void setNextInWriteQueue(C5426OooOoOO oooOoOO) {
        switch (this.o0000OO0) {
            case 1:
                this.o0000OO = oooOoOO;
                return;
            default:
                super.setNextInWriteQueue(oooOoOO);
                return;
        }
    }

    public void setPreviousInAccessQueue(C5426OooOoOO oooOoOO) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OOO = oooOoOO;
                return;
            default:
                super.setPreviousInAccessQueue(oooOoOO);
                return;
        }
    }

    public void setPreviousInWriteQueue(C5426OooOoOO oooOoOO) {
        switch (this.o0000OO0) {
            case 1:
                this.o0000OOO = oooOoOO;
                return;
            default:
                super.setPreviousInWriteQueue(oooOoOO);
                return;
        }
    }

    public void setWriteTime(long j) {
        switch (this.o0000OO0) {
            case 1:
                return;
            default:
                super.setWriteTime(j);
                return;
        }
    }
}
