package oOOO0O0O.oO0oOO0O;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function12;
import kotlin.jvm.functions.Function13;
import kotlin.jvm.functions.Function14;
import kotlin.jvm.functions.Function15;
import kotlin.jvm.functions.Function16;
import kotlin.jvm.functions.Function17;
import kotlin.jvm.functions.Function18;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function20;
import kotlin.jvm.functions.Function21;
import kotlin.jvm.functions.Function22;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.reflect.KClass;
import kotlin.reflect.KVisibility;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oO00o.C8217R7N8DF4OVS;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOO0O.cWbN6pumKk  reason: case insensitive filesystem */
public final class C8267cWbN6pumKk implements KClass, C8264R7N8DF4OVS {
    @NotNull
    private static final Map<Class<? extends C8217R7N8DF4OVS>, Integer> FUNCTION_CLASSES;
    /* access modifiers changed from: private */
    @NotNull
    public static final HashMap<String, String> classFqNames;
    @NotNull
    private static final HashMap<String, String> primitiveFqNames;
    @NotNull
    private static final HashMap<String, String> primitiveWrapperFqNames;
    @NotNull
    private static final Map<String, String> simpleNames;
    @NotNull
    private final Class<?> jClass;

    static {
        Iterable o00Ooo = OooOO0O.o00Ooo(Function0.class, Function1.class, Function2.class, Function3.class, Function4.class, Function5.class, Function6.class, Function7.class, Function8.class, Function9.class, Function10.class, Function11.class, Function12.class, Function13.class, Function14.class, Function15.class, Function16.class, Function17.class, Function18.class, Function19.class, Function20.class, Function21.class, Function22.class);
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(o00Ooo, 10));
        int i = 0;
        for (Object next : o00Ooo) {
            int i2 = i + 1;
            if (i >= 0) {
                arrayList.add(new Pair((Class) next, Integer.valueOf(i)));
                i = i2;
            } else {
                OooOO0O.o00oO0O();
                throw null;
            }
        }
        FUNCTION_CLASSES = HISPj7KHQ7.OooO0OO(arrayList);
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        primitiveFqNames = hashMap;
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        primitiveWrapperFqNames = hashMap2;
        HashMap<String, String> hashMap3 = new HashMap<>();
        hashMap3.put("java.lang.Object", "kotlin.Any");
        hashMap3.put("java.lang.String", "kotlin.String");
        hashMap3.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap3.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap3.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap3.put("java.lang.Number", "kotlin.Number");
        hashMap3.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap3.put("java.lang.Enum", "kotlin.Enum");
        hashMap3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap3.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap3.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap3.put("java.util.List", "kotlin.collections.List");
        hashMap3.put("java.util.Set", "kotlin.collections.Set");
        hashMap3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap3.put("java.util.Map", "kotlin.collections.Map");
        hashMap3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap3.putAll(hashMap);
        hashMap3.putAll(hashMap2);
        Collection<String> values = hashMap.values();
        C8255OooO0o0.OooOO0o(values, "<get-values>(...)");
        for (String str : values) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            C8255OooO0o0.OooOO0(str);
            sb.append(OooOO0.o0000o0('.', str, str));
            sb.append("CompanionObject");
            Pair pair = new Pair(sb.toString(), str.concat(".Companion"));
            hashMap3.put(pair.getFirst(), pair.getSecond());
        }
        for (Map.Entry next2 : FUNCTION_CLASSES.entrySet()) {
            int intValue = ((Number) next2.getValue()).intValue();
            String name = ((Class) next2.getKey()).getName();
            hashMap3.put(name, "kotlin.Function" + intValue);
        }
        classFqNames = hashMap3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C8190OooOoO0.Wja3o2vx62(hashMap3.size()));
        for (Map.Entry entry : hashMap3.entrySet()) {
            Object key = entry.getKey();
            String str2 = (String) entry.getValue();
            C8255OooO0o0.OooOO0(str2);
            linkedHashMap.put(key, OooOO0.o0000o0('.', str2, str2));
        }
        simpleNames = linkedHashMap;
    }

    public C8267cWbN6pumKk(Class cls) {
        C8255OooO0o0.OooOOO0(cls, "jClass");
        this.jClass = cls;
    }

    public static void eyd3OXAZgV() {
        throw new KotlinReflectionNotSupportedError();
    }

    public final Class HISPj7KHQ7() {
        return this.jClass;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C8267cWbN6pumKk) && OooO0O0.OooOOO0(this).equals(OooO0O0.OooOOO0((KClass) obj));
    }

    public final List getAnnotations() {
        eyd3OXAZgV();
        throw null;
    }

    public final Collection getConstructors() {
        eyd3OXAZgV();
        throw null;
    }

    public final Collection getMembers() {
        eyd3OXAZgV();
        throw null;
    }

    public final Collection getNestedClasses() {
        eyd3OXAZgV();
        throw null;
    }

    public final Object getObjectInstance() {
        eyd3OXAZgV();
        throw null;
    }

    public final String getQualifiedName() {
        String str;
        Class<?> cls = this.jClass;
        C8255OooO0o0.OooOOO0(cls, "jClass");
        String str2 = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) classFqNames.get(componentType.getName())) != null) {
                str2 = str.concat("Array");
            }
            return str2 == null ? "kotlin.Array" : str2;
        }
        String str3 = (String) classFqNames.get(cls.getName());
        return str3 == null ? cls.getCanonicalName() : str3;
    }

    public final List getSealedSubclasses() {
        eyd3OXAZgV();
        throw null;
    }

    public final String getSimpleName() {
        String str;
        Class<?> cls = this.jClass;
        C8255OooO0o0.OooOOO0(cls, "jClass");
        String str2 = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (cls.isLocalClass()) {
            String simpleName = cls.getSimpleName();
            Method enclosingMethod = cls.getEnclosingMethod();
            if (enclosingMethod != null) {
                return OooOO0.o0000OoO(simpleName, enclosingMethod.getName() + '$');
            }
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                return OooOO0.o0000Oo('$', simpleName, simpleName);
            }
            return OooOO0.o0000OoO(simpleName, enclosingConstructor.getName() + '$');
        } else if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = simpleNames.get(componentType.getName())) != null) {
                str2 = str.concat("Array");
            }
            return str2 == null ? "Array" : str2;
        } else {
            String str3 = simpleNames.get(cls.getName());
            return str3 == null ? cls.getSimpleName() : str3;
        }
    }

    public final List getSupertypes() {
        eyd3OXAZgV();
        throw null;
    }

    public final List getTypeParameters() {
        eyd3OXAZgV();
        throw null;
    }

    public final KVisibility getVisibility() {
        eyd3OXAZgV();
        throw null;
    }

    public final int hashCode() {
        return OooO0O0.OooOOO0(this).hashCode();
    }

    public final boolean isAbstract() {
        eyd3OXAZgV();
        throw null;
    }

    public final boolean isCompanion() {
        eyd3OXAZgV();
        throw null;
    }

    public final boolean isData() {
        eyd3OXAZgV();
        throw null;
    }

    public final boolean isFinal() {
        eyd3OXAZgV();
        throw null;
    }

    public final boolean isFun() {
        eyd3OXAZgV();
        throw null;
    }

    public final boolean isInner() {
        eyd3OXAZgV();
        throw null;
    }

    public final boolean isInstance(Object obj) {
        Class<?> cls = this.jClass;
        C8255OooO0o0.OooOOO0(cls, "jClass");
        Map<Class<? extends C8217R7N8DF4OVS>, Integer> map = FUNCTION_CLASSES;
        C8255OooO0o0.OooOO0O(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = map.get(cls);
        if (num != null) {
            return C8259OooOO0O.OoooO00(num.intValue(), obj);
        }
        if (cls.isPrimitive()) {
            cls = OooO0O0.OooOOO0(C8256OooO0oO.Wja3o2vx62(cls));
        }
        return cls.isInstance(obj);
    }

    public final boolean isOpen() {
        eyd3OXAZgV();
        throw null;
    }

    public final boolean isSealed() {
        eyd3OXAZgV();
        throw null;
    }

    public final boolean isValue() {
        eyd3OXAZgV();
        throw null;
    }

    public final String toString() {
        return this.jClass + " (Kotlin reflection is not available)";
    }
}
