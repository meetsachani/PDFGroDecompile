package oOOO0O0O.oO0ooO0O;

import com.ironsource.d9;
import com.ironsource.ne;
import java.util.Arrays;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.OooO0OO;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0O.OooO  reason: case insensitive filesystem */
public final class C8717OooO {
    private int currentDepth;
    @NotNull
    private Object[] currentObjectPath = new Object[8];
    @NotNull
    private int[] indicies;

    public C8717OooO() {
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        this.indicies = iArr;
        this.currentDepth = -1;
    }

    public final void BsUTWEAMAI(Object obj) {
        int[] iArr = this.indicies;
        int i = this.currentDepth;
        if (iArr[i] != -2) {
            int i2 = i + 1;
            this.currentDepth = i2;
            Object[] objArr = this.currentObjectPath;
            if (i2 == objArr.length) {
                int i3 = i2 * 2;
                Object[] copyOf = Arrays.copyOf(objArr, i3);
                C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
                this.currentObjectPath = copyOf;
                int[] copyOf2 = Arrays.copyOf(this.indicies, i3);
                C8255OooO0o0.OooOO0o(copyOf2, "copyOf(...)");
                this.indicies = copyOf2;
            }
        }
        Object[] objArr2 = this.currentObjectPath;
        int i4 = this.currentDepth;
        objArr2[i4] = obj;
        this.indicies[i4] = -2;
    }

    public final void DxDJysLV5r() {
        int[] iArr = this.indicies;
        int i = this.currentDepth;
        if (iArr[i] == -2) {
            this.currentObjectPath[i] = C8725OooO0oo.HISPj7KHQ7;
        }
    }

    public final String HISPj7KHQ7() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.currentDepth + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = this.currentObjectPath[i2];
            if (obj instanceof SerialDescriptor) {
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
                if (!C8255OooO0o0.OooO0o(serialDescriptor.getKind(), OooO0OO.Wja3o2vx62)) {
                    int i3 = this.indicies[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(serialDescriptor.BsUTWEAMAI(i3));
                    }
                } else if (this.indicies[i2] != -1) {
                    sb.append(d9.i.d);
                    sb.append(this.indicies[i2]);
                    sb.append(d9.i.e);
                }
            } else if (obj != C8725OooO0oo.HISPj7KHQ7) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "toString(...)");
        return sb2;
    }

    public final void R7N8DF4OVS(int i) {
        this.indicies[this.currentDepth] = i;
    }

    public final void Wja3o2vx62() {
        int i = this.currentDepth;
        int[] iArr = this.indicies;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            this.currentDepth = i - 1;
        }
        int i2 = this.currentDepth;
        if (i2 != -1) {
            this.currentDepth = i2 - 1;
        }
    }

    public final void eyd3OXAZgV(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, ne.x0);
        int i = this.currentDepth + 1;
        this.currentDepth = i;
        Object[] objArr = this.currentObjectPath;
        if (i == objArr.length) {
            int i2 = i * 2;
            Object[] copyOf = Arrays.copyOf(objArr, i2);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
            this.currentObjectPath = copyOf;
            int[] copyOf2 = Arrays.copyOf(this.indicies, i2);
            C8255OooO0o0.OooOO0o(copyOf2, "copyOf(...)");
            this.indicies = copyOf2;
        }
        this.currentObjectPath[i] = serialDescriptor;
    }

    public final String toString() {
        return HISPj7KHQ7();
    }
}
