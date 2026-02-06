package oOOO0O0O.oO0OO00O;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0oo0OOO.Oooo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OO00O.OooOOOo  reason: case insensitive filesystem */
public final class C7756OooOOOo {
    @NotNull
    public static final C7756OooOOOo INSTANCE = new C7756OooOOOo();
    @NotNull
    private static final Handler UI_HANDLER = new Handler(Looper.getMainLooper());
    @Nullable
    private static Executor uiExecutor;

    private C7756OooOOOo() {
    }

    public static /* synthetic */ void getUiExecutor$vungle_ads_release$annotations() {
    }

    /* access modifiers changed from: private */
    /* renamed from: runOnUiThread$lambda-0  reason: not valid java name */
    public static final void m4417runOnUiThread$lambda0(Function0 function0) {
        C8255OooO0o0.OooOOO0(function0, "$tmp0");
        function0.invoke();
    }

    /* access modifiers changed from: private */
    /* renamed from: runOnUiThread$lambda-1  reason: not valid java name */
    public static final void m4418runOnUiThread$lambda1(Function0 function0) {
        C8255OooO0o0.OooOOO0(function0, "$tmp0");
        function0.invoke();
    }

    @Nullable
    public final Executor getUiExecutor$vungle_ads_release() {
        return uiExecutor;
    }

    public final boolean isMainThread() {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null) {
            return false;
        }
        return mainLooper.isCurrentThread();
    }

    public final void runOnUiThread(@NotNull Function0<Unit> function0) {
        C8255OooO0o0.OooOOO0(function0, "block");
        if (isMainThread()) {
            function0.invoke();
            return;
        }
        Executor executor = uiExecutor;
        if (executor == null) {
            UI_HANDLER.post(new Oooo0(function0, 4));
        } else if (executor != null) {
            executor.execute(new Oooo0(function0, 3));
        }
    }

    public final void setUiExecutor$vungle_ads_release(@Nullable Executor executor) {
        uiExecutor = executor;
    }
}
