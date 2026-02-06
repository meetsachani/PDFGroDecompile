package oOOO0O0O.oO00ooo;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* renamed from: oOOO0O0O.oO00ooo.OooO0O0  reason: case insensitive filesystem */
public final class C7634OooO0O0 implements InvocationHandler {
    private final List<String> protocols;
    /* access modifiers changed from: private */
    public String selected;
    /* access modifiers changed from: private */
    public boolean unsupported;

    public C7634OooO0O0(ArrayList arrayList) {
        this.protocols = arrayList;
    }

    public final Object invoke(Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (objArr == null) {
            objArr = C7636OooO0Oo.HISPj7KHQ7;
        }
        if (name.equals("supports") && Boolean.TYPE == returnType) {
            return Boolean.TRUE;
        }
        if (name.equals("unsupported") && Void.TYPE == returnType) {
            this.unsupported = true;
            return null;
        } else if (name.equals("protocols") && objArr.length == 0) {
            return this.protocols;
        } else {
            if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof List) {
                    List list = (List) obj2;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        if (this.protocols.contains(list.get(i))) {
                            String str = (String) list.get(i);
                            this.selected = str;
                            return str;
                        }
                    }
                    String str2 = this.protocols.get(0);
                    this.selected = str2;
                    return str2;
                }
            }
            if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                return method.invoke(this, objArr);
            }
            this.selected = (String) objArr[0];
            return null;
        }
    }
}
