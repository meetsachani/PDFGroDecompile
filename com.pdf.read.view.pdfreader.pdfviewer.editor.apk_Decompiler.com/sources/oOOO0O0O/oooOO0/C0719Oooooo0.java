package oOOO0O0O.OoooO0;

import android.widget.AbsListView;
import java.lang.reflect.Field;

/* renamed from: oOOO0O0O.OoooO0.Oooooo0  reason: case insensitive filesystem */
public abstract class C0719Oooooo0 {
    private static final Field sIsChildViewEnabled;

    static {
        Field field = null;
        try {
            field = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            field.setAccessible(true);
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
        sIsChildViewEnabled = field;
    }

    public static boolean HISPj7KHQ7(AbsListView absListView) {
        Field field = sIsChildViewEnabled;
        if (field == null) {
            return false;
        }
        try {
            return field.getBoolean(absListView);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void Wja3o2vx62(AbsListView absListView, boolean z) {
        Field field = sIsChildViewEnabled;
        if (field != null) {
            try {
                field.set(absListView, Boolean.valueOf(z));
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
    }
}
