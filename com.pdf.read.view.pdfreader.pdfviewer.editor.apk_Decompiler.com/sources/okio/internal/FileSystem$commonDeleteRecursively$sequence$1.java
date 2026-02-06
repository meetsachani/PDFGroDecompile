package okio.internal;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0.OooO0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOOoo.C8312OooO0OO;
import oOOO0O0O.oO0oooOO.C8768OooO;
import oOOO0O0O.oO0oooOO.C8787OooOo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "okio.internal.-FileSystem$commonDeleteRecursively$sequence$1", f = "FileSystem.kt", l = {75}, m = "invokeSuspend")
/* renamed from: okio.internal.-FileSystem$commonDeleteRecursively$sequence$1  reason: invalid class name */
final class FileSystem$commonDeleteRecursively$sequence$1 extends RestrictedSuspendLambda implements Function2<C8312OooO0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8787OooOo $fileOrDirectory;
    final /* synthetic */ C8768OooO $this_commonDeleteRecursively;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FileSystem$commonDeleteRecursively$sequence$1(C8768OooO oooO, C8787OooOo oooOo, C9872eyd3OXAZgV<? super FileSystem$commonDeleteRecursively$sequence$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_commonDeleteRecursively = oooO;
        this.$fileOrDirectory = oooOo;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        FileSystem$commonDeleteRecursively$sequence$1 r0 = new FileSystem$commonDeleteRecursively$sequence$1(this.$this_commonDeleteRecursively, this.$fileOrDirectory, eyd3oxazgv);
        r0.L$0 = obj;
        return r0;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8768OooO oooO = this.$this_commonDeleteRecursively;
            OooO0o oooO0o = new OooO0o();
            C8787OooOo oooOo = this.$fileOrDirectory;
            this.label = 1;
            if (HISPj7KHQ7.HISPj7KHQ7((C8312OooO0OO) this.L$0, oooO, oooO0o, oooOo, false, true, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull C8312OooO0OO oooO0OO, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((FileSystem$commonDeleteRecursively$sequence$1) create(oooO0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
