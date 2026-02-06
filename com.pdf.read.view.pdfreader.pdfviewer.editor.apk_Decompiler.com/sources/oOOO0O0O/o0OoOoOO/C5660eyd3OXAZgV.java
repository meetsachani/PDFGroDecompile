package oOOO0O0O.o0ooOOoo;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;
import oOOO0O0O.Oooo000.C0596OooOo0;

/* renamed from: oOOO0O0O.o0ooOOoo.eyd3OXAZgV  reason: case insensitive filesystem */
public class C5660eyd3OXAZgV implements C5656R7N8DF4OVS {
    @Nullable
    private OnBackInvokedCallback onBackInvokedCallback;

    public void DxDJysLV5r(@NonNull View view) {
        OnBackInvokedDispatcher OooO00o = view.findOnBackInvokedDispatcher();
        if (OooO00o != null) {
            OooO00o.unregisterOnBackInvokedCallback(this.onBackInvokedCallback);
            this.onBackInvokedCallback = null;
        }
    }

    public OnBackInvokedCallback HISPj7KHQ7(C5658Wja3o2vx62 wja3o2vx62) {
        Objects.requireNonNull(wja3o2vx62);
        return new C0596OooOo0(wja3o2vx62, 4);
    }

    public final boolean Wja3o2vx62() {
        return this.onBackInvokedCallback != null;
    }

    public void eyd3OXAZgV(@NonNull C5658Wja3o2vx62 wja3o2vx62, @NonNull View view, boolean z) {
        OnBackInvokedDispatcher OooO00o;
        if (this.onBackInvokedCallback == null && (OooO00o = view.findOnBackInvokedDispatcher()) != null) {
            OnBackInvokedCallback HISPj7KHQ7 = HISPj7KHQ7(wja3o2vx62);
            this.onBackInvokedCallback = HISPj7KHQ7;
            OooO00o.registerOnBackInvokedCallback(z ? 1000000 : 0, HISPj7KHQ7);
        }
    }
}
