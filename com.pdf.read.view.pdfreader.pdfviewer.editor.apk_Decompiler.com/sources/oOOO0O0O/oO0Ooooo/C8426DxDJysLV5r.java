package oOOO0O0O.oO0oOoOo;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.debug.internal.HISPj7KHQ7;
import oOOO0O0O.oO0oO0.OooO0OO;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoOo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C8426DxDJysLV5r extends OooO0OO {
    @NotNull
    private final Function2<Object, Object, Object> factory;
    public final /* synthetic */ HISPj7KHQ7 o0000OO0;

    public C8426DxDJysLV5r(HISPj7KHQ7 hISPj7KHQ7, Function2 function2) {
        this.o0000OO0 = hISPj7KHQ7;
        this.factory = function2;
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException("not implemented");
    }

    public final int getSize() {
        return this.o0000OO0.BsUTWEAMAI();
    }

    public final Iterator iterator() {
        C8434Wja3o2vx62 wja3o2vx62 = (C8434Wja3o2vx62) HISPj7KHQ7.core$volatile$FU.get(this.o0000OO0);
        Function2<Object, Object, Object> function2 = this.factory;
        wja3o2vx62.getClass();
        return new C8427HISPj7KHQ7(wja3o2vx62, function2);
    }
}
