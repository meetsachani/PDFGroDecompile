package kotlinx.serialization.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.C8605HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

final class TripleSerializer$descriptor$1 extends Lambda implements Function1<C8605HISPj7KHQ7, Unit> {
    final /* synthetic */ cWbN6pumKk this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TripleSerializer$descriptor$1(cWbN6pumKk cwbn6pumkk) {
        super(1);
        this.this$0 = cwbn6pumkk;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C8605HISPj7KHQ7) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull C8605HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "$this$buildClassSerialDescriptor");
        C8605HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7, "first", this.this$0.aSerializer.getDescriptor());
        C8605HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7, "second", this.this$0.bSerializer.getDescriptor());
        C8605HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7, "third", this.this$0.cSerializer.getDescriptor());
    }
}
