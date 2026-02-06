package oOOO0O0O.o0OOoOo;

import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4649Oooo0OO;

/* renamed from: oOOO0O0O.o0OOoOo.OooOooO  reason: case insensitive filesystem */
public final class C4439OooOooO implements C4429OooOo {
    public final /* synthetic */ C4441Oooo000 HISPj7KHQ7;
    private final C4641OooOoOO patScratch = new C4641OooOoOO(new byte[4], 4);

    public C4439OooOooO(C4441Oooo000 oooo000) {
        this.HISPj7KHQ7 = oooo000;
    }

    public final void HISPj7KHQ7(C4643OooOoo0 oooOoo0) {
        C4441Oooo000 oooo000;
        if (oooOoo0.OooOOOo() == 0 && (oooOoo0.OooOOOo() & 128) != 0) {
            oooOoo0.OooOoo0(6);
            int HISPj7KHQ72 = oooOoo0.HISPj7KHQ7() / 4;
            int i = 0;
            while (true) {
                oooo000 = this.HISPj7KHQ7;
                if (i >= HISPj7KHQ72) {
                    break;
                }
                C4641OooOoOO oooOoOO = this.patScratch;
                oooOoo0.OyIbF7L6XB(oooOoOO.HISPj7KHQ7, 0, 4);
                oooOoOO.OooO0OO(0);
                int SJowARcXwM = this.patScratch.SJowARcXwM(16);
                this.patScratch.OooO0o0(3);
                if (SJowARcXwM == 0) {
                    this.patScratch.OooO0o0(13);
                } else {
                    int SJowARcXwM2 = this.patScratch.SJowARcXwM(13);
                    if (oooo000.tsPayloadReaders.get(SJowARcXwM2) == null) {
                        oooo000.tsPayloadReaders.put(SJowARcXwM2, new C4435OooOoO0(new C4440OooOooo(oooo000, SJowARcXwM2)));
                        C4441Oooo000.OyIbF7L6XB(oooo000);
                    }
                }
                i++;
            }
            if (oooo000.mode != 2) {
                oooo000.tsPayloadReaders.remove(0);
            }
        }
    }

    public final void Wja3o2vx62(C4649Oooo0OO oooo0OO, C4319OooO0oo oooO0oo, Oooo0 oooo0) {
    }
}
