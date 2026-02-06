package oOOO0O0O.oO00ooOo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import oOOO0O0O.o0OoO0oO.C5028eyd3OXAZgV;

public abstract class Oooo000 {
    public static final C7614Wja3o2vx62 HISPj7KHQ7 = new C7614Wja3o2vx62("io.grpc.Grpc.TRANSPORT_ATTR_REMOTE_ADDR");
    public static final C7614Wja3o2vx62 Wja3o2vx62 = new C7614Wja3o2vx62("io.grpc.Grpc.TRANSPORT_ATTR_LOCAL_ADDR");
    public static final C7614Wja3o2vx62 eyd3OXAZgV = new C7614Wja3o2vx62("io.grpc.Grpc.TRANSPORT_ATTR_SSL_SESSION");

    public static List HISPj7KHQ7(Class cls, Iterable iterable, ClassLoader classLoader, C7588Oooo0o oooo0o) {
        ArrayList arrayList;
        try {
            Class.forName("android.app.Application", false, classLoader);
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                Class cls2 = (Class) it2.next();
                Object obj = null;
                try {
                    obj = cls2.asSubclass(cls).getConstructor((Class[]) null).newInstance((Object[]) null);
                } catch (ClassCastException unused) {
                } catch (Throwable th) {
                    throw new ServiceConfigurationError(String.format("Provider %s could not be instantiated %s", new Object[]{cls2.getName(), th}), th);
                }
                if (obj != null) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        } catch (Exception unused2) {
            ServiceLoader load = ServiceLoader.load(cls, classLoader);
            arrayList = !load.iterator().hasNext() ? ServiceLoader.load(cls) : load;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object next : arrayList) {
            if (oooo0o.eyd3OXAZgV(next)) {
                arrayList3.add(next);
            }
        }
        Collections.sort(arrayList3, Collections.reverseOrder(new C5028eyd3OXAZgV(oooo0o, 2)));
        return Collections.unmodifiableList(arrayList3);
    }
}
