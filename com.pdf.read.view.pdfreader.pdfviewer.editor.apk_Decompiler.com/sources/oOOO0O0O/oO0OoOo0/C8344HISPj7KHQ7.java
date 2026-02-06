package oOOO0O0O.oO0oOoO0;

import kotlin.Result;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.OyIbF7L6XB;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C8344HISPj7KHQ7 extends OyIbF7L6XB implements C9872eyd3OXAZgV, C8365OooOo0 {
    @NotNull
    private final C9869SJowARcXwM context;

    public C8344HISPj7KHQ7(C9869SJowARcXwM sJowARcXwM, boolean z) {
        super(z);
        OoooO0O((C8395OoooOoO) sJowARcXwM.get(C8362OooOOo0.o0000OO));
        this.context = sJowARcXwM.plus(this);
    }

    public final String OooOo0O() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    public final void OoooO0(CompletionHandlerException completionHandlerException) {
        C9591OooOO0o.OooOo0o(this.context, completionHandlerException);
    }

    public final void Ooooo0o(Object obj) {
        if (obj instanceof C8358OooOOO0) {
            C8358OooOOO0 oooOOO0 = (C8358OooOOO0) obj;
            Ooooooo(oooOOO0.HISPj7KHQ7(), oooOOO0.HISPj7KHQ7);
            return;
        }
        o0OoOo0(obj);
    }

    public void Ooooooo(boolean z, Throwable th) {
    }

    public final C9869SJowARcXwM getContext() {
        return this.context;
    }

    public final C9869SJowARcXwM getCoroutineContext() {
        return this.context;
    }

    public void o0OoOo0(Object obj) {
    }

    public final void resumeWith(Object obj) {
        Throwable r0 = Result.m4394exceptionOrNullimpl(obj);
        if (r0 != null) {
            obj = new C8358OooOOO0(false, r0);
        }
        Object OoooOOo = OoooOOo(obj);
        if (OoooOOo != C8405Ooooooo.HISPj7KHQ7) {
            OooOOOO(OoooOOo);
        }
    }
}
