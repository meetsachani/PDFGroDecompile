package oOOO0O0O.o0OoO0o;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.o000OooO.C1501BsUTWEAMAI;
import oOOO0O0O.o000OooO.C1502DxDJysLV5r;

/* renamed from: oOOO0O0O.o0OoO0o.cWbN6pumKk  reason: case insensitive filesystem */
public final class C3465cWbN6pumKk {
    private final C0787OooOOo mGraph = new C0787OooOOo();
    private final C1502DxDJysLV5r mListPool = new C1501BsUTWEAMAI(10);
    private final ArrayList<Object> mSortResult = new ArrayList<>();
    private final HashSet<Object> mSortTmpMarked = new HashSet<>();

    public final void BsUTWEAMAI(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (!arrayList.contains(obj)) {
            if (!hashSet.contains(obj)) {
                hashSet.add(obj);
                ArrayList arrayList2 = (ArrayList) this.mGraph.get(obj);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    for (int i = 0; i < size; i++) {
                        BsUTWEAMAI(arrayList2.get(i), arrayList, hashSet);
                    }
                }
                hashSet.remove(obj);
                arrayList.add(obj);
                return;
            }
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
    }

    public final boolean DxDJysLV5r(View view) {
        return this.mGraph.containsKey(view);
    }

    public final void HISPj7KHQ7(View view, View view2) {
        if (!this.mGraph.containsKey(view) || !this.mGraph.containsKey(view2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList arrayList = (ArrayList) this.mGraph.get(view);
        if (arrayList == null) {
            arrayList = (ArrayList) this.mListPool.Wja3o2vx62();
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            this.mGraph.put(view, arrayList);
        }
        arrayList.add(view2);
    }

    public final boolean OyIbF7L6XB(View view) {
        int size = this.mGraph.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList = (ArrayList) this.mGraph.OooO0OO(i);
            if (arrayList != null && arrayList.contains(view)) {
                return true;
            }
        }
        return false;
    }

    public final List R7N8DF4OVS(Object obj) {
        return (List) this.mGraph.get(obj);
    }

    public final ArrayList SJowARcXwM() {
        this.mSortResult.clear();
        this.mSortTmpMarked.clear();
        int size = this.mGraph.size();
        for (int i = 0; i < size; i++) {
            BsUTWEAMAI(this.mGraph.SJowARcXwM(i), this.mSortResult, this.mSortTmpMarked);
        }
        return this.mSortResult;
    }

    public final void Wja3o2vx62(View view) {
        if (!this.mGraph.containsKey(view)) {
            this.mGraph.put(view, (Object) null);
        }
    }

    public final ArrayList cWbN6pumKk(Object obj) {
        int size = this.mGraph.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            ArrayList arrayList2 = (ArrayList) this.mGraph.OooO0OO(i);
            if (arrayList2 != null && arrayList2.contains(obj)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.mGraph.SJowARcXwM(i));
            }
        }
        return arrayList;
    }

    public final void eyd3OXAZgV() {
        int size = this.mGraph.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList = (ArrayList) this.mGraph.OooO0OO(i);
            if (arrayList != null) {
                arrayList.clear();
                this.mListPool.HISPj7KHQ7(arrayList);
            }
        }
        this.mGraph.clear();
    }
}
