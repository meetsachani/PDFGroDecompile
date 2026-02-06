package oOOO0O0O.oO0oO0;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oO0.OooOOoo  reason: case insensitive filesystem */
public final class C8185OooOOoo implements Iterable, C8271HISPj7KHQ7 {
    @NotNull
    private final Function0<Iterator<Object>> iteratorFactory;

    public C8185OooOOoo(Oooo000 oooo000) {
        this.iteratorFactory = oooo000;
    }

    public final Iterator iterator() {
        return new OooOo00(this.iteratorFactory.invoke());
    }
}
