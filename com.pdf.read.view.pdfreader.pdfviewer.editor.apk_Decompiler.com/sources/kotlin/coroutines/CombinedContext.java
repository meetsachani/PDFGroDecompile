package kotlin.coroutines;

import com.ironsource.d9;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0o0OOOO.C6290eyd3OXAZgV;
import oOOO0O0O.o0oOo0OO.C6355eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CombinedContext implements C9869SJowARcXwM, Serializable {
    @NotNull
    private final C9868R7N8DF4OVS element;
    @NotNull
    private final C9869SJowARcXwM left;

    public static final class Serialized implements Serializable {
        @NotNull
        public static final HISPj7KHQ7 Companion = new Object();
        private static final long serialVersionUID = 0;
        @NotNull
        private final C9869SJowARcXwM[] elements;

        public Serialized(@NotNull C9869SJowARcXwM[] sJowARcXwMArr) {
            C8255OooO0o0.OooOOO0(sJowARcXwMArr, "elements");
            this.elements = sJowARcXwMArr;
        }

        private final Object readResolve() {
            C9869SJowARcXwM[] sJowARcXwMArr = this.elements;
            C9869SJowARcXwM sJowARcXwM = EmptyCoroutineContext.INSTANCE;
            for (C9869SJowARcXwM plus : sJowARcXwMArr) {
                sJowARcXwM = sJowARcXwM.plus(plus);
            }
            return sJowARcXwM;
        }

        @NotNull
        public final C9869SJowARcXwM[] getElements() {
            return this.elements;
        }
    }

    public CombinedContext(@NotNull C9869SJowARcXwM sJowARcXwM, @NotNull C9868R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "left");
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "element");
        this.left = sJowARcXwM;
        this.element = r7n8df4ovs;
    }

    private final boolean contains(C9868R7N8DF4OVS r7n8df4ovs) {
        return C8255OooO0o0.OooO0o(get(r7n8df4ovs.getKey()), r7n8df4ovs);
    }

    private final boolean containsAll(CombinedContext combinedContext) {
        while (contains(combinedContext.element)) {
            C9869SJowARcXwM sJowARcXwM = combinedContext.left;
            if (sJowARcXwM instanceof CombinedContext) {
                combinedContext = (CombinedContext) sJowARcXwM;
            } else {
                C8255OooO0o0.OooOO0O(sJowARcXwM, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return contains((C9868R7N8DF4OVS) sJowARcXwM);
            }
        }
        return false;
    }

    private final int size() {
        int i = 2;
        CombinedContext combinedContext = this;
        while (true) {
            C9869SJowARcXwM sJowARcXwM = combinedContext.left;
            combinedContext = sJowARcXwM instanceof CombinedContext ? (CombinedContext) sJowARcXwM : null;
            if (combinedContext == null) {
                return i;
            }
            i++;
        }
    }

    /* access modifiers changed from: private */
    public static final String toString$lambda$2(String str, C9868R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(str, "acc");
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "element");
        if (str.length() == 0) {
            return r7n8df4ovs.toString();
        }
        return str + ", " + r7n8df4ovs;
    }

    private final Object writeReplace() {
        int size = size();
        C9869SJowARcXwM[] sJowARcXwMArr = new C9869SJowARcXwM[size];
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        fold(Unit.INSTANCE, new C6355eyd3OXAZgV(4, sJowARcXwMArr, ref$IntRef));
        if (ref$IntRef.element == size) {
            return new Serialized(sJowARcXwMArr);
        }
        throw new IllegalStateException("Check failed.");
    }

    /* access modifiers changed from: private */
    public static final Unit writeReplace$lambda$3(C9869SJowARcXwM[] sJowARcXwMArr, Ref$IntRef ref$IntRef, Unit unit, C9868R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(unit, "<unused var>");
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "element");
        int i = ref$IntRef.element;
        ref$IntRef.element = i + 1;
        sJowARcXwMArr[i] = r7n8df4ovs;
        return Unit.INSTANCE;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof CombinedContext) {
                CombinedContext combinedContext = (CombinedContext) obj;
                if (combinedContext.size() != size() || !combinedContext.containsAll(this)) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public <R> R fold(R r, @NotNull Function2<? super R, ? super C9868R7N8DF4OVS, ? extends R> function2) {
        C8255OooO0o0.OooOOO0(function2, "operation");
        return function2.invoke(this.left.fold(r, function2), this.element);
    }

    @Nullable
    public <E extends C9868R7N8DF4OVS> E get(@NotNull C9871cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "key");
        CombinedContext combinedContext = this;
        while (true) {
            E e = combinedContext.element.get(cwbn6pumkk);
            if (e != null) {
                return e;
            }
            C9869SJowARcXwM sJowARcXwM = combinedContext.left;
            if (!(sJowARcXwM instanceof CombinedContext)) {
                return sJowARcXwM.get(cwbn6pumkk);
            }
            combinedContext = (CombinedContext) sJowARcXwM;
        }
    }

    public int hashCode() {
        return this.element.hashCode() + this.left.hashCode();
    }

    @NotNull
    public C9869SJowARcXwM minusKey(@NotNull C9871cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "key");
        if (this.element.get(cwbn6pumkk) != null) {
            return this.left;
        }
        C9869SJowARcXwM minusKey = this.left.minusKey(cwbn6pumkk);
        return minusKey == this.left ? this : minusKey == EmptyCoroutineContext.INSTANCE ? this.element : new CombinedContext(minusKey, this.element);
    }

    @NotNull
    public C9869SJowARcXwM plus(@NotNull C9869SJowARcXwM sJowARcXwM) {
        return DxDJysLV5r.OooOo00(this, sJowARcXwM);
    }

    @NotNull
    public String toString() {
        return OooOOO0.OooO0OO(new StringBuilder(d9.i.d), (String) fold("", new C6290eyd3OXAZgV(12)), ']');
    }
}
