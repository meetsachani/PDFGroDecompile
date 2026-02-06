package oOOO0O0O.o00OoOo;

import androidx.room.support.HISPj7KHQ7;
import com.facebook.appevents.UserDataStore;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00Ooo0o.C2624OooO00o;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OoOo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C2524R7N8DF4OVS implements C2624OooO00o {
    private static final int COLUMN_TYPE_BLOB = 4;
    private static final int COLUMN_TYPE_DOUBLE = 2;
    private static final int COLUMN_TYPE_LONG = 1;
    private static final int COLUMN_TYPE_NULL = 5;
    private static final int COLUMN_TYPE_STRING = 3;
    private final HISPj7KHQ7 autoCloser;
    private int[] bindingTypes = new int[0];
    private byte[][] blobBindings = new byte[0][];
    private double[] doubleBindings = new double[0];
    private long[] longBindings = new long[0];
    private final String sql;
    private String[] stringBindings = new String[0];

    public C2524R7N8DF4OVS(String str, HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(str, "sql");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "autoCloser");
        this.sql = str;
        this.autoCloser = hISPj7KHQ7;
    }

    public static Object Wja3o2vx62(C2524R7N8DF4OVS r7n8df4ovs, Function1 function1, C2628Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, UserDataStore.DATE_OF_BIRTH);
        C2624OooO00o OoooOoo = wja3o2vx62.OoooOoo(r7n8df4ovs.sql);
        int length = r7n8df4ovs.bindingTypes.length;
        for (int i = 1; i < length; i++) {
            int i2 = r7n8df4ovs.bindingTypes[i];
            if (i2 == 1) {
                OoooOoo.ooOO(i, r7n8df4ovs.longBindings[i]);
            } else if (i2 == 2) {
                OoooOoo.OooOOO0(i, r7n8df4ovs.doubleBindings[i]);
            } else if (i2 == 3) {
                String str = r7n8df4ovs.stringBindings[i];
                C8255OooO0o0.OooOO0(str);
                OoooOoo.OoooOo0(i, str);
            } else if (i2 == 4) {
                byte[] bArr = r7n8df4ovs.blobBindings[i];
                C8255OooO0o0.OooOO0(bArr);
                OoooOoo.o00o0O(i, bArr);
            } else if (i2 == 5) {
                OoooOoo.o0OO00O(i);
            }
        }
        return function1.invoke(OoooOoo);
    }

    public final int OooO() {
        return ((Number) this.autoCloser.BsUTWEAMAI(new C2516DxDJysLV5r(1, this, new oOOO0O0O.o.HISPj7KHQ7(4)))).intValue();
    }

    public final void OooOOO0(int i, double d) {
        eyd3OXAZgV(2, i);
        this.bindingTypes[i] = 2;
        this.doubleBindings[i] = d;
    }

    public final long OoooOO0() {
        return ((Number) this.autoCloser.BsUTWEAMAI(new C2516DxDJysLV5r(1, this, new oOOO0O0O.o.HISPj7KHQ7(5)))).longValue();
    }

    public final void OoooOo0(int i, String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        eyd3OXAZgV(3, i);
        this.bindingTypes[i] = 3;
        this.stringBindings[i] = str;
    }

    public final void close() {
        this.bindingTypes = new int[0];
        this.longBindings = new long[0];
        this.doubleBindings = new double[0];
        this.stringBindings = new String[0];
        this.blobBindings = new byte[0][];
    }

    public final void execute() {
        this.autoCloser.BsUTWEAMAI(new C2516DxDJysLV5r(1, this, new oOOO0O0O.o.HISPj7KHQ7(6)));
    }

    public final void eyd3OXAZgV(int i, int i2) {
        int i3 = i2 + 1;
        int[] iArr = this.bindingTypes;
        if (iArr.length < i3) {
            int[] copyOf = Arrays.copyOf(iArr, i3);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
            this.bindingTypes = copyOf;
        }
        if (i == 1) {
            long[] jArr = this.longBindings;
            if (jArr.length < i3) {
                long[] copyOf2 = Arrays.copyOf(jArr, i3);
                C8255OooO0o0.OooOO0o(copyOf2, "copyOf(...)");
                this.longBindings = copyOf2;
            }
        } else if (i == 2) {
            double[] dArr = this.doubleBindings;
            if (dArr.length < i3) {
                double[] copyOf3 = Arrays.copyOf(dArr, i3);
                C8255OooO0o0.OooOO0o(copyOf3, "copyOf(...)");
                this.doubleBindings = copyOf3;
            }
        } else if (i == 3) {
            String[] strArr = this.stringBindings;
            if (strArr.length < i3) {
                Object[] copyOf4 = Arrays.copyOf(strArr, i3);
                C8255OooO0o0.OooOO0o(copyOf4, "copyOf(...)");
                this.stringBindings = (String[]) copyOf4;
            }
        } else if (i == 4) {
            byte[][] bArr = this.blobBindings;
            if (bArr.length < i3) {
                Object[] copyOf5 = Arrays.copyOf(bArr, i3);
                C8255OooO0o0.OooOO0o(copyOf5, "copyOf(...)");
                this.blobBindings = (byte[][]) copyOf5;
            }
        }
    }

    public final void o00o0O(int i, byte[] bArr) {
        eyd3OXAZgV(4, i);
        this.bindingTypes[i] = 4;
        this.blobBindings[i] = bArr;
    }

    public final void o0OO00O(int i) {
        eyd3OXAZgV(5, i);
        this.bindingTypes[i] = 5;
    }

    public final void ooOO(int i, long j) {
        eyd3OXAZgV(1, i);
        this.bindingTypes[i] = 1;
        this.longBindings[i] = j;
    }
}
