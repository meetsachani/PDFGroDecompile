package oOOO0O0O.OoooO0;

import android.content.res.Resources;
import android.widget.ThemedSpinnerAdapter;
import java.util.Objects;

/* renamed from: oOOO0O0O.OoooO0.OooOooO  reason: case insensitive filesystem */
public abstract class C0692OooOooO {
    public static void HISPj7KHQ7(ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
        if (!Objects.equals(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }
}
