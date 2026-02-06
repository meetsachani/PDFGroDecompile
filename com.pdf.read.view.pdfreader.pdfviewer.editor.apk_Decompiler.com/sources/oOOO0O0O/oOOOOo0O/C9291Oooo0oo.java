package oOOO0O0O.oOOOOo0o;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* renamed from: oOOO0O0O.oOOOOo0o.Oooo0oo  reason: case insensitive filesystem */
public final class C9291Oooo0oo implements InvocationHandler {
    public final /* synthetic */ Class HISPj7KHQ7;
    public final /* synthetic */ C9294OoooO00 Wja3o2vx62;
    private final Object[] emptyArgs = new Object[0];
    private final Oooo0 platform = Oooo0.R7N8DF4OVS();

    public C9291Oooo0oo(C9294OoooO00 ooooO00, Class cls) {
        this.Wja3o2vx62 = ooooO00;
        this.HISPj7KHQ7 = cls;
    }

    public final Object invoke(Object obj, Method method, Object[] objArr) {
        if (method.getDeclaringClass() == Object.class) {
            return method.invoke(this, objArr);
        }
        if (objArr == null) {
            objArr = this.emptyArgs;
        }
        return this.platform.SJowARcXwM(method) ? this.platform.cWbN6pumKk(this.HISPj7KHQ7, method, obj, objArr) : this.Wja3o2vx62.eyd3OXAZgV(method).HISPj7KHQ7(objArr);
    }
}
