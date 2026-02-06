package oOOO0O0O.o00OOO;

import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1918OooOo0O;
import oOOO0O0O.o00O00O.OooOOOO;
import oOOO0O0O.o00O0OoO.C2186OooOOo;

/* renamed from: oOOO0O0O.o00OOO.Oooo00O  reason: case insensitive filesystem */
public final class C2315Oooo00O implements C2310OooOoOO {
    public final /* synthetic */ Oooo0 HISPj7KHQ7;
    private final OooOOOO patScratch = new OooOOOO(new byte[4], 4);

    public C2315Oooo00O(Oooo0 oooo0) {
        this.HISPj7KHQ7 = oooo0;
    }

    public final void HISPj7KHQ7(C1918OooOo0O oooOo0O, C2186OooOOo oooOOo, C2319Oooo0o oooo0o) {
    }

    public final void Wja3o2vx62(C1913OooOOOo oooOOOo) {
        Oooo0 oooo0;
        if (oooOOOo.OooOOo() == 0 && (oooOOOo.OooOOo() & 128) != 0) {
            oooOOOo.OooOooo(6);
            int HISPj7KHQ72 = oooOOOo.HISPj7KHQ7() / 4;
            int i = 0;
            while (true) {
                oooo0 = this.HISPj7KHQ7;
                if (i >= HISPj7KHQ72) {
                    break;
                }
                OooOOOO oooOOOO = this.patScratch;
                oooOOOo.OooO00o(oooOOOO.HISPj7KHQ7, 0, 4);
                oooOOOO.OooO0o0(0);
                int SJowARcXwM = this.patScratch.SJowARcXwM(16);
                this.patScratch.OooO0oO(3);
                if (SJowARcXwM == 0) {
                    this.patScratch.OooO0oO(13);
                } else {
                    int SJowARcXwM2 = this.patScratch.SJowARcXwM(13);
                    if (oooo0.tsPayloadReaders.get(SJowARcXwM2) == null) {
                        oooo0.tsPayloadReaders.put(SJowARcXwM2, new C2312OooOoo0(new C2316Oooo00o(oooo0, SJowARcXwM2)));
                        Oooo0.OooO0O0(oooo0);
                    }
                }
                i++;
            }
            if (oooo0.mode != 2) {
                oooo0.tsPayloadReaders.remove(0);
            }
        }
    }
}
