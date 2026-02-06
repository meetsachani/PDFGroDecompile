package oOOO0O0O.oO0ooO0O;

/* renamed from: oOOO0O0O.oO0ooO0O.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C8746Wja3o2vx62 {
    private static final int CTC_MAX = 126;
    private static final int ESC2C_MAX = 117;

    public static final byte HISPj7KHQ7(char c) {
        if (c < '~') {
            return C8743OyIbF7L6XB.Wja3o2vx62[c];
        }
        return 0;
    }

    public static final String Wja3o2vx62(byte b2) {
        return b2 == 1 ? "quotation mark '\"'" : b2 == 2 ? "string escape sequence '\\'" : b2 == 4 ? "comma ','" : b2 == 5 ? "colon ':'" : b2 == 6 ? "start of the object '{'" : b2 == 7 ? "end of the object '}'" : b2 == 8 ? "start of the array '['" : b2 == 9 ? "end of the array ']'" : b2 == 10 ? "end of the input" : b2 == Byte.MAX_VALUE ? "invalid token" : "valid token";
    }
}
