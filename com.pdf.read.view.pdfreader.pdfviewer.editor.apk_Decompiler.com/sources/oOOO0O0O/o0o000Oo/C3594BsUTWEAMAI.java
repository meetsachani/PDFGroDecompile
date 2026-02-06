package oOOO0O0O.o0O000oo;

import android.content.Context;
import androidx.annotation.Nullable;
import com.bumptech.glide.HISPj7KHQ7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.o0O00OO.OooOOO;
import oOOO0O0O.o0O00OOO.C3632OooO0Oo;
import oOOO0O0O.o0O00OOO.DxDJysLV5r;
import oOOO0O0O.o0O00OOO.OooO0O0;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;
import oOOO0O0O.o0O00Oo.C3638HISPj7KHQ7;
import oOOO0O0O.o0O00Oo.C3643OooO0Oo;
import oOOO0O0O.o0O00Oo.C3645OooO0o0;
import oOOO0O0O.o0O00Oo.C3646OooO0oO;
import oOOO0O0O.o0O00Oo.C3648OyIbF7L6XB;
import oOOO0O0O.o0O00Oo.C3652cWbN6pumKk;
import oOOO0O0O.o0O0O0Oo.C3755OooO0oO;
import oOOO0O0O.o0O0O0Oo.C3756OooO0oo;
import oOOO0O0O.o0O0O0Oo.eyd3OXAZgV;
import oOOO0O0O.o0O0O0oO.C3761BsUTWEAMAI;
import oOOO0O0O.o0oO0Ooo.C4816HISPj7KHQ7;
import oOOO0O0O.o0oO0Ooo.C4819cWbN6pumKk;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0O000oo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C3594BsUTWEAMAI {
    private C4819cWbN6pumKk animationExecutor;
    private Wja3o2vx62 arrayPool;
    private DxDJysLV5r bitmapPool;
    private eyd3OXAZgV connectivityMonitorFactory;
    @Nullable
    private List<C3761BsUTWEAMAI> defaultRequestListeners;
    private C3605Wja3o2vx62 defaultRequestOptionsFactory = new C2264OooO0o0(21);
    private final Map<Class<?>, OooO0o> defaultTransitionOptions = new C0787OooOOo();
    private C4819cWbN6pumKk diskCacheExecutor;
    private C3638HISPj7KHQ7 diskCacheFactory;
    private OooOOO engine;
    private final C3606cWbN6pumKk glideExperimentsBuilder = new C3606cWbN6pumKk();
    private boolean isActiveResourceRetentionAllowed;
    private int logLevel = 4;
    private C3643OooO0Oo memoryCache;
    private C3646OooO0oO memorySizeCalculator;
    @Nullable
    private C3755OooO0oO requestManagerFactory;
    private C4819cWbN6pumKk sourceExecutor;

    /* JADX WARNING: type inference failed for: r3v12, types: [oOOO0O0O.o0O0OO0O.OooO0O0, oOOO0O0O.o0O00Oo.OooO0Oo] */
    /* JADX WARNING: type inference failed for: r3v17, types: [oOOO0O0O.o0O0O0Oo.eyd3OXAZgV, java.lang.Object] */
    public final HISPj7KHQ7 HISPj7KHQ7(Context context, ArrayList arrayList, C8275HISPj7KHQ7 hISPj7KHQ7) {
        Context context2 = context;
        if (this.sourceExecutor == null) {
            int i = C4819cWbN6pumKk.o0000OO0;
            C4816HISPj7KHQ7 hISPj7KHQ72 = new C4816HISPj7KHQ7(false);
            hISPj7KHQ72.eyd3OXAZgV(C4819cWbN6pumKk.HISPj7KHQ7());
            hISPj7KHQ72.Wja3o2vx62("source");
            this.sourceExecutor = hISPj7KHQ72.HISPj7KHQ7();
        }
        if (this.diskCacheExecutor == null) {
            int i2 = C4819cWbN6pumKk.o0000OO0;
            C4816HISPj7KHQ7 hISPj7KHQ73 = new C4816HISPj7KHQ7(true);
            hISPj7KHQ73.eyd3OXAZgV(1);
            hISPj7KHQ73.Wja3o2vx62("disk-cache");
            this.diskCacheExecutor = hISPj7KHQ73.HISPj7KHQ7();
        }
        if (this.animationExecutor == null) {
            int i3 = C4819cWbN6pumKk.HISPj7KHQ7() >= 4 ? 2 : 1;
            C4816HISPj7KHQ7 hISPj7KHQ74 = new C4816HISPj7KHQ7(true);
            hISPj7KHQ74.eyd3OXAZgV(i3);
            hISPj7KHQ74.Wja3o2vx62("animation");
            this.animationExecutor = hISPj7KHQ74.HISPj7KHQ7();
        }
        if (this.memorySizeCalculator == null) {
            this.memorySizeCalculator = new C3646OooO0oO(new C3645OooO0o0(context2));
        }
        if (this.connectivityMonitorFactory == null) {
            this.connectivityMonitorFactory = new Object();
        }
        if (this.bitmapPool == null) {
            int Wja3o2vx62 = this.memorySizeCalculator.Wja3o2vx62();
            if (Wja3o2vx62 > 0) {
                this.bitmapPool = new C3632OooO0Oo((long) Wja3o2vx62);
            } else {
                this.bitmapPool = new C2264OooO0o0(24);
            }
        }
        if (this.arrayPool == null) {
            this.arrayPool = new OooO0O0(this.memorySizeCalculator.HISPj7KHQ7());
        }
        if (this.memoryCache == null) {
            this.memoryCache = new oOOO0O0O.o0O0OO0O.OooO0O0((long) this.memorySizeCalculator.eyd3OXAZgV());
        }
        if (this.diskCacheFactory == null) {
            this.diskCacheFactory = new C3652cWbN6pumKk(new C3648OyIbF7L6XB(context2, 0));
        }
        if (this.engine == null) {
            this.engine = new OooOOO(this.memoryCache, this.diskCacheFactory, this.diskCacheExecutor, this.sourceExecutor, C4819cWbN6pumKk.Wja3o2vx62(), this.animationExecutor, this.isActiveResourceRetentionAllowed);
        }
        List<C3761BsUTWEAMAI> list = this.defaultRequestListeners;
        if (list == null) {
            this.defaultRequestListeners = Collections.emptyList();
        } else {
            this.defaultRequestListeners = Collections.unmodifiableList(list);
        }
        C3606cWbN6pumKk cwbn6pumkk = this.glideExperimentsBuilder;
        cwbn6pumkk.getClass();
        return new HISPj7KHQ7(context, this.engine, this.memoryCache, this.bitmapPool, this.arrayPool, new C3756OooO0oo(this.requestManagerFactory), this.connectivityMonitorFactory, this.logLevel, this.defaultRequestOptionsFactory, this.defaultTransitionOptions, this.defaultRequestListeners, arrayList, hISPj7KHQ7, new C3604SJowARcXwM(cwbn6pumkk));
    }

    public final void Wja3o2vx62() {
        this.requestManagerFactory = null;
    }
}
