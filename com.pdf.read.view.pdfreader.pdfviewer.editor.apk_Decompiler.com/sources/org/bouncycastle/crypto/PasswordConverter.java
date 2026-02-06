package org.bouncycastle.crypto;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oOO00Ooo.C8947Wja3o2vx62;
import oOOO0O0O.oOOO00oO.OooO00o;

public enum PasswordConverter implements C8947Wja3o2vx62 {
    ASCII {
        public byte[] convert(char[] cArr) {
            if (cArr == null) {
                return new byte[0];
            }
            int length = cArr.length;
            byte[] bArr = new byte[length];
            for (int i = 0; i != length; i++) {
                bArr[i] = (byte) cArr[i];
            }
            return bArr;
        }

        public String getType() {
            return "ASCII";
        }
    },
    UTF8 {
        public byte[] convert(char[] cArr) {
            if (cArr == null) {
                return new byte[0];
            }
            int i = OooO00o.HISPj7KHQ7;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                OooO00o.BsUTWEAMAI(cArr, byteArrayOutputStream);
                return byteArrayOutputStream.toByteArray();
            } catch (IOException unused) {
                throw new IllegalStateException("cannot encode string to byte array!");
            }
        }

        public String getType() {
            return "UTF8";
        }
    },
    PKCS12 {
        public byte[] convert(char[] cArr) {
            return C8253OooO0Oo.OooO00o(cArr);
        }

        public String getType() {
            return "PKCS12";
        }
    }
}
