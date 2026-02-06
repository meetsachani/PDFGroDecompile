package oOOO0O0O.oOOOOo0o;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import okhttp3.Call;
import okhttp3.HttpUrl;

/* renamed from: oOOO0O0O.oOOOOo0o.OoooO00  reason: case insensitive filesystem */
public final class C9294OoooO00 {
    public final Executor BsUTWEAMAI;
    public final List DxDJysLV5r;
    public final Call.Factory HISPj7KHQ7;
    public final boolean R7N8DF4OVS;
    public final HttpUrl Wja3o2vx62;
    public final List eyd3OXAZgV;
    private final Map<Method, C9293OoooO0> serviceMethodCache = new ConcurrentHashMap();

    public C9294OoooO00(Call.Factory factory, HttpUrl httpUrl, List list, List list2, Executor executor, boolean z) {
        this.HISPj7KHQ7 = factory;
        this.Wja3o2vx62 = httpUrl;
        this.eyd3OXAZgV = list;
        this.DxDJysLV5r = list2;
        this.BsUTWEAMAI = executor;
        this.R7N8DF4OVS = z;
    }

    public final C9265OooO0o0 BsUTWEAMAI(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List list = this.eyd3OXAZgV;
        int indexOf = list.indexOf((Object) null) + 1;
        int size = list.size();
        for (int i = indexOf; i < size; i++) {
            C9265OooO0o0 Wja3o2vx622 = ((C9264OooO0Oo) list.get(i)).Wja3o2vx62(type, annotationArr, this);
            if (Wja3o2vx622 != null) {
                return Wja3o2vx622;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n");
        sb.append("  Tried:");
        int size2 = list.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(((C9264OooO0Oo) list.get(indexOf)).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final C9265OooO0o0 DxDJysLV5r(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        List list = this.eyd3OXAZgV;
        int indexOf = list.indexOf((Object) null) + 1;
        int size = list.size();
        for (int i = indexOf; i < size; i++) {
            C9265OooO0o0 HISPj7KHQ72 = ((C9264OooO0Oo) list.get(i)).HISPj7KHQ7(type);
            if (HISPj7KHQ72 != null) {
                return HISPj7KHQ72;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(((C9264OooO0Oo) list.get(indexOf)).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final BsUTWEAMAI HISPj7KHQ7(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List list = this.DxDJysLV5r;
        int indexOf = list.indexOf((Object) null) + 1;
        int size = list.size();
        for (int i = indexOf; i < size; i++) {
            BsUTWEAMAI HISPj7KHQ72 = ((DxDJysLV5r) list.get(i)).HISPj7KHQ7(type, annotationArr);
            if (HISPj7KHQ72 != null) {
                return HISPj7KHQ72;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(((DxDJysLV5r) list.get(indexOf)).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final void R7N8DF4OVS(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        List list = this.eyd3OXAZgV;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((C9264OooO0Oo) list.get(i)).getClass();
        }
    }

    public final Object Wja3o2vx62(Class cls) {
        if (cls.isInterface()) {
            ArrayDeque arrayDeque = new ArrayDeque(1);
            arrayDeque.add(cls);
            while (!arrayDeque.isEmpty()) {
                Class cls2 = (Class) arrayDeque.removeFirst();
                if (cls2.getTypeParameters().length != 0) {
                    StringBuilder sb = new StringBuilder("Type parameters are unsupported on ");
                    sb.append(cls2.getName());
                    if (cls2 != cls) {
                        sb.append(" which is an interface of ");
                        sb.append(cls.getName());
                    }
                    throw new IllegalArgumentException(sb.toString());
                }
                Collections.addAll(arrayDeque, cls2.getInterfaces());
            }
            if (this.R7N8DF4OVS) {
                Oooo0 R7N8DF4OVS2 = Oooo0.R7N8DF4OVS();
                for (Method method : cls.getDeclaredMethods()) {
                    if (!R7N8DF4OVS2.SJowARcXwM(method) && !Modifier.isStatic(method.getModifiers())) {
                        eyd3OXAZgV(method);
                    }
                }
            }
            return Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C9291Oooo0oo(this, cls));
        }
        throw new IllegalArgumentException("API declarations must be interfaces.");
    }

    public final C9293OoooO0 eyd3OXAZgV(Method method) {
        C9293OoooO0 ooooO0;
        C9293OoooO0 ooooO02 = this.serviceMethodCache.get(method);
        if (ooooO02 != null) {
            return ooooO02;
        }
        synchronized (this.serviceMethodCache) {
            try {
                ooooO0 = this.serviceMethodCache.get(method);
                if (ooooO0 == null) {
                    ooooO0 = C9293OoooO0.Wja3o2vx62(this, method);
                    this.serviceMethodCache.put(method, ooooO0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ooooO0;
    }
}
