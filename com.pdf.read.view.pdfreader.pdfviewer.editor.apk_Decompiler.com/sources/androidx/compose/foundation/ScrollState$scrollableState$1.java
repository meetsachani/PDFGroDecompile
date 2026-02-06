package androidx.compose.foundation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

final class ScrollState$scrollableState$1 extends Lambda implements Function1<Float, Float> {
    final /* synthetic */ C0290OooO0Oo this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ScrollState$scrollableState$1(C0290OooO0Oo oooO0Oo) {
        super(1);
        this.this$0 = oooO0Oo;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).floatValue());
    }

    public final Float invoke(float f) {
        float DxDJysLV5r = this.this$0.accumulator + ((float) this.this$0.OyIbF7L6XB()) + f;
        float Oooo = C6676OooO0o.Oooo(DxDJysLV5r, 0.0f, (float) this.this$0.SJowARcXwM());
        boolean z = !(DxDJysLV5r == Oooo);
        float OyIbF7L6XB = Oooo - ((float) this.this$0.OyIbF7L6XB());
        int OoooOO0 = C8275HISPj7KHQ7.OoooOO0(OyIbF7L6XB);
        C0290OooO0Oo oooO0Oo = this.this$0;
        oooO0Oo.OooO0O0(oooO0Oo.OyIbF7L6XB() + OoooOO0);
        this.this$0.accumulator = OyIbF7L6XB - ((float) OoooOO0);
        if (z) {
            f = OyIbF7L6XB;
        }
        return Float.valueOf(f);
    }
}
