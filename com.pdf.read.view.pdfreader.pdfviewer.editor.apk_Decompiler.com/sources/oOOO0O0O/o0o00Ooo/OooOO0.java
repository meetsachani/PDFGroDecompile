package oOOO0O0O.o0O00OOO;

import android.graphics.Bitmap;
import com.ironsource.d9;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O0OO0O.OooO0o;

public final class OooOO0 implements C3633OooO0o0 {
    private static final Bitmap.Config[] ALPHA_8_IN_CONFIGS = {Bitmap.Config.ALPHA_8};
    private static final Bitmap.Config[] ARGB_4444_IN_CONFIGS = {Bitmap.Config.ARGB_4444};
    private static final Bitmap.Config[] ARGB_8888_IN_CONFIGS;
    private static final int MAX_SIZE_MULTIPLE = 8;
    private static final Bitmap.Config[] RGBA_F16_IN_CONFIGS;
    private static final Bitmap.Config[] RGB_565_IN_CONFIGS = {Bitmap.Config.RGB_565};
    private final cWbN6pumKk groupedMap = new cWbN6pumKk();
    private final OooO keyPool = new eyd3OXAZgV();
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> sortedSizes = new HashMap();

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        ARGB_8888_IN_CONFIGS = configArr;
        RGBA_F16_IN_CONFIGS = configArr;
    }

    public static String cWbN6pumKk(int i, Bitmap.Config config) {
        return d9.i.d + i + "](" + config + ")";
    }

    public final void BsUTWEAMAI(Integer num, Bitmap bitmap) {
        NavigableMap SJowARcXwM = SJowARcXwM(bitmap.getConfig());
        Integer num2 = (Integer) SJowARcXwM.get(num);
        if (num2 == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + cWbN6pumKk(OooO0o.eyd3OXAZgV(bitmap), bitmap.getConfig()) + ", this: " + this);
        } else if (num2.intValue() == 1) {
            SJowARcXwM.remove(num);
        } else {
            SJowARcXwM.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    public final void DxDJysLV5r(Bitmap bitmap) {
        int eyd3OXAZgV = OooO0o.eyd3OXAZgV(bitmap);
        OooO oooO = this.keyPool;
        Bitmap.Config config = bitmap.getConfig();
        C3635OooO0oo oooO0oo = (C3635OooO0oo) oooO.Wja3o2vx62();
        oooO0oo.Wja3o2vx62(eyd3OXAZgV, config);
        this.groupedMap.Wja3o2vx62(oooO0oo, bitmap);
        NavigableMap SJowARcXwM = SJowARcXwM(bitmap.getConfig());
        Integer num = (Integer) SJowARcXwM.get(Integer.valueOf(oooO0oo.HISPj7KHQ7));
        Integer valueOf = Integer.valueOf(oooO0oo.HISPj7KHQ7);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        SJowARcXwM.put(valueOf, Integer.valueOf(i));
    }

    public final String HISPj7KHQ7(Bitmap bitmap) {
        return cWbN6pumKk(OooO0o.eyd3OXAZgV(bitmap), bitmap.getConfig());
    }

    public final Bitmap R7N8DF4OVS(int i, int i2, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int DxDJysLV5r = OooO0o.DxDJysLV5r(config) * i * i2;
        C3635OooO0oo oooO0oo = (C3635OooO0oo) this.keyPool.Wja3o2vx62();
        oooO0oo.Wja3o2vx62(DxDJysLV5r, config);
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            configArr = RGBA_F16_IN_CONFIGS;
        } else {
            int i3 = C3634OooO0oO.HISPj7KHQ7[config.ordinal()];
            configArr = i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? new Bitmap.Config[]{config} : ALPHA_8_IN_CONFIGS : ARGB_4444_IN_CONFIGS : RGB_565_IN_CONFIGS : ARGB_8888_IN_CONFIGS;
        }
        int length = configArr.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                break;
            }
            Bitmap.Config config2 = configArr[i4];
            Integer num = (Integer) SJowARcXwM(config2).ceilingKey(Integer.valueOf(DxDJysLV5r));
            if (num == null || num.intValue() > DxDJysLV5r * 8) {
                i4++;
            } else if (num.intValue() != DxDJysLV5r || (config2 != null ? !config2.equals(config) : config != null)) {
                this.keyPool.eyd3OXAZgV(oooO0oo);
                OooO oooO = this.keyPool;
                int intValue = num.intValue();
                oooO0oo = (C3635OooO0oo) oooO.Wja3o2vx62();
                oooO0oo.Wja3o2vx62(intValue, config2);
            }
        }
        Bitmap bitmap = (Bitmap) this.groupedMap.HISPj7KHQ7(oooO0oo);
        if (bitmap != null) {
            BsUTWEAMAI(Integer.valueOf(oooO0oo.HISPj7KHQ7), bitmap);
            bitmap.reconfigure(i, i2, config);
        }
        return bitmap;
    }

    public final NavigableMap SJowARcXwM(Bitmap.Config config) {
        NavigableMap navigableMap = this.sortedSizes.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.sortedSizes.put(config, treeMap);
        return treeMap;
    }

    public final String Wja3o2vx62(int i, int i2, Bitmap.Config config) {
        return cWbN6pumKk(OooO0o.DxDJysLV5r(config) * i * i2, config);
    }

    public final int eyd3OXAZgV(Bitmap bitmap) {
        return OooO0o.eyd3OXAZgV(bitmap);
    }

    public final Bitmap removeLast() {
        Bitmap bitmap = (Bitmap) this.groupedMap.eyd3OXAZgV();
        if (bitmap != null) {
            BsUTWEAMAI(Integer.valueOf(OooO0o.eyd3OXAZgV(bitmap)), bitmap);
        }
        return bitmap;
    }

    public final String toString() {
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O("SizeConfigStrategy{groupedMap=");
        OooOO0O.append(this.groupedMap);
        OooOO0O.append(", sortedSizes=(");
        for (Map.Entry next : this.sortedSizes.entrySet()) {
            OooOO0O.append(next.getKey());
            OooOO0O.append('[');
            OooOO0O.append(next.getValue());
            OooOO0O.append("], ");
        }
        if (!this.sortedSizes.isEmpty()) {
            OooOO0O.replace(OooOO0O.length() - 2, OooOO0O.length(), "");
        }
        OooOO0O.append(")}");
        return OooOO0O.toString();
    }
}
