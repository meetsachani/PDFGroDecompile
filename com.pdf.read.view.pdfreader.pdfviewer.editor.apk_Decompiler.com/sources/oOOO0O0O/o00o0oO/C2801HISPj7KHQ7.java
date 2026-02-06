package oOOO0O0O.o00o0OO;

import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.layout.adapter.extensions.MulticastConsumer;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;
import oOOO0O0O.o00o0O00.C2792R7N8DF4OVS;
import oOOO0O0O.o00o0OO0.C2803HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00o0OO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2801HISPj7KHQ7 implements C2803HISPj7KHQ7 {
    private final WindowLayoutComponent component;
    private final C2792R7N8DF4OVS consumerAdapter;
    private final Map<MulticastConsumer, Object> consumerToToken = new LinkedHashMap();
    private final Map<Context, MulticastConsumer> contextToListeners = new LinkedHashMap();
    private final ReentrantLock globalLock = new ReentrantLock();
    private final Map<C1505Wja3o2vx62, Context> listenerToContext = new LinkedHashMap();

    public C2801HISPj7KHQ7(WindowLayoutComponent windowLayoutComponent, C2792R7N8DF4OVS r7n8df4ovs) {
        this.component = windowLayoutComponent;
        this.consumerAdapter = r7n8df4ovs;
    }
}
