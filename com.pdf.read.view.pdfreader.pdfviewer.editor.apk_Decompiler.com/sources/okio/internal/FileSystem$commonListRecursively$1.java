package okio.internal;

import java.util.Iterator;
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

@C8241eyd3OXAZgV(c = "okio.internal.-FileSystem$commonListRecursively$1", f = "FileSystem.kt", l = {96}, m = "invokeSuspend")
/* renamed from: okio.internal.-FileSystem$commonListRecursively$1  reason: invalid class name */
final class FileSystem$commonListRecursively$1 extends RestrictedSuspendLambda implements Function2<C8312OooO0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8787OooOo $dir;
    final /* synthetic */ boolean $followSymlinks;
    final /* synthetic */ C8768OooO $this_commonListRecursively;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FileSystem$commonListRecursively$1(C8787OooOo oooOo, C8768OooO oooO, boolean z, C9872eyd3OXAZgV<? super FileSystem$commonListRecursively$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$dir = oooOo;
        this.$this_commonListRecursively = oooO;
        this.$followSymlinks = z;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        FileSystem$commonListRecursively$1 r0 = new FileSystem$commonListRecursively$1(this.$dir, this.$this_commonListRecursively, this.$followSymlinks, eyd3oxazgv);
        r0.L$0 = obj;
        return r0;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        OooO0o oooO0o;
        C8312OooO0OO oooO0OO;
        Iterator it2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            OooO0o oooO0o2 = new OooO0o();
            oooO0o2.addLast(this.$dir);
            oooO0OO = (C8312OooO0OO) this.L$0;
            oooO0o = oooO0o2;
            it2 = this.$this_commonListRecursively.SJowARcXwM(this.$dir).iterator();
        } else if (i == 1) {
            it2 = (Iterator) this.L$2;
            Wja3o2vx62.Wja3o2vx62(obj);
            oooO0o = (OooO0o) this.L$1;
            oooO0OO = (C8312OooO0OO) this.L$0;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (it2.hasNext()) {
            C8768OooO oooO = this.$this_commonListRecursively;
            boolean z = this.$followSymlinks;
            this.L$0 = oooO0OO;
            this.L$1 = oooO0o;
            this.L$2 = it2;
            this.label = 1;
            if (HISPj7KHQ7.HISPj7KHQ7(oooO0OO, oooO, oooO0o, (C8787OooOo) it2.next(), z, false, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull C8312OooO0OO oooO0OO, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((FileSystem$commonListRecursively$1) create(oooO0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
