package oOOO0O0O.oO0ooO00;

import java.util.HashSet;
import java.util.Set;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.OoooOo0  reason: case insensitive filesystem */
public abstract class C8690OoooOo0 {
    @NotNull
    private static final SerialDescriptor[] EMPTY_DESCRIPTOR_ARRAY = new SerialDescriptor[0];

    public static final void DxDJysLV5r(KClass kClass) {
        C8255OooO0o0.OooOOO0(kClass, "<this>");
        String simpleName = kClass.getSimpleName();
        if (simpleName == null) {
            simpleName = "<local class name not available>";
        }
        throw new SerializationException(OooOOO0.OooO00o("Serializer for class '", simpleName, "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n"));
    }

    public static final Set HISPj7KHQ7(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "<this>");
        if (serialDescriptor instanceof C8648OooO0OO) {
            return ((C8648OooO0OO) serialDescriptor).HISPj7KHQ7();
        }
        HashSet hashSet = new HashSet(serialDescriptor.DxDJysLV5r());
        int DxDJysLV5r = serialDescriptor.DxDJysLV5r();
        for (int i = 0; i < DxDJysLV5r; i++) {
            hashSet.add(serialDescriptor.BsUTWEAMAI(i));
        }
        return hashSet;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000e, code lost:
        r1 = (kotlinx.serialization.descriptors.SerialDescriptor[]) r1.toArray(new kotlinx.serialization.descriptors.SerialDescriptor[0]);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlinx.serialization.descriptors.SerialDescriptor[] Wja3o2vx62(java.util.List r1) {
        /*
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x000b
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x000c
        L_0x000b:
            r1 = 0
        L_0x000c:
            if (r1 == 0) goto L_0x001b
            java.util.Collection r1 = (java.util.Collection) r1
            r0 = 0
            kotlinx.serialization.descriptors.SerialDescriptor[] r0 = new kotlinx.serialization.descriptors.SerialDescriptor[r0]
            java.lang.Object[] r1 = r1.toArray(r0)
            kotlinx.serialization.descriptors.SerialDescriptor[] r1 = (kotlinx.serialization.descriptors.SerialDescriptor[]) r1
            if (r1 != 0) goto L_0x001d
        L_0x001b:
            kotlinx.serialization.descriptors.SerialDescriptor[] r1 = EMPTY_DESCRIPTOR_ARRAY
        L_0x001d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0ooO00.C8690OoooOo0.Wja3o2vx62(java.util.List):kotlinx.serialization.descriptors.SerialDescriptor[]");
    }

    public static final KClass eyd3OXAZgV(KType kType) {
        C8255OooO0o0.OooOOO0(kType, "<this>");
        KClassifier classifier = kType.getClassifier();
        if (classifier instanceof KClass) {
            return (KClass) classifier;
        }
        if (classifier instanceof KTypeParameter) {
            throw new IllegalArgumentException("Captured type parameter " + classifier + " from generic non-reified function. Such functionality cannot be supported because " + classifier + " is erased, either specify serializer explicitly or make calling function inline with reified " + classifier + '.');
        }
        throw new IllegalArgumentException("Only KClass supported as classifier, got " + classifier);
    }
}
