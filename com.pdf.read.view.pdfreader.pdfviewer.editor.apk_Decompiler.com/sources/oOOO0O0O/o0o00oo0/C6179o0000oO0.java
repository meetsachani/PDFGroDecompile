package oOOO0O0O.o0o00oo0;

import com.google.protobuf.ByteString;

/* renamed from: oOOO0O0O.o0o00oo0.o0000oO0  reason: case insensitive filesystem */
public final class C6179o0000oO0 {
    private C6179o0000oO0() {
    }

    public static String escapeBytes(C6174o0000o o0000o) {
        StringBuilder sb = new StringBuilder(o0000o.size());
        for (int i = 0; i < o0000o.size(); i++) {
            byte byteAt = o0000o.byteAt(i);
            if (byteAt == 34) {
                sb.append("\\\"");
            } else if (byteAt == 39) {
                sb.append("\\'");
            } else if (byteAt != 92) {
                switch (byteAt) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (byteAt >= 32 && byteAt <= 126) {
                            sb.append((char) byteAt);
                            break;
                        } else {
                            sb.append('\\');
                            sb.append((char) (((byteAt >>> 6) & 3) + 48));
                            sb.append((char) (((byteAt >>> 3) & 7) + 48));
                            sb.append((char) ((byteAt & 7) + 48));
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static String escapeDoubleQuotesAndBackslashes(String str) {
        return str.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    public static String escapeText(String str) {
        return escapeBytes(ByteString.copyFromUtf8(str));
    }

    public static String escapeBytes(ByteString byteString) {
        return escapeBytes((C6174o0000o) new C6176o0000o0O(byteString));
    }

    public static String escapeBytes(byte[] bArr) {
        return escapeBytes((C6174o0000o) new C6177o0000o0o(bArr));
    }
}
