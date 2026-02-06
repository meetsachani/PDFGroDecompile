package oOOO0O0O.oO0OO00O;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.webkit.WebView;
import kotlin.Pair;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class OooOo00 {
    @NotNull
    public static final OooOo00 INSTANCE = new OooOo00();

    private OooOo00() {
    }

    public final int dpToPixels(@NotNull Context context, int i) {
        C8255OooO0o0.OooOOO0(context, "context");
        return (int) ((((float) i) * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @NotNull
    public final Pair<Integer, Integer> getDeviceWidthAndHeightWithOrientation(@NotNull Context context, int i) {
        C8255OooO0o0.OooOOO0(context, "context");
        Resources resources = context.getApplicationContext().getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        int i2 = resources.getConfiguration().orientation;
        if (i == 0) {
            i = i2;
        }
        return i == i2 ? new Pair<>(Integer.valueOf(Math.round(((float) displayMetrics.widthPixels) / displayMetrics.density)), Integer.valueOf(Math.round(((float) displayMetrics.heightPixels) / displayMetrics.density))) : new Pair<>(Integer.valueOf(Math.round(((float) displayMetrics.heightPixels) / displayMetrics.density)), Integer.valueOf(Math.round(((float) displayMetrics.widthPixels) / displayMetrics.density)));
    }

    @NotNull
    public final WebView getWebView(@NotNull Context context) throws InstantiationException {
        C8255OooO0o0.OooOOO0(context, "context");
        try {
            return new WebView(context);
        } catch (Resources.NotFoundException e) {
            throw new InstantiationException("Cannot instantiate WebView due to Resources.NotFoundException: " + e + ".message");
        } catch (Exception e2) {
            throw new InstantiationException(e2.getMessage());
        }
    }
}
