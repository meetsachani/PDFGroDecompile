package oOOO0O0O.oO0ooO00;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.C8607OooO0O0;
import oOOO0O0O.oO0oo0oo.C8613cWbN6pumKk;

/* renamed from: oOOO0O0O.oO0ooO00.OoooOoO  reason: case insensitive filesystem */
public abstract class C8691OoooOoO {
    public static final KSerializer[] HISPj7KHQ7 = new KSerializer[0];

    public static final void BsUTWEAMAI(int i, int i2, SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i3 = (~i) & i2;
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(serialDescriptor.BsUTWEAMAI(i4));
            }
            i3 >>>= 1;
        }
        throw new MissingFieldException((List<String>) arrayList, serialDescriptor.SJowARcXwM());
    }

    public static final KSerializer DxDJysLV5r(Object obj, KSerializer... kSerializerArr) {
        Class[] clsArr;
        try {
            if (kSerializerArr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = kSerializerArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i = 0; i < length; i++) {
                    clsArr2[i] = KSerializer.class;
                }
                clsArr = clsArr2;
            }
            Object invoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(kSerializerArr, kSerializerArr.length));
            if (invoke instanceof KSerializer) {
                return (KSerializer) invoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause != null) {
                String message = cause.getMessage();
                if (message == null) {
                    message = e.getMessage();
                }
                throw new InvocationTargetException(cause, message);
            }
            throw e;
        }
    }

    public static final C8671OooOoo0 HISPj7KHQ7(String str, KSerializer kSerializer) {
        return new C8671OooOoo0(str, new C8670OooOoo(kSerializer));
    }

    public static final void R7N8DF4OVS(String str, KClass kClass) {
        String str2;
        C8255OooO0o0.OooOOO0(kClass, "baseClass");
        String str3 = "in the polymorphic scope of '" + kClass.getSimpleName() + '\'';
        if (str == null) {
            str2 = OooOOO0.eyd3OXAZgV('.', "Class discriminator was missing and no default serializers were registered ", str3);
        } else {
            StringBuilder OooO0oo = OooOOO0.OooO0oo("Serializer for subclass '", str, "' is not found ", str3, ".\nCheck if class with serial name '");
            C0810OooO0o.OooOo00(OooO0oo, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            OooO0oo.append(kClass.getSimpleName());
            OooO0oo.append("' has to be sealed and '@Serializable'.");
            str2 = OooO0oo.toString();
        }
        throw new SerializationException(str2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00fc, code lost:
        if (r12 == false) goto L_0x00f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0147, code lost:
        if (r13 == false) goto L_0x013e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x01d6 A[Catch:{ NoSuchFieldException -> 0x01e3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x01db A[Catch:{ NoSuchFieldException -> 0x01e3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x01e0 A[Catch:{ NoSuchFieldException -> 0x01e3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x01e8  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x01cb A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x015b  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01b4 A[Catch:{ NoSuchFieldException -> 0x01e3 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlinx.serialization.KSerializer Wja3o2vx62(kotlin.reflect.KClass r16, kotlinx.serialization.KSerializer... r17) {
        /*
            r0 = r17
            java.lang.String r1 = "<this>"
            r2 = r16
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r1)
            java.lang.String r1 = "args"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            java.lang.Class r2 = oOOO0O0O.o00oo000.OooO0O0.OooOO0o(r16)
            int r3 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r3)
            kotlinx.serialization.KSerializer[] r0 = (kotlinx.serialization.KSerializer[]) r0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            boolean r1 = r2.isEnum()
            java.lang.Class<oOOO0O0O.oO0oo0o0.Wja3o2vx62> r3 = oOOO0O0O.oO0oo0o0.C8601Wja3o2vx62.class
            java.lang.Class<oOOO0O0O.oO0oo0o0.DxDJysLV5r> r4 = oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r.class
            if (r1 == 0) goto L_0x004d
            java.lang.annotation.Annotation r1 = r2.getAnnotation(r4)
            if (r1 != 0) goto L_0x004d
            java.lang.annotation.Annotation r1 = r2.getAnnotation(r3)
            if (r1 != 0) goto L_0x004d
            java.lang.Object[] r0 = r2.getEnumConstants()
            kotlinx.serialization.internal.Wja3o2vx62 r1 = new kotlinx.serialization.internal.Wja3o2vx62
            java.lang.String r2 = r2.getCanonicalName()
            java.lang.String r3 = "getCanonicalName(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, r3)
            java.lang.Enum[] r0 = (java.lang.Enum[]) r0
            r1.<init>(r2, r0)
            goto L_0x0215
        L_0x004d:
            boolean r1 = r2.isInterface()
            r5 = 0
            java.lang.Class<kotlinx.serialization.Wja3o2vx62> r6 = kotlinx.serialization.Wja3o2vx62.class
            if (r1 == 0) goto L_0x0080
            java.lang.annotation.Annotation r1 = r2.getAnnotation(r4)
            oOOO0O0O.oO0oo0o0.DxDJysLV5r r1 = (oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r) r1
            if (r1 == 0) goto L_0x0073
            java.lang.Class r1 = r1.with()
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r1 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r1)
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r7 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r6)
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L_0x0071
            goto L_0x0073
        L_0x0071:
            r1 = r5
            goto L_0x007c
        L_0x0073:
            kotlinx.serialization.Wja3o2vx62 r1 = new kotlinx.serialization.Wja3o2vx62
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r7 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r2)
            r1.<init>(r7)
        L_0x007c:
            if (r1 == 0) goto L_0x0080
            goto L_0x0215
        L_0x0080:
            int r1 = r0.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r0, r1)
            kotlinx.serialization.KSerializer[] r1 = (kotlinx.serialization.KSerializer[]) r1
            java.lang.String r7 = "Companion"
            r8 = 1
            java.lang.reflect.Field r7 = r2.getDeclaredField(r7)     // Catch:{ all -> 0x0096 }
            r7.setAccessible(r8)     // Catch:{ all -> 0x0096 }
            java.lang.Object r7 = r7.get(r5)     // Catch:{ all -> 0x0096 }
            goto L_0x0097
        L_0x0096:
            r7 = r5
        L_0x0097:
            if (r7 != 0) goto L_0x009b
            r1 = r5
            goto L_0x00a6
        L_0x009b:
            int r9 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r9)
            kotlinx.serialization.KSerializer[] r1 = (kotlinx.serialization.KSerializer[]) r1
            kotlinx.serialization.KSerializer r1 = DxDJysLV5r(r7, r1)
        L_0x00a6:
            if (r1 == 0) goto L_0x00aa
            goto L_0x0215
        L_0x00aa:
            java.lang.String r1 = r2.getCanonicalName()
            r7 = 0
            java.lang.String r9 = "INSTANCE"
            if (r1 == 0) goto L_0x0101
            java.lang.String r10 = "java."
            boolean r10 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r1, r10, r7)
            if (r10 != 0) goto L_0x0101
            java.lang.String r10 = "kotlin."
            boolean r1 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r1, r10, r7)
            if (r1 == 0) goto L_0x00c4
            goto L_0x0101
        L_0x00c4:
            java.lang.reflect.Field[] r1 = r2.getDeclaredFields()
            java.lang.String r10 = "getDeclaredFields(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r10)
            int r10 = r1.length
            r13 = r5
            r11 = r7
            r12 = r11
        L_0x00d1:
            if (r11 >= r10) goto L_0x00fc
            r14 = r1[r11]
            java.lang.String r15 = r14.getName()
            boolean r15 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r15, r9)
            if (r15 == 0) goto L_0x00f9
            java.lang.Class r15 = r14.getType()
            boolean r15 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r15, r2)
            if (r15 == 0) goto L_0x00f9
            int r15 = r14.getModifiers()
            boolean r15 = java.lang.reflect.Modifier.isStatic(r15)
            if (r15 == 0) goto L_0x00f9
            if (r12 == 0) goto L_0x00f7
        L_0x00f5:
            r13 = r5
            goto L_0x00ff
        L_0x00f7:
            r12 = r8
            r13 = r14
        L_0x00f9:
            int r11 = r11 + 1
            goto L_0x00d1
        L_0x00fc:
            if (r12 != 0) goto L_0x00ff
            goto L_0x00f5
        L_0x00ff:
            if (r13 != 0) goto L_0x0103
        L_0x0101:
            r1 = r5
            goto L_0x0157
        L_0x0103:
            java.lang.Object r1 = r13.get(r5)
            java.lang.reflect.Method[] r10 = r2.getMethods()
            java.lang.String r11 = "getMethods(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r11)
            int r11 = r10.length
            r14 = r5
            r12 = r7
            r13 = r12
        L_0x0114:
            if (r12 >= r11) goto L_0x0147
            r15 = r10[r12]
            java.lang.String r7 = r15.getName()
            java.lang.String r8 = "serializer"
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r8)
            if (r7 == 0) goto L_0x0142
            java.lang.Class[] r7 = r15.getParameterTypes()
            java.lang.String r8 = "getParameterTypes(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r8)
            int r7 = r7.length
            if (r7 != 0) goto L_0x0142
            java.lang.Class r7 = r15.getReturnType()
            java.lang.Class<kotlinx.serialization.KSerializer> r8 = kotlinx.serialization.KSerializer.class
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r8)
            if (r7 == 0) goto L_0x0142
            if (r13 == 0) goto L_0x0140
        L_0x013e:
            r14 = r5
            goto L_0x014a
        L_0x0140:
            r14 = r15
            r13 = 1
        L_0x0142:
            int r12 = r12 + 1
            r7 = 0
            r8 = 1
            goto L_0x0114
        L_0x0147:
            if (r13 != 0) goto L_0x014a
            goto L_0x013e
        L_0x014a:
            if (r14 != 0) goto L_0x014d
            goto L_0x0101
        L_0x014d:
            java.lang.Object r1 = r14.invoke(r1, r5)
            boolean r7 = r1 instanceof kotlinx.serialization.KSerializer
            if (r7 == 0) goto L_0x0101
            kotlinx.serialization.KSerializer r1 = (kotlinx.serialization.KSerializer) r1
        L_0x0157:
            if (r1 == 0) goto L_0x015b
            goto L_0x0215
        L_0x015b:
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            kotlinx.serialization.KSerializer[] r0 = (kotlinx.serialization.KSerializer[]) r0
            java.lang.Class[] r1 = r2.getDeclaredClasses()
            java.lang.String r7 = "getDeclaredClasses(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r7)
            int r8 = r1.length
            r10 = 0
        L_0x016d:
            if (r10 >= r8) goto L_0x017d
            r11 = r1[r10]
            java.lang.Class<oOOO0O0O.oO0ooO00.OoooO0O> r12 = oOOO0O0O.oO0ooO00.C8686OoooO0O.class
            java.lang.annotation.Annotation r12 = r11.getAnnotation(r12)
            if (r12 == 0) goto L_0x017a
            goto L_0x017e
        L_0x017a:
            int r10 = r10 + 1
            goto L_0x016d
        L_0x017d:
            r11 = r5
        L_0x017e:
            if (r11 != 0) goto L_0x0183
            r1 = r5
            r8 = 1
            goto L_0x0196
        L_0x0183:
            java.lang.String r1 = r11.getSimpleName()
            java.lang.reflect.Field r1 = r2.getDeclaredField(r1)     // Catch:{ all -> 0x0194 }
            r8 = 1
            r1.setAccessible(r8)     // Catch:{ all -> 0x0195 }
            java.lang.Object r1 = r1.get(r5)     // Catch:{ all -> 0x0195 }
            goto L_0x0196
        L_0x0194:
            r8 = 1
        L_0x0195:
            r1 = r5
        L_0x0196:
            if (r1 == 0) goto L_0x01a7
            int r10 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r10)
            kotlinx.serialization.KSerializer[] r0 = (kotlinx.serialization.KSerializer[]) r0
            kotlinx.serialization.KSerializer r0 = DxDJysLV5r(r1, r0)
            if (r0 == 0) goto L_0x01a7
        L_0x01a5:
            r1 = r0
            goto L_0x01e5
        L_0x01a7:
            java.lang.Class[] r0 = r2.getDeclaredClasses()     // Catch:{ NoSuchFieldException -> 0x01e3 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r7)     // Catch:{ NoSuchFieldException -> 0x01e3 }
            int r1 = r0.length     // Catch:{ NoSuchFieldException -> 0x01e3 }
            r11 = r5
            r7 = 0
            r10 = 0
        L_0x01b2:
            if (r7 >= r1) goto L_0x01cb
            r12 = r0[r7]     // Catch:{ NoSuchFieldException -> 0x01e3 }
            java.lang.String r13 = r12.getSimpleName()     // Catch:{ NoSuchFieldException -> 0x01e3 }
            java.lang.String r14 = "$serializer"
            boolean r13 = r13.equals(r14)     // Catch:{ NoSuchFieldException -> 0x01e3 }
            if (r13 == 0) goto L_0x01c8
            if (r10 == 0) goto L_0x01c6
        L_0x01c4:
            r11 = r5
            goto L_0x01ce
        L_0x01c6:
            r10 = r8
            r11 = r12
        L_0x01c8:
            int r7 = r7 + 1
            goto L_0x01b2
        L_0x01cb:
            if (r10 != 0) goto L_0x01ce
            goto L_0x01c4
        L_0x01ce:
            if (r11 == 0) goto L_0x01db
            java.lang.reflect.Field r0 = r11.getField(r9)     // Catch:{ NoSuchFieldException -> 0x01e3 }
            if (r0 == 0) goto L_0x01db
            java.lang.Object r0 = r0.get(r5)     // Catch:{ NoSuchFieldException -> 0x01e3 }
            goto L_0x01dc
        L_0x01db:
            r0 = r5
        L_0x01dc:
            boolean r1 = r0 instanceof kotlinx.serialization.KSerializer     // Catch:{ NoSuchFieldException -> 0x01e3 }
            if (r1 == 0) goto L_0x01e3
            kotlinx.serialization.KSerializer r0 = (kotlinx.serialization.KSerializer) r0     // Catch:{ NoSuchFieldException -> 0x01e3 }
            goto L_0x01a5
        L_0x01e3:
            r0 = r5
            goto L_0x01a5
        L_0x01e5:
            if (r1 == 0) goto L_0x01e8
            goto L_0x0215
        L_0x01e8:
            java.lang.annotation.Annotation r0 = r2.getAnnotation(r3)
            if (r0 == 0) goto L_0x01ef
            goto L_0x0209
        L_0x01ef:
            java.lang.annotation.Annotation r0 = r2.getAnnotation(r4)
            oOOO0O0O.oO0oo0o0.DxDJysLV5r r0 = (oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r) r0
            if (r0 == 0) goto L_0x0214
            java.lang.Class r0 = r0.with()
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r0 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r0)
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r1 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r6)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0214
        L_0x0209:
            kotlinx.serialization.Wja3o2vx62 r0 = new kotlinx.serialization.Wja3o2vx62
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r1 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r2)
            r0.<init>(r1)
            r1 = r0
            goto L_0x0215
        L_0x0214:
            r1 = r5
        L_0x0215:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0ooO00.C8691OoooOoO.Wja3o2vx62(kotlin.reflect.KClass, kotlinx.serialization.KSerializer[]):kotlinx.serialization.KSerializer");
    }

    public static final int eyd3OXAZgV(SerialDescriptor serialDescriptor, SerialDescriptor[] serialDescriptorArr) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "<this>");
        C8255OooO0o0.OooOOO0(serialDescriptorArr, "typeParams");
        int hashCode = (serialDescriptor.SJowARcXwM().hashCode() * 31) + Arrays.hashCode(serialDescriptorArr);
        C8613cWbN6pumKk cwbn6pumkk = new C8613cWbN6pumKk(serialDescriptor);
        int i = 1;
        int i2 = 1;
        while (true) {
            int i3 = 0;
            if (!cwbn6pumkk.hasNext()) {
                break;
            }
            int i4 = i2 * 31;
            String SJowARcXwM = ((SerialDescriptor) cwbn6pumkk.next()).SJowARcXwM();
            if (SJowARcXwM != null) {
                i3 = SJowARcXwM.hashCode();
            }
            i2 = i4 + i3;
        }
        C8613cWbN6pumKk cwbn6pumkk2 = new C8613cWbN6pumKk(serialDescriptor);
        while (cwbn6pumkk2.hasNext()) {
            int i5 = i * 31;
            C8607OooO0O0 kind = ((SerialDescriptor) cwbn6pumkk2.next()).getKind();
            i = i5 + (kind != null ? kind.hashCode() : 0);
        }
        return (((hashCode * 31) + i2) * 31) + i;
    }
}
