package com.google.common.reflect;

import com.google.common.collect.C4918OoooO00;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import oOOO0O0O.o00O00OO.C1920OooO0Oo;
import oOOO0O0O.o0Ooo.C5200OoooO;
import oOOO0O0O.o0Ooo.C5211Ooooo0o;
import oOOO0O0O.o0Ooo.o00O0O;
import oOOO0O0O.o0Ooo.oOO00O;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;
import oOOO0O0O.o0OoooOO.C5483OyIbF7L6XB;
import oOOO0O0O.o0OoooOo.C5489BsUTWEAMAI;
import oOOO0O0O.o0OoooOo.C5491HISPj7KHQ7;
import oOOO0O0O.o0OoooOo.C5492OooO;
import oOOO0O0O.o0OoooOo.C5493OooO00o;
import oOOO0O0O.o0OoooOo.C5494OooO0O0;
import oOOO0O0O.o0OoooOo.C5495OooO0OO;
import oOOO0O0O.o0OoooOo.C5496OooO0Oo;
import oOOO0O0O.o0OoooOo.C5498OooO0o0;
import oOOO0O0O.o0OoooOo.C5501OooOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0OoooOo.C5512Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5514eyd3OXAZgV;

public abstract class TypeToken<T> extends C5512Wja3o2vx62 implements Serializable {
    private static final long serialVersionUID = 3637540370352322684L;
    private transient HISPj7KHQ7 covariantTypeResolver;
    private transient HISPj7KHQ7 invariantTypeResolver;
    /* access modifiers changed from: private */
    public final Type runtimeType;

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

        /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o0OoooOo.OooO0oO, oOOO0O0O.o0OoooOo.OooO] */
        public Set<Class<? super T>> rawTypes() {
            return ImmutableSet.copyOf(new C5492OooO(C5501OooOO0.Wja3o2vx62).Wja3o2vx62(TypeToken.this.getRawTypes()));
        }

        public /* synthetic */ ClassSet(TypeToken typeToken, C5494OooO0O0 oooO0O0) {
            this();
        }

        /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o0OoooOo.OooO0oO, oOOO0O0O.o0OoooOo.OooO] */
        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet<TypeToken<? super T>> immutableSet = this.classes;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet<TypeToken<? super T>> DxDJysLV5r = C5200OoooO.Wja3o2vx62(new C5492OooO(C5501OooOO0.HISPj7KHQ7).Wja3o2vx62(ImmutableList.of(TypeToken.this))).HISPj7KHQ7(TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD).DxDJysLV5r();
            this.classes = DxDJysLV5r;
            return DxDJysLV5r;
        }
    }

    public static final class SimpleTypeToken<T> extends TypeToken<T> {
        private static final long serialVersionUID = 0;

        public SimpleTypeToken(Type type) {
            super(type, (C5494OooO0O0) null);
        }
    }

    public enum TypeFilter implements C5380OooOOo0 {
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

    public /* synthetic */ TypeToken(Type type, C5494OooO0O0 oooO0O0) {
        this(type);
    }

    private static C5498OooO0o0 any(Type[] typeArr) {
        return new C5498OooO0o0(typeArr, true);
    }

    private TypeToken<? super T> boundAsSuperclass(Type type) {
        TypeToken<?> of = of(type);
        if (of.getRawType().isInterface()) {
            return null;
        }
        return of;
    }

    private ImmutableList<TypeToken<? super T>> boundsAsInterfaces(Type[] typeArr) {
        o00O0O builder = ImmutableList.builder();
        for (Type of : typeArr) {
            TypeToken<?> of2 = of(of);
            if (of2.getRawType().isInterface()) {
                builder.Ooooo0o(of2);
            }
        }
        return builder.OoooooO();
    }

    private static Type canonicalizeTypeArg(TypeVariable<?> typeVariable, Type type) {
        return type instanceof WildcardType ? canonicalizeWildcardType(typeVariable, (WildcardType) type) : canonicalizeWildcardsInType(type);
    }

    private static WildcardType canonicalizeWildcardType(TypeVariable<?> typeVariable, WildcardType wildcardType) {
        Type[] bounds = typeVariable.getBounds();
        ArrayList arrayList = new ArrayList();
        for (Type type : wildcardType.getUpperBounds()) {
            if (!any(bounds).HISPj7KHQ7(type)) {
                arrayList.add(canonicalizeWildcardsInType(type));
            }
        }
        return new Types$WildcardTypeImpl(wildcardType.getLowerBounds(), (Type[]) arrayList.toArray(new Type[0]));
    }

    private static ParameterizedType canonicalizeWildcardsInParameterizedType(ParameterizedType parameterizedType) {
        Class cls = (Class) parameterizedType.getRawType();
        TypeVariable[] typeParameters = cls.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i = 0; i < actualTypeArguments.length; i++) {
            actualTypeArguments[i] = canonicalizeTypeArg(typeParameters[i], actualTypeArguments[i]);
        }
        return eyd3OXAZgV.cWbN6pumKk(parameterizedType.getOwnerType(), cls, actualTypeArguments);
    }

    private static Type canonicalizeWildcardsInType(Type type) {
        return type instanceof ParameterizedType ? canonicalizeWildcardsInParameterizedType((ParameterizedType) type) : type instanceof GenericArrayType ? eyd3OXAZgV.BsUTWEAMAI(canonicalizeWildcardsInType(((GenericArrayType) type).getGenericComponentType())) : type;
    }

    private static C5498OooO0o0 every(Type[] typeArr) {
        return new C5498OooO0o0(typeArr, false);
    }

    private TypeToken<? extends T> getArraySubtype(Class<?> cls) {
        Class<?> componentType = cls.getComponentType();
        if (componentType != null) {
            TypeToken<?> componentType2 = getComponentType();
            Objects.requireNonNull(componentType2);
            return of(newArrayClassOrGenericArrayType(componentType2.getSubtype(componentType).runtimeType));
        }
        throw new IllegalArgumentException(cls + " does not appear to be a subtype of " + this);
    }

    private TypeToken<? super T> getArraySupertype(Class<? super T> cls) {
        TypeToken<?> componentType = getComponentType();
        if (componentType != null) {
            Class<?> componentType2 = cls.getComponentType();
            Objects.requireNonNull(componentType2);
            return of(newArrayClassOrGenericArrayType(componentType.getSupertype(componentType2).runtimeType));
        }
        throw new IllegalArgumentException(cls + " isn't a super type of " + this);
    }

    /* access modifiers changed from: private */
    public HISPj7KHQ7 getCovariantTypeResolver() {
        HISPj7KHQ7 hISPj7KHQ7 = this.covariantTypeResolver;
        if (hISPj7KHQ7 != null) {
            return hISPj7KHQ7;
        }
        HISPj7KHQ7 DxDJysLV5r = new HISPj7KHQ7().DxDJysLV5r(C5489BsUTWEAMAI.cWbN6pumKk(this.runtimeType));
        this.covariantTypeResolver = DxDJysLV5r;
        return DxDJysLV5r;
    }

    /* access modifiers changed from: private */
    public HISPj7KHQ7 getInvariantTypeResolver() {
        HISPj7KHQ7 hISPj7KHQ7 = this.invariantTypeResolver;
        if (hISPj7KHQ7 != null) {
            return hISPj7KHQ7;
        }
        HISPj7KHQ7 DxDJysLV5r = new HISPj7KHQ7().DxDJysLV5r(C5489BsUTWEAMAI.cWbN6pumKk(C5493OooO00o.HISPj7KHQ7.HISPj7KHQ7(this.runtimeType)));
        this.invariantTypeResolver = DxDJysLV5r;
        return DxDJysLV5r;
    }

    private Type getOwnerTypeIfPresent() {
        Type type = this.runtimeType;
        if (type instanceof ParameterizedType) {
            return ((ParameterizedType) type).getOwnerType();
        }
        if (type instanceof Class) {
            return ((Class) type).getEnclosingClass();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public ImmutableSet<Class<? super T>> getRawTypes() {
        C4918OoooO00 builder = ImmutableSet.builder();
        new C5496OooO0Oo(builder, 1).HISPj7KHQ7(this.runtimeType);
        return builder.ooOO();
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
            if (of2.isSubtypeOf((Type) cls)) {
                return of2.getSupertype(cls);
            }
        }
        throw new IllegalArgumentException(cls + " isn't a super type of " + this);
    }

    private boolean is(Type type, TypeVariable<?> typeVariable) {
        if (this.runtimeType.equals(type)) {
            return true;
        }
        if (!(type instanceof WildcardType)) {
            return canonicalizeWildcardsInType(this.runtimeType).equals(canonicalizeWildcardsInType(type));
        }
        WildcardType canonicalizeWildcardType = canonicalizeWildcardType(typeVariable, (WildcardType) type);
        return every(canonicalizeWildcardType.getUpperBounds()).Wja3o2vx62(this.runtimeType) && every(canonicalizeWildcardType.getLowerBounds()).HISPj7KHQ7(this.runtimeType);
    }

    private boolean isOwnedBySubtypeOf(Type type) {
        Iterator<Object> it2 = getTypes().iterator();
        while (it2.hasNext()) {
            Type ownerTypeIfPresent = ((TypeToken) it2.next()).getOwnerTypeIfPresent();
            if (ownerTypeIfPresent != null && of(ownerTypeIfPresent).isSubtypeOf(type)) {
                return true;
            }
        }
        return false;
    }

    private boolean isSubtypeOfArrayType(GenericArrayType genericArrayType) {
        Type type = this.runtimeType;
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (!cls.isArray()) {
                return false;
            }
            return of(cls.getComponentType()).isSubtypeOf(genericArrayType.getGenericComponentType());
        } else if (type instanceof GenericArrayType) {
            return of(((GenericArrayType) type).getGenericComponentType()).isSubtypeOf(genericArrayType.getGenericComponentType());
        } else {
            return false;
        }
    }

    private boolean isSubtypeOfParameterizedType(ParameterizedType parameterizedType) {
        Class<? super Object> rawType = of((Type) parameterizedType).getRawType();
        if (!someRawTypeIsSubclassOf(rawType)) {
            return false;
        }
        TypeVariable[] typeParameters = rawType.getTypeParameters();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        for (int i = 0; i < typeParameters.length; i++) {
            if (!of(getCovariantTypeResolver().Wja3o2vx62(typeParameters[i])).is(actualTypeArguments[i], typeParameters[i])) {
                return false;
            }
        }
        return Modifier.isStatic(((Class) parameterizedType.getRawType()).getModifiers()) || parameterizedType.getOwnerType() == null || isOwnedBySubtypeOf(parameterizedType.getOwnerType());
    }

    private boolean isSupertypeOfArray(GenericArrayType genericArrayType) {
        Type type = this.runtimeType;
        if (type instanceof Class) {
            Class cls = (Class) type;
            return !cls.isArray() ? cls.isAssignableFrom(Object[].class) : of(genericArrayType.getGenericComponentType()).isSubtypeOf((Type) cls.getComponentType());
        } else if (type instanceof GenericArrayType) {
            return of(genericArrayType.getGenericComponentType()).isSubtypeOf(((GenericArrayType) this.runtimeType).getGenericComponentType());
        } else {
            return false;
        }
    }

    private boolean isWrapper() {
        return C5483OyIbF7L6XB.HISPj7KHQ7().contains(this.runtimeType);
    }

    private static Type newArrayClassOrGenericArrayType(Type type) {
        return Types$JavaVersion.JAVA7.newArrayType(type);
    }

    public static <T> TypeToken<T> of(Class<T> cls) {
        return new SimpleTypeToken(cls);
    }

    private TypeToken<?> resolveSupertype(Type type) {
        TypeToken<?> of = of(getCovariantTypeResolver().Wja3o2vx62(type));
        of.covariantTypeResolver = this.covariantTypeResolver;
        of.invariantTypeResolver = this.invariantTypeResolver;
        return of;
    }

    private Type resolveTypeArgsForSubclass(Class<?> cls) {
        if ((this.runtimeType instanceof Class) && (cls.getTypeParameters().length == 0 || getRawType().getTypeParameters().length != 0)) {
            return cls;
        }
        TypeToken<? extends Object> genericType = toGenericType(cls);
        Type type = genericType.getSupertype(getRawType()).runtimeType;
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7();
        Type type2 = this.runtimeType;
        HashMap hashMap = new HashMap();
        type.getClass();
        type2.getClass();
        HISPj7KHQ7.HISPj7KHQ7(type, type2, hashMap);
        return hISPj7KHQ7.DxDJysLV5r(hashMap).Wja3o2vx62(genericType.runtimeType);
    }

    private boolean someRawTypeIsSubclassOf(Class<?> cls) {
        oOO00O it2 = getRawTypes().iterator();
        while (it2.hasNext()) {
            if (cls.isAssignableFrom((Class) it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static <T> TypeToken<? extends T> toGenericType(Class<T> cls) {
        if (cls.isArray()) {
            return of(eyd3OXAZgV.BsUTWEAMAI(toGenericType(cls.getComponentType()).runtimeType));
        }
        TypeVariable[] typeParameters = cls.getTypeParameters();
        Type type = (!cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) ? null : toGenericType(cls.getEnclosingClass()).runtimeType;
        return (typeParameters.length > 0 || !(type == null || type == cls.getEnclosingClass())) ? of((Type) eyd3OXAZgV.cWbN6pumKk(type, cls, typeParameters)) : of(cls);
    }

    public final C5491HISPj7KHQ7 constructor(Constructor<?> constructor) {
        C5505OooOOO0.OoooO00(constructor.getDeclaringClass() == getRawType(), "%s not declared by %s", constructor, getRawType());
        return new C5495OooO0OO(this, constructor);
    }

    public boolean equals(Object obj) {
        if (obj instanceof TypeToken) {
            return this.runtimeType.equals(((TypeToken) obj).runtimeType);
        }
        return false;
    }

    public final TypeToken<?> getComponentType() {
        Type DxDJysLV5r = eyd3OXAZgV.DxDJysLV5r(this.runtimeType);
        if (DxDJysLV5r == null) {
            return null;
        }
        return of(DxDJysLV5r);
    }

    public final ImmutableList<TypeToken<? super T>> getGenericInterfaces() {
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return boundsAsInterfaces(((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return boundsAsInterfaces(((WildcardType) type).getUpperBounds());
        }
        o00O0O builder = ImmutableList.builder();
        for (Type resolveSupertype : getRawType().getGenericInterfaces()) {
            builder.Ooooo0o(resolveSupertype(resolveSupertype));
        }
        return builder.OoooooO();
    }

    public final TypeToken<? super T> getGenericSuperclass() {
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return boundAsSuperclass(((TypeVariable) type).getBounds()[0]);
        }
        if (type instanceof WildcardType) {
            return boundAsSuperclass(((WildcardType) type).getUpperBounds()[0]);
        }
        Type genericSuperclass = getRawType().getGenericSuperclass();
        if (genericSuperclass == null) {
            return null;
        }
        return resolveSupertype(genericSuperclass);
    }

    public final Class<? super T> getRawType() {
        return (Class) getRawTypes().iterator().next();
    }

    public final TypeToken<? extends T> getSubtype(Class<?> cls) {
        C5505OooOOO0.Oooo0o0(this, "Cannot get subtype of type variable <%s>", !(this.runtimeType instanceof TypeVariable));
        Type type = this.runtimeType;
        if (type instanceof WildcardType) {
            return getSubtypeFromLowerBounds(cls, ((WildcardType) type).getLowerBounds());
        }
        if (isArray()) {
            return getArraySubtype(cls);
        }
        C5505OooOOO0.OoooO00(getRawType().isAssignableFrom(cls), "%s isn't a subclass of %s", cls, this);
        TypeToken<?> of = of(resolveTypeArgsForSubclass(cls));
        C5505OooOOO0.OoooO00(of.isSubtypeOf((TypeToken<?>) this), "%s does not appear to be a subtype of %s", of, this);
        return of;
    }

    public final TypeToken<? super T> getSupertype(Class<? super T> cls) {
        C5505OooOOO0.OoooO00(someRawTypeIsSubclassOf(cls), "%s is not a super class of %s", cls, this);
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

    public final boolean isPrimitive() {
        Type type = this.runtimeType;
        return (type instanceof Class) && ((Class) type).isPrimitive();
    }

    public final boolean isSubtypeOf(TypeToken<?> typeToken) {
        return isSubtypeOf(typeToken.getType());
    }

    public final boolean isSupertypeOf(TypeToken<?> typeToken) {
        return typeToken.isSubtypeOf(getType());
    }

    public final C5491HISPj7KHQ7 method(Method method) {
        C5505OooOOO0.OoooO00(someRawTypeIsSubclassOf(method.getDeclaringClass()), "%s not declared by %s", method, this);
        return new C5494OooO0O0(this, method);
    }

    public final TypeToken<T> rejectTypeVariables() {
        new C5496OooO0Oo(this, 0).HISPj7KHQ7(this.runtimeType);
        return this;
    }

    public final TypeToken<?> resolveType(Type type) {
        type.getClass();
        return of(getInvariantTypeResolver().Wja3o2vx62(type));
    }

    public String toString() {
        Type type = this.runtimeType;
        int i = eyd3OXAZgV.HISPj7KHQ7;
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public final TypeToken<T> unwrap() {
        return isWrapper() ? of(C5483OyIbF7L6XB.Wja3o2vx62((Class) this.runtimeType)) : this;
    }

    public final <X> TypeToken<T> where(C5514eyd3OXAZgV eyd3oxazgv, TypeToken<X> typeToken) {
        new HISPj7KHQ7();
        throw null;
    }

    public final TypeToken<T> wrap() {
        return isPrimitive() ? of(C5483OyIbF7L6XB.eyd3OXAZgV((Class) this.runtimeType)) : this;
    }

    public Object writeReplace() {
        return of(new HISPj7KHQ7().Wja3o2vx62(this.runtimeType));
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

        public Set<Class<? super T>> rawTypes() {
            return C5200OoooO.Wja3o2vx62(C5501OooOO0.Wja3o2vx62.Wja3o2vx62(TypeToken.this.getRawTypes())).HISPj7KHQ7(new C1920OooO0Oo(4)).DxDJysLV5r();
        }

        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet<TypeToken<? super T>> immutableSet = this.interfaces;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet<TypeToken<? super T>> DxDJysLV5r = C5200OoooO.Wja3o2vx62(this.allTypes).HISPj7KHQ7(TypeFilter.INTERFACE_ONLY).DxDJysLV5r();
            this.interfaces = DxDJysLV5r;
            return DxDJysLV5r;
        }
    }

    public class TypeSet extends C5211Ooooo0o implements Serializable {
        private static final long serialVersionUID = 0;
        private transient ImmutableSet<TypeToken<? super T>> types;

        public TypeSet() {
        }

        public TypeToken<T>.TypeSet classes() {
            return new ClassSet(TypeToken.this, (C5494OooO0O0) null);
        }

        public TypeToken<T>.TypeSet interfaces() {
            return new InterfaceSet(this);
        }

        public Set<Class<? super T>> rawTypes() {
            return ImmutableSet.copyOf(C5501OooOO0.Wja3o2vx62.Wja3o2vx62(TypeToken.this.getRawTypes()));
        }

        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet<TypeToken<? super T>> immutableSet = this.types;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet<TypeToken<? super T>> DxDJysLV5r = C5200OoooO.Wja3o2vx62(C5501OooOO0.HISPj7KHQ7.Wja3o2vx62(ImmutableList.of(TypeToken.this))).HISPj7KHQ7(TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD).DxDJysLV5r();
            this.types = DxDJysLV5r;
            return DxDJysLV5r;
        }
    }

    public TypeToken() {
        Type capture = capture();
        this.runtimeType = capture;
        C5505OooOOO0.OoooOOo(capture, "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.", !(capture instanceof TypeVariable));
    }

    public static TypeToken<?> of(Type type) {
        return new SimpleTypeToken(type);
    }

    public final boolean isSubtypeOf(Type type) {
        type.getClass();
        if (type instanceof WildcardType) {
            return any(((WildcardType) type).getLowerBounds()).Wja3o2vx62(this.runtimeType);
        }
        Type type2 = this.runtimeType;
        if (type2 instanceof WildcardType) {
            return any(((WildcardType) type2).getUpperBounds()).HISPj7KHQ7(type);
        }
        if (type2 instanceof TypeVariable) {
            if (type2.equals(type) || any(((TypeVariable) this.runtimeType).getBounds()).HISPj7KHQ7(type)) {
                return true;
            }
            return false;
        } else if (type2 instanceof GenericArrayType) {
            return of(type).isSupertypeOfArray((GenericArrayType) this.runtimeType);
        } else {
            if (type instanceof Class) {
                return someRawTypeIsSubclassOf((Class) type);
            }
            if (type instanceof ParameterizedType) {
                return isSubtypeOfParameterizedType((ParameterizedType) type);
            }
            if (type instanceof GenericArrayType) {
                return isSubtypeOfArrayType((GenericArrayType) type);
            }
            return false;
        }
    }

    public final boolean isSupertypeOf(Type type) {
        return of(type).isSubtypeOf(getType());
    }

    public final <X> TypeToken<T> where(C5514eyd3OXAZgV eyd3oxazgv, Class<X> cls) {
        return where(eyd3oxazgv, of(cls));
    }

    public TypeToken(Class<?> cls) {
        Type capture = capture();
        if (capture instanceof Class) {
            this.runtimeType = capture;
        } else {
            this.runtimeType = new HISPj7KHQ7().DxDJysLV5r(C5489BsUTWEAMAI.cWbN6pumKk(cls)).Wja3o2vx62(capture);
        }
    }

    private TypeToken(Type type) {
        type.getClass();
        this.runtimeType = type;
    }
}
