package oOOO0O0O.o00OoO;

import android.database.Observable;

/* renamed from: oOOO0O0O.o00OoO.OoooOOo  reason: case insensitive filesystem */
public final class C2426OoooOOo extends Observable {
    public final void BsUTWEAMAI(int i, int i2) {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((C2427OoooOo0) this.mObservers.get(size)).onItemRangeInserted(i, i2);
        }
    }

    public final void DxDJysLV5r(int i, int i2, Object obj) {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((C2427OoooOo0) this.mObservers.get(size)).onItemRangeChanged(i, i2, obj);
        }
    }

    public final boolean HISPj7KHQ7() {
        return !this.mObservers.isEmpty();
    }

    public final void R7N8DF4OVS(int i, int i2) {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((C2427OoooOo0) this.mObservers.get(size)).onItemRangeRemoved(i, i2);
        }
    }

    public final void Wja3o2vx62() {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((C2427OoooOo0) this.mObservers.get(size)).onChanged();
        }
    }

    public final void cWbN6pumKk() {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((C2427OoooOo0) this.mObservers.get(size)).onStateRestorationPolicyChanged();
        }
    }

    public final void eyd3OXAZgV(int i, int i2) {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((C2427OoooOo0) this.mObservers.get(size)).onItemRangeMoved(i, i2, 1);
        }
    }
}
