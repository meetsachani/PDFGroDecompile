package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.collections.HISPj7KHQ7;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.C8607OooO0O0;
import oOOO0O0O.oO0oo0oo.OooO0OO;
import oOOO0O0O.oO0ooO00.C8648OooO0OO;
import oOOO0O0O.oO0ooO00.OooOo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PluginGeneratedSerialDescriptor implements SerialDescriptor, C8648OooO0OO {
    @NotNull
    private final C8218SJowARcXwM _hashCode$delegate;
    private int added = -1;
    @NotNull
    private final C8218SJowARcXwM childSerializers$delegate;
    @Nullable
    private List<Annotation> classAnnotations;
    private final int elementsCount;
    @NotNull
    private final boolean[] elementsOptionality;
    /* access modifiers changed from: private */
    @Nullable
    public final OooOo generatedSerializer;
    @NotNull
    private Map<String, Integer> indices;
    @NotNull
    private final String[] names;
    @NotNull
    private final List<Annotation>[] propertiesAnnotations;
    @NotNull
    private final String serialName;
    @NotNull
    private final C8218SJowARcXwM typeParameterDescriptors$delegate;

    public PluginGeneratedSerialDescriptor(String str, OooOo oooOo, int i) {
        C8255OooO0o0.OooOOO0(str, "serialName");
        this.serialName = str;
        this.generatedSerializer = oooOo;
        this.elementsCount = i;
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.names = strArr;
        int i3 = this.elementsCount;
        this.propertiesAnnotations = new List[i3];
        this.elementsOptionality = new boolean[i3];
        this.indices = HISPj7KHQ7.BsUTWEAMAI();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.childSerializers$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new PluginGeneratedSerialDescriptor$childSerializers$2(this));
        this.typeParameterDescriptors$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new PluginGeneratedSerialDescriptor$typeParameterDescriptors$2(this));
        this._hashCode$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new PluginGeneratedSerialDescriptor$_hashCode$2(this));
    }

    public final String BsUTWEAMAI(int i) {
        return this.names[i];
    }

    public final int DxDJysLV5r() {
        return this.elementsCount;
    }

    public final Set HISPj7KHQ7() {
        return this.indices.keySet();
    }

    public final void OooO0O0(String str, boolean z) {
        C8255OooO0o0.OooOOO0(str, "name");
        String[] strArr = this.names;
        int i = this.added + 1;
        this.added = i;
        strArr[i] = str;
        this.elementsOptionality[i] = z;
        this.propertiesAnnotations[i] = null;
        if (i == this.elementsCount - 1) {
            HashMap hashMap = new HashMap();
            int length = this.names.length;
            for (int i2 = 0; i2 < length; i2++) {
                hashMap.put(this.names[i2], Integer.valueOf(i2));
            }
            this.indices = hashMap;
        }
    }

    public final SerialDescriptor[] OooO0OO() {
        return (SerialDescriptor[]) this.typeParameterDescriptors$delegate.getValue();
    }

    public final boolean OyIbF7L6XB(int i) {
        return this.elementsOptionality[i];
    }

    public final List R7N8DF4OVS(int i) {
        List<Annotation> list = this.propertiesAnnotations[i];
        return list == null ? EmptyList.INSTANCE : list;
    }

    public final String SJowARcXwM() {
        return this.serialName;
    }

    public final boolean Wja3o2vx62() {
        return false;
    }

    public SerialDescriptor cWbN6pumKk(int i) {
        return ((KSerializer[]) this.childSerializers$delegate.getValue())[i].getDescriptor();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PluginGeneratedSerialDescriptor) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (C8255OooO0o0.OooO0o(SJowARcXwM(), serialDescriptor.SJowARcXwM()) && Arrays.equals(OooO0OO(), ((PluginGeneratedSerialDescriptor) obj).OooO0OO()) && DxDJysLV5r() == serialDescriptor.DxDJysLV5r()) {
                int DxDJysLV5r = DxDJysLV5r();
                int i = 0;
                while (i < DxDJysLV5r) {
                    if (C8255OooO0o0.OooO0o(cWbN6pumKk(i).SJowARcXwM(), serialDescriptor.cWbN6pumKk(i).SJowARcXwM()) && C8255OooO0o0.OooO0o(cWbN6pumKk(i).getKind(), serialDescriptor.cWbN6pumKk(i).getKind())) {
                        i++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int eyd3OXAZgV(String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        Integer num = this.indices.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public final List getAnnotations() {
        List<Annotation> list = this.classAnnotations;
        return list == null ? EmptyList.INSTANCE : list;
    }

    public C8607OooO0O0 getKind() {
        return OooO0OO.HISPj7KHQ7;
    }

    public int hashCode() {
        return ((Number) this._hashCode$delegate.getValue()).intValue();
    }

    public boolean isInline() {
        return false;
    }

    public String toString() {
        return OooOO0.o0000O0O(C6676OooO0o.o0000oo(0, this.elementsCount), ", ", OooOOO0.OooO0OO(new StringBuilder(), this.serialName, '('), ")", new PluginGeneratedSerialDescriptor$toString$1(this), 24);
    }
}
