package oOOO0O0O.o0Ooo0oo;

import java.lang.ref.ReferenceQueue;

/* renamed from: oOOO0O0O.o0Ooo0oo.OooOOo  reason: case insensitive filesystem */
public final class C5416OooOOo extends C5421OooOo00 {
    public final /* synthetic */ int o0000OOo;
    public C5426OooOoOO o0000Oo;
    public volatile long o0000Oo0;
    public C5426OooOoOO o0000OoO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5416OooOOo(ReferenceQueue referenceQueue, Object obj, int i, C5426OooOoOO oooOoOO, int i2) {
        super(i, obj, referenceQueue, oooOoOO);
        this.o0000OOo = i2;
    }

    public long getAccessTime() {
        switch (this.o0000OOo) {
            case 0:
                return this.o0000Oo0;
            default:
                return super.getAccessTime();
        }
    }

    public C5426OooOoOO getNextInAccessQueue() {
        switch (this.o0000OOo) {
            case 0:
                return this.o0000Oo;
            default:
                return super.getNextInAccessQueue();
        }
    }

    public C5426OooOoOO getNextInWriteQueue() {
        switch (this.o0000OOo) {
            case 1:
                return this.o0000Oo;
            default:
                return super.getNextInWriteQueue();
        }
    }

    public C5426OooOoOO getPreviousInAccessQueue() {
        switch (this.o0000OOo) {
            case 0:
                return this.o0000OoO;
            default:
                return super.getPreviousInAccessQueue();
        }
    }

    public C5426OooOoOO getPreviousInWriteQueue() {
        switch (this.o0000OOo) {
            case 1:
                return this.o0000OoO;
            default:
                return super.getPreviousInWriteQueue();
        }
    }

    public long getWriteTime() {
        switch (this.o0000OOo) {
            case 1:
                return this.o0000Oo0;
            default:
                return super.getWriteTime();
        }
    }

    public void setAccessTime(long j) {
        switch (this.o0000OOo) {
            case 0:
                this.o0000Oo0 = j;
                return;
            default:
                super.setAccessTime(j);
                return;
        }
    }

    public void setNextInAccessQueue(C5426OooOoOO oooOoOO) {
        switch (this.o0000OOo) {
            case 0:
                this.o0000Oo = oooOoOO;
                return;
            default:
                super.setNextInAccessQueue(oooOoOO);
                return;
        }
    }

    public void setNextInWriteQueue(C5426OooOoOO oooOoOO) {
        switch (this.o0000OOo) {
            case 1:
                this.o0000Oo = oooOoOO;
                return;
            default:
                super.setNextInWriteQueue(oooOoOO);
                return;
        }
    }

    public void setPreviousInAccessQueue(C5426OooOoOO oooOoOO) {
        switch (this.o0000OOo) {
            case 0:
                this.o0000OoO = oooOoOO;
                return;
            default:
                super.setPreviousInAccessQueue(oooOoOO);
                return;
        }
    }

    public void setPreviousInWriteQueue(C5426OooOoOO oooOoOO) {
        switch (this.o0000OOo) {
            case 1:
                this.o0000OoO = oooOoOO;
                return;
            default:
                super.setPreviousInWriteQueue(oooOoOO);
                return;
        }
    }

    public void setWriteTime(long j) {
        switch (this.o0000OOo) {
            case 1:
                this.o0000Oo0 = j;
                return;
            default:
                super.setWriteTime(j);
                return;
        }
    }
}
