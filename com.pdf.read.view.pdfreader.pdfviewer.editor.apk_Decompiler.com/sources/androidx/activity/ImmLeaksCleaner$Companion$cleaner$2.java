package androidx.activity;

import android.view.inputmethod.InputMethodManager;
import java.lang.reflect.Field;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooo000.C0593OooOOo;
import oOOO0O0O.Oooo000.C0594OooOOo0;
import oOOO0O0O.Oooo000.C0595OooOOoo;

final class ImmLeaksCleaner$Companion$cleaner$2 extends Lambda implements Function0<C0594OooOOo0> {
    public static final ImmLeaksCleaner$Companion$cleaner$2 INSTANCE = new ImmLeaksCleaner$Companion$cleaner$2();

    public ImmLeaksCleaner$Companion$cleaner$2() {
        super(0);
    }

    public final C0594OooOOo0 invoke() {
        Class<InputMethodManager> cls = InputMethodManager.class;
        try {
            Field declaredField = cls.getDeclaredField("mServedView");
            declaredField.setAccessible(true);
            Field declaredField2 = cls.getDeclaredField("mNextServedView");
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mH");
            declaredField3.setAccessible(true);
            return new C0595OooOOoo(declaredField3, declaredField, declaredField2);
        } catch (NoSuchFieldException unused) {
            return C0593OooOOo.HISPj7KHQ7;
        }
    }
}
