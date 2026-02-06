package org.koin.core.definition;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KClass;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8267cWbN6pumKk;
import oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import oOOO0O0O.oOOOO0o0.C9250Wja3o2vx62;
import oOOO0O0O.oOOOoo00.C9553HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HISPj7KHQ7 {
    private boolean _createdAtStart;
    @NotNull
    private C9553HISPj7KHQ7 callbacks = new C9553HISPj7KHQ7();
    @NotNull
    private final Function2<org.koin.core.scope.HISPj7KHQ7, C9245HISPj7KHQ7, Object> definition;
    @NotNull
    private final Kind kind;
    @NotNull
    private final KClass<?> primaryType;
    @Nullable
    private C9249HISPj7KHQ7 qualifier;
    @NotNull
    private final C9249HISPj7KHQ7 scopeQualifier;
    @NotNull
    private List<? extends KClass<?>> secondaryTypes;

    public HISPj7KHQ7(C9250Wja3o2vx62 wja3o2vx62, C8267cWbN6pumKk cwbn6pumkk, C9250Wja3o2vx62 wja3o2vx622, Function2 function2, Kind kind2, List list) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "scopeQualifier");
        C8255OooO0o0.OooOOO0(function2, "definition");
        C8255OooO0o0.OooOOO0(kind2, "kind");
        C8255OooO0o0.OooOOO0(list, "secondaryTypes");
        this.scopeQualifier = wja3o2vx62;
        this.primaryType = cwbn6pumkk;
        this.qualifier = wja3o2vx622;
        this.definition = function2;
        this.kind = kind2;
        this.secondaryTypes = list;
    }

    public final List BsUTWEAMAI() {
        return this.secondaryTypes;
    }

    public final C9249HISPj7KHQ7 DxDJysLV5r() {
        return this.scopeQualifier;
    }

    public final Function2 HISPj7KHQ7() {
        return this.definition;
    }

    public final void R7N8DF4OVS(ArrayList arrayList) {
        this.secondaryTypes = arrayList;
    }

    public final KClass Wja3o2vx62() {
        return this.primaryType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type org.koin.core.definition.BeanDefinition<*>");
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
        return C8255OooO0o0.OooO0o(this.primaryType, hISPj7KHQ7.primaryType) && C8255OooO0o0.OooO0o(this.qualifier, hISPj7KHQ7.qualifier) && C8255OooO0o0.OooO0o(this.scopeQualifier, hISPj7KHQ7.scopeQualifier);
    }

    public final C9249HISPj7KHQ7 eyd3OXAZgV() {
        return this.qualifier;
    }

    public final int hashCode() {
        C9249HISPj7KHQ7 hISPj7KHQ7 = this.qualifier;
        int hashCode = hISPj7KHQ7 != null ? hISPj7KHQ7.hashCode() : 0;
        return this.scopeQualifier.hashCode() + ((this.primaryType.hashCode() + (hashCode * 31)) * 31);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0035, code lost:
        if (r2 == null) goto L_0x0037;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String toString() {
        /*
            r11 = this;
            org.koin.core.definition.Kind r0 = r11.kind
            java.lang.String r0 = r0.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "'"
            r1.<init>(r2)
            kotlin.reflect.KClass<?> r2 = r11.primaryType
            java.lang.String r2 = oOOO0O0O.oOOOO0oO.C9252HISPj7KHQ7.HISPj7KHQ7(r2)
            r1.append(r2)
            r2 = 39
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            oOOO0O0O.oOOOO0o0.HISPj7KHQ7 r2 = r11.qualifier
            java.lang.String r3 = ""
            if (r2 == 0) goto L_0x0037
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = ",qualifier:"
            r2.<init>(r4)
            oOOO0O0O.oOOOO0o0.HISPj7KHQ7 r4 = r11.qualifier
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            if (r2 != 0) goto L_0x0038
        L_0x0037:
            r2 = r3
        L_0x0038:
            oOOO0O0O.oOOOO0o0.HISPj7KHQ7 r4 = r11.scopeQualifier
            oOOO0O0O.oOOOO0o0.Wja3o2vx62 r5 = oOOO0O0O.oOOOO0o.C9248eyd3OXAZgV.rootScopeQualifier
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)
            if (r4 == 0) goto L_0x0046
            r4 = r3
            goto L_0x0056
        L_0x0046:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = ",scope:"
            r4.<init>(r5)
            oOOO0O0O.oOOOO0o0.HISPj7KHQ7 r5 = r11.scopeQualifier
            r4.append(r5)
            java.lang.String r4 = r4.toString()
        L_0x0056:
            java.util.List<? extends kotlin.reflect.KClass<?>> r5 = r11.secondaryTypes
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            r5 = r5 ^ 1
            if (r5 == 0) goto L_0x0079
            java.util.List<? extends kotlin.reflect.KClass<?>> r3 = r11.secondaryTypes
            r5 = r3
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            org.koin.core.definition.BeanDefinition$toString$defOtherTypes$typesAsString$1 r9 = org.koin.core.definition.BeanDefinition$toString$defOtherTypes$typesAsString$1.INSTANCE
            r7 = 0
            r8 = 0
            java.lang.String r6 = ","
            r10 = 30
            java.lang.String r3 = oOOO0O0O.oO0oO0.OooOO0.o0000O0O(r5, r6, r7, r8, r9, r10)
            java.lang.String r5 = ",binds:"
            java.lang.String r3 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0o(r5, r3)
        L_0x0079:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "["
            r5.<init>(r6)
            r5.append(r0)
            r0 = 58
            r5.append(r0)
            r5.append(r1)
            r5.append(r2)
            r5.append(r4)
            r5.append(r3)
            r0 = 93
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.koin.core.definition.HISPj7KHQ7.toString():java.lang.String");
    }
}
