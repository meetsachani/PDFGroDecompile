package oOOO0O0O.oO00OOOo;

public final class OooO0OO extends OooO0O0 {
    public OooO o0000OO;
    public final /* synthetic */ int o0000OO0;
    public OooO o0000OOO;

    public /* synthetic */ OooO0OO(int i) {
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

    public OooO getNextInAccessQueue() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO;
            default:
                return super.getNextInAccessQueue();
        }
    }

    public OooO getNextInWriteQueue() {
        switch (this.o0000OO0) {
            case 1:
                return this.o0000OO;
            default:
                return super.getNextInWriteQueue();
        }
    }

    public OooO getPreviousInAccessQueue() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OOO;
            default:
                return super.getPreviousInAccessQueue();
        }
    }

    public OooO getPreviousInWriteQueue() {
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

    public void setNextInAccessQueue(OooO oooO) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO = oooO;
                return;
            default:
                super.setNextInAccessQueue(oooO);
                return;
        }
    }

    public void setNextInWriteQueue(OooO oooO) {
        switch (this.o0000OO0) {
            case 1:
                this.o0000OO = oooO;
                return;
            default:
                super.setNextInWriteQueue(oooO);
                return;
        }
    }

    public void setPreviousInAccessQueue(OooO oooO) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OOO = oooO;
                return;
            default:
                super.setPreviousInAccessQueue(oooO);
                return;
        }
    }

    public void setPreviousInWriteQueue(OooO oooO) {
        switch (this.o0000OO0) {
            case 1:
                this.o0000OOO = oooO;
                return;
            default:
                super.setPreviousInWriteQueue(oooO);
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
