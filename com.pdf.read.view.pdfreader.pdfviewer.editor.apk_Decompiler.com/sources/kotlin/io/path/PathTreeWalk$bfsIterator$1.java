package kotlin.io.path;

import java.nio.file.Path;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oO0.OooO0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOOoo.C8312OooO0OO;
import oOOO0O0O.oO0oOoOO.C8419BsUTWEAMAI;
import oOOO0O0O.oO0oOoOO.C8423Wja3o2vx62;
import oOOO0O0O.oO0oOoOO.C8424eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "kotlin.io.path.PathTreeWalk$bfsIterator$1", f = "PathTreeWalk.kt", l = {191, 197}, m = "invokeSuspend")
final class PathTreeWalk$bfsIterator$1 extends RestrictedSuspendLambda implements Function2<C8312OooO0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ C8419BsUTWEAMAI this$0;

    public PathTreeWalk$bfsIterator$1(C8419BsUTWEAMAI bsUTWEAMAI, C9872eyd3OXAZgV<? super PathTreeWalk$bfsIterator$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        PathTreeWalk$bfsIterator$1 pathTreeWalk$bfsIterator$1 = new PathTreeWalk$bfsIterator$1((C8419BsUTWEAMAI) null, eyd3oxazgv);
        pathTreeWalk$bfsIterator$1.L$0 = obj;
        return pathTreeWalk$bfsIterator$1;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8312OooO0OO oooO0OO = (C8312OooO0OO) this.L$0;
            new OooO0o();
            throw null;
        } else if (i == 1) {
            Path path = (Path) this.L$5;
            C2371HISPj7KHQ7.OooOo00(this.L$4);
            C8424eyd3OXAZgV eyd3oxazgv = (C8424eyd3OXAZgV) this.L$3;
            C8423Wja3o2vx62 wja3o2vx62 = (C8423Wja3o2vx62) this.L$2;
            OooO0o oooO0o = (OooO0o) this.L$1;
            C8312OooO0OO oooO0OO2 = (C8312OooO0OO) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
            throw null;
        } else if (i == 2) {
            C8423Wja3o2vx62 wja3o2vx622 = (C8423Wja3o2vx62) this.L$2;
            OooO0o oooO0o2 = (OooO0o) this.L$1;
            C8312OooO0OO oooO0OO3 = (C8312OooO0OO) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
            if (!(!oooO0o2.isEmpty())) {
                return Unit.INSTANCE;
            }
            C8424eyd3OXAZgV eyd3oxazgv2 = (C8424eyd3OXAZgV) oooO0o2.removeFirst();
            Path eyd3OXAZgV = eyd3oxazgv2.eyd3OXAZgV();
            if (eyd3oxazgv2.Wja3o2vx62() != null) {
                C3595DxDJysLV5r.OooOO0O(eyd3OXAZgV);
            }
            throw null;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(C8312OooO0OO oooO0OO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((PathTreeWalk$bfsIterator$1) create(oooO0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
