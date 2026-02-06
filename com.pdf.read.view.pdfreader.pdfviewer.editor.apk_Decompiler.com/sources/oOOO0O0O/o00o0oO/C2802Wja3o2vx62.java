package oOOO0O0O.o00o0OO;

import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.layout.adapter.extensions.MulticastConsumer;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;
import oOOO0O0O.o00o0OO0.C2803HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00o0OO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2802Wja3o2vx62 implements C2803HISPj7KHQ7 {
    private final WindowLayoutComponent component;
    private final Map<Context, MulticastConsumer> contextToListeners = new LinkedHashMap();
    private final ReentrantLock globalLock = new ReentrantLock();
    private final Map<C1505Wja3o2vx62, Context> listenerToContext = new LinkedHashMap();

    public C2802Wja3o2vx62(WindowLayoutComponent windowLayoutComponent) {
        this.component = windowLayoutComponent;
    }
}
