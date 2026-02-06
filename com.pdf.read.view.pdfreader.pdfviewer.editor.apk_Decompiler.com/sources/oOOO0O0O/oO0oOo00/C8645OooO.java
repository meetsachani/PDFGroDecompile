package oOOO0O0O.oO0ooO00;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ClassValueParametrizedCache$getgIAlus$$inlined$getOrSet$1;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.OooO  reason: case insensitive filesystem */
public final class C8645OooO implements C8689OoooOOo {
    @NotNull
    private final C8654OooOO0 classValue = new C8654OooOO0();
    @NotNull
    private final Function2<KClass<Object>, List<? extends KType>, KSerializer> compute;

    public C8645OooO(Function2 function2) {
        C8255OooO0o0.OooOOO0(function2, "compute");
        this.compute = function2;
    }

    public final Object HISPj7KHQ7(KClass kClass, ArrayList arrayList) {
        Object obj;
        C8255OooO0o0.OooOOO0(kClass, "key");
        Object OooO = this.classValue.get(OooO0O0.OooOO0o(kClass));
        C8255OooO0o0.OooOO0o(OooO, "get(...)");
        C8684OoooO0 ooooO0 = (C8684OoooO0) OooO;
        Object obj2 = ooooO0.HISPj7KHQ7.get();
        if (obj2 == null) {
            obj2 = ooooO0.HISPj7KHQ7(new ClassValueParametrizedCache$getgIAlus$$inlined$getOrSet$1());
        }
        C8688OoooOOO ooooOOO = (C8688OoooOOO) obj2;
        ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new C8675Oooo00O((KType) it2.next()));
        }
        ConcurrentHashMap HISPj7KHQ7 = ooooOOO.serializers;
        Object obj3 = HISPj7KHQ7.get(arrayList2);
        if (obj3 == null) {
            try {
                obj = Result.m4391constructorimpl(this.compute.invoke(kClass, arrayList));
            } catch (Throwable th) {
                obj = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
            }
            Result r6 = Result.m4390boximpl(obj);
            Object putIfAbsent = HISPj7KHQ7.putIfAbsent(arrayList2, r6);
            obj3 = putIfAbsent == null ? r6 : putIfAbsent;
        }
        C8255OooO0o0.OooOO0o(obj3, "getOrPut(...)");
        return ((Result) obj3).m4400unboximpl();
    }
}
