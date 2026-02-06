package oOOO0O0O.o00oO0o;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00O0O.SJowARcXwM;

/* renamed from: oOOO0O0O.o00oO0o.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C2997HISPj7KHQ7 implements C2996DxDJysLV5r {
    private Object current;
    private final Object root;
    private final List<Object> stack = new ArrayList();

    public C2997HISPj7KHQ7(Object obj) {
        this.root = obj;
        this.current = obj;
    }

    public abstract void OooO00o();

    public final Object OyIbF7L6XB() {
        return this.root;
    }

    public final void SJowARcXwM() {
        if (!this.stack.isEmpty()) {
            List<Object> list = this.stack;
            this.current = list.remove(list.size() - 1);
            return;
        }
        SJowARcXwM.Oooo00o("empty stack");
        throw null;
    }

    public final Object Wja3o2vx62() {
        return this.current;
    }

    public final void cWbN6pumKk(Object obj) {
        this.stack.add(this.current);
        this.current = obj;
    }

    public final void clear() {
        this.stack.clear();
        this.current = this.root;
        OooO00o();
    }
}
