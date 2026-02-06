package oOOO0O0O.oO0O0oOo;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0O0oOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7728HISPj7KHQ7 {
    @NotNull
    private static final List<Object> SharedArrayList = new ArrayList();
    @NotNull
    private List<Function3<C7730eyd3OXAZgV, Object, C9872eyd3OXAZgV<? super Unit>, Object>> interceptors;
    @NotNull
    private final BsUTWEAMAI phase;
    @NotNull
    private final OyIbF7L6XB relation;
    private boolean shared = true;

    public C7728HISPj7KHQ7(BsUTWEAMAI bsUTWEAMAI, OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "phase");
        List<Object> list = SharedArrayList;
        C8255OooO0o0.OooOO0O(list, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Function3<io.ktor.util.pipeline.PipelineContext<TSubject of io.ktor.util.pipeline.PhaseContent, Call of io.ktor.util.pipeline.PhaseContent>, TSubject of io.ktor.util.pipeline.PhaseContent, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>{ io.ktor.util.pipeline.PipelineKt.PipelineInterceptorFunction<TSubject of io.ktor.util.pipeline.PhaseContent, Call of io.ktor.util.pipeline.PhaseContent> }>");
        List<Function3<C7730eyd3OXAZgV, Object, C9872eyd3OXAZgV<? super Unit>, Object>> OooO00o = C8259OooOO0O.OooO00o(list);
        C8255OooO0o0.OooOOO0(OooO00o, "interceptors");
        this.phase = bsUTWEAMAI;
        this.relation = oyIbF7L6XB;
        this.interceptors = OooO00o;
        if (!list.isEmpty()) {
            throw new IllegalStateException("The shared empty array list has been modified".toString());
        }
    }

    public final boolean BsUTWEAMAI() {
        return this.interceptors.isEmpty();
    }

    public final OyIbF7L6XB DxDJysLV5r() {
        return this.relation;
    }

    public final void HISPj7KHQ7(Function3 function3) {
        if (this.shared) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.interceptors);
            this.interceptors = arrayList;
            this.shared = false;
        }
        this.interceptors.add(function3);
    }

    public final List R7N8DF4OVS() {
        this.shared = true;
        return this.interceptors;
    }

    public final void Wja3o2vx62(ArrayList arrayList) {
        List<Function3<C7730eyd3OXAZgV, Object, C9872eyd3OXAZgV<? super Unit>, Object>> list = this.interceptors;
        arrayList.ensureCapacity(list.size() + arrayList.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(list.get(i));
        }
    }

    public final BsUTWEAMAI eyd3OXAZgV() {
        return this.phase;
    }

    public final String toString() {
        return "Phase `" + this.phase.HISPj7KHQ7() + "`, " + this.interceptors.size() + " handlers";
    }
}
