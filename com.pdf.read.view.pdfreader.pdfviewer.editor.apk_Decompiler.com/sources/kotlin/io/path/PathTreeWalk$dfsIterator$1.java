package kotlin.io.path;

import java.nio.file.Path;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oO0.OooO0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8312OooO0OO;
import oOOO0O0O.oO0oOoOO.C8419BsUTWEAMAI;
import oOOO0O0O.oO0oOoOO.C8423Wja3o2vx62;
import oOOO0O0O.oO0oOoOO.C8424eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "kotlin.io.path.PathTreeWalk$dfsIterator$1", f = "PathTreeWalk.kt", l = {191, 197, 210, 216}, m = "invokeSuspend")
final class PathTreeWalk$dfsIterator$1 extends RestrictedSuspendLambda implements Function2<C8312OooO0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ C8419BsUTWEAMAI this$0;

    public PathTreeWalk$dfsIterator$1(C8419BsUTWEAMAI bsUTWEAMAI, C9872eyd3OXAZgV<? super PathTreeWalk$dfsIterator$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        PathTreeWalk$dfsIterator$1 pathTreeWalk$dfsIterator$1 = new PathTreeWalk$dfsIterator$1((C8419BsUTWEAMAI) null, eyd3oxazgv);
        pathTreeWalk$dfsIterator$1.L$0 = obj;
        return pathTreeWalk$dfsIterator$1;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8312OooO0OO oooO0OO = (C8312OooO0OO) this.L$0;
            new OooO0o();
            throw null;
        } else if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    Path path = (Path) this.L$5;
                    C2371HISPj7KHQ7.OooOo00(this.L$4);
                    C8424eyd3OXAZgV eyd3oxazgv = (C8424eyd3OXAZgV) this.L$3;
                    C8423Wja3o2vx62 wja3o2vx62 = (C8423Wja3o2vx62) this.L$2;
                    OooO0o oooO0o = (OooO0o) this.L$1;
                    C8312OooO0OO oooO0OO2 = (C8312OooO0OO) this.L$0;
                    Wja3o2vx62.Wja3o2vx62(obj);
                    throw null;
                } else if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            C8423Wja3o2vx62 wja3o2vx622 = (C8423Wja3o2vx62) this.L$2;
            OooO0o oooO0o2 = (OooO0o) this.L$1;
            C8312OooO0OO oooO0OO3 = (C8312OooO0OO) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
            while (!oooO0o2.isEmpty()) {
                Iterator HISPj7KHQ7 = ((C8424eyd3OXAZgV) oooO0o2.last()).HISPj7KHQ7();
                C8255OooO0o0.OooOO0(HISPj7KHQ7);
                if (HISPj7KHQ7.hasNext()) {
                    C8424eyd3OXAZgV eyd3oxazgv2 = (C8424eyd3OXAZgV) HISPj7KHQ7.next();
                    Path eyd3OXAZgV = eyd3oxazgv2.eyd3OXAZgV();
                    if (eyd3oxazgv2.Wja3o2vx62() != null) {
                        C3595DxDJysLV5r.OooOO0O(eyd3OXAZgV);
                    }
                    throw null;
                }
                oooO0o2.removeLast();
            }
            return Unit.INSTANCE;
        } else {
            Path path2 = (Path) this.L$5;
            C2371HISPj7KHQ7.OooOo00(this.L$4);
            C8424eyd3OXAZgV eyd3oxazgv3 = (C8424eyd3OXAZgV) this.L$3;
            C8423Wja3o2vx62 wja3o2vx623 = (C8423Wja3o2vx62) this.L$2;
            OooO0o oooO0o3 = (OooO0o) this.L$1;
            C8312OooO0OO oooO0OO4 = (C8312OooO0OO) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
            throw null;
        }
    }

    public final Object invoke(C8312OooO0OO oooO0OO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((PathTreeWalk$dfsIterator$1) create(oooO0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
