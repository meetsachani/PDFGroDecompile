package oOOO0O0O.oO00ooOo;

import java.util.BitSet;
import java.util.Locale;
import java.util.logging.Level;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

public abstract class o0ooOOo {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final BitSet VALID_T_CHARS;
    private final Object marshaller;
    private final String name;
    private final byte[] nameBytes;
    private final String originalName;

    static {
        BitSet bitSet = new BitSet(127);
        bitSet.set(45);
        bitSet.set(95);
        bitSet.set(46);
        for (char c = '0'; c <= '9'; c = (char) (c + 1)) {
            bitSet.set(c);
        }
        for (char c2 = 'a'; c2 <= 'z'; c2 = (char) (c2 + 1)) {
            bitSet.set(c2);
        }
        VALID_T_CHARS = bitSet;
    }

    public o0ooOOo(Object obj, String str, boolean z) {
        this.originalName = str;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        C5505OooOOO0.OoooO0O(lowerCase, "name");
        C5505OooOOO0.Oooo0oO(!lowerCase.isEmpty(), "token must have at least 1 tchar");
        if (lowerCase.equals("connection")) {
            o0OO00O.logger.log(Level.WARNING, "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", new RuntimeException("exception to show backtrace"));
        }
        for (int i = 0; i < lowerCase.length(); i++) {
            char charAt = lowerCase.charAt(i);
            if (!(z && charAt == ':' && i == 0) && !VALID_T_CHARS.get(charAt)) {
                throw new IllegalArgumentException(C6676OooO0o.o0Oo0oo("Invalid character '%s' in key name '%s'", Character.valueOf(charAt), lowerCase));
            }
        }
        this.name = lowerCase;
        this.nameBytes = lowerCase.getBytes(C5391OyIbF7L6XB.HISPj7KHQ7);
        this.marshaller = obj;
    }

    public abstract byte[] DxDJysLV5r(Object obj);

    public final byte[] HISPj7KHQ7() {
        return this.nameBytes;
    }

    public final String Wja3o2vx62() {
        return this.name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.name.equals(((o0ooOOo) obj).name);
    }

    public abstract Object eyd3OXAZgV(byte[] bArr);

    public final int hashCode() {
        return this.name.hashCode();
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder("Key{name='"), this.name, "'}");
    }
}
