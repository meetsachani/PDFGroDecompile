package oOOO0O0O.Oooo00o;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Oooo00o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C0608Wja3o2vx62 {
    private volatile Context context;
    private final Set<C0606DxDJysLV5r> listeners = new CopyOnWriteArraySet();

    public final void BsUTWEAMAI(C0606DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listeners.remove(dxDJysLV5r);
    }

    public final Context DxDJysLV5r() {
        return this.context;
    }

    public final void HISPj7KHQ7(C0606DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Context context2 = this.context;
        if (context2 != null) {
            dxDJysLV5r.HISPj7KHQ7(context2);
        }
        this.listeners.add(dxDJysLV5r);
    }

    public final void Wja3o2vx62() {
        this.context = null;
    }

    public final void eyd3OXAZgV(Context context2) {
        C8255OooO0o0.OooOOO0(context2, "context");
        this.context = context2;
        for (C0606DxDJysLV5r HISPj7KHQ7 : this.listeners) {
            HISPj7KHQ7.HISPj7KHQ7(context2);
        }
    }
}
