package androidx.work;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o00o0Oo0.C2823OooO00o;
import oOOO0O0O.o00o0Oo0.C2844R7N8DF4OVS;
import oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class ArrayCreatingInputMerger extends C2823OooO00o {
    public final C2847cWbN6pumKk Wja3o2vx62(ArrayList arrayList) {
        Object newInstance;
        C2844R7N8DF4OVS r7n8df4ovs = new C2844R7N8DF4OVS();
        HashMap hashMap = new HashMap();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Map unmodifiableMap = Collections.unmodifiableMap(((C2847cWbN6pumKk) it2.next()).HISPj7KHQ7);
            C8255OooO0o0.OooOO0o(unmodifiableMap, "input.keyValueMap");
            Iterator it3 = unmodifiableMap.entrySet().iterator();
            while (true) {
                if (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    Class cls = value != null ? value.getClass() : String.class;
                    Object obj = hashMap.get(str);
                    C8255OooO0o0.OooOO0o(str, "key");
                    if (obj != null) {
                        Class<?> cls2 = obj.getClass();
                        if (cls2.equals(cls)) {
                            C8255OooO0o0.OooOO0o(value, "value");
                            int length = Array.getLength(obj);
                            int length2 = Array.getLength(value);
                            Class<?> componentType = obj.getClass().getComponentType();
                            C8255OooO0o0.OooOO0(componentType);
                            Object newInstance2 = Array.newInstance(componentType, length + length2);
                            System.arraycopy(obj, 0, newInstance2, 0, length);
                            System.arraycopy(value, 0, newInstance2, length, length2);
                            C8255OooO0o0.OooOO0o(newInstance2, "newArray");
                            value = newInstance2;
                            C8255OooO0o0.OooOO0o(value, "if (existingValue == nul…      }\n                }");
                            hashMap.put(str, value);
                        } else if (C8255OooO0o0.OooO0o(cls2.getComponentType(), cls)) {
                            int length3 = Array.getLength(obj);
                            newInstance = Array.newInstance(cls, length3 + 1);
                            System.arraycopy(obj, 0, newInstance, 0, length3);
                            Array.set(newInstance, length3, value);
                            C8255OooO0o0.OooOO0o(newInstance, "newArray");
                        } else {
                            throw new IllegalArgumentException();
                        }
                    } else if (cls.isArray()) {
                        C8255OooO0o0.OooOO0o(value, "if (existingValue == nul…      }\n                }");
                        hashMap.put(str, value);
                    } else {
                        newInstance = Array.newInstance(cls, 1);
                        Array.set(newInstance, 0, value);
                        C8255OooO0o0.OooOO0o(newInstance, "newArray");
                    }
                    value = newInstance;
                    C8255OooO0o0.OooOO0o(value, "if (existingValue == nul…      }\n                }");
                    hashMap.put(str, value);
                }
            }
        }
        r7n8df4ovs.eyd3OXAZgV(hashMap);
        return r7n8df4ovs.HISPj7KHQ7();
    }
}
