package oOOO0O0O.oO0ooO00;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.OooooOo  reason: case insensitive filesystem */
public final class C8697OooooOo extends C8655OooOO0O {
    @NotNull
    private final SerialDescriptor descriptor;
    @NotNull
    private final KClass<Object> kClass;

    public C8697OooooOo(KClass kClass2, KSerializer kSerializer) {
        super(kSerializer);
        this.kClass = kClass2;
        SerialDescriptor descriptor2 = kSerializer.getDescriptor();
        C8255OooO0o0.OooOOO0(descriptor2, "elementDesc");
        this.descriptor = new C8707eyd3OXAZgV(descriptor2, 0);
    }

    public final int DxDJysLV5r(Object obj) {
        Object[] objArr = (Object[]) obj;
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        return objArr.length;
    }

    public final Object HISPj7KHQ7() {
        return new ArrayList();
    }

    public final void OyIbF7L6XB(int i, Object obj, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        C8255OooO0o0.OooOOO0(arrayList, "<this>");
        arrayList.add(i, obj2);
    }

    public final Object SJowARcXwM(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        C8255OooO0o0.OooOOO0(arrayList, "<this>");
        KClass<Object> kClass2 = this.kClass;
        C8255OooO0o0.OooOOO0(kClass2, "eClass");
        Object newInstance = Array.newInstance(OooO0O0.OooOO0o(kClass2), arrayList.size());
        C8255OooO0o0.OooOO0O(newInstance, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        Object[] array = arrayList.toArray((Object[]) newInstance);
        C8255OooO0o0.OooOO0o(array, "toArray(...)");
        return array;
    }

    public final int Wja3o2vx62(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        C8255OooO0o0.OooOOO0(arrayList, "<this>");
        return arrayList.size();
    }

    public final Object cWbN6pumKk(Object obj) {
        C8255OooO0o0.OooOOO0((Object) null, "<this>");
        C8179OooO0oO.OoooOo0((Object[]) null);
        throw null;
    }

    public final Iterator eyd3OXAZgV(Object obj) {
        Object[] objArr = (Object[]) obj;
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        return C3595DxDJysLV5r.Oooo00o(objArr);
    }

    public final SerialDescriptor getDescriptor() {
        return this.descriptor;
    }
}
