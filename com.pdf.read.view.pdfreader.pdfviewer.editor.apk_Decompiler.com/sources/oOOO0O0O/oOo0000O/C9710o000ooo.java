package oOOO0O0O.oOo0000O;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oOo0000O.o000ooo  reason: case insensitive filesystem */
public final class C9710o000ooo {
    public final int BsUTWEAMAI;
    public final Collection DxDJysLV5r;
    public final boolean HISPj7KHQ7;
    public final o00 R7N8DF4OVS;
    public final boolean SJowARcXwM;
    public final List Wja3o2vx62;
    public final boolean cWbN6pumKk;
    public final Collection eyd3OXAZgV;

    public C9710o000ooo(List list, Collection collection, Collection collection2, o00 o00, boolean z, boolean z2, boolean z3, int i) {
        this.Wja3o2vx62 = list;
        C5505OooOOO0.OoooO0O(collection, "drainedSubstreams");
        this.eyd3OXAZgV = collection;
        this.R7N8DF4OVS = o00;
        this.DxDJysLV5r = collection2;
        this.cWbN6pumKk = z;
        this.HISPj7KHQ7 = z2;
        this.SJowARcXwM = z3;
        this.BsUTWEAMAI = i;
        boolean z4 = false;
        C5505OooOOO0.OoooOoO(!z2 || list == null, "passThrough should imply buffer is null");
        C5505OooOOO0.OoooOoO(!z2 || o00 != null, "passThrough should imply winningSubstream != null");
        C5505OooOOO0.OoooOoO(!z2 || (collection.size() == 1 && collection.contains(o00)) || (collection.size() == 0 && o00.Wja3o2vx62), "passThrough should imply winningSubstream is drained");
        C5505OooOOO0.OoooOoO((!z || o00 != null) ? true : z4, "cancelled should imply committed");
    }

    public final C9710o000ooo BsUTWEAMAI(o00 o00) {
        List list;
        boolean z = true;
        C5505OooOOO0.OoooOoO(!this.HISPj7KHQ7, "Already passThrough");
        boolean z2 = o00.Wja3o2vx62;
        Collection collection = this.eyd3OXAZgV;
        if (!z2) {
            if (collection.isEmpty()) {
                collection = Collections.singletonList(o00);
            } else {
                ArrayList arrayList = new ArrayList(collection);
                arrayList.add(o00);
                collection = Collections.unmodifiableCollection(arrayList);
            }
        }
        Collection collection2 = collection;
        o00 o002 = this.R7N8DF4OVS;
        boolean z3 = o002 != null;
        if (z3) {
            if (o002 != o00) {
                z = false;
            }
            C5505OooOOO0.OoooOoO(z, "Another RPC attempt has already committed");
            list = null;
        } else {
            list = this.Wja3o2vx62;
        }
        return new C9710o000ooo(list, collection2, this.DxDJysLV5r, this.R7N8DF4OVS, this.cWbN6pumKk, z3, this.SJowARcXwM, this.BsUTWEAMAI);
    }

    public final C9710o000ooo DxDJysLV5r(o00 o00) {
        o00.Wja3o2vx62 = true;
        Collection collection = this.eyd3OXAZgV;
        if (!collection.contains(o00)) {
            return this;
        }
        ArrayList arrayList = new ArrayList(collection);
        arrayList.remove(o00);
        return new C9710o000ooo(this.Wja3o2vx62, Collections.unmodifiableCollection(arrayList), this.DxDJysLV5r, this.R7N8DF4OVS, this.cWbN6pumKk, this.HISPj7KHQ7, this.SJowARcXwM, this.BsUTWEAMAI);
    }

    public final C9710o000ooo HISPj7KHQ7(o00 o00) {
        Collection unmodifiableCollection;
        C5505OooOOO0.OoooOoO(!this.SJowARcXwM, "hedging frozen");
        C5505OooOOO0.OoooOoO(this.R7N8DF4OVS == null, "already committed");
        Collection collection = this.DxDJysLV5r;
        if (collection == null) {
            unmodifiableCollection = Collections.singleton(o00);
        } else {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.add(o00);
            unmodifiableCollection = Collections.unmodifiableCollection(arrayList);
        }
        return new C9710o000ooo(this.Wja3o2vx62, this.eyd3OXAZgV, unmodifiableCollection, this.R7N8DF4OVS, this.cWbN6pumKk, this.HISPj7KHQ7, this.SJowARcXwM, this.BsUTWEAMAI + 1);
    }

    public final C9710o000ooo Wja3o2vx62(o00 o00) {
        ArrayList arrayList = new ArrayList(this.DxDJysLV5r);
        arrayList.remove(o00);
        return new C9710o000ooo(this.Wja3o2vx62, this.eyd3OXAZgV, Collections.unmodifiableCollection(arrayList), this.R7N8DF4OVS, this.cWbN6pumKk, this.HISPj7KHQ7, this.SJowARcXwM, this.BsUTWEAMAI);
    }

    public final C9710o000ooo eyd3OXAZgV(o00 o00, o00 o002) {
        ArrayList arrayList = new ArrayList(this.DxDJysLV5r);
        arrayList.remove(o00);
        arrayList.add(o002);
        return new C9710o000ooo(this.Wja3o2vx62, this.eyd3OXAZgV, Collections.unmodifiableCollection(arrayList), this.R7N8DF4OVS, this.cWbN6pumKk, this.HISPj7KHQ7, this.SJowARcXwM, this.BsUTWEAMAI);
    }
}
