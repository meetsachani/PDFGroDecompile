package oOOO0O0O.o00oOo00;

import coil.memory.MemoryCache$Key;
import oOOO0O0O.OoooOo0.C0772OooO00o;

public final class OyIbF7L6XB extends C0772OooO00o {
    public final /* synthetic */ OooO00o HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OyIbF7L6XB(int i, OooO00o oooO00o) {
        super(i);
        this.HISPj7KHQ7 = oooO00o;
    }

    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        C3127SJowARcXwM sJowARcXwM = (C3127SJowARcXwM) obj2;
        C3127SJowARcXwM sJowARcXwM2 = (C3127SJowARcXwM) obj3;
        this.HISPj7KHQ7.weakMemoryCache.OooOOO0((MemoryCache$Key) obj, sJowARcXwM.HISPj7KHQ7(), sJowARcXwM.Wja3o2vx62(), sJowARcXwM.eyd3OXAZgV());
    }

    public final int sizeOf(Object obj, Object obj2) {
        MemoryCache$Key memoryCache$Key = (MemoryCache$Key) obj;
        return ((C3127SJowARcXwM) obj2).eyd3OXAZgV();
    }
}
