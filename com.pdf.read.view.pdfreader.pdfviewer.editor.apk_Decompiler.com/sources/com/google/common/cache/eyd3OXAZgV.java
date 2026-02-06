package com.google.common.cache;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.logging.Logger;
import oOOO0O0O.o0Ooo0oo.C5405OooO0o;
import oOOO0O0O.o0Ooo0oo.C5406OooO0o0;
import oOOO0O0O.o0Ooo0oo.C5407OooO0oO;
import oOOO0O0O.o0Ooo0oo.C5426OooOoOO;

public final class eyd3OXAZgV extends AbstractQueue {
    public final C5406OooO0o0 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public eyd3OXAZgV(int i) {
        this.o0000OO0 = i;
        switch (i) {
            case 1:
                C5405OooO0o oooO0o = new C5405OooO0o(1);
                oooO0o.o0000OO = oooO0o;
                oooO0o.o0000OOO = oooO0o;
                this.o0000OO = oooO0o;
                return;
            default:
                C5405OooO0o oooO0o2 = new C5405OooO0o(0);
                oooO0o2.o0000OO = oooO0o2;
                oooO0o2.o0000OOO = oooO0o2;
                this.o0000OO = oooO0o2;
                return;
        }
    }

    public final void clear() {
        C5406OooO0o0 oooO0o0 = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                C5405OooO0o oooO0o = (C5405OooO0o) oooO0o0;
                C5426OooOoOO oooOoOO = oooO0o.o0000OO;
                while (oooOoOO != oooO0o) {
                    C5426OooOoOO nextInAccessQueue = oooOoOO.getNextInAccessQueue();
                    Logger logger = R7N8DF4OVS.o000O0O;
                    LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
                    oooOoOO.setNextInAccessQueue(localCache$NullEntry);
                    oooOoOO.setPreviousInAccessQueue(localCache$NullEntry);
                    oooOoOO = nextInAccessQueue;
                }
                oooO0o.o0000OO = oooO0o;
                oooO0o.o0000OOO = oooO0o;
                return;
            default:
                C5405OooO0o oooO0o2 = (C5405OooO0o) oooO0o0;
                C5426OooOoOO oooOoOO2 = oooO0o2.o0000OO;
                while (oooOoOO2 != oooO0o2) {
                    C5426OooOoOO nextInWriteQueue = oooOoOO2.getNextInWriteQueue();
                    Logger logger2 = R7N8DF4OVS.o000O0O;
                    LocalCache$NullEntry localCache$NullEntry2 = LocalCache$NullEntry.INSTANCE;
                    oooOoOO2.setNextInWriteQueue(localCache$NullEntry2);
                    oooOoOO2.setPreviousInWriteQueue(localCache$NullEntry2);
                    oooOoOO2 = nextInWriteQueue;
                }
                oooO0o2.o0000OO = oooO0o2;
                oooO0o2.o0000OOO = oooO0o2;
                return;
        }
    }

    public final boolean contains(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return ((C5426OooOoOO) obj).getNextInAccessQueue() != LocalCache$NullEntry.INSTANCE;
            default:
                return ((C5426OooOoOO) obj).getNextInWriteQueue() != LocalCache$NullEntry.INSTANCE;
        }
    }

    public final boolean isEmpty() {
        switch (this.o0000OO0) {
            case 0:
                C5405OooO0o oooO0o = (C5405OooO0o) this.o0000OO;
                return oooO0o.o0000OO == oooO0o;
            default:
                C5405OooO0o oooO0o2 = (C5405OooO0o) this.o0000OO;
                return oooO0o2.o0000OO == oooO0o2;
        }
    }

    public final Iterator iterator() {
        switch (this.o0000OO0) {
            case 0:
                C5405OooO0o oooO0o = (C5405OooO0o) this.o0000OO;
                C5426OooOoOO oooOoOO = oooO0o.o0000OO;
                if (oooOoOO == oooO0o) {
                    oooOoOO = null;
                }
                return new C5407OooO0oO(this, oooOoOO, 0);
            default:
                C5405OooO0o oooO0o2 = (C5405OooO0o) this.o0000OO;
                C5426OooOoOO oooOoOO2 = oooO0o2.o0000OO;
                if (oooOoOO2 == oooO0o2) {
                    oooOoOO2 = null;
                }
                return new C5407OooO0oO(this, oooOoOO2, 1);
        }
    }

    public final boolean offer(Object obj) {
        C5406OooO0o0 oooO0o0 = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                C5426OooOoOO oooOoOO = (C5426OooOoOO) obj;
                C5426OooOoOO previousInAccessQueue = oooOoOO.getPreviousInAccessQueue();
                C5426OooOoOO nextInAccessQueue = oooOoOO.getNextInAccessQueue();
                Logger logger = R7N8DF4OVS.o000O0O;
                previousInAccessQueue.setNextInAccessQueue(nextInAccessQueue);
                nextInAccessQueue.setPreviousInAccessQueue(previousInAccessQueue);
                C5405OooO0o oooO0o = (C5405OooO0o) oooO0o0;
                C5426OooOoOO oooOoOO2 = oooO0o.o0000OOO;
                oooOoOO2.setNextInAccessQueue(oooOoOO);
                oooOoOO.setPreviousInAccessQueue(oooOoOO2);
                oooOoOO.setNextInAccessQueue(oooO0o);
                oooO0o.o0000OOO = oooOoOO;
                return true;
            default:
                C5426OooOoOO oooOoOO3 = (C5426OooOoOO) obj;
                C5426OooOoOO previousInWriteQueue = oooOoOO3.getPreviousInWriteQueue();
                C5426OooOoOO nextInWriteQueue = oooOoOO3.getNextInWriteQueue();
                Logger logger2 = R7N8DF4OVS.o000O0O;
                previousInWriteQueue.setNextInWriteQueue(nextInWriteQueue);
                nextInWriteQueue.setPreviousInWriteQueue(previousInWriteQueue);
                C5405OooO0o oooO0o2 = (C5405OooO0o) oooO0o0;
                C5426OooOoOO oooOoOO4 = oooO0o2.o0000OOO;
                oooOoOO4.setNextInWriteQueue(oooOoOO3);
                oooOoOO3.setPreviousInWriteQueue(oooOoOO4);
                oooOoOO3.setNextInWriteQueue(oooO0o2);
                oooO0o2.o0000OOO = oooOoOO3;
                return true;
        }
    }

    public final Object peek() {
        switch (this.o0000OO0) {
            case 0:
                C5405OooO0o oooO0o = (C5405OooO0o) this.o0000OO;
                C5426OooOoOO oooOoOO = oooO0o.o0000OO;
                if (oooOoOO == oooO0o) {
                    return null;
                }
                return oooOoOO;
            default:
                C5405OooO0o oooO0o2 = (C5405OooO0o) this.o0000OO;
                C5426OooOoOO oooOoOO2 = oooO0o2.o0000OO;
                if (oooOoOO2 == oooO0o2) {
                    return null;
                }
                return oooOoOO2;
        }
    }

    public final Object poll() {
        switch (this.o0000OO0) {
            case 0:
                C5405OooO0o oooO0o = (C5405OooO0o) this.o0000OO;
                C5426OooOoOO oooOoOO = oooO0o.o0000OO;
                if (oooOoOO == oooO0o) {
                    return null;
                }
                remove(oooOoOO);
                return oooOoOO;
            default:
                C5405OooO0o oooO0o2 = (C5405OooO0o) this.o0000OO;
                C5426OooOoOO oooOoOO2 = oooO0o2.o0000OO;
                if (oooOoOO2 == oooO0o2) {
                    return null;
                }
                remove(oooOoOO2);
                return oooOoOO2;
        }
    }

    public final boolean remove(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                C5426OooOoOO oooOoOO = (C5426OooOoOO) obj;
                C5426OooOoOO previousInAccessQueue = oooOoOO.getPreviousInAccessQueue();
                C5426OooOoOO nextInAccessQueue = oooOoOO.getNextInAccessQueue();
                Logger logger = R7N8DF4OVS.o000O0O;
                previousInAccessQueue.setNextInAccessQueue(nextInAccessQueue);
                nextInAccessQueue.setPreviousInAccessQueue(previousInAccessQueue);
                LocalCache$NullEntry localCache$NullEntry = LocalCache$NullEntry.INSTANCE;
                oooOoOO.setNextInAccessQueue(localCache$NullEntry);
                oooOoOO.setPreviousInAccessQueue(localCache$NullEntry);
                return nextInAccessQueue != localCache$NullEntry;
            default:
                C5426OooOoOO oooOoOO2 = (C5426OooOoOO) obj;
                C5426OooOoOO previousInWriteQueue = oooOoOO2.getPreviousInWriteQueue();
                C5426OooOoOO nextInWriteQueue = oooOoOO2.getNextInWriteQueue();
                Logger logger2 = R7N8DF4OVS.o000O0O;
                previousInWriteQueue.setNextInWriteQueue(nextInWriteQueue);
                nextInWriteQueue.setPreviousInWriteQueue(previousInWriteQueue);
                LocalCache$NullEntry localCache$NullEntry2 = LocalCache$NullEntry.INSTANCE;
                oooOoOO2.setNextInWriteQueue(localCache$NullEntry2);
                oooOoOO2.setPreviousInWriteQueue(localCache$NullEntry2);
                return nextInWriteQueue != localCache$NullEntry2;
        }
    }

    public final int size() {
        switch (this.o0000OO0) {
            case 0:
                C5405OooO0o oooO0o = (C5405OooO0o) this.o0000OO;
                int i = 0;
                for (C5426OooOoOO oooOoOO = oooO0o.o0000OO; oooOoOO != oooO0o; oooOoOO = oooOoOO.getNextInAccessQueue()) {
                    i++;
                }
                return i;
            default:
                C5405OooO0o oooO0o2 = (C5405OooO0o) this.o0000OO;
                int i2 = 0;
                for (C5426OooOoOO oooOoOO2 = oooO0o2.o0000OO; oooOoOO2 != oooO0o2; oooOoOO2 = oooOoOO2.getNextInWriteQueue()) {
                    i2++;
                }
                return i2;
        }
    }
}
