package kotlinx.coroutines.channels;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOooo.C8525OooO0oO;
import org.jetbrains.annotations.Nullable;

final class ChannelsKt__DeprecatedKt$consumesAll$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ C8525OooO0oO[] $channels;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$consumesAll$1(C8525OooO0oO[] oooO0oOArr) {
        super(1);
        this.$channels = oooO0oOArr;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        Throwable th2 = null;
        for (C8525OooO0oO DxDJysLV5r : this.$channels) {
            try {
                Wja3o2vx62.DxDJysLV5r(DxDJysLV5r, th);
            } catch (Throwable th3) {
                if (th2 == null) {
                    th2 = th3;
                } else {
                    C6887OooO0oo.OooO0O0(th2, th3);
                }
            }
        }
        if (th2 != null) {
            throw th2;
        }
    }
}
