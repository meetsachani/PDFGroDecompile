package com.bykv.vk.openvk.preload.a.b;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Properties;
import okhttp3.HttpUrl;

public final class a {
    static final Type[] a = new Type[0];

    /* renamed from: com.bykv.vk.openvk.preload.a.b.a$a  reason: collision with other inner class name */
    public static final class C0029a implements Serializable, GenericArrayType {
        private final Type a;

        public C0029a(Type type) {
            this.a = a.a(type);
        }

        public final boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && a.a((Type) this, (Type) (GenericArrayType) obj);
        }

        public final Type getGenericComponentType() {
            return this.a;
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return a.c(this.a) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
    }

    public static final class b implements Serializable, ParameterizedType {
        private final Type a;

        /* renamed from: b  reason: collision with root package name */
        private final Type f3983b;
        private final Type[] c;

        public b(Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                Class cls = (Class) type2;
                boolean z = true;
                boolean z2 = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
                if (type == null && !z2) {
                    z = false;
                }
                com.bykv.vk.openvk.preload.falconx.a.a.a(z);
            }
            this.a = type == null ? null : a.a(type);
            this.f3983b = a.a(type2);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.c = typeArr2;
            int length = typeArr2.length;
            for (int i = 0; i < length; i++) {
                com.bykv.vk.openvk.preload.falconx.a.a.a(this.c[i]);
                a.e(this.c[i]);
                Type[] typeArr3 = this.c;
                typeArr3[i] = a.a(typeArr3[i]);
            }
        }

        public final boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && a.a((Type) this, (Type) (ParameterizedType) obj);
        }

        public final Type[] getActualTypeArguments() {
            return (Type[]) this.c.clone();
        }

        public final Type getOwnerType() {
            return this.a;
        }

        public final Type getRawType() {
            return this.f3983b;
        }

        public final int hashCode() {
            return (Arrays.hashCode(this.c) ^ this.f3983b.hashCode()) ^ a.a((Object) this.a);
        }

        public final String toString() {
            int length = this.c.length;
            if (length == 0) {
                return a.c(this.f3983b);
            }
            StringBuilder sb = new StringBuilder((length + 1) * 30);
            sb.append(a.c(this.f3983b));
            sb.append("<");
            sb.append(a.c(this.c[0]));
            for (int i = 1; i < length; i++) {
                sb.append(", ");
                sb.append(a.c(this.c[i]));
            }
            sb.append(">");
            return sb.toString();
        }
    }

    public static final class c implements Serializable, WildcardType {
        private final Type a;

        /* renamed from: b  reason: collision with root package name */
        private final Type f3985b;

        public c(Type[] typeArr, Type[] typeArr2) {
            boolean z = true;
            com.bykv.vk.openvk.preload.falconx.a.a.a(typeArr2.length <= 1);
            com.bykv.vk.openvk.preload.falconx.a.a.a(typeArr.length == 1);
            if (typeArr2.length == 1) {
                com.bykv.vk.openvk.preload.falconx.a.a.a(typeArr2[0]);
                a.e(typeArr2[0]);
                Class<Object> cls = Object.class;
                com.bykv.vk.openvk.preload.falconx.a.a.a(typeArr[0] != cls ? false : z);
                this.f3985b = a.a(typeArr2[0]);
                this.a = cls;
                return;
            }
            com.bykv.vk.openvk.preload.falconx.a.a.a(typeArr[0]);
            a.e(typeArr[0]);
            this.f3985b = null;
            this.a = a.a(typeArr[0]);
        }

        public final boolean equals(Object obj) {
            return (obj instanceof WildcardType) && a.a((Type) this, (Type) (WildcardType) obj);
        }

        public final Type[] getLowerBounds() {
            Type type = this.f3985b;
            if (type == null) {
                return a.a;
            }
            return new Type[]{type};
        }

        public final Type[] getUpperBounds() {
            return new Type[]{this.a};
        }

        public final int hashCode() {
            Type type = this.f3985b;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.a.hashCode() + 31);
        }

        public final String toString() {
            if (this.f3985b != null) {
                return "? super " + a.c(this.f3985b);
            } else if (this.a == Object.class) {
                return "?";
            } else {
                return "? extends " + a.c(this.a);
            }
        }
    }

    public static Type a(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new C0029a(a((Type) cls.getComponentType())) : cls;
        } else if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        } else if (type instanceof GenericArrayType) {
            return new C0029a(((GenericArrayType) type).getGenericComponentType());
        } else {
            if (!(type instanceof WildcardType)) {
                return type;
            }
            WildcardType wildcardType = (WildcardType) type;
            return new c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
        }
    }

    public static Class<?> b(Type type) {
        while (!(type instanceof Class)) {
            if (type instanceof ParameterizedType) {
                Type rawType = ((ParameterizedType) type).getRawType();
                com.bykv.vk.openvk.preload.falconx.a.a.a(rawType instanceof Class);
                return (Class) rawType;
            } else if (type instanceof GenericArrayType) {
                return Array.newInstance(b(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
            } else {
                if (type instanceof TypeVariable) {
                    return Object.class;
                }
                if (type instanceof WildcardType) {
                    type = ((WildcardType) type).getUpperBounds()[0];
                } else {
                    String name = type == null ? "null" : type.getClass().getName();
                    throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + name);
                }
            }
        }
        return (Class) type;
    }

    public static String c(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static Type d(Type type) {
        return type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
    }

    public static void e(Type type) {
        com.bykv.vk.openvk.preload.falconx.a.a.a(!(type instanceof Class) || !((Class) type).isPrimitive());
    }

    private static GenericArrayType f(Type type) {
        return new C0029a(type);
    }

    public static boolean a(Type type, Type type2) {
        while (type != type2) {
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
                if ((ownerType == ownerType2 || (ownerType != null && ownerType.equals(ownerType2))) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments())) {
                    return true;
                }
                return false;
            } else if (type instanceof GenericArrayType) {
                if (!(type2 instanceof GenericArrayType)) {
                    return false;
                }
                type = ((GenericArrayType) type).getGenericComponentType();
                type2 = ((GenericArrayType) type2).getGenericComponentType();
            } else if (type instanceof WildcardType) {
                if (!(type2 instanceof WildcardType)) {
                    return false;
                }
                WildcardType wildcardType = (WildcardType) type;
                WildcardType wildcardType2 = (WildcardType) type2;
                if (!Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) || !Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds())) {
                    return false;
                }
                return true;
            } else if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
                return false;
            } else {
                TypeVariable typeVariable = (TypeVariable) type;
                TypeVariable typeVariable2 = (TypeVariable) type2;
                if (typeVariable.getGenericDeclaration() != typeVariable2.getGenericDeclaration() || !typeVariable.getName().equals(typeVariable2.getName())) {
                    return false;
                }
                return true;
            }
        }
        return true;
    }

    private static Type b(Type type, Class<?> cls, Class<?> cls2) {
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        com.bykv.vk.openvk.preload.falconx.a.a.a(cls2.isAssignableFrom(cls));
        return a(type, cls, a(type, cls, cls2));
    }

    public static Type[] b(Type type, Class<?> cls) {
        if (type == Properties.class) {
            Class<String> cls2 = String.class;
            return new Type[]{cls2, cls2};
        }
        Type b2 = b(type, cls, Map.class);
        if (b2 instanceof ParameterizedType) {
            return ((ParameterizedType) b2).getActualTypeArguments();
        }
        Class<Object> cls3 = Object.class;
        return new Type[]{cls3, cls3};
    }

    public static int a(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    /* JADX WARNING: Incorrect type for immutable var: ssa=java.lang.Class<?>, code=java.lang.Class<? super ?>, for r5v0, types: [java.lang.Class<?>] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.reflect.Type a(java.lang.reflect.Type r4, java.lang.Class<? super java.lang.Object> r5, java.lang.Class<?> r6) {
        /*
        L_0x0000:
            if (r6 != r5) goto L_0x0003
            return r4
        L_0x0003:
            boolean r4 = r6.isInterface()
            if (r4 == 0) goto L_0x0031
            java.lang.Class[] r4 = r5.getInterfaces()
            int r0 = r4.length
            r1 = 0
        L_0x000f:
            if (r1 >= r0) goto L_0x0031
            r2 = r4[r1]
            if (r2 != r6) goto L_0x001c
            java.lang.reflect.Type[] r4 = r5.getGenericInterfaces()
            r4 = r4[r1]
            return r4
        L_0x001c:
            boolean r2 = r6.isAssignableFrom(r2)
            if (r2 == 0) goto L_0x002e
            java.lang.reflect.Type[] r5 = r5.getGenericInterfaces()
            r5 = r5[r1]
            r4 = r4[r1]
        L_0x002a:
            r3 = r5
            r5 = r4
            r4 = r3
            goto L_0x0000
        L_0x002e:
            int r1 = r1 + 1
            goto L_0x000f
        L_0x0031:
            boolean r4 = r5.isInterface()
            if (r4 != 0) goto L_0x0053
        L_0x0037:
            java.lang.Class<java.lang.Object> r4 = java.lang.Object.class
            if (r5 == r4) goto L_0x0053
            java.lang.Class r4 = r5.getSuperclass()
            if (r4 != r6) goto L_0x0046
            java.lang.reflect.Type r4 = r5.getGenericSuperclass()
            return r4
        L_0x0046:
            boolean r0 = r6.isAssignableFrom(r4)
            if (r0 == 0) goto L_0x0051
            java.lang.reflect.Type r5 = r5.getGenericSuperclass()
            goto L_0x002a
        L_0x0051:
            r5 = r4
            goto L_0x0037
        L_0x0053:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.a.b.a.a(java.lang.reflect.Type, java.lang.Class, java.lang.Class):java.lang.reflect.Type");
    }

    public static Type a(Type type, Class<?> cls) {
        Type b2 = b(type, cls, Collection.class);
        if (b2 instanceof WildcardType) {
            b2 = ((WildcardType) b2).getUpperBounds()[0];
        }
        if (b2 instanceof ParameterizedType) {
            return ((ParameterizedType) b2).getActualTypeArguments()[0];
        }
        return Object.class;
    }

    public static Type a(Type type, Class<?> cls, Type type2) {
        return a(type, cls, type2, new HashSet());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: java.lang.Class} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v2, resolved type: java.lang.reflect.WildcardType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: java.lang.reflect.Type[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v19, resolved type: java.lang.reflect.WildcardType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v20, resolved type: java.lang.reflect.TypeVariable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v11, resolved type: java.lang.Class} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v12, resolved type: java.lang.Class} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v19, resolved type: java.lang.reflect.GenericArrayType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v20, resolved type: java.lang.reflect.WildcardType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v21, resolved type: java.lang.reflect.WildcardType} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v22, resolved type: java.lang.reflect.WildcardType} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x004d A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.reflect.Type a(java.lang.reflect.Type r8, java.lang.Class<?> r9, java.lang.reflect.Type r10, java.util.Collection<java.lang.reflect.TypeVariable> r11) {
        /*
            r0 = 0
            r1 = 1
        L_0x0002:
            boolean r2 = r10 instanceof java.lang.reflect.TypeVariable
            if (r2 == 0) goto L_0x004e
            r2 = r10
            java.lang.reflect.TypeVariable r2 = (java.lang.reflect.TypeVariable) r2
            boolean r3 = r11.contains(r2)
            if (r3 == 0) goto L_0x0010
            return r10
        L_0x0010:
            r11.add(r2)
            java.lang.reflect.GenericDeclaration r10 = r2.getGenericDeclaration()
            boolean r3 = r10 instanceof java.lang.Class
            if (r3 == 0) goto L_0x001e
            java.lang.Class r10 = (java.lang.Class) r10
            goto L_0x001f
        L_0x001e:
            r10 = 0
        L_0x001f:
            if (r10 == 0) goto L_0x004a
            java.lang.reflect.Type r3 = a((java.lang.reflect.Type) r8, (java.lang.Class<?>) r9, (java.lang.Class<?>) r10)
            boolean r4 = r3 instanceof java.lang.reflect.ParameterizedType
            if (r4 == 0) goto L_0x004a
            java.lang.reflect.TypeVariable[] r10 = r10.getTypeParameters()
            int r4 = r10.length
            r5 = r0
        L_0x002f:
            if (r5 >= r4) goto L_0x0044
            r6 = r10[r5]
            boolean r6 = r2.equals(r6)
            if (r6 == 0) goto L_0x0042
            java.lang.reflect.ParameterizedType r3 = (java.lang.reflect.ParameterizedType) r3
            java.lang.reflect.Type[] r10 = r3.getActualTypeArguments()
            r10 = r10[r5]
            goto L_0x004b
        L_0x0042:
            int r5 = r5 + r1
            goto L_0x002f
        L_0x0044:
            java.util.NoSuchElementException r8 = new java.util.NoSuchElementException
            r8.<init>()
            throw r8
        L_0x004a:
            r10 = r2
        L_0x004b:
            if (r10 != r2) goto L_0x0002
            return r10
        L_0x004e:
            boolean r2 = r10 instanceof java.lang.Class
            if (r2 == 0) goto L_0x006b
            r2 = r10
            java.lang.Class r2 = (java.lang.Class) r2
            boolean r3 = r2.isArray()
            if (r3 == 0) goto L_0x006b
            java.lang.Class r10 = r2.getComponentType()
            java.lang.reflect.Type r8 = a(r8, r9, r10, r11)
            if (r10 != r8) goto L_0x0066
            return r2
        L_0x0066:
            java.lang.reflect.GenericArrayType r8 = f(r8)
            return r8
        L_0x006b:
            boolean r2 = r10 instanceof java.lang.reflect.GenericArrayType
            if (r2 == 0) goto L_0x0081
            java.lang.reflect.GenericArrayType r10 = (java.lang.reflect.GenericArrayType) r10
            java.lang.reflect.Type r0 = r10.getGenericComponentType()
            java.lang.reflect.Type r8 = a(r8, r9, r0, r11)
            if (r0 != r8) goto L_0x007c
            return r10
        L_0x007c:
            java.lang.reflect.GenericArrayType r8 = f(r8)
            return r8
        L_0x0081:
            boolean r2 = r10 instanceof java.lang.reflect.ParameterizedType
            if (r2 == 0) goto L_0x00c0
            java.lang.reflect.ParameterizedType r10 = (java.lang.reflect.ParameterizedType) r10
            java.lang.reflect.Type r2 = r10.getOwnerType()
            java.lang.reflect.Type r3 = a(r8, r9, r2, r11)
            if (r3 == r2) goto L_0x0093
            r2 = r1
            goto L_0x0094
        L_0x0093:
            r2 = r0
        L_0x0094:
            java.lang.reflect.Type[] r4 = r10.getActualTypeArguments()
            int r5 = r4.length
        L_0x0099:
            if (r0 >= r5) goto L_0x00b3
            r6 = r4[r0]
            java.lang.reflect.Type r6 = a(r8, r9, r6, r11)
            r7 = r4[r0]
            if (r6 == r7) goto L_0x00b1
            if (r2 != 0) goto L_0x00af
            java.lang.Object r2 = r4.clone()
            r4 = r2
            java.lang.reflect.Type[] r4 = (java.lang.reflect.Type[]) r4
            r2 = r1
        L_0x00af:
            r4[r0] = r6
        L_0x00b1:
            int r0 = r0 + r1
            goto L_0x0099
        L_0x00b3:
            if (r2 == 0) goto L_0x00bf
            java.lang.reflect.Type r8 = r10.getRawType()
            com.bykv.vk.openvk.preload.a.b.a$b r9 = new com.bykv.vk.openvk.preload.a.b.a$b
            r9.<init>(r3, r8, r4)
            return r9
        L_0x00bf:
            return r10
        L_0x00c0:
            boolean r2 = r10 instanceof java.lang.reflect.WildcardType
            if (r2 == 0) goto L_0x011c
            java.lang.reflect.WildcardType r10 = (java.lang.reflect.WildcardType) r10
            java.lang.reflect.Type[] r2 = r10.getLowerBounds()
            java.lang.reflect.Type[] r3 = r10.getUpperBounds()
            int r4 = r2.length
            if (r4 != r1) goto L_0x00f7
            r3 = r2[r0]
            java.lang.reflect.Type r8 = a(r8, r9, r3, r11)
            r9 = r2[r0]
            if (r8 == r9) goto L_0x011c
            boolean r9 = r8 instanceof java.lang.reflect.WildcardType
            if (r9 == 0) goto L_0x00e6
            java.lang.reflect.WildcardType r8 = (java.lang.reflect.WildcardType) r8
            java.lang.reflect.Type[] r8 = r8.getLowerBounds()
            goto L_0x00eb
        L_0x00e6:
            java.lang.reflect.Type[] r9 = new java.lang.reflect.Type[r1]
            r9[r0] = r8
            r8 = r9
        L_0x00eb:
            com.bykv.vk.openvk.preload.a.b.a$c r9 = new com.bykv.vk.openvk.preload.a.b.a$c
            java.lang.reflect.Type[] r10 = new java.lang.reflect.Type[r1]
            java.lang.Class<java.lang.Object> r11 = java.lang.Object.class
            r10[r0] = r11
            r9.<init>(r10, r8)
            return r9
        L_0x00f7:
            int r2 = r3.length
            if (r2 != r1) goto L_0x011c
            r2 = r3[r0]
            java.lang.reflect.Type r8 = a(r8, r9, r2, r11)
            r9 = r3[r0]
            if (r8 == r9) goto L_0x011c
            boolean r9 = r8 instanceof java.lang.reflect.WildcardType
            if (r9 == 0) goto L_0x010f
            java.lang.reflect.WildcardType r8 = (java.lang.reflect.WildcardType) r8
            java.lang.reflect.Type[] r8 = r8.getUpperBounds()
            goto L_0x0114
        L_0x010f:
            java.lang.reflect.Type[] r9 = new java.lang.reflect.Type[r1]
            r9[r0] = r8
            r8 = r9
        L_0x0114:
            com.bykv.vk.openvk.preload.a.b.a$c r9 = new com.bykv.vk.openvk.preload.a.b.a$c
            java.lang.reflect.Type[] r10 = a
            r9.<init>(r8, r10)
            return r9
        L_0x011c:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.a.b.a.a(java.lang.reflect.Type, java.lang.Class, java.lang.reflect.Type, java.util.Collection):java.lang.reflect.Type");
    }
}
