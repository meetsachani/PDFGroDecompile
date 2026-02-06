package oOOO0O0O.o0O0oooO;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0O0oooO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3958HISPj7KHQ7 implements ServiceConnection {
    @Nullable
    private IBinder binder;
    @NotNull
    private final CountDownLatch latch = new CountDownLatch(1);

    public final IBinder HISPj7KHQ7() {
        this.latch.await(5, TimeUnit.SECONDS);
        return this.binder;
    }

    public final void onNullBinding(ComponentName componentName) {
        C8255OooO0o0.OooOOO0(componentName, "name");
        this.latch.countDown();
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C8255OooO0o0.OooOOO0(componentName, "name");
        C8255OooO0o0.OooOOO0(iBinder, "serviceBinder");
        this.binder = iBinder;
        this.latch.countDown();
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        C8255OooO0o0.OooOOO0(componentName, "name");
    }
}
