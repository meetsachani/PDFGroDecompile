package oOOO0O0O.o0O00OO;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import oOOO0O0O.o0O0O0oO.C3767cWbN6pumKk;
import oOOO0O0O.o0O0OO0O.R7N8DF4OVS;

/* renamed from: oOOO0O0O.o0O00OO.OooOOo  reason: case insensitive filesystem */
public final class C3618OooOOo implements Iterable {
    private final List<C3619OooOOo0> callbacksAndExecutors;

    public C3618OooOOo(ArrayList arrayList) {
        this.callbacksAndExecutors = arrayList;
    }

    public final void BsUTWEAMAI(C3767cWbN6pumKk cwbn6pumkk) {
        this.callbacksAndExecutors.remove(new C3619OooOOo0(cwbn6pumkk, R7N8DF4OVS.HISPj7KHQ7()));
    }

    public final C3618OooOOo DxDJysLV5r() {
        return new C3618OooOOo(new ArrayList(this.callbacksAndExecutors));
    }

    public final void HISPj7KHQ7(C3767cWbN6pumKk cwbn6pumkk, Executor executor) {
        this.callbacksAndExecutors.add(new C3619OooOOo0(cwbn6pumkk, executor));
    }

    public final boolean Wja3o2vx62(C3767cWbN6pumKk cwbn6pumkk) {
        return this.callbacksAndExecutors.contains(new C3619OooOOo0(cwbn6pumkk, R7N8DF4OVS.HISPj7KHQ7()));
    }

    public final void clear() {
        this.callbacksAndExecutors.clear();
    }

    public final boolean isEmpty() {
        return this.callbacksAndExecutors.isEmpty();
    }

    public final Iterator iterator() {
        return this.callbacksAndExecutors.iterator();
    }

    public final int size() {
        return this.callbacksAndExecutors.size();
    }
}
