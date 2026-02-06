package oOOO0O0O.o00OO0o;

import android.util.SparseArray;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2203Oooo0OO;
import oOOO0O0O.o00O0OoO.C2210OoooO00;

/* renamed from: oOOO0O0O.o00OO0o.OooOO0  reason: case insensitive filesystem */
public final class C2267OooOO0 implements C2186OooOOo {
    private final C2186OooOOo delegate;
    private final C2263OooO0o subtitleParserFactory;
    private final SparseArray<C2268OooOO0O> textTrackOutputs = new SparseArray<>();

    public C2267OooOO0(C2186OooOOo oooOOo, C2263OooO0o oooO0o) {
        this.delegate = oooOOo;
        this.subtitleParserFactory = oooO0o;
    }

    public final void HISPj7KHQ7() {
        for (int i = 0; i < this.textTrackOutputs.size(); i++) {
            this.textTrackOutputs.valueAt(i).cWbN6pumKk();
        }
    }

    public final void SJowARcXwM(C2203Oooo0OO oooo0OO) {
        this.delegate.SJowARcXwM(oooo0OO);
    }

    public final void endTracks() {
        this.delegate.endTracks();
    }

    public final C2210OoooO00 track(int i, int i2) {
        if (i2 != 3) {
            return this.delegate.track(i, i2);
        }
        C2268OooOO0O oooOO0O = this.textTrackOutputs.get(i);
        if (oooOO0O != null) {
            return oooOO0O;
        }
        C2268OooOO0O oooOO0O2 = new C2268OooOO0O(this.delegate.track(i, i2), this.subtitleParserFactory);
        this.textTrackOutputs.put(i, oooOO0O2);
        return oooOO0O2;
    }
}
