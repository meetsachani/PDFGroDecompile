package oOOO0O0O.o0O00oO0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import oOOO0O0O.Oooo.C0571BsUTWEAMAI;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o000OOoO.C1447OooO0oO;

public abstract class BsUTWEAMAI {
    private static volatile boolean shouldCallAppCompatResources = true;

    public static Drawable HISPj7KHQ7(Context context, Context context2, int i, Resources.Theme theme) {
        try {
            if (shouldCallAppCompatResources) {
                return Wja3o2vx62(context2, i, theme);
            }
        } catch (NoClassDefFoundError unused) {
            shouldCallAppCompatResources = false;
        } catch (IllegalStateException e) {
            if (!context.getPackageName().equals(context2.getPackageName())) {
                return Wja3o2vx62.getDrawable(context2, i);
            }
            throw e;
        } catch (Resources.NotFoundException unused2) {
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        Resources resources = context2.getResources();
        int i2 = C1447OooO0oO.HISPj7KHQ7;
        return resources.getDrawable(i, theme);
    }

    public static Drawable Wja3o2vx62(Context context, int i, Resources.Theme theme) {
        if (theme != null) {
            C0571BsUTWEAMAI bsUTWEAMAI = new C0571BsUTWEAMAI(context, theme);
            bsUTWEAMAI.HISPj7KHQ7(theme.getResources().getConfiguration());
            context = bsUTWEAMAI;
        }
        return oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(context, i);
    }
}
