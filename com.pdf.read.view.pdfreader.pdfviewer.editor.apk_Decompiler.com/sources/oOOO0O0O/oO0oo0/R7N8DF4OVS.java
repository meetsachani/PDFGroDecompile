package oOOO0O0O.oO0oO0;

import java.util.RandomAccess;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class R7N8DF4OVS extends cWbN6pumKk implements RandomAccess {
    private int _size;
    private final int fromIndex;
    @NotNull
    private final cWbN6pumKk list;

    public R7N8DF4OVS(cWbN6pumKk cwbn6pumkk, int i, int i2) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "list");
        this.list = cwbn6pumkk;
        this.fromIndex = i;
        eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
        int size = cwbn6pumkk.size();
        eyd3oxazgv.getClass();
        eyd3OXAZgV.eyd3OXAZgV(i, i2, size);
        this._size = i2 - i;
    }

    public final Object get(int i) {
        eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
        int i2 = this._size;
        eyd3oxazgv.getClass();
        eyd3OXAZgV.HISPj7KHQ7(i, i2);
        return this.list.get(this.fromIndex + i);
    }

    public final int getSize() {
        return this._size;
    }
}
