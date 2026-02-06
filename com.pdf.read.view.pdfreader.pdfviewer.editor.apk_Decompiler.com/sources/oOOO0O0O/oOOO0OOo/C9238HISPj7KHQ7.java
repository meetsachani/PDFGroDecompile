package oOOO0O0O.oOOO0ooo;

import androidx.fragment.app.C0362OooO0oO;
import androidx.fragment.app.Fragment;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8267cWbN6pumKk;
import oOOO0O0O.oOOOO00.C9240HISPj7KHQ7;
import oOOO0O0O.oOOOO000.C9241HISPj7KHQ7;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import org.jetbrains.annotations.Nullable;
import org.koin.core.scope.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOO0ooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9238HISPj7KHQ7 extends C0362OooO0oO implements C9241HISPj7KHQ7 {
    @Nullable
    private final HISPj7KHQ7 scope = null;

    public final oOOO0O0O.oOOOO0OO.HISPj7KHQ7 HISPj7KHQ7() {
        return C9240HISPj7KHQ7.HISPj7KHQ7.HISPj7KHQ7();
    }

    public final Fragment Wja3o2vx62(ClassLoader classLoader, String str) {
        C8255OooO0o0.OooOOO0(classLoader, "classLoader");
        C8255OooO0o0.OooOOO0(str, "className");
        C8267cWbN6pumKk Wja3o2vx62 = C8256OooO0oO.Wja3o2vx62(Class.forName(str));
        HISPj7KHQ7 hISPj7KHQ7 = this.scope;
        Fragment fragment = hISPj7KHQ7 != null ? (Fragment) hISPj7KHQ7.cWbN6pumKk((Function0) null, Wja3o2vx62, (C9249HISPj7KHQ7) null) : (Fragment) C9240HISPj7KHQ7.HISPj7KHQ7.HISPj7KHQ7().R7N8DF4OVS(Wja3o2vx62, (C9249HISPj7KHQ7) null, (Function0) null);
        if (fragment != null) {
            return fragment;
        }
        try {
            Fragment fragment2 = (Fragment) C0362OooO0oO.DxDJysLV5r(classLoader, str).getConstructor((Class[]) null).newInstance((Object[]) null);
            C8255OooO0o0.OooOO0o(fragment2, "instantiate(...)");
            return fragment2;
        } catch (InstantiationException e) {
            throw new Fragment.InstantiationException(OooOOO0.OooO00o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (IllegalAccessException e2) {
            throw new Fragment.InstantiationException(OooOOO0.OooO00o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new Fragment.InstantiationException(OooOOO0.OooO00o("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new Fragment.InstantiationException(OooOOO0.OooO00o("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
