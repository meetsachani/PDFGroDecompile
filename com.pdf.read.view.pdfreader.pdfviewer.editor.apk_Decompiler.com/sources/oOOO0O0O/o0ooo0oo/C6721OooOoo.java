package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.ExceptionConverter;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0ooO0OO.OooOoo  reason: case insensitive filesystem */
public final class C6721OooOoo {
    private static HashMap<String, Integer> cstags;
    public byte[] HISPj7KHQ7;
    public int Wja3o2vx62;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        cstags = hashMap;
        hashMap.put("XYZ ", 3);
        cstags.put("Lab ", 3);
        cstags.put("Luv ", 3);
        cstags.put("YCbr", 3);
        cstags.put("Yxy ", 3);
        cstags.put("RGB ", 3);
        cstags.put("GRAY", 1);
        cstags.put("HSV ", 3);
        cstags.put("HLS ", 3);
        cstags.put("CMYK", 4);
        cstags.put("CMY ", 3);
        cstags.put("2CLR", 2);
        cstags.put("3CLR", 3);
        cstags.put("4CLR", 4);
        cstags.put("5CLR", 5);
        cstags.put("6CLR", 6);
        cstags.put("7CLR", 7);
        cstags.put("8CLR", 8);
        cstags.put("9CLR", 9);
        cstags.put("ACLR", 10);
        cstags.put("BCLR", 11);
        cstags.put("CCLR", 12);
        cstags.put("DCLR", 13);
        cstags.put("ECLR", 14);
        cstags.put("FCLR", 15);
    }

    /* JADX WARNING: type inference failed for: r1v9, types: [oOOO0O0O.o0ooO0OO.OooOoo, java.lang.Object] */
    public static C6721OooOoo HISPj7KHQ7(int i, byte[] bArr) {
        int i2 = 0;
        if (bArr.length >= 128 && bArr[36] == 97 && bArr[37] == 99 && bArr[38] == 115 && bArr[39] == 112) {
            try {
                ? obj = new Object();
                obj.HISPj7KHQ7 = bArr;
                Integer num = cstags.get(new String(bArr, 16, 4, C.ASCII_NAME));
                if (num != null) {
                    i2 = num.intValue();
                }
                obj.Wja3o2vx62 = i2;
                if (i2 == i) {
                    return obj;
                }
                throw new IllegalArgumentException("ICC profile contains " + i2 + " component(s), the image data contains " + i + " component(s)");
            } catch (UnsupportedEncodingException e) {
                throw new ExceptionConverter(e);
            }
        } else {
            throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("invalid.icc.profile", new Object[0]));
        }
    }

    public static C6721OooOoo Wja3o2vx62(byte[] bArr) {
        try {
            Integer num = cstags.get(new String(bArr, 16, 4, C.ASCII_NAME));
            return HISPj7KHQ7(num == null ? 0 : num.intValue(), bArr);
        } catch (UnsupportedEncodingException e) {
            throw new ExceptionConverter(e);
        }
    }
}
