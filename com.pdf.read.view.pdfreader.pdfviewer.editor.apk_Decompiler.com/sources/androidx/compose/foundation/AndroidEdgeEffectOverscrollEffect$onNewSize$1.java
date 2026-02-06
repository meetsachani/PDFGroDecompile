package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

final class AndroidEdgeEffectOverscrollEffect$onNewSize$1 extends Lambda implements Function1<C1488OyIbF7L6XB, Unit> {
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidEdgeEffectOverscrollEffect$onNewSize$1(HISPj7KHQ7 hISPj7KHQ7) {
        super(1);
        this.this$0 = hISPj7KHQ7;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m39invokeozmzZPI(((C1488OyIbF7L6XB) obj).DxDJysLV5r());
        return Unit.INSTANCE;
    }

    /* renamed from: invoke-ozmzZPI  reason: not valid java name */
    public final void m39invokeozmzZPI(long j) {
        boolean z = !R7N8DF4OVS.DxDJysLV5r(C9591OooOO0o.Oooo0oo(j), this.this$0.containerSize);
        this.this$0.containerSize = C9591OooOO0o.Oooo0oo(j);
        if (z) {
            int i = (int) (j >> 32);
            int i2 = (int) (j & 4294967295L);
            this.this$0.topEffect.setSize(i, i2);
            this.this$0.bottomEffect.setSize(i, i2);
            this.this$0.leftEffect.setSize(i2, i);
            this.this$0.rightEffect.setSize(i2, i);
            this.this$0.topEffectNegation.setSize(i, i2);
            this.this$0.bottomEffectNegation.setSize(i, i2);
            this.this$0.leftEffectNegation.setSize(i2, i);
            this.this$0.rightEffectNegation.setSize(i2, i);
        }
        if (z) {
            this.this$0.OooOOO0();
            this.this$0.OooO0oo();
        }
    }
}
