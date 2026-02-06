package oOOO0O0O.Oooo;

import android.view.InflateException;
import android.view.MenuItem;
import java.lang.reflect.Method;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.Oooo.SJowARcXwM  reason: case insensitive filesystem */
public final class C0582SJowARcXwM implements MenuItem.OnMenuItemClickListener {
    private static final Class<?>[] PARAM_TYPES = {MenuItem.class};
    private Method mMethod;
    private Object mRealOwner;

    public C0582SJowARcXwM(Object obj, String str) {
        this.mRealOwner = obj;
        Class<?> cls = obj.getClass();
        try {
            this.mMethod = cls.getMethod(str, PARAM_TYPES);
        } catch (Exception e) {
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Couldn't resolve menu item onClick handler ", str, " in class ");
            OooOOO0.append(cls.getName());
            InflateException inflateException = new InflateException(OooOOO0.toString());
            inflateException.initCause(e);
            throw inflateException;
        }
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        try {
            if (this.mMethod.getReturnType() == Boolean.TYPE) {
                return ((Boolean) this.mMethod.invoke(this.mRealOwner, new Object[]{menuItem})).booleanValue();
            }
            this.mMethod.invoke(this.mRealOwner, new Object[]{menuItem});
            return true;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
