package org.koin.core.scope;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oO0.OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0oo0.C9236HISPj7KHQ7;
import oOOO0O0O.oOOOO0O0.Wja3o2vx62;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import oOOO0O0O.oOOOO0oO.C9252HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.error.ClosedScopeException;
import org.koin.core.error.NoBeanDefFoundException;

public final class HISPj7KHQ7 {
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<C9236HISPj7KHQ7> _callbacks = new ArrayList<>();
    /* access modifiers changed from: private */
    public boolean _closed;
    @NotNull
    private final oOOO0O0O.oOOOO0OO.HISPj7KHQ7 _koin;
    @NotNull
    private final ThreadLocal<OooO0o> _parameterStackLocal = new ThreadLocal<>();
    @Nullable
    private Object _source;
    @NotNull
    private final String id;
    private final boolean isRoot;
    @NotNull
    private final ArrayList<HISPj7KHQ7> linkedScopes = new ArrayList<>();
    @NotNull
    private final C9249HISPj7KHQ7 scopeQualifier;

    public HISPj7KHQ7(C9249HISPj7KHQ7 hISPj7KHQ7, String str, boolean z, oOOO0O0O.oOOOO0OO.HISPj7KHQ7 hISPj7KHQ72) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "scopeQualifier");
        C8255OooO0o0.OooOOO0(str, "id");
        C8255OooO0o0.OooOOO0(hISPj7KHQ72, "_koin");
        this.scopeQualifier = hISPj7KHQ7;
        this.id = str;
        this.isRoot = z;
        this._koin = hISPj7KHQ72;
    }

    public final String BsUTWEAMAI() {
        return this.id;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x002a, code lost:
        if (r3 == null) goto L_0x002c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object DxDJysLV5r(kotlin.jvm.functions.Function0 r9, kotlin.reflect.KClass r10, oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7 r11) {
        /*
            r8 = this;
            java.lang.String r0 = "clazz"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)
            oOOO0O0O.oOOOO0OO.HISPj7KHQ7 r0 = r8._koin
            oOOO0O0O.oOOOO0O0.Wja3o2vx62 r0 = r0.BsUTWEAMAI()
            org.koin.core.logger.Level r1 = org.koin.core.logger.Level.DEBUG
            boolean r0 = r0.eyd3OXAZgV(r1)
            if (r0 == 0) goto L_0x00ab
            java.lang.String r0 = ""
            r2 = 39
            if (r11 == 0) goto L_0x002c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = " with qualifier '"
            r3.<init>(r4)
            r3.append(r11)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            if (r3 != 0) goto L_0x002d
        L_0x002c:
            r3 = r0
        L_0x002d:
            boolean r4 = r8.isRoot
            if (r4 == 0) goto L_0x0032
            goto L_0x0042
        L_0x0032:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "- scope:'"
            r0.<init>(r4)
            java.lang.String r4 = r8.id
            r0.append(r4)
            java.lang.String r0 = r0.toString()
        L_0x0042:
            oOOO0O0O.oOOOO0OO.HISPj7KHQ7 r4 = r8._koin
            oOOO0O0O.oOOOO0O0.Wja3o2vx62 r4 = r4.BsUTWEAMAI()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "|- '"
            r5.<init>(r6)
            java.lang.String r7 = oOOO0O0O.oOOOO0oO.C9252HISPj7KHQ7.HISPj7KHQ7(r10)
            r5.append(r7)
            r5.append(r2)
            r5.append(r3)
            r2 = 32
            r5.append(r2)
            r5.append(r0)
            java.lang.String r0 = "..."
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            r4.Wja3o2vx62(r1, r0)
            long r2 = java.lang.System.nanoTime()
            java.lang.Object r9 = r8.OooO0Oo(r9, r10, r11)
            long r4 = java.lang.System.nanoTime()
            long r4 = r4 - r2
            double r2 = (double) r4
            r4 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r2 = r2 / r4
            oOOO0O0O.oOOOO0OO.HISPj7KHQ7 r11 = r8._koin
            oOOO0O0O.oOOOO0O0.Wja3o2vx62 r11 = r11.BsUTWEAMAI()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r6)
            java.lang.String r10 = oOOO0O0O.oOOOO0oO.C9252HISPj7KHQ7.HISPj7KHQ7(r10)
            r0.append(r10)
            java.lang.String r10 = "' in "
            r0.append(r10)
            r0.append(r2)
            java.lang.String r10 = " ms"
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            r11.Wja3o2vx62(r1, r10)
            goto L_0x00af
        L_0x00ab:
            java.lang.Object r9 = r8.OooO0Oo(r9, r10, r11)
        L_0x00af:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.koin.core.scope.HISPj7KHQ7.DxDJysLV5r(kotlin.jvm.functions.Function0, kotlin.reflect.KClass, oOOO0O0O.oOOOO0o0.HISPj7KHQ7):java.lang.Object");
    }

    public final boolean OooO00o() {
        return !this._closed;
    }

    public final void OooO0O0(HISPj7KHQ7... hISPj7KHQ7Arr) {
        if (!this.isRoot) {
            C8182OooOOOo.o0Oo0oo(this.linkedScopes, hISPj7KHQ7Arr);
            return;
        }
        throw new IllegalStateException("Can't add scope link to a root scope".toString());
    }

    public final void OooO0OO(C9236HISPj7KHQ7 hISPj7KHQ7) {
        this._callbacks.add(hISPj7KHQ7);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00df, code lost:
        if (r1 != null) goto L_0x00e2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x014a, code lost:
        if (r10 == null) goto L_0x014c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x010e A[LOOP:0: B:36:0x010e->B:39:0x011e, LOOP_START, PHI: r0 
      PHI: (r0v3 java.lang.Object) = (r0v2 java.lang.Object), (r0v10 java.lang.Object) binds: [B:35:0x00e4, B:39:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooO0Oo(kotlin.jvm.functions.Function0 r8, kotlin.reflect.KClass r9, oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7 r10) {
        /*
            r7 = this;
            boolean r0 = r7._closed
            if (r0 != 0) goto L_0x0189
            r0 = 0
            if (r8 == 0) goto L_0x000e
            java.lang.Object r1 = r8.invoke()
            oOOO0O0O.oOOOO0Oo.HISPj7KHQ7 r1 = (oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7) r1
            goto L_0x000f
        L_0x000e:
            r1 = r0
        L_0x000f:
            if (r1 == 0) goto L_0x004d
            oOOO0O0O.oOOOO0OO.HISPj7KHQ7 r2 = r7._koin
            oOOO0O0O.oOOOO0O0.Wja3o2vx62 r2 = r2.BsUTWEAMAI()
            org.koin.core.logger.Level r3 = org.koin.core.logger.Level.DEBUG
            org.koin.core.scope.Scope$resolveInstance$1 r4 = new org.koin.core.scope.Scope$resolveInstance$1
            r4.<init>(r1)
            r2.getClass()
            java.lang.String r5 = "lvl"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r5)
            boolean r5 = r2.eyd3OXAZgV(r3)
            if (r5 == 0) goto L_0x0035
            java.lang.Object r4 = r4.invoke()
            java.lang.String r4 = (java.lang.String) r4
            r2.Wja3o2vx62(r3, r4)
        L_0x0035:
            java.lang.ThreadLocal<oOOO0O0O.oO0oO0.OooO0o> r2 = r7._parameterStackLocal
            java.lang.Object r2 = r2.get()
            oOOO0O0O.oO0oO0.OooO0o r2 = (oOOO0O0O.oO0oO0.OooO0o) r2
            if (r2 != 0) goto L_0x0049
            oOOO0O0O.oO0oO0.OooO0o r2 = new oOOO0O0O.oO0oO0.OooO0o
            r2.<init>()
            java.lang.ThreadLocal<oOOO0O0O.oO0oO0.OooO0o> r3 = r7._parameterStackLocal
            r3.set(r2)
        L_0x0049:
            r2.addFirst(r1)
            goto L_0x004e
        L_0x004d:
            r2 = r0
        L_0x004e:
            oOOO0O0O.oOOOO00o.Wja3o2vx62 r3 = new oOOO0O0O.oOOOO00o.Wja3o2vx62
            oOOO0O0O.oOOOO0OO.HISPj7KHQ7 r4 = r7._koin
            oOOO0O0O.oOOOO0O0.Wja3o2vx62 r4 = r4.BsUTWEAMAI()
            r3.<init>(r4, r7, r1)
            oOOO0O0O.oOOOO0OO.HISPj7KHQ7 r1 = r7._koin
            oOOO0O0O.oOOOO0o.HISPj7KHQ7 r1 = r1.DxDJysLV5r()
            oOOO0O0O.oOOOO0o0.HISPj7KHQ7 r4 = r7.scopeQualifier
            java.lang.Object r1 = r1.DxDJysLV5r(r10, r9, r4, r3)
            if (r1 != 0) goto L_0x0171
            oOOO0O0O.oOOOO0OO.HISPj7KHQ7 r1 = r7._koin
            oOOO0O0O.oOOOO0O0.Wja3o2vx62 r1 = r1.BsUTWEAMAI()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "|- ? t:'"
            r3.<init>(r4)
            java.lang.String r5 = oOOO0O0O.oOOOO0oO.C9252HISPj7KHQ7.HISPj7KHQ7(r9)
            r3.append(r5)
            java.lang.String r5 = "' - q:'"
            r3.append(r5)
            r3.append(r10)
            java.lang.String r6 = "' look in injected parameters"
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            r1.HISPj7KHQ7(r3)
            java.lang.ThreadLocal<oOOO0O0O.oO0oO0.OooO0o> r1 = r7._parameterStackLocal
            java.lang.Object r1 = r1.get()
            oOOO0O0O.oO0oO0.OooO0o r1 = (oOOO0O0O.oO0oO0.OooO0o) r1
            if (r1 == 0) goto L_0x00a6
            java.lang.Object r1 = r1.BsUTWEAMAI()
            oOOO0O0O.oOOOO0Oo.HISPj7KHQ7 r1 = (oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7) r1
            if (r1 == 0) goto L_0x00a6
            java.lang.Object r1 = r1.DxDJysLV5r(r9)
            goto L_0x00a7
        L_0x00a6:
            r1 = r0
        L_0x00a7:
            if (r1 != 0) goto L_0x0171
            boolean r1 = r7.isRoot
            if (r1 != 0) goto L_0x00e1
            oOOO0O0O.oOOOO0OO.HISPj7KHQ7 r1 = r7._koin
            oOOO0O0O.oOOOO0O0.Wja3o2vx62 r1 = r1.BsUTWEAMAI()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r4)
            java.lang.String r6 = oOOO0O0O.oOOOO0oO.C9252HISPj7KHQ7.HISPj7KHQ7(r9)
            r3.append(r6)
            r3.append(r5)
            r3.append(r10)
            java.lang.String r6 = "' look at scope source"
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            r1.HISPj7KHQ7(r3)
            java.lang.Object r1 = r7._source
            if (r1 == 0) goto L_0x00e1
            boolean r1 = r9.isInstance(r1)
            if (r1 == 0) goto L_0x00e1
            if (r10 != 0) goto L_0x00e1
            java.lang.Object r1 = r7._source
            if (r1 != 0) goto L_0x00e2
        L_0x00e1:
            r1 = r0
        L_0x00e2:
            if (r1 != 0) goto L_0x0171
            oOOO0O0O.oOOOO0OO.HISPj7KHQ7 r1 = r7._koin
            oOOO0O0O.oOOOO0O0.Wja3o2vx62 r1 = r1.BsUTWEAMAI()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r4)
            java.lang.String r4 = oOOO0O0O.oOOOO0oO.C9252HISPj7KHQ7.HISPj7KHQ7(r9)
            r3.append(r4)
            r3.append(r5)
            r3.append(r10)
            java.lang.String r4 = "' look in other scopes"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r1.HISPj7KHQ7(r3)
            java.util.ArrayList<org.koin.core.scope.HISPj7KHQ7> r1 = r7.linkedScopes
            java.util.Iterator r1 = r1.iterator()
        L_0x010e:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0120
            java.lang.Object r0 = r1.next()
            org.koin.core.scope.HISPj7KHQ7 r0 = (org.koin.core.scope.HISPj7KHQ7) r0
            java.lang.Object r0 = r0.cWbN6pumKk(r8, r9, r10)
            if (r0 == 0) goto L_0x010e
        L_0x0120:
            r1 = r0
            if (r1 != 0) goto L_0x0171
            if (r8 == 0) goto L_0x0135
            java.lang.ThreadLocal<oOOO0O0O.oO0oO0.OooO0o> r8 = r7._parameterStackLocal
            r8.remove()
            oOOO0O0O.oOOOO0OO.HISPj7KHQ7 r8 = r7._koin
            oOOO0O0O.oOOOO0O0.Wja3o2vx62 r8 = r8.BsUTWEAMAI()
            java.lang.String r0 = "|- << parameters"
            r8.HISPj7KHQ7(r0)
        L_0x0135:
            r8 = 39
            if (r10 == 0) goto L_0x014c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = " and qualifier '"
            r0.<init>(r1)
            r0.append(r10)
            r0.append(r8)
            java.lang.String r10 = r0.toString()
            if (r10 != 0) goto L_0x014e
        L_0x014c:
            java.lang.String r10 = ""
        L_0x014e:
            org.koin.core.error.NoBeanDefFoundException r0 = new org.koin.core.error.NoBeanDefFoundException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "No definition found for type '"
            r1.<init>(r2)
            java.lang.String r9 = oOOO0O0O.oOOOO0oO.C9252HISPj7KHQ7.HISPj7KHQ7(r9)
            r1.append(r9)
            r1.append(r8)
            r1.append(r10)
            java.lang.String r8 = ". Check your Modules configuration and add missing type and/or qualifier!"
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r0.<init>(r8)
            throw r0
        L_0x0171:
            if (r2 == 0) goto L_0x0188
            oOOO0O0O.oOOOO0OO.HISPj7KHQ7 r8 = r7._koin
            oOOO0O0O.oOOOO0O0.Wja3o2vx62 r8 = r8.BsUTWEAMAI()
            java.lang.String r9 = "| << parameters"
            r8.HISPj7KHQ7(r9)
            boolean r8 = r2.isEmpty()
            if (r8 == 0) goto L_0x0185
            goto L_0x0188
        L_0x0185:
            r2.removeFirst()
        L_0x0188:
            return r1
        L_0x0189:
            org.koin.core.error.ClosedScopeException r8 = new org.koin.core.error.ClosedScopeException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Scope '"
            r9.<init>(r10)
            java.lang.String r10 = r7.id
            java.lang.String r0 = "' is closed"
            java.lang.String r9 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0oO(r9, r10, r0)
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.koin.core.scope.HISPj7KHQ7.OooO0Oo(kotlin.jvm.functions.Function0, kotlin.reflect.KClass, oOOO0O0O.oOOOO0o0.HISPj7KHQ7):java.lang.Object");
    }

    public final void OooO0o0(Object obj) {
        this._source = obj;
    }

    public final oOOO0O0O.oOOOO0OO.HISPj7KHQ7 OyIbF7L6XB() {
        return this._koin;
    }

    public final Wja3o2vx62 R7N8DF4OVS() {
        return this._koin.BsUTWEAMAI();
    }

    public final C9249HISPj7KHQ7 SJowARcXwM() {
        return this.scopeQualifier;
    }

    public final Object cWbN6pumKk(Function0 function0, KClass kClass, C9249HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(kClass, "clazz");
        try {
            return DxDJysLV5r(function0, kClass, hISPj7KHQ7);
        } catch (ClosedScopeException unused) {
            Wja3o2vx62 BsUTWEAMAI = this._koin.BsUTWEAMAI();
            BsUTWEAMAI.HISPj7KHQ7("* Scope closed - no instance found for " + C9252HISPj7KHQ7.HISPj7KHQ7(kClass) + " on scope " + this);
            return null;
        } catch (NoBeanDefFoundException unused2) {
            Wja3o2vx62 BsUTWEAMAI2 = this._koin.BsUTWEAMAI();
            BsUTWEAMAI2.HISPj7KHQ7("* No instance found for type '" + C9252HISPj7KHQ7.HISPj7KHQ7(kClass) + "' on scope '" + this + '\'');
            return null;
        }
    }

    public final void eyd3OXAZgV() {
        Scope$close$1 scope$close$1 = new Scope$close$1(this);
        synchronized (this) {
            scope$close$1.invoke();
        }
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder("['"), this.id, "']");
    }
}
