package oOOO0O0O.oOOOOo0o;

import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOOo0o.OoooOOo  reason: case insensitive filesystem */
public abstract class C9298OoooOOo {
    public static final Type[] HISPj7KHQ7 = new Type[0];

    public static Class BsUTWEAMAI(Type type) {
        Objects.requireNonNull(type, "type == null");
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                return (Class) rawType;
            }
            throw new IllegalArgumentException();
        } else if (type instanceof GenericArrayType) {
            return Array.newInstance(BsUTWEAMAI(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        } else {
            if (type instanceof TypeVariable) {
                return Object.class;
            }
            if (type instanceof WildcardType) {
                return BsUTWEAMAI(((WildcardType) type).getUpperBounds()[0]);
            }
            throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + type.getClass().getName());
        }
    }

    public static Type DxDJysLV5r(int i, ParameterizedType parameterizedType) {
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i < 0 || i >= actualTypeArguments.length) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Index ", " not in range [0,");
            OooOO0.append(actualTypeArguments.length);
            OooOO0.append(") for ");
            OooOO0.append(parameterizedType);
            throw new IllegalArgumentException(OooOO0.toString());
        }
        Type type = actualTypeArguments[i];
        return type instanceof WildcardType ? ((WildcardType) type).getUpperBounds()[0] : type;
    }

    public static void HISPj7KHQ7(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            throw new IllegalArgumentException();
        }
    }

    public static IllegalArgumentException OooO00o(Method method, int i, String str, Object... objArr) {
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, " (parameter #");
        OooOO0o.append(i + 1);
        OooOO0o.append(")");
        return OyIbF7L6XB(method, (Exception) null, OooOO0o.toString(), objArr);
    }

    public static IllegalArgumentException OooO0O0(Method method, Exception exc, int i, String str, Object... objArr) {
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, " (parameter #");
        OooOO0o.append(i + 1);
        OooOO0o.append(")");
        return OyIbF7L6XB(method, exc, OooOO0o.toString(), objArr);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v14, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: java.lang.reflect.Type[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v27, resolved type: java.lang.reflect.TypeVariable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v15, resolved type: java.lang.reflect.WildcardType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v16, resolved type: java.lang.reflect.WildcardType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v17, resolved type: java.lang.reflect.WildcardType} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0044 A[LOOP:0: B:1:0x0002->B:22:0x0044, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0043 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.reflect.Type OooO0OO(java.lang.reflect.Type r8, java.lang.Class r9, java.lang.reflect.Type r10) {
        /*
            r0 = 0
            r1 = 1
        L_0x0002:
            boolean r2 = r10 instanceof java.lang.reflect.TypeVariable
            if (r2 == 0) goto L_0x0046
            java.lang.reflect.TypeVariable r10 = (java.lang.reflect.TypeVariable) r10
            java.lang.reflect.GenericDeclaration r2 = r10.getGenericDeclaration()
            boolean r3 = r2 instanceof java.lang.Class
            if (r3 == 0) goto L_0x0013
            java.lang.Class r2 = (java.lang.Class) r2
            goto L_0x0014
        L_0x0013:
            r2 = 0
        L_0x0014:
            if (r2 != 0) goto L_0x0018
        L_0x0016:
            r2 = r10
            goto L_0x0041
        L_0x0018:
            java.lang.reflect.Type r3 = eyd3OXAZgV(r8, r9, r2)
            boolean r4 = r3 instanceof java.lang.reflect.ParameterizedType
            if (r4 == 0) goto L_0x0016
            java.lang.reflect.TypeVariable[] r2 = r2.getTypeParameters()
            r4 = r0
        L_0x0025:
            int r5 = r2.length
            if (r4 >= r5) goto L_0x003b
            r5 = r2[r4]
            boolean r5 = r10.equals(r5)
            if (r5 == 0) goto L_0x0039
            java.lang.reflect.ParameterizedType r3 = (java.lang.reflect.ParameterizedType) r3
            java.lang.reflect.Type[] r2 = r3.getActualTypeArguments()
            r2 = r2[r4]
            goto L_0x0041
        L_0x0039:
            int r4 = r4 + r1
            goto L_0x0025
        L_0x003b:
            java.util.NoSuchElementException r8 = new java.util.NoSuchElementException
            r8.<init>()
            throw r8
        L_0x0041:
            if (r2 != r10) goto L_0x0044
            return r2
        L_0x0044:
            r10 = r2
            goto L_0x0002
        L_0x0046:
            boolean r2 = r10 instanceof java.lang.Class
            if (r2 == 0) goto L_0x0064
            r2 = r10
            java.lang.Class r2 = (java.lang.Class) r2
            boolean r3 = r2.isArray()
            if (r3 == 0) goto L_0x0064
            java.lang.Class r10 = r2.getComponentType()
            java.lang.reflect.Type r8 = OooO0OO(r8, r9, r10)
            if (r10 != r8) goto L_0x005e
            goto L_0x0063
        L_0x005e:
            oOOO0O0O.oOOOOo0o.OoooOO0 r2 = new oOOO0O0O.oOOOOo0o.OoooOO0
            r2.<init>(r8)
        L_0x0063:
            return r2
        L_0x0064:
            boolean r2 = r10 instanceof java.lang.reflect.GenericArrayType
            if (r2 == 0) goto L_0x007b
            java.lang.reflect.GenericArrayType r10 = (java.lang.reflect.GenericArrayType) r10
            java.lang.reflect.Type r0 = r10.getGenericComponentType()
            java.lang.reflect.Type r8 = OooO0OO(r8, r9, r0)
            if (r0 != r8) goto L_0x0075
            goto L_0x007a
        L_0x0075:
            oOOO0O0O.oOOOOo0o.OoooOO0 r10 = new oOOO0O0O.oOOOOo0o.OoooOO0
            r10.<init>(r8)
        L_0x007a:
            return r10
        L_0x007b:
            boolean r2 = r10 instanceof java.lang.reflect.ParameterizedType
            if (r2 == 0) goto L_0x00ba
            java.lang.reflect.ParameterizedType r10 = (java.lang.reflect.ParameterizedType) r10
            java.lang.reflect.Type r2 = r10.getOwnerType()
            java.lang.reflect.Type r3 = OooO0OO(r8, r9, r2)
            if (r3 == r2) goto L_0x008d
            r2 = r1
            goto L_0x008e
        L_0x008d:
            r2 = r0
        L_0x008e:
            java.lang.reflect.Type[] r4 = r10.getActualTypeArguments()
            int r5 = r4.length
        L_0x0093:
            if (r0 >= r5) goto L_0x00ad
            r6 = r4[r0]
            java.lang.reflect.Type r6 = OooO0OO(r8, r9, r6)
            r7 = r4[r0]
            if (r6 == r7) goto L_0x00ab
            if (r2 != 0) goto L_0x00a9
            java.lang.Object r2 = r4.clone()
            r4 = r2
            java.lang.reflect.Type[] r4 = (java.lang.reflect.Type[]) r4
            r2 = r1
        L_0x00a9:
            r4[r0] = r6
        L_0x00ab:
            int r0 = r0 + r1
            goto L_0x0093
        L_0x00ad:
            if (r2 == 0) goto L_0x00b9
            oOOO0O0O.oOOOOo0o.o000oOoO r8 = new oOOO0O0O.oOOOOo0o.o000oOoO
            java.lang.reflect.Type r9 = r10.getRawType()
            r8.<init>(r3, r9, r4)
            r10 = r8
        L_0x00b9:
            return r10
        L_0x00ba:
            boolean r2 = r10 instanceof java.lang.reflect.WildcardType
            if (r2 == 0) goto L_0x00fe
            java.lang.reflect.WildcardType r10 = (java.lang.reflect.WildcardType) r10
            java.lang.reflect.Type[] r2 = r10.getLowerBounds()
            java.lang.reflect.Type[] r3 = r10.getUpperBounds()
            int r4 = r2.length
            if (r4 != r1) goto L_0x00e5
            r3 = r2[r0]
            java.lang.reflect.Type r8 = OooO0OO(r8, r9, r3)
            r9 = r2[r0]
            if (r8 == r9) goto L_0x00fe
            oOOO0O0O.oOOOOo0o.OoooOOO r9 = new oOOO0O0O.oOOOOo0o.OoooOOO
            java.lang.reflect.Type[] r10 = new java.lang.reflect.Type[r1]
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            r10[r0] = r2
            java.lang.reflect.Type[] r1 = new java.lang.reflect.Type[r1]
            r1[r0] = r8
            r9.<init>(r10, r1)
            return r9
        L_0x00e5:
            int r2 = r3.length
            if (r2 != r1) goto L_0x00fe
            r2 = r3[r0]
            java.lang.reflect.Type r8 = OooO0OO(r8, r9, r2)
            r9 = r3[r0]
            if (r8 == r9) goto L_0x00fe
            oOOO0O0O.oOOOOo0o.OoooOOO r9 = new oOOO0O0O.oOOOOo0o.OoooOOO
            java.lang.reflect.Type[] r10 = new java.lang.reflect.Type[r1]
            r10[r0] = r8
            java.lang.reflect.Type[] r8 = HISPj7KHQ7
            r9.<init>(r10, r8)
            return r9
        L_0x00fe:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO0OO(java.lang.reflect.Type, java.lang.Class, java.lang.reflect.Type):java.lang.reflect.Type");
    }

    public static void OooO0Oo(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        } else if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        } else if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    public static String OooO0o0(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static IllegalArgumentException OyIbF7L6XB(Method method, Exception exc, String str, Object... objArr) {
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(String.format(str, objArr), "\n    for method ");
        OooOO0o.append(method.getDeclaringClass().getSimpleName());
        OooOO0o.append(".");
        OooOO0o.append(method.getName());
        return new IllegalArgumentException(OooOO0o.toString(), exc);
    }

    public static Type R7N8DF4OVS(Type type, Class cls) {
        Class<Map> cls2 = Map.class;
        if (cls2.isAssignableFrom(cls)) {
            return OooO0OO(type, cls, eyd3OXAZgV(type, cls, cls2));
        }
        throw new IllegalArgumentException();
    }

    public static boolean SJowARcXwM(Class cls, Annotation[] annotationArr) {
        for (Annotation isInstance : annotationArr) {
            if (cls.isInstance(isInstance)) {
                return true;
            }
        }
        return false;
    }

    public static boolean Wja3o2vx62(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            Type ownerType = parameterizedType.getOwnerType();
            Type ownerType2 = parameterizedType2.getOwnerType();
            return (ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        } else if (type instanceof GenericArrayType) {
            if (!(type2 instanceof GenericArrayType)) {
                return false;
            }
            return Wja3o2vx62(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
        } else if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        } else if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        } else {
            TypeVariable typeVariable = (TypeVariable) type;
            TypeVariable typeVariable2 = (TypeVariable) type2;
            return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
        }
    }

    public static boolean cWbN6pumKk(Type type) {
        if (type instanceof Class) {
            return false;
        }
        if (type instanceof ParameterizedType) {
            for (Type cWbN6pumKk : ((ParameterizedType) type).getActualTypeArguments()) {
                if (cWbN6pumKk(cWbN6pumKk)) {
                    return true;
                }
            }
            return false;
        } else if (type instanceof GenericArrayType) {
            return cWbN6pumKk(((GenericArrayType) type).getGenericComponentType());
        } else {
            if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
                return true;
            }
            throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
        }
    }

    public static Type eyd3OXAZgV(Type type, Class<? super Object> cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i = 0; i < length; i++) {
                Class cls3 = interfaces[i];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return eyd3OXAZgV(cls.getGenericInterfaces()[i], interfaces[i], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<? super Object> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return eyd3OXAZgV(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }
}
