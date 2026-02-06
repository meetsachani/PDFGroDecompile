package com.ping.comed.cache;

import java.util.AbstractQueue;
import java.util.Iterator;
import oOOO0O0O.o0Ooo0oo.C5403OooO0OO;
import oOOO0O0O.oO00OOOo.C7295OooO0Oo;
import oOOO0O0O.oO00OOOo.OooO;
import oOOO0O0O.oO00OOOo.OooO0O0;
import oOOO0O0O.oO00OOOo.OooO0OO;

public final class eyd3OXAZgV extends AbstractQueue {
    public final OooO0O0 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public eyd3OXAZgV(int i) {
        this.o0000OO0 = i;
        switch (i) {
            case 1:
                OooO0OO oooO0OO = new OooO0OO(1);
                oooO0OO.o0000OO = oooO0OO;
                oooO0OO.o0000OOO = oooO0OO;
                this.o0000OO = oooO0OO;
                return;
            default:
                OooO0OO oooO0OO2 = new OooO0OO(0);
                oooO0OO2.o0000OO = oooO0OO2;
                oooO0OO2.o0000OOO = oooO0OO2;
                this.o0000OO = oooO0OO2;
                return;
        }
    }

    public final void clear() {
        OooO0O0 oooO0O0 = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                OooO0OO oooO0OO = (OooO0OO) oooO0O0;
                OooO oooO = oooO0OO.o0000OO;
                while (oooO != oooO0OO) {
                    OooO nextInAccessQueue = oooO.getNextInAccessQueue();
                    C5403OooO0OO oooO0OO2 = R7N8DF4OVS.o000O0O;
                    LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
                    oooO.setNextInAccessQueue(localCache$NullEntry);
                    oooO.setPreviousInAccessQueue(localCache$NullEntry);
                    oooO = nextInAccessQueue;
                }
                oooO0OO.o0000OO = oooO0OO;
                oooO0OO.o0000OOO = oooO0OO;
                return;
            default:
                OooO0OO oooO0OO3 = (OooO0OO) oooO0O0;
                OooO oooO2 = oooO0OO3.o0000OO;
                while (oooO2 != oooO0OO3) {
                    OooO nextInWriteQueue = oooO2.getNextInWriteQueue();
                    C5403OooO0OO oooO0OO4 = R7N8DF4OVS.o000O0O;
                    LocalCache$NullEntry localCache$NullEntry2 = LocalCache$NullEntry.INSTANCE;
                    oooO2.setNextInWriteQueue(localCache$NullEntry2);
                    oooO2.setPreviousInWriteQueue(localCache$NullEntry2);
                    oooO2 = nextInWriteQueue;
                }
                oooO0OO3.o0000OO = oooO0OO3;
                oooO0OO3.o0000OOO = oooO0OO3;
                return;
        }
    }

    public final boolean contains(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return ((OooO) obj).getNextInAccessQueue() != LocalCache$NullEntry.INSTANCE;
            default:
                return ((OooO) obj).getNextInWriteQueue() != LocalCache$NullEntry.INSTANCE;
        }
    }

    public final boolean isEmpty() {
        switch (this.o0000OO0) {
            case 0:
                OooO0OO oooO0OO = (OooO0OO) this.o0000OO;
                return oooO0OO.o0000OO == oooO0OO;
            default:
                OooO0OO oooO0OO2 = (OooO0OO) this.o0000OO;
                return oooO0OO2.o0000OO == oooO0OO2;
        }
    }

    public final Iterator iterator() {
        switch (this.o0000OO0) {
            case 0:
                OooO0OO oooO0OO = (OooO0OO) this.o0000OO;
                OooO oooO = oooO0OO.o0000OO;
                if (oooO == oooO0OO) {
                    oooO = null;
                }
                return new C7295OooO0Oo(this, oooO, 0);
            default:
                OooO0OO oooO0OO2 = (OooO0OO) this.o0000OO;
                OooO oooO2 = oooO0OO2.o0000OO;
                if (oooO2 == oooO0OO2) {
                    oooO2 = null;
                }
                return new C7295OooO0Oo(this, oooO2, 1);
        }
    }

    public final boolean offer(Object obj) {
        OooO0O0 oooO0O0 = this.o0000OO;
        OooO oooO = (OooO) obj;
        switch (this.o0000OO0) {
            case 0:
                OooO previousInAccessQueue = oooO.getPreviousInAccessQueue();
                OooO nextInAccessQueue = oooO.getNextInAccessQueue();
                C5403OooO0OO oooO0OO = R7N8DF4OVS.o000O0O;
                previousInAccessQueue.setNextInAccessQueue(nextInAccessQueue);
                nextInAccessQueue.setPreviousInAccessQueue(previousInAccessQueue);
                OooO0OO oooO0OO2 = (OooO0OO) oooO0O0;
                OooO oooO2 = oooO0OO2.o0000OOO;
                oooO2.setNextInAccessQueue(oooO);
                oooO.setPreviousInAccessQueue(oooO2);
                oooO.setNextInAccessQueue(oooO0OO2);
                oooO0OO2.o0000OOO = oooO;
                return true;
            default:
                OooO previousInWriteQueue = oooO.getPreviousInWriteQueue();
                OooO nextInWriteQueue = oooO.getNextInWriteQueue();
                C5403OooO0OO oooO0OO3 = R7N8DF4OVS.o000O0O;
                previousInWriteQueue.setNextInWriteQueue(nextInWriteQueue);
                nextInWriteQueue.setPreviousInWriteQueue(previousInWriteQueue);
                OooO0OO oooO0OO4 = (OooO0OO) oooO0O0;
                OooO oooO3 = oooO0OO4.o0000OOO;
                oooO3.setNextInWriteQueue(oooO);
                oooO.setPreviousInWriteQueue(oooO3);
                oooO.setNextInWriteQueue(oooO0OO4);
                oooO0OO4.o0000OOO = oooO;
                return true;
        }
    }

    public final Object peek() {
        switch (this.o0000OO0) {
            case 0:
                OooO0OO oooO0OO = (OooO0OO) this.o0000OO;
                OooO oooO = oooO0OO.o0000OO;
                if (oooO == oooO0OO) {
                    return null;
                }
                return oooO;
            default:
                OooO0OO oooO0OO2 = (OooO0OO) this.o0000OO;
                OooO oooO2 = oooO0OO2.o0000OO;
                if (oooO2 == oooO0OO2) {
                    return null;
                }
                return oooO2;
        }
    }

    public final Object poll() {
        switch (this.o0000OO0) {
            case 0:
                OooO0OO oooO0OO = (OooO0OO) this.o0000OO;
                OooO oooO = oooO0OO.o0000OO;
                if (oooO == oooO0OO) {
                    return null;
                }
                remove(oooO);
                return oooO;
            default:
                OooO0OO oooO0OO2 = (OooO0OO) this.o0000OO;
                OooO oooO2 = oooO0OO2.o0000OO;
                if (oooO2 == oooO0OO2) {
                    return null;
                }
                remove(oooO2);
                return oooO2;
        }
    }

    public final boolean remove(Object obj) {
        OooO oooO = (OooO) obj;
        switch (this.o0000OO0) {
            case 0:
                OooO previousInAccessQueue = oooO.getPreviousInAccessQueue();
                OooO nextInAccessQueue = oooO.getNextInAccessQueue();
                C5403OooO0OO oooO0OO = R7N8DF4OVS.o000O0O;
                previousInAccessQueue.setNextInAccessQueue(nextInAccessQueue);
                nextInAccessQueue.setPreviousInAccessQueue(previousInAccessQueue);
                LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
                oooO.setNextInAccessQueue(localCache$NullEntry);
                oooO.setPreviousInAccessQueue(localCache$NullEntry);
                return nextInAccessQueue != localCache$NullEntry;
            default:
                OooO previousInWriteQueue = oooO.getPreviousInWriteQueue();
                OooO nextInWriteQueue = oooO.getNextInWriteQueue();
                C5403OooO0OO oooO0OO2 = R7N8DF4OVS.o000O0O;
                previousInWriteQueue.setNextInWriteQueue(nextInWriteQueue);
                nextInWriteQueue.setPreviousInWriteQueue(previousInWriteQueue);
                LocalCache$NullEntry localCache$NullEntry2 = LocalCache$NullEntry.INSTANCE;
                oooO.setNextInWriteQueue(localCache$NullEntry2);
                oooO.setPreviousInWriteQueue(localCache$NullEntry2);
                return nextInWriteQueue != localCache$NullEntry2;
        }
    }

    public final int size() {
        switch (this.o0000OO0) {
            case 0:
                OooO0OO oooO0OO = (OooO0OO) this.o0000OO;
                int i = 0;
                for (OooO oooO = oooO0OO.o0000OO; oooO != oooO0OO; oooO = oooO.getNextInAccessQueue()) {
                    i++;
                }
                return i;
            default:
                OooO0OO oooO0OO2 = (OooO0OO) this.o0000OO;
                int i2 = 0;
                for (OooO oooO2 = oooO0OO2.o0000OO; oooO2 != oooO0OO2; oooO2 = oooO2.getNextInWriteQueue()) {
                    i2++;
                }
                return i2;
        }
    }
}
