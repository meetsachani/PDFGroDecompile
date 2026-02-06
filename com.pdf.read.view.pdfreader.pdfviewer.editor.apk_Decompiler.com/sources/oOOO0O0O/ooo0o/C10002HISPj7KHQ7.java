package oOOO0O0O.ooo0o;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8378Oooo000;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.ooo0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C10002HISPj7KHQ7 implements Function1 {
    @Nullable
    private C8378Oooo000 handler;
    @NotNull
    private final C8395OoooOoO job;
    public final /* synthetic */ C10007Wja3o2vx62 o0000OO0;

    public C10002HISPj7KHQ7(C10007Wja3o2vx62 wja3o2vx62, C8395OoooOoO ooooOoO) {
        this.o0000OO0 = wja3o2vx62;
        this.job = ooooOoO;
        C8378Oooo000 OooOo00 = HISPj7KHQ7.OooOo00(ooooOoO, true, this, 2);
        if (ooooOoO.isActive()) {
            this.handler = OooOo00;
        }
    }

    public final void HISPj7KHQ7() {
        C8378Oooo000 oooo000 = this.handler;
        if (oooo000 != null) {
            this.handler = null;
            oooo000.dispose();
        }
    }

    public final C8395OoooOoO Wja3o2vx62() {
        return this.job;
    }

    public final Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        C10007Wja3o2vx62 wja3o2vx62 = this.o0000OO0;
        C10007Wja3o2vx62.HISPj7KHQ7(wja3o2vx62, this);
        HISPj7KHQ7();
        if (th != null) {
            C10007Wja3o2vx62.Wja3o2vx62(wja3o2vx62, this.job, th);
        }
        return Unit.INSTANCE;
    }
}
