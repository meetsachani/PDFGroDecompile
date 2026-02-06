package androidx.window.core;

import java.math.BigInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class Version$bigInteger$2 extends Lambda implements Function0<BigInteger> {
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Version$bigInteger$2(HISPj7KHQ7 hISPj7KHQ7) {
        super(0);
        this.this$0 = hISPj7KHQ7;
    }

    public final BigInteger invoke() {
        return BigInteger.valueOf((long) this.this$0.HISPj7KHQ7()).shiftLeft(32).or(BigInteger.valueOf((long) this.this$0.Wja3o2vx62())).shiftLeft(32).or(BigInteger.valueOf((long) this.this$0.eyd3OXAZgV()));
    }
}
