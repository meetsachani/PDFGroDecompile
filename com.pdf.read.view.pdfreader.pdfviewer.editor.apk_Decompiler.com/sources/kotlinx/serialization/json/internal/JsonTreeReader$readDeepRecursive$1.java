package kotlinx.serialization.json.internal;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.serialization.json.Wja3o2vx62;
import oOOO0O0O.oO0oO00o.C8221eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0ooO0O.C8716HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", f = "JsonTreeReader.kt", l = {115}, m = "invokeSuspend")
final class JsonTreeReader$readDeepRecursive$1 extends RestrictedSuspendLambda implements Function3<C8221eyd3OXAZgV, Unit, C9872eyd3OXAZgV<? super Wja3o2vx62>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DxDJysLV5r this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public JsonTreeReader$readDeepRecursive$1(DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super JsonTreeReader$readDeepRecursive$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.this$0 = dxDJysLV5r;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            C8221eyd3OXAZgV eyd3oxazgv = (C8221eyd3OXAZgV) this.L$0;
            byte OooOO0o = this.this$0.lexer.OooOO0o();
            if (OooOO0o == 1) {
                return this.this$0.BsUTWEAMAI(true);
            }
            if (OooOO0o == 0) {
                return this.this$0.BsUTWEAMAI(false);
            }
            if (OooOO0o == 6) {
                DxDJysLV5r dxDJysLV5r = this.this$0;
                this.label = 1;
                obj = DxDJysLV5r.Wja3o2vx62(dxDJysLV5r, eyd3oxazgv, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (OooOO0o == 8) {
                return this.this$0.DxDJysLV5r();
            } else {
                C8716HISPj7KHQ7.OooO0oO(this.this$0.lexer, "Can't begin reading element, unexpected token", 0, (String) null, 6);
                throw null;
            }
        } else if (i == 1) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return (Wja3o2vx62) obj;
    }

    @Nullable
    public final Object invoke(@NotNull C8221eyd3OXAZgV eyd3oxazgv, @NotNull Unit unit, @Nullable C9872eyd3OXAZgV<? super Wja3o2vx62> eyd3oxazgv2) {
        JsonTreeReader$readDeepRecursive$1 jsonTreeReader$readDeepRecursive$1 = new JsonTreeReader$readDeepRecursive$1(this.this$0, eyd3oxazgv2);
        jsonTreeReader$readDeepRecursive$1.L$0 = eyd3oxazgv;
        return jsonTreeReader$readDeepRecursive$1.invokeSuspend(Unit.INSTANCE);
    }
}
