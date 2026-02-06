package oOOO0O0O.oOOoOoOO;

import com.ping.comed.reflect.TypeToken;
import java.lang.reflect.Constructor;
import java.lang.reflect.TypeVariable;

/* renamed from: oOOO0O0O.oOOoOoOO.OooO0OO  reason: case insensitive filesystem */
public final class C9583OooO0OO extends C9598Wja3o2vx62 {
    public final Constructor HISPj7KHQ7;
    public final /* synthetic */ TypeToken Wja3o2vx62;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C9583OooO0OO(TypeToken typeToken, Constructor constructor) {
        super(constructor);
        this.Wja3o2vx62 = typeToken;
        this.HISPj7KHQ7 = constructor;
    }

    public final TypeToken HISPj7KHQ7() {
        return this.Wja3o2vx62;
    }

    public final TypeVariable[] getTypeParameters() {
        TypeVariable[] typeParameters = getDeclaringClass().getTypeParameters();
        TypeVariable[] typeParameters2 = this.HISPj7KHQ7.getTypeParameters();
        TypeVariable[] typeVariableArr = new TypeVariable[(typeParameters.length + typeParameters2.length)];
        System.arraycopy(typeParameters, 0, typeVariableArr, 0, typeParameters.length);
        System.arraycopy(typeParameters2, 0, typeVariableArr, typeParameters.length, typeParameters2.length);
        return typeVariableArr;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0051  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String toString() {
        /*
            r9 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            com.ping.comed.reflect.TypeToken r1 = r9.Wja3o2vx62
            r0.append(r1)
            java.lang.String r2 = "("
            r0.append(r2)
            oOOO0O0O.oO00OOO.OooO0oO r2 = new oOOO0O0O.oO00OOO.OooO0oO
            java.lang.String r3 = ", "
            r2.<init>((java.lang.String) r3)
            java.lang.reflect.Constructor r3 = r9.HISPj7KHQ7
            java.lang.reflect.Type[] r4 = r3.getGenericParameterTypes()
            int r5 = r4.length
            if (r5 <= 0) goto L_0x006d
            java.lang.Class r5 = r3.getDeclaringClass()
            java.lang.reflect.Constructor r6 = r5.getEnclosingConstructor()
            r7 = 1
            r8 = 0
            if (r6 == 0) goto L_0x002d
        L_0x002b:
            r5 = r7
            goto L_0x004f
        L_0x002d:
            java.lang.reflect.Method r6 = r5.getEnclosingMethod()
            if (r6 == 0) goto L_0x003d
            int r5 = r6.getModifiers()
            boolean r5 = java.lang.reflect.Modifier.isStatic(r5)
            r5 = r5 ^ r7
            goto L_0x004f
        L_0x003d:
            java.lang.Class r6 = r5.getEnclosingClass()
            if (r6 == 0) goto L_0x004e
            int r5 = r5.getModifiers()
            boolean r5 = java.lang.reflect.Modifier.isStatic(r5)
            if (r5 != 0) goto L_0x004e
            goto L_0x002b
        L_0x004e:
            r5 = r8
        L_0x004f:
            if (r5 == 0) goto L_0x006d
            java.lang.Class[] r3 = r3.getParameterTypes()
            int r5 = r4.length
            int r6 = r3.length
            if (r5 != r6) goto L_0x006d
            r3 = r3[r8]
            java.lang.Class r5 = r9.getDeclaringClass()
            java.lang.Class r5 = r5.getEnclosingClass()
            if (r3 != r5) goto L_0x006d
            int r3 = r4.length
            int r3 = r3 - r7
            java.lang.reflect.Type[] r5 = new java.lang.reflect.Type[r3]
            java.lang.System.arraycopy(r4, r7, r5, r8, r3)
            r4 = r5
        L_0x006d:
            java.lang.reflect.Type[] r1 = r1.resolveInPlace(r4)
            java.util.List r1 = java.util.Arrays.asList(r1)
            java.lang.String r1 = r2.eyd3OXAZgV(r1)
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOOoOoOO.C9583OooO0OO.toString():java.lang.String");
    }
}
