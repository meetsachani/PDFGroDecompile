package oOOO0O0O.o0Ooo;

import com.google.common.collect.C4906OooOooo;
import com.google.common.collect.C4914Oooo0oO;
import com.google.common.collect.C4917OoooO0;
import com.google.common.collect.C4919OoooO0O;
import com.google.common.collect.Oooo000;
import com.google.common.collect.Range;
import java.util.Collection;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Stream;

public final /* synthetic */ class OooOo implements BiConsumer {
    public final /* synthetic */ Function o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Function o0000OOO;

    public /* synthetic */ OooOo(Function function, Function function2, int i) {
        this.o0000OO0 = i;
        this.o0000OO = function;
        this.o0000OOO = function2;
    }

    public final void accept(Object obj, Object obj2) {
        switch (this.o0000OO0) {
            case 0:
                ((C4914Oooo0oO) obj).eyd3OXAZgV((Range) this.o0000OO.apply(obj2), this.o0000OOO.apply(obj2));
                return;
            case 1:
                ((Oooo000) obj).R7N8DF4OVS(this.o0000OO.apply(obj2), this.o0000OOO.apply(obj2));
                return;
            case 2:
                ((o00Ooo) obj).cWbN6pumKk(this.o0000OO.apply(obj2), this.o0000OOO.apply(obj2));
                return;
            case 3:
                ((C4917OoooO0) obj).cWbN6pumKk(this.o0000OO.apply(obj2), this.o0000OOO.apply(obj2));
                return;
            case 4:
                Collection collection = ((o000OO0O) obj).get(this.o0000OO.apply(obj2));
                Objects.requireNonNull(collection);
                ((Stream) this.o0000OOO.apply(obj2)).forEachOrdered(new C5187OooOoo(collection));
                return;
            case 5:
                ((C4919OoooO0O) obj).OooO0OO(this.o0000OO.apply(obj2), this.o0000OOO.apply(obj2));
                return;
            default:
                ((C4906OooOooo) obj).OooO0OO(this.o0000OO.apply(obj2), this.o0000OOO.apply(obj2));
                return;
        }
    }
}
