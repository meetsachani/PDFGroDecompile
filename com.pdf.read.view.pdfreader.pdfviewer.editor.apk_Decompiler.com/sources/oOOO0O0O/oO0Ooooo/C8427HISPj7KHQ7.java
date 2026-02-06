package oOOO0O0O.oO0oOoOo;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8427HISPj7KHQ7 implements Iterator, C8271HISPj7KHQ7 {
    @NotNull
    private final Function2<Object, Object, Object> factory;
    private int index = -1;
    private Object key;
    public final /* synthetic */ C8434Wja3o2vx62 o0000OO0;
    private Object value;

    public C8427HISPj7KHQ7(C8434Wja3o2vx62 wja3o2vx62, Function2 function2) {
        this.o0000OO0 = wja3o2vx62;
        this.factory = function2;
        HISPj7KHQ7();
    }

    public final void HISPj7KHQ7() {
        Object obj;
        while (true) {
            int i = this.index + 1;
            this.index = i;
            C8434Wja3o2vx62 wja3o2vx62 = this.o0000OO0;
            if (i < wja3o2vx62.allocated) {
                C8428OooO00o oooO00o = (C8428OooO00o) wja3o2vx62.keys.get(this.index);
                if (!(oooO00o == null || (obj = oooO00o.get()) == null)) {
                    this.key = obj;
                    Object obj2 = wja3o2vx62.values.get(this.index);
                    if (obj2 instanceof C8429OooO0O0) {
                        obj2 = ((C8429OooO0O0) obj2).HISPj7KHQ7;
                    }
                    if (obj2 != null) {
                        this.value = obj2;
                        return;
                    }
                }
            } else {
                return;
            }
        }
    }

    public final boolean hasNext() {
        return this.index < this.o0000OO0.allocated;
    }

    public final Object next() {
        if (this.index < this.o0000OO0.allocated) {
            Function2<Object, Object, Object> function2 = this.factory;
            Object obj = this.key;
            if (obj != null) {
                Object obj2 = this.value;
                if (obj2 != null) {
                    Object invoke = function2.invoke(obj, obj2);
                    HISPj7KHQ7();
                    return invoke;
                }
                C8255OooO0o0.Ooooo00("value");
                throw null;
            }
            C8255OooO0o0.Ooooo00("key");
            throw null;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException("not implemented");
    }
}
