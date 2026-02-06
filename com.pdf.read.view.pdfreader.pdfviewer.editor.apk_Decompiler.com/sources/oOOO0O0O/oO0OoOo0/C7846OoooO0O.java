package oOOO0O0O.oO0OOOo0;

import android.content.Context;
import com.vungle.ads.ServiceLocator$Companion;
import com.vungle.ads.internal.bidding.BidTokenEncoder;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO00o.C7406OooO0o0;
import oOOO0O0O.oO00oO00.C7503HISPj7KHQ7;
import oOOO0O0O.oO00oO0O.C7504DxDJysLV5r;
import oOOO0O0O.oO00oO0O.C7506Wja3o2vx62;
import oOOO0O0O.oO0OO00O.OooOO0O;
import oOOO0O0O.oO0OO00O.cWbN6pumKk;
import oOOO0O0O.oO0OO0oO.C7768HISPj7KHQ7;
import oOOO0O0O.oO0OooOo.C8033Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOo00oO0.C9903SJowARcXwM;
import oOOO0O0O.oOo00oO0.C9906eyd3OXAZgV;
import oOOO0O0O.oOo00ooo.C9918DxDJysLV5r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OOOo0.OoooO0O  reason: case insensitive filesystem */
public final class C7846OoooO0O {
    @NotNull
    public static final ServiceLocator$Companion Companion = new ServiceLocator$Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @Nullable
    public static volatile C7846OoooO0O INSTANCE;
    @NotNull
    private final Map<Class<?>, Object> cache;
    @NotNull
    private final Map<Class<?>, C7830OooOoo> creators;
    /* access modifiers changed from: private */
    @NotNull
    public final Context ctx;

    public /* synthetic */ C7846OoooO0O(Context context, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(context);
    }

    private final void buildCreators() {
        this.creators.put(C9906eyd3OXAZgV.class, new C7837Oooo0O0(this));
        this.creators.put(C9903SJowARcXwM.class, new C7838Oooo0OO(this));
        this.creators.put(VungleApiClient.class, new C7840Oooo0o0(this));
        this.creators.put(C9918DxDJysLV5r.class, new C7839Oooo0o(this));
        this.creators.put(C7768HISPj7KHQ7.class, new C7841Oooo0oO(this));
        this.creators.put(C7506Wja3o2vx62.class, new C7842Oooo0oo(this));
        this.creators.put(C7504DxDJysLV5r.class, new C7834Oooo(this));
        this.creators.put(C8033Wja3o2vx62.class, new C7845OoooO00(this));
        this.creators.put(C7503HISPj7KHQ7.class, new C7844OoooO0(this));
        this.creators.put(BidTokenEncoder.class, new C7832OooOooO(this));
        this.creators.put(OooOO0O.class, new C7833OooOooo(this));
        this.creators.put(C7406OooO0o0.class, new Oooo000(this));
        this.creators.put(cWbN6pumKk.class, new C7835Oooo00O(this));
        this.creators.put(SignalManager.class, new C7836Oooo00o(this));
        this.creators.put(oOOO0O0O.oO0OoooO.OooOO0O.class, new Oooo0(this));
    }

    /* access modifiers changed from: private */
    public final <T> T getOrBuild(Class<T> cls) {
        Class<?> serviceClass = getServiceClass(cls);
        T t = this.cache.get(serviceClass);
        if (t != null) {
            return t;
        }
        C7830OooOoo oooOoo = this.creators.get(serviceClass);
        if (oooOoo != null) {
            T create = oooOoo.create();
            if (oooOoo.isSingleton()) {
                this.cache.put(serviceClass, create);
            }
            return create;
        }
        throw new IllegalArgumentException("Unknown class");
    }

    private final Class<?> getServiceClass(Class<?> cls) {
        for (Class<?> next : this.creators.keySet()) {
            if (next.isAssignableFrom(cls)) {
                return next;
            }
        }
        throw new IllegalArgumentException("Unknown dependency for " + cls);
    }

    public final <T> void bindService$vungle_ads_release(@NotNull Class<?> cls, T t) {
        C8255OooO0o0.OooOOO0(cls, "serviceClass");
        this.cache.put(cls, t);
    }

    public final synchronized <T> T getService(@NotNull Class<T> cls) {
        C8255OooO0o0.OooOOO0(cls, "serviceClass");
        return getOrBuild(cls);
    }

    public final synchronized <T> boolean isCreated(@NotNull Class<T> cls) {
        C8255OooO0o0.OooOOO0(cls, "serviceClass");
        return this.cache.containsKey(getServiceClass(cls));
    }

    private C7846OoooO0O(Context context) {
        Context applicationContext = context.getApplicationContext();
        C8255OooO0o0.OooOO0o(applicationContext, "context.applicationContext");
        this.ctx = applicationContext;
        this.creators = new HashMap();
        this.cache = new HashMap();
        buildCreators();
    }
}
