package oOOO0O0O.oO0OoOo0;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/* renamed from: oOOO0O0O.oO0OoOo0.OooO00o  reason: case insensitive filesystem */
public final class C7969OooO00o {
    public static final C7969OooO00o HISPj7KHQ7 = new C7969OooO00o();
    private final Map<String, Class<? extends C7973OyIbF7L6XB>> nameToHandler;
    private final Map<Class<? extends C7967DxDJysLV5r>, Class<? extends C7973OyIbF7L6XB>> policyToHandler;

    public C7969OooO00o() {
        HashMap hashMap = new HashMap();
        this.nameToHandler = hashMap;
        HashMap hashMap2 = new HashMap();
        this.policyToHandler = hashMap2;
        if (!hashMap.containsKey("Standard")) {
            Class<C7972OooO0Oo> cls = C7972OooO0Oo.class;
            hashMap.put("Standard", cls);
            hashMap2.put(C7971OooO0OO.class, cls);
            if (!hashMap.containsKey("Adobe.PubSec")) {
                Class<C7977cWbN6pumKk> cls2 = C7977cWbN6pumKk.class;
                hashMap.put("Adobe.PubSec", cls2);
                hashMap2.put(C7974R7N8DF4OVS.class, cls2);
                return;
            }
            throw new IllegalStateException("The security handler name is already registered");
        }
        throw new IllegalStateException("The security handler name is already registered");
    }

    public final C7973OyIbF7L6XB HISPj7KHQ7(String str) {
        Class cls = this.nameToHandler.get(str);
        if (cls == null) {
            return null;
        }
        try {
            return (C7973OyIbF7L6XB) cls.getDeclaredConstructor((Class[]) null).newInstance((Object[]) null);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (InstantiationException e3) {
            throw new RuntimeException(e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }
}
