package kotlinx.serialization;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oo0oo.C8605HISPj7KHQ7;

final class ContextualSerializer$descriptor$1 extends Lambda implements Function1<C8605HISPj7KHQ7, Unit> {
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ContextualSerializer$descriptor$1(HISPj7KHQ7 hISPj7KHQ7) {
        super(1);
        this.this$0 = hISPj7KHQ7;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C8605HISPj7KHQ7) obj);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000d, code lost:
        r0 = r0.getDescriptor();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(@org.jetbrains.annotations.NotNull oOOO0O0O.oO0oo0oo.C8605HISPj7KHQ7 r2) {
        /*
            r1 = this;
            java.lang.String r0 = "$this$buildSerialDescriptor"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            kotlinx.serialization.HISPj7KHQ7 r0 = r1.this$0
            kotlinx.serialization.KSerializer r0 = r0.fallbackSerializer
            if (r0 == 0) goto L_0x0018
            kotlinx.serialization.descriptors.SerialDescriptor r0 = r0.getDescriptor()
            if (r0 == 0) goto L_0x0018
            java.util.List r0 = r0.getAnnotations()
            goto L_0x0019
        L_0x0018:
            r0 = 0
        L_0x0019:
            if (r0 != 0) goto L_0x001d
            kotlin.collections.EmptyList r0 = kotlin.collections.EmptyList.INSTANCE
        L_0x001d:
            r2.cWbN6pumKk(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.ContextualSerializer$descriptor$1.invoke(oOOO0O0O.oO0oo0oo.HISPj7KHQ7):void");
    }
}
