package oOOO0O0O.oO0O0oOo;

import io.ktor.utils.io.BsUTWEAMAI;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class OooO0OO extends C7730eyd3OXAZgV {
    @NotNull
    private final List<Function3<C7730eyd3OXAZgV, Object, C9872eyd3OXAZgV<? super Unit>, Object>> blocks;
    @NotNull
    private final C9872eyd3OXAZgV<Unit> continuation = new OooO0O0(this);
    private int index;
    /* access modifiers changed from: private */
    public int lastSuspensionIndex;
    @NotNull
    private Object subject;
    /* access modifiers changed from: private */
    @NotNull
    public final C9872eyd3OXAZgV<Object>[] suspensions;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO0OO(Object obj, Object obj2, List list) {
        super(obj2);
        C8255OooO0o0.OooOOO0(obj, "initial");
        C8255OooO0o0.OooOOO0(obj2, "context");
        C8255OooO0o0.OooOOO0(list, "blocks");
        this.blocks = list;
        this.subject = obj;
        this.suspensions = new C9872eyd3OXAZgV[list.size()];
        this.lastSuspensionIndex = -1;
    }

    public final Object BsUTWEAMAI() {
        return this.subject;
    }

    public final Object HISPj7KHQ7(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        this.index = 0;
        if (this.blocks.size() == 0) {
            return obj;
        }
        C8255OooO0o0.OooOOO0(obj, "<set-?>");
        this.subject = obj;
        if (this.lastSuspensionIndex < 0) {
            return R7N8DF4OVS(eyd3oxazgv);
        }
        throw new IllegalStateException("Already started");
    }

    public final boolean OooO00o(boolean z) {
        int i;
        do {
            i = this.index;
            if (i != this.blocks.size()) {
                this.index = i + 1;
                try {
                } catch (Throwable th) {
                    OooO0OO(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th)));
                    return false;
                }
            } else if (z) {
                return true;
            } else {
                OooO0OO(Result.m4391constructorimpl(this.subject));
                return false;
            }
        } while (this.blocks.get(i).invoke(this, this.subject, this.continuation) != CoroutineSingletons.COROUTINE_SUSPENDED);
        return false;
    }

    public final void OooO0OO(Object obj) {
        int i = this.lastSuspensionIndex;
        if (i >= 0) {
            C9872eyd3OXAZgV<Object> eyd3oxazgv = this.suspensions[i];
            C8255OooO0o0.OooOO0(eyd3oxazgv);
            C9872eyd3OXAZgV<Object>[] eyd3oxazgvArr = this.suspensions;
            int i2 = this.lastSuspensionIndex;
            this.lastSuspensionIndex = i2 - 1;
            eyd3oxazgvArr[i2] = null;
            if (!Result.m4397isFailureimpl(obj)) {
                eyd3oxazgv.resumeWith(obj);
                return;
            }
            Throwable r5 = Result.m4394exceptionOrNullimpl(obj);
            C8255OooO0o0.OooOO0(r5);
            try {
                Throwable cause = r5.getCause();
                if (cause != null) {
                    if (!C8255OooO0o0.OooO0o(r5.getCause(), cause)) {
                        Throwable Wja3o2vx62 = BsUTWEAMAI.Wja3o2vx62(r5, cause);
                        if (Wja3o2vx62 != null) {
                            Wja3o2vx62.setStackTrace(r5.getStackTrace());
                            r5 = Wja3o2vx62;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
            eyd3oxazgv.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(r5)));
            return;
        }
        throw new IllegalStateException("No more continuations to resume".toString());
    }

    public final Object R7N8DF4OVS(C9872eyd3OXAZgV eyd3oxazgv) {
        Object obj;
        if (this.index == this.blocks.size()) {
            obj = this.subject;
        } else {
            C9872eyd3OXAZgV<Object> Oooo0o0 = C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv);
            C9872eyd3OXAZgV<Object>[] eyd3oxazgvArr = this.suspensions;
            int i = this.lastSuspensionIndex + 1;
            this.lastSuspensionIndex = i;
            eyd3oxazgvArr[i] = Oooo0o0;
            if (OooO00o(true)) {
                int i2 = this.lastSuspensionIndex;
                if (i2 >= 0) {
                    C9872eyd3OXAZgV<Object>[] eyd3oxazgvArr2 = this.suspensions;
                    this.lastSuspensionIndex = i2 - 1;
                    eyd3oxazgvArr2[i2] = null;
                    obj = this.subject;
                } else {
                    throw new IllegalStateException("No more continuations to resume");
                }
            } else {
                obj = CoroutineSingletons.COROUTINE_SUSPENDED;
            }
        }
        if (obj == CoroutineSingletons.COROUTINE_SUSPENDED) {
            HISPj7KHQ7.OooOo(eyd3oxazgv);
        }
        return obj;
    }

    public final void Wja3o2vx62() {
        this.index = this.blocks.size();
    }

    public final Object cWbN6pumKk(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(obj, "<set-?>");
        this.subject = obj;
        return R7N8DF4OVS(eyd3oxazgv);
    }

    public final C9869SJowARcXwM getCoroutineContext() {
        return this.continuation.getContext();
    }
}
