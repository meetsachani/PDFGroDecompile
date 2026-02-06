package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
import oOOO0O0O.o00o000O.C2692HISPj7KHQ7;

public class IconCompatParcelizer {
    public static IconCompat read(C2692HISPj7KHQ7 hISPj7KHQ7) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.HISPj7KHQ7 = hISPj7KHQ7.OooO00o(iconCompat.HISPj7KHQ7, 1);
        byte[] bArr = iconCompat.eyd3OXAZgV;
        if (hISPj7KHQ7.SJowARcXwM(2)) {
            bArr = hISPj7KHQ7.R7N8DF4OVS();
        }
        iconCompat.eyd3OXAZgV = bArr;
        Parcelable parcelable = iconCompat.DxDJysLV5r;
        if (hISPj7KHQ7.SJowARcXwM(3)) {
            parcelable = hISPj7KHQ7.OooO0O0();
        }
        iconCompat.DxDJysLV5r = parcelable;
        iconCompat.BsUTWEAMAI = hISPj7KHQ7.OooO00o(iconCompat.BsUTWEAMAI, 4);
        iconCompat.R7N8DF4OVS = hISPj7KHQ7.OooO00o(iconCompat.R7N8DF4OVS, 5);
        Object obj = iconCompat.cWbN6pumKk;
        if (hISPj7KHQ7.SJowARcXwM(6)) {
            obj = hISPj7KHQ7.OooO0O0();
        }
        iconCompat.cWbN6pumKk = (ColorStateList) obj;
        String str = iconCompat.OyIbF7L6XB;
        if (hISPj7KHQ7.SJowARcXwM(7)) {
            str = hISPj7KHQ7.OooO0OO();
        }
        iconCompat.OyIbF7L6XB = str;
        String str2 = iconCompat.OooO00o;
        if (hISPj7KHQ7.SJowARcXwM(8)) {
            str2 = hISPj7KHQ7.OooO0OO();
        }
        iconCompat.OooO00o = str2;
        iconCompat.SJowARcXwM = PorterDuff.Mode.valueOf(iconCompat.OyIbF7L6XB);
        switch (iconCompat.HISPj7KHQ7) {
            case -1:
                Parcelable parcelable2 = iconCompat.DxDJysLV5r;
                if (parcelable2 != null) {
                    iconCompat.Wja3o2vx62 = parcelable2;
                    break;
                } else {
                    throw new IllegalArgumentException("Invalid icon");
                }
            case 1:
            case 5:
                Parcelable parcelable3 = iconCompat.DxDJysLV5r;
                if (parcelable3 == null) {
                    byte[] bArr2 = iconCompat.eyd3OXAZgV;
                    iconCompat.Wja3o2vx62 = bArr2;
                    iconCompat.HISPj7KHQ7 = 3;
                    iconCompat.BsUTWEAMAI = 0;
                    iconCompat.R7N8DF4OVS = bArr2.length;
                    break;
                } else {
                    iconCompat.Wja3o2vx62 = parcelable3;
                    break;
                }
            case 2:
            case 4:
            case 6:
                String str3 = new String(iconCompat.eyd3OXAZgV, Charset.forName(C.UTF16_NAME));
                iconCompat.Wja3o2vx62 = str3;
                if (iconCompat.HISPj7KHQ7 == 2 && iconCompat.OooO00o == null) {
                    iconCompat.OooO00o = str3.split(":", -1)[0];
                    break;
                }
            case 3:
                iconCompat.Wja3o2vx62 = iconCompat.eyd3OXAZgV;
                break;
        }
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, C2692HISPj7KHQ7 hISPj7KHQ7) {
        hISPj7KHQ7.getClass();
        iconCompat.OyIbF7L6XB = iconCompat.SJowARcXwM.name();
        switch (iconCompat.HISPj7KHQ7) {
            case -1:
                iconCompat.DxDJysLV5r = (Parcelable) iconCompat.Wja3o2vx62;
                break;
            case 1:
            case 5:
                iconCompat.DxDJysLV5r = (Parcelable) iconCompat.Wja3o2vx62;
                break;
            case 2:
                iconCompat.eyd3OXAZgV = ((String) iconCompat.Wja3o2vx62).getBytes(Charset.forName(C.UTF16_NAME));
                break;
            case 3:
                iconCompat.eyd3OXAZgV = (byte[]) iconCompat.Wja3o2vx62;
                break;
            case 4:
            case 6:
                iconCompat.eyd3OXAZgV = iconCompat.Wja3o2vx62.toString().getBytes(Charset.forName(C.UTF16_NAME));
                break;
        }
        int i = iconCompat.HISPj7KHQ7;
        if (-1 != i) {
            hISPj7KHQ7.OooOO0(i, 1);
        }
        byte[] bArr = iconCompat.eyd3OXAZgV;
        if (bArr != null) {
            hISPj7KHQ7.OooO0o0(2);
            hISPj7KHQ7.OooO0oO(bArr);
        }
        Parcelable parcelable = iconCompat.DxDJysLV5r;
        if (parcelable != null) {
            hISPj7KHQ7.OooO0o0(3);
            hISPj7KHQ7.OooOO0O(parcelable);
        }
        int i2 = iconCompat.BsUTWEAMAI;
        if (i2 != 0) {
            hISPj7KHQ7.OooOO0(i2, 4);
        }
        int i3 = iconCompat.R7N8DF4OVS;
        if (i3 != 0) {
            hISPj7KHQ7.OooOO0(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.cWbN6pumKk;
        if (colorStateList != null) {
            hISPj7KHQ7.OooO0o0(6);
            hISPj7KHQ7.OooOO0O(colorStateList);
        }
        String str = iconCompat.OyIbF7L6XB;
        if (str != null) {
            hISPj7KHQ7.OooO0o0(7);
            hISPj7KHQ7.OooOO0o(str);
        }
        String str2 = iconCompat.OooO00o;
        if (str2 != null) {
            hISPj7KHQ7.OooO0o0(8);
            hISPj7KHQ7.OooOO0o(str2);
        }
    }
}
