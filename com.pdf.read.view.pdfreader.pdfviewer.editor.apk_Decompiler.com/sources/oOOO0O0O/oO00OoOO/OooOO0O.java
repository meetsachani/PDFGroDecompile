package oOOO0O0O.oO00OOOo;

public final class OooOO0O extends OooOOO0 {
    public OooO o0000Oo;
    public final /* synthetic */ int o0000Oo0;
    public OooO o0000OoO;
    public volatile long o0000o0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OooOO0O(Object obj, int i, OooO oooO, int i2) {
        super(obj, i, oooO);
        this.o0000Oo0 = i2;
    }

    public long getAccessTime() {
        switch (this.o0000Oo0) {
            case 0:
                return this.o0000o0;
            default:
                return super.getAccessTime();
        }
    }

    public OooO getNextInAccessQueue() {
        switch (this.o0000Oo0) {
            case 0:
                return this.o0000Oo;
            default:
                return super.getNextInAccessQueue();
        }
    }

    public OooO getNextInWriteQueue() {
        switch (this.o0000Oo0) {
            case 1:
                return this.o0000Oo;
            default:
                return super.getNextInWriteQueue();
        }
    }

    public OooO getPreviousInAccessQueue() {
        switch (this.o0000Oo0) {
            case 0:
                return this.o0000OoO;
            default:
                return super.getPreviousInAccessQueue();
        }
    }

    public OooO getPreviousInWriteQueue() {
        switch (this.o0000Oo0) {
            case 1:
                return this.o0000OoO;
            default:
                return super.getPreviousInWriteQueue();
        }
    }

    public long getWriteTime() {
        switch (this.o0000Oo0) {
            case 1:
                return this.o0000o0;
            default:
                return super.getWriteTime();
        }
    }

    public void setAccessTime(long j) {
        switch (this.o0000Oo0) {
            case 0:
                this.o0000o0 = j;
                return;
            default:
                super.setAccessTime(j);
                return;
        }
    }

    public void setNextInAccessQueue(OooO oooO) {
        switch (this.o0000Oo0) {
            case 0:
                this.o0000Oo = oooO;
                return;
            default:
                super.setNextInAccessQueue(oooO);
                return;
        }
    }

    public void setNextInWriteQueue(OooO oooO) {
        switch (this.o0000Oo0) {
            case 1:
                this.o0000Oo = oooO;
                return;
            default:
                super.setNextInWriteQueue(oooO);
                return;
        }
    }

    public void setPreviousInAccessQueue(OooO oooO) {
        switch (this.o0000Oo0) {
            case 0:
                this.o0000OoO = oooO;
                return;
            default:
                super.setPreviousInAccessQueue(oooO);
                return;
        }
    }

    public void setPreviousInWriteQueue(OooO oooO) {
        switch (this.o0000Oo0) {
            case 1:
                this.o0000OoO = oooO;
                return;
            default:
                super.setPreviousInWriteQueue(oooO);
                return;
        }
    }

    public void setWriteTime(long j) {
        switch (this.o0000Oo0) {
            case 1:
                this.o0000o0 = j;
                return;
            default:
                super.setWriteTime(j);
                return;
        }
    }
}
