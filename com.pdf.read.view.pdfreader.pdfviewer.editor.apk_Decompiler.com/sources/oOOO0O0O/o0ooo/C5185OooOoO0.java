package oOOO0O0O.o0Ooo;

import java.util.function.Function;
import java.util.stream.Stream;

/* renamed from: oOOO0O0O.o0Ooo.OooOoO0  reason: case insensitive filesystem */
public final /* synthetic */ class C5185OooOoO0 implements Function {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Function Wja3o2vx62;

    public /* synthetic */ C5185OooOoO0(Function function, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = function;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [java.util.function.Consumer, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v6, types: [java.util.function.Consumer, java.lang.Object] */
    public final Object apply(Object obj) {
        switch (this.HISPj7KHQ7) {
            case 0:
                Object apply = this.Wja3o2vx62.apply(obj);
                apply.getClass();
                return apply;
            case 1:
                return ((Stream) this.Wja3o2vx62.apply(obj)).peek(new Object());
            case 2:
                Object apply2 = this.Wja3o2vx62.apply(obj);
                apply2.getClass();
                return apply2;
            default:
                return ((Stream) this.Wja3o2vx62.apply(obj)).peek(new Object());
        }
    }
}
