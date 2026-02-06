package com.ping.comed.reflect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.collect.C6997OoooOOo;
import com.ping.comed.collect.ImmutableList;
import com.ping.comed.collect.ImmutableSet;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;
import java.util.Set;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oO00OOO.OooOO0O;
import oOOO0O0O.oO00OOoO.C7319eyd3OXAZgV;
import oOOO0O0O.oOOoOoOO.C9578DxDJysLV5r;
import oOOO0O0O.oOOoOoOO.C9580OooO;
import oOOO0O0O.oOOoOoOO.C9582OooO0O0;
import oOOO0O0O.oOOoOoOO.C9583OooO0OO;
import oOOO0O0O.oOOoOoOO.C9584OooO0Oo;
import oOOO0O0O.oOOoOoOO.C9588OooO0oo;
import oOOO0O0O.oOOoOoOO.C9596R7N8DF4OVS;
import oOOO0O0O.oOOoOoOO.C9598Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9600eyd3OXAZgV;
import oOOO0O0O.oOo00Oo0.C9790Oooo0OO;
import oOOO0O0O.oOo00Oo0.C9795OoooO;
import oOOO0O0O.oOo00Oo0.C9806Ooooo0o;
import oOOO0O0O.oOo00Oo0.C9813Ooooooo;

public abstract class TypeToken<T> extends C9600eyd3OXAZgV implements Serializable {
    /* access modifiers changed from: private */
    public final Type runtimeType;
    private transient HISPj7KHQ7 typeResolver;

    public final class ClassSet extends TypeToken<T>.TypeSet {
        private static final long serialVersionUID = 0;
        private transient ImmutableSet<TypeToken<? super T>> classes;

        private ClassSet() {
            super();
        }

        private Object readResolve() {
            return TypeToken.this.getTypes().classes();
        }

        public TypeToken<T>.TypeSet classes() {
            return this;
        }

        public TypeToken<T>.TypeSet interfaces() {
            throw new UnsupportedOperationException("classes().interfaces() not supported.");
        }

        /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.oOOoOoOO.OooO0oo, oOOO0O0O.oOOoOoOO.OooO0o] */
        public Set<Class<? super T>> rawTypes() {
            return ImmutableSet.copyOf(new C9588OooO0oo(C9580OooO.Wja3o2vx62).Wja3o2vx62(TypeToken.this.getImmediateRawTypes()));
        }

        public /* synthetic */ ClassSet(TypeToken typeToken, C9582OooO0O0 oooO0O0) {
            this();
        }

        /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.oOOoOoOO.OooO0oo, oOOO0O0O.oOOoOoOO.OooO0o] */
        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet<TypeToken<? super T>> immutableSet = this.classes;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet<TypeToken<? super T>> DxDJysLV5r = C9790Oooo0OO.Wja3o2vx62(new C9588OooO0oo(C9580OooO.HISPj7KHQ7).Wja3o2vx62(ImmutableList.of(TypeToken.this))).HISPj7KHQ7(TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD).DxDJysLV5r();
            this.classes = DxDJysLV5r;
            return DxDJysLV5r;
        }
    }

    public static final class SimpleTypeToken<T> extends TypeToken<T> {
        private static final long serialVersionUID = 0;

        public SimpleTypeToken(Type type) {
            super(type, (C9582OooO0O0) null);
        }
    }

    public enum TypeFilter implements OooOO0O {
        IGNORE_TYPE_VARIABLE_OR_WILDCARD {
            public boolean apply(TypeToken<?> typeToken) {
                return !(typeToken.runtimeType instanceof TypeVariable) && !(typeToken.runtimeType instanceof WildcardType);
            }
        },
        INTERFACE_ONLY {
            public boolean apply(TypeToken<?> typeToken) {
                return typeToken.getRawType().isInterface();
            }
        }
    }

    public TypeToken() {
        Type capture = capture();
        this.runtimeType = capture;
        C6887OooO0oo.OooOOoo(!(capture instanceof TypeVariable), "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.", capture);
    }

    private TypeToken<? super T> boundAsSuperclass(Type type) {
        TypeToken<?> of = of(type);
        if (of.getRawType().isInterface()) {
            return null;
        }
        return of;
    }

    private ImmutableList<TypeToken<? super T>> boundsAsInterfaces(Type[] typeArr) {
        C9806Ooooo0o builder = ImmutableList.builder();
        for (Type of : typeArr) {
            TypeToken<?> of2 = of(of);
            if (of2.getRawType().isInterface()) {
                builder.OooOo00(of2);
            }
        }
        return builder.OooOo0();
    }

    private TypeToken<? extends T> getArraySubtype(Class<?> cls) {
        return of(newArrayClassOrGenericArrayType(getComponentType().getSubtype(cls.getComponentType()).runtimeType));
    }

    private TypeToken<? super T> getArraySupertype(Class<? super T> cls) {
        TypeToken<?> componentType = getComponentType();
        Object[] objArr = {cls, this};
        if (componentType != null) {
            return of(newArrayClassOrGenericArrayType(componentType.getSupertype(cls.getComponentType()).runtimeType));
        }
        throw new NullPointerException(C6887OooO0oo.OooOoOO("%s isn't a super type of %s", objArr));
    }

    /* access modifiers changed from: private */
    public ImmutableSet<Class<? super T>> getImmediateRawTypes() {
        return getRawTypes(this.runtimeType);
    }

    public static ImmutableSet<Class<?>> getRawTypes(Type type) {
        type.getClass();
        C9813Ooooooo builder = ImmutableSet.builder();
        new C9584OooO0Oo(builder, 1).HISPj7KHQ7(type);
        return builder.OooOo0O();
    }

    private TypeToken<? extends T> getSubtypeFromLowerBounds(Class<?> cls, Type[] typeArr) {
        if (typeArr.length > 0) {
            return of(typeArr[0]).getSubtype(cls);
        }
        throw new IllegalArgumentException(cls + " isn't a subclass of " + this);
    }

    private TypeToken<? super T> getSupertypeFromUpperBounds(Class<? super T> cls, Type[] typeArr) {
        for (Type of : typeArr) {
            TypeToken<?> of2 = of(of);
            if (of(cls).isAssignableFrom(of2)) {
                return of2.getSupertype(cls);
            }
        }
        throw new IllegalArgumentException(cls + " isn't a super type of " + this);
    }

    private static boolean isAssignable(Type type, Type type2) {
        if (type2.equals(type)) {
            return true;
        }
        if (type2 instanceof WildcardType) {
            return isAssignableToWildcardType(type, (WildcardType) type2);
        }
        if (type instanceof TypeVariable) {
            return isAssignableFromAny(((TypeVariable) type).getBounds(), type2);
        }
        if (type instanceof WildcardType) {
            return isAssignableFromAny(((WildcardType) type).getUpperBounds(), type2);
        }
        if (type instanceof GenericArrayType) {
            return isAssignableFromGenericArrayType((GenericArrayType) type, type2);
        }
        if (type2 instanceof Class) {
            return isAssignableToClass(type, (Class) type2);
        }
        if (type2 instanceof ParameterizedType) {
            return isAssignableToParameterizedType(type, (ParameterizedType) type2);
        }
        if (type2 instanceof GenericArrayType) {
            return isAssignableToGenericArrayType(type, (GenericArrayType) type2);
        }
        return false;
    }

    private static boolean isAssignableBySubtypeBound(Type type, WildcardType wildcardType) {
        Type subtypeBound = subtypeBound(wildcardType);
        if (subtypeBound == null) {
            return true;
        }
        Type subtypeBound2 = subtypeBound(type);
        if (subtypeBound2 == null) {
            return false;
        }
        return isAssignable(subtypeBound, subtypeBound2);
    }

    private static boolean isAssignableFromAny(Type[] typeArr, Type type) {
        for (Type isAssignable : typeArr) {
            if (isAssignable(isAssignable, type)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isAssignableFromGenericArrayType(GenericArrayType genericArrayType, Type type) {
        Type type2;
        Type type3;
        if (type instanceof Class) {
            Class<Object> cls = (Class) type;
            if (!cls.isArray()) {
                return cls == Object.class;
            }
            type3 = genericArrayType.getGenericComponentType();
            type2 = cls.getComponentType();
        } else if (!(type instanceof GenericArrayType)) {
            return false;
        } else {
            type3 = genericArrayType.getGenericComponentType();
            type2 = ((GenericArrayType) type).getGenericComponentType();
        }
        return isAssignable(type3, type2);
    }

    private static boolean isAssignableToClass(Type type, Class<?> cls) {
        return cls.isAssignableFrom(getRawType(type));
    }

    private static boolean isAssignableToGenericArrayType(Type type, GenericArrayType genericArrayType) {
        Type type2;
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (!cls.isArray()) {
                return false;
            }
            type2 = cls.getComponentType();
        } else if (!(type instanceof GenericArrayType)) {
            return false;
        } else {
            type2 = ((GenericArrayType) type).getGenericComponentType();
        }
        return isAssignable(type2, genericArrayType.getGenericComponentType());
    }

    private static boolean isAssignableToParameterizedType(Type type, ParameterizedType parameterizedType) {
        Class<?> rawType = getRawType(parameterizedType);
        if (!rawType.isAssignableFrom(getRawType(type))) {
            return false;
        }
        TypeVariable[] typeParameters = rawType.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        TypeToken<?> of = of(type);
        for (int i = 0; i < typeParameters.length; i++) {
            if (!matchTypeArgument(of.resolveType(typeParameters[i]).runtimeType, actualTypeArguments[i])) {
                return false;
            }
        }
        return true;
    }

    private static boolean isAssignableToWildcardType(Type type, WildcardType wildcardType) {
        return isAssignable(type, supertypeBound(wildcardType)) && isAssignableBySubtypeBound(type, wildcardType);
    }

    private boolean isWrapper() {
        return C7319eyd3OXAZgV.HISPj7KHQ7().contains(this.runtimeType);
    }

    private static boolean matchTypeArgument(Type type, Type type2) {
        if (type.equals(type2)) {
            return true;
        }
        if (type2 instanceof WildcardType) {
            return isAssignableToWildcardType(type, (WildcardType) type2);
        }
        return false;
    }

    private static Type newArrayClassOrGenericArrayType(Type type) {
        return Types$JavaVersion.JAVA7.newArrayType(type);
    }

    public static <T> TypeToken<T> of(Class<T> cls) {
        return new SimpleTypeToken(cls);
    }

    /* access modifiers changed from: private */
    public Type[] resolveInPlace(Type[] typeArr) {
        for (int i = 0; i < typeArr.length; i++) {
            typeArr[i] = resolveType(typeArr[i]).getType();
        }
        return typeArr;
    }

    private TypeToken<?> resolveSupertype(Type type) {
        TypeToken<?> resolveType = resolveType(type);
        resolveType.typeResolver = this.typeResolver;
        return resolveType;
    }

    private Type resolveTypeArgsForSubclass(Class<?> cls) {
        if (this.runtimeType instanceof Class) {
            return cls;
        }
        TypeToken<? extends Object> genericType = toGenericType(cls);
        Type type = genericType.getSupertype(getRawType()).runtimeType;
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7();
        Type type2 = this.runtimeType;
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        HashMap hashMap = new HashMap();
        type.getClass();
        type2.getClass();
        HISPj7KHQ7.Wja3o2vx62(type, type2, hashMap);
        return hISPj7KHQ7.BsUTWEAMAI(hashMap).eyd3OXAZgV(genericType.runtimeType);
    }

    private static Type subtypeBound(Type type) {
        return type instanceof WildcardType ? subtypeBound((WildcardType) type) : type;
    }

    private static Type supertypeBound(Type type) {
        return type instanceof WildcardType ? supertypeBound((WildcardType) type) : type;
    }

    public static <T> TypeToken<? extends T> toGenericType(Class<T> cls) {
        Type type;
        if (cls.isArray()) {
            type = eyd3OXAZgV.R7N8DF4OVS(toGenericType(cls.getComponentType()).runtimeType);
        } else {
            TypeVariable[] typeParameters = cls.getTypeParameters();
            if (typeParameters.length <= 0) {
                return of(cls);
            }
            int i = eyd3OXAZgV.HISPj7KHQ7;
            type = new Types$ParameterizedTypeImpl(Types$ClassOwnership.JVM_BEHAVIOR.getOwnerType(cls), cls, typeParameters);
        }
        return of(type);
    }

    public final C9598Wja3o2vx62 constructor(Constructor<?> constructor) {
        C6887OooO0oo.OooOO0O(constructor.getDeclaringClass() == getRawType(), "%s not declared by %s", constructor, getRawType());
        return new C9583OooO0OO(this, constructor);
    }

    public boolean equals(Object obj) {
        if (obj instanceof TypeToken) {
            return this.runtimeType.equals(((TypeToken) obj).runtimeType);
        }
        return false;
    }

    public final TypeToken<?> getComponentType() {
        Type BsUTWEAMAI = eyd3OXAZgV.BsUTWEAMAI(this.runtimeType);
        if (BsUTWEAMAI == null) {
            return null;
        }
        return of(BsUTWEAMAI);
    }

    public final ImmutableList<TypeToken<? super T>> getGenericInterfaces() {
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return boundsAsInterfaces(((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return boundsAsInterfaces(((WildcardType) type).getUpperBounds());
        }
        C9806Ooooo0o builder = ImmutableList.builder();
        for (Type resolveSupertype : getRawType().getGenericInterfaces()) {
            builder.OooOo00(resolveSupertype(resolveSupertype));
        }
        return builder.OooOo0();
    }

    public final TypeToken<? super T> getGenericSuperclass() {
        Type type;
        Type type2 = this.runtimeType;
        if (type2 instanceof TypeVariable) {
            type = ((TypeVariable) type2).getBounds()[0];
        } else if (type2 instanceof WildcardType) {
            type = ((WildcardType) type2).getUpperBounds()[0];
        } else {
            Type genericSuperclass = getRawType().getGenericSuperclass();
            if (genericSuperclass == null) {
                return null;
            }
            return resolveSupertype(genericSuperclass);
        }
        return boundAsSuperclass(type);
    }

    public final Class<? super T> getRawType() {
        return getRawType(this.runtimeType);
    }

    public final TypeToken<? extends T> getSubtype(Class<?> cls) {
        C6887OooO0oo.OooOO0O(!(this.runtimeType instanceof TypeVariable), "Cannot get subtype of type variable <%s>", this);
        Type type = this.runtimeType;
        if (type instanceof WildcardType) {
            return getSubtypeFromLowerBounds(cls, ((WildcardType) type).getLowerBounds());
        }
        C6887OooO0oo.OooOO0O(getRawType().isAssignableFrom(cls), "%s isn't a subclass of %s", cls, this);
        return isArray() ? getArraySubtype(cls) : of(resolveTypeArgsForSubclass(cls));
    }

    public final TypeToken<? super T> getSupertype(Class<? super T> cls) {
        C6887OooO0oo.OooOO0O(cls.isAssignableFrom(getRawType()), "%s is not a super class of %s", cls, this);
        Type type = this.runtimeType;
        return type instanceof TypeVariable ? getSupertypeFromUpperBounds(cls, ((TypeVariable) type).getBounds()) : type instanceof WildcardType ? getSupertypeFromUpperBounds(cls, ((WildcardType) type).getUpperBounds()) : cls.isArray() ? getArraySupertype(cls) : resolveSupertype(toGenericType(cls).runtimeType);
    }

    public final Type getType() {
        return this.runtimeType;
    }

    public final TypeToken<T>.TypeSet getTypes() {
        return new TypeSet();
    }

    public int hashCode() {
        return this.runtimeType.hashCode();
    }

    public final boolean isArray() {
        return getComponentType() != null;
    }

    public final boolean isAssignableFrom(TypeToken<?> typeToken) {
        return isAssignableFrom(typeToken.runtimeType);
    }

    public final boolean isPrimitive() {
        Type type = this.runtimeType;
        return (type instanceof Class) && ((Class) type).isPrimitive();
    }

    public final C9598Wja3o2vx62 method(Method method) {
        C6887OooO0oo.OooOO0O(of(method.getDeclaringClass()).isAssignableFrom((TypeToken<?>) this), "%s not declared by %s", method, this);
        return new C9582OooO0O0(this, method);
    }

    public final TypeToken<T> rejectTypeVariables() {
        new C9584OooO0Oo(this, 0).HISPj7KHQ7(this.runtimeType);
        return this;
    }

    public final TypeToken<?> resolveType(Type type) {
        type.getClass();
        HISPj7KHQ7 hISPj7KHQ7 = this.typeResolver;
        if (hISPj7KHQ7 == null) {
            hISPj7KHQ7 = new HISPj7KHQ7().BsUTWEAMAI(C9596R7N8DF4OVS.cWbN6pumKk(this.runtimeType));
            this.typeResolver = hISPj7KHQ7;
        }
        return of(hISPj7KHQ7.eyd3OXAZgV(type));
    }

    public String toString() {
        return eyd3OXAZgV.OyIbF7L6XB(this.runtimeType);
    }

    public final TypeToken<T> unwrap() {
        return isWrapper() ? of(C7319eyd3OXAZgV.Wja3o2vx62((Class) this.runtimeType)) : this;
    }

    public final <X> TypeToken<T> where(C9578DxDJysLV5r dxDJysLV5r, TypeToken<X> typeToken) {
        new HISPj7KHQ7();
        throw null;
    }

    public final TypeToken<T> wrap() {
        return isPrimitive() ? of(C7319eyd3OXAZgV.eyd3OXAZgV((Class) this.runtimeType)) : this;
    }

    public Object writeReplace() {
        return of(new HISPj7KHQ7().eyd3OXAZgV(this.runtimeType));
    }

    public final class InterfaceSet extends TypeToken<T>.TypeSet {
        private static final long serialVersionUID = 0;
        private final transient TypeToken<T>.TypeSet allTypes;
        private transient ImmutableSet<TypeToken<? super T>> interfaces;

        public InterfaceSet(TypeToken<T>.TypeSet typeSet) {
            super();
            this.allTypes = typeSet;
        }

        private Object readResolve() {
            return TypeToken.this.getTypes().interfaces();
        }

        public TypeToken<T>.TypeSet classes() {
            throw new UnsupportedOperationException("interfaces().classes() not supported.");
        }

        public TypeToken<T>.TypeSet interfaces() {
            return this;
        }

        /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.oO00OOO.OooOO0O, java.lang.Object] */
        public Set<Class<? super T>> rawTypes() {
            return C9790Oooo0OO.Wja3o2vx62(C9580OooO.Wja3o2vx62.Wja3o2vx62(TypeToken.this.getImmediateRawTypes())).HISPj7KHQ7(new Object()).DxDJysLV5r();
        }

        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet<TypeToken<? super T>> immutableSet = this.interfaces;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet<TypeToken<? super T>> DxDJysLV5r = C9790Oooo0OO.Wja3o2vx62(this.allTypes).HISPj7KHQ7(TypeFilter.INTERFACE_ONLY).DxDJysLV5r();
            this.interfaces = DxDJysLV5r;
            return DxDJysLV5r;
        }
    }

    public class TypeSet extends C9795OoooO implements Serializable {
        private static final long serialVersionUID = 0;
        private transient ImmutableSet<TypeToken<? super T>> types;

        public TypeSet() {
        }

        public TypeToken<T>.TypeSet classes() {
            return new ClassSet(TypeToken.this, (C9582OooO0O0) null);
        }

        public TypeToken<T>.TypeSet interfaces() {
            return new InterfaceSet(this);
        }

        public Set<Class<? super T>> rawTypes() {
            return ImmutableSet.copyOf(C9580OooO.Wja3o2vx62.Wja3o2vx62(TypeToken.this.getImmediateRawTypes()));
        }

        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet<TypeToken<? super T>> immutableSet = this.types;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet<TypeToken<? super T>> DxDJysLV5r = C9790Oooo0OO.Wja3o2vx62(C9580OooO.HISPj7KHQ7.Wja3o2vx62(ImmutableList.of(TypeToken.this))).HISPj7KHQ7(TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD).DxDJysLV5r();
            this.types = DxDJysLV5r;
            return DxDJysLV5r;
        }
    }

    public TypeToken(Class<?> cls) {
        Type capture = capture();
        if (capture instanceof Class) {
            this.runtimeType = capture;
        } else {
            this.runtimeType = of(cls).resolveType(capture).runtimeType;
        }
    }

    public static Class<?> getRawType(Type type) {
        return (Class) getRawTypes(type).iterator().next();
    }

    public static TypeToken<?> of(Type type) {
        return new SimpleTypeToken(type);
    }

    private static Type subtypeBound(WildcardType wildcardType) {
        Type[] lowerBounds = wildcardType.getLowerBounds();
        if (lowerBounds.length == 1) {
            return subtypeBound(lowerBounds[0]);
        }
        if (lowerBounds.length == 0) {
            return null;
        }
        throw new AssertionError("Wildcard should have at most one lower bound: " + wildcardType);
    }

    private static Type supertypeBound(WildcardType wildcardType) {
        Type[] upperBounds = wildcardType.getUpperBounds();
        if (upperBounds.length == 1) {
            return supertypeBound(upperBounds[0]);
        }
        if (upperBounds.length == 0) {
            return Object.class;
        }
        throw new AssertionError("There should be at most one upper bound for wildcard type: " + wildcardType);
    }

    public final boolean isAssignableFrom(Type type) {
        type.getClass();
        return isAssignable(type, this.runtimeType);
    }

    public final <X> TypeToken<T> where(C9578DxDJysLV5r dxDJysLV5r, Class<X> cls) {
        return where(dxDJysLV5r, of(cls));
    }

    private TypeToken(Type type) {
        type.getClass();
        this.runtimeType = type;
    }

    public /* synthetic */ TypeToken(Type type, C9582OooO0O0 oooO0O0) {
        this(type);
    }
}
