package oOOO0O0O.oO0OOO0O;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooO0O0 {
    @NotNull
    private final Context context;
    @NotNull
    private final DisplayMetrics dm;

    public OooO0O0(@NotNull Context context2) {
        C8255OooO0o0.OooOOO0(context2, "context");
        this.context = context2;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.dm = displayMetrics;
        Object systemService = context2.getSystemService("window");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
    }

    public static /* synthetic */ OooO0O0 copy$default(OooO0O0 oooO0O0, Context context2, int i, Object obj) {
        if ((i & 1) != 0) {
            context2 = oooO0O0.context;
        }
        return oooO0O0.copy(context2);
    }

    @NotNull
    public final Context component1() {
        return this.context;
    }

    @NotNull
    public final OooO0O0 copy(@NotNull Context context2) {
        C8255OooO0o0.OooOOO0(context2, "context");
        return new OooO0O0(context2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OooO0O0) && C8255OooO0o0.OooO0o(this.context, ((OooO0O0) obj).context);
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public final int getDeviceHeight() {
        return this.dm.heightPixels;
    }

    public final int getDeviceWidth() {
        return this.dm.widthPixels;
    }

    public int hashCode() {
        return this.context.hashCode();
    }

    @NotNull
    public String toString() {
        return "DeviceScreenInfo(context=" + this.context + ')';
    }
}
