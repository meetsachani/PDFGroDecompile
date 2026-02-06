package okhttp3.internal.connection;

import java.util.LinkedHashSet;
import java.util.Set;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import okhttp3.Route;
import org.jetbrains.annotations.NotNull;

public final class RouteDatabase {
    @NotNull
    private final Set<Route> failedRoutes = new LinkedHashSet();

    public final synchronized void connected(@NotNull Route route) {
        C8255OooO0o0.OooOOO0(route, "route");
        this.failedRoutes.remove(route);
    }

    public final synchronized void failed(@NotNull Route route) {
        C8255OooO0o0.OooOOO0(route, "failedRoute");
        this.failedRoutes.add(route);
    }

    public final synchronized boolean shouldPostpone(@NotNull Route route) {
        C8255OooO0o0.OooOOO0(route, "route");
        return this.failedRoutes.contains(route);
    }
}
