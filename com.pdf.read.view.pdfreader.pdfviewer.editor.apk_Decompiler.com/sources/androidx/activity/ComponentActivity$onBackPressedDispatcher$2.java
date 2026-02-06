package androidx.activity;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class ComponentActivity$onBackPressedDispatcher$2 extends Lambda implements Function0<DxDJysLV5r> {
    final /* synthetic */ ComponentActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ComponentActivity$onBackPressedDispatcher$2(ComponentActivity componentActivity) {
        super(0);
        this.this$0 = componentActivity;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(ComponentActivity componentActivity) {
        try {
            ComponentActivity$onBackPressedDispatcher$2.super.onBackPressed();
        } catch (IllegalStateException e) {
            if (!C8255OooO0o0.OooO0o(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e;
            }
        } catch (NullPointerException e2) {
            if (!C8255OooO0o0.OooO0o(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e2;
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$2$lambda$1(ComponentActivity componentActivity, DxDJysLV5r dxDJysLV5r) {
        ComponentActivity.access$addObserverForBackInvoker(componentActivity, dxDJysLV5r);
    }

    public final DxDJysLV5r invoke() {
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(new HISPj7KHQ7(this.this$0));
        ComponentActivity componentActivity = this.this$0;
        if (Build.VERSION.SDK_INT >= 33) {
            if (!C8255OooO0o0.OooO0o(Looper.myLooper(), Looper.getMainLooper())) {
                new Handler(Looper.getMainLooper()).post(new Wja3o2vx62(componentActivity, dxDJysLV5r));
            } else {
                ComponentActivity.access$addObserverForBackInvoker(componentActivity, dxDJysLV5r);
            }
        }
        return dxDJysLV5r;
    }
}
