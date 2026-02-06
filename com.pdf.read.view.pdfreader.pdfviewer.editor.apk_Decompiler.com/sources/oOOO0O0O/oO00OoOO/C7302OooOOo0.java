package oOOO0O0O.oO00OOOo;

import java.lang.ref.ReferenceQueue;

/* renamed from: oOOO0O0O.oO00OOOo.OooOOo0  reason: case insensitive filesystem */
public final class C7302OooOOo0 extends C7303OooOOoo {
    public final /* synthetic */ int o0000OOo;
    public OooO o0000Oo;
    public OooO o0000Oo0;
    public volatile long o0000OoO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7302OooOOo0(ReferenceQueue referenceQueue, Object obj, int i, OooO oooO, int i2) {
        super(i, obj, referenceQueue, oooO);
        this.o0000OOo = i2;
    }

    public long getAccessTime() {
        switch (this.o0000OOo) {
            case 0:
                return this.o0000OoO;
            default:
                return super.getAccessTime();
        }
    }

    public OooO getNextInAccessQueue() {
        switch (this.o0000OOo) {
            case 0:
                return this.o0000Oo0;
            default:
                return super.getNextInAccessQueue();
        }
    }

    public OooO getNextInWriteQueue() {
        switch (this.o0000OOo) {
            case 1:
                return this.o0000Oo0;
            default:
                return super.getNextInWriteQueue();
        }
    }

    public OooO getPreviousInAccessQueue() {
        switch (this.o0000OOo) {
            case 0:
                return this.o0000Oo;
            default:
                return super.getPreviousInAccessQueue();
        }
    }

    public OooO getPreviousInWriteQueue() {
        switch (this.o0000OOo) {
            case 1:
                return this.o0000Oo;
            default:
                return super.getPreviousInWriteQueue();
        }
    }

    public long getWriteTime() {
        switch (this.o0000OOo) {
            case 1:
                return this.o0000OoO;
            default:
                return super.getWriteTime();
        }
    }

    public void setAccessTime(long j) {
        switch (this.o0000OOo) {
            case 0:
                this.o0000OoO = j;
                return;
            default:
                super.setAccessTime(j);
                return;
        }
    }

    public void setNextInAccessQueue(OooO oooO) {
        switch (this.o0000OOo) {
            case 0:
                this.o0000Oo0 = oooO;
                return;
            default:
                super.setNextInAccessQueue(oooO);
                return;
        }
    }

    public void setNextInWriteQueue(OooO oooO) {
        switch (this.o0000OOo) {
            case 1:
                this.o0000Oo0 = oooO;
                return;
            default:
                super.setNextInWriteQueue(oooO);
                return;
        }
    }

    public void setPreviousInAccessQueue(OooO oooO) {
        switch (this.o0000OOo) {
            case 0:
                this.o0000Oo = oooO;
                return;
            default:
                super.setPreviousInAccessQueue(oooO);
                return;
        }
    }

    public void setPreviousInWriteQueue(OooO oooO) {
        switch (this.o0000OOo) {
            case 1:
                this.o0000Oo = oooO;
                return;
            default:
                super.setPreviousInWriteQueue(oooO);
                return;
        }
    }

    public void setWriteTime(long j) {
        switch (this.o0000OOo) {
            case 1:
                this.o0000OoO = j;
                return;
            default:
                super.setWriteTime(j);
                return;
        }
    }
}
