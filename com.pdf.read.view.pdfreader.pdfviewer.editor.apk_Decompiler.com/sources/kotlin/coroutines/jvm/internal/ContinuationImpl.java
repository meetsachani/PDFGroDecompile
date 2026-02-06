package kotlin.coroutines.jvm.internal;

import oOOO0O0O.oO0oO0Oo.C8239HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9863BsUTWEAMAI;
import oOOO0O0O.oOo00OoO.C9864DxDJysLV5r;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class ContinuationImpl extends BaseContinuationImpl {
    @Nullable
    private final C9869SJowARcXwM _context;
    @Nullable
    private transient C9872eyd3OXAZgV<Object> intercepted;

    public ContinuationImpl(@Nullable C9872eyd3OXAZgV<Object> eyd3oxazgv, @Nullable C9869SJowARcXwM sJowARcXwM) {
        super(eyd3oxazgv);
        this._context = sJowARcXwM;
    }

    @NotNull
    public C9869SJowARcXwM getContext() {
        C9869SJowARcXwM sJowARcXwM = this._context;
        C8255OooO0o0.OooOO0(sJowARcXwM);
        return sJowARcXwM;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Object> intercepted() {
        C9872eyd3OXAZgV<Object> eyd3oxazgv = this.intercepted;
        if (eyd3oxazgv == null) {
            C9863BsUTWEAMAI bsUTWEAMAI = (C9863BsUTWEAMAI) getContext().get(C9864DxDJysLV5r.o0000OO0);
            if (bsUTWEAMAI == null || (eyd3oxazgv = bsUTWEAMAI.interceptContinuation(this)) == null) {
                eyd3oxazgv = this;
            }
            this.intercepted = eyd3oxazgv;
        }
        return eyd3oxazgv;
    }

    public void releaseIntercepted() {
        C9872eyd3OXAZgV<Object> eyd3oxazgv = this.intercepted;
        if (!(eyd3oxazgv == null || eyd3oxazgv == this)) {
            C9868R7N8DF4OVS r7n8df4ovs = getContext().get(C9864DxDJysLV5r.o0000OO0);
            C8255OooO0o0.OooOO0(r7n8df4ovs);
            ((C9863BsUTWEAMAI) r7n8df4ovs).releaseInterceptedContinuation(eyd3oxazgv);
        }
        this.intercepted = C8239HISPj7KHQ7.o0000OO0;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ContinuationImpl(@Nullable C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        this(eyd3oxazgv, eyd3oxazgv != null ? eyd3oxazgv.getContext() : null);
    }
}
