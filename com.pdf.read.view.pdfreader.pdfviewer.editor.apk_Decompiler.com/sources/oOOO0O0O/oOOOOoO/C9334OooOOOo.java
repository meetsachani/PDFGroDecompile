package oOOO0O0O.oOOOOoo;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: oOOO0O0O.oOOOOoo.OooOOOo  reason: case insensitive filesystem */
public final class C9334OooOOOo {
    private final C9384cWbN6pumKk actionHandlerRegistry;
    private final C9321OooO0O0 applicationConfiguration;
    private final Context applicationContext;
    private final C9322OooO0OO authenticationProvider;
    private final C9319OooO blipsProvider;
    private final ScheduledExecutorService executor;
    private final C9357Oooo0o memoryCache;
    private final C9360Oooo0oo networkInfoProvider;
    private final C9361OoooO pushRegistrationProvider;
    private final C9437o000oOoO restServiceProvider;
    private final C9370OoooOoo sessionStorage;
    private final C9373OooooO0 settingsProvider;

    public C9334OooOOOo(C9373OooooO0 oooooO0, C9437o000oOoO o000oooo, C9319OooO oooO, C9370OoooOoo ooooOoo, C9360Oooo0oo oooo0oo, Context context, C9384cWbN6pumKk cwbn6pumkk, C9357Oooo0o oooo0o, ScheduledExecutorService scheduledExecutorService, C9322OooO0OO oooO0OO, C9321OooO0O0 oooO0O0, C9361OoooO ooooO) {
        this.settingsProvider = oooooO0;
        this.restServiceProvider = o000oooo;
        this.blipsProvider = oooO;
        this.sessionStorage = ooooOoo;
        this.networkInfoProvider = oooo0oo;
        this.applicationContext = context;
        this.actionHandlerRegistry = cwbn6pumkk;
        this.memoryCache = oooo0o;
        this.executor = scheduledExecutorService;
        this.authenticationProvider = oooO0OO;
        this.applicationConfiguration = oooO0O0;
        this.pushRegistrationProvider = ooooO;
    }

    public final C9319OooO BsUTWEAMAI() {
        return this.blipsProvider;
    }

    public final C9322OooO0OO DxDJysLV5r() {
        return this.authenticationProvider;
    }

    public final C9384cWbN6pumKk HISPj7KHQ7() {
        return this.actionHandlerRegistry;
    }

    public final C9370OoooOoo OooO00o() {
        return this.sessionStorage;
    }

    public final C9373OooooO0 OooO0O0() {
        return this.settingsProvider;
    }

    public final C9437o000oOoO OyIbF7L6XB() {
        return this.restServiceProvider;
    }

    public final ScheduledExecutorService R7N8DF4OVS() {
        return this.executor;
    }

    public final C9360Oooo0oo SJowARcXwM() {
        return this.networkInfoProvider;
    }

    public final C9321OooO0O0 Wja3o2vx62() {
        return this.applicationConfiguration;
    }

    public final C9357Oooo0o cWbN6pumKk() {
        return this.memoryCache;
    }

    public final Context eyd3OXAZgV() {
        return this.applicationContext;
    }
}
