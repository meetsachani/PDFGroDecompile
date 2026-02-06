package oOOO0O0O.oOOOo00;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import oOOO0O0O.OooOOoo.OooO00o;
import oOOO0O0O.oOOOOooO.o0OOO0o;
import oOOO0O0O.oOo000Oo.C9741cWbN6pumKk;
import zendesk.support.requestlist.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOo00.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C5661BsUTWEAMAI implements C5665OooO00o {
    private final Executor backgroundThreadExecutor;
    /* access modifiers changed from: private */
    public final String cacheKey;
    /* access modifiers changed from: private */
    public final Executor mainThreadExecutor;
    /* access modifiers changed from: private */
    public final o0OOO0o supportUiStorage;

    public C5661BsUTWEAMAI(Executor executor, ExecutorService executorService, o0OOO0o o0ooo0o, String str) {
        this.mainThreadExecutor = executor;
        this.backgroundThreadExecutor = executorService;
        this.supportUiStorage = o0ooo0o;
        this.cacheKey = str;
    }

    public final void BsUTWEAMAI(List list, C9741cWbN6pumKk cwbn6pumkk) {
        this.backgroundThreadExecutor.execute(new OooO00o(this, list, cwbn6pumkk));
    }

    public final void HISPj7KHQ7(C9741cWbN6pumKk cwbn6pumkk) {
        this.backgroundThreadExecutor.execute(new HISPj7KHQ7(this, cwbn6pumkk));
    }
}
