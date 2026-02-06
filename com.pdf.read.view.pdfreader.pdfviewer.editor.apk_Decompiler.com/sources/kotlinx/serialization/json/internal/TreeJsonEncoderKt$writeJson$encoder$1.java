package kotlinx.serialization.json.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.serialization.json.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class TreeJsonEncoderKt$writeJson$encoder$1 extends Lambda implements Function1<Wja3o2vx62, Unit> {
    final /* synthetic */ Ref$ObjectRef<Wja3o2vx62> $result;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TreeJsonEncoderKt$writeJson$encoder$1(Ref$ObjectRef<Wja3o2vx62> ref$ObjectRef) {
        super(1);
        this.$result = ref$ObjectRef;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Wja3o2vx62) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "it");
        this.$result.element = wja3o2vx62;
    }
}
