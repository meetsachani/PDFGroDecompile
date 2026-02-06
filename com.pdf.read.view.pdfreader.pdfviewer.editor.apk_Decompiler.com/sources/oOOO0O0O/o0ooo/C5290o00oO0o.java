package oOOO0O0O.o0Ooo;

import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.ImmutableSortedMultiset;
import java.util.function.ToIntFunction;

/* renamed from: oOOO0O0O.o0Ooo.o00oO0o  reason: case insensitive filesystem */
public final /* synthetic */ class C5290o00oO0o implements ToIntFunction {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C5290o00oO0o(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final int applyAsInt(Object obj) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return ImmutableMultiset.lambda$toImmutableMultiset$0(obj);
            default:
                return ImmutableSortedMultiset.lambda$toImmutableSortedMultiset$0(obj);
        }
    }
}
