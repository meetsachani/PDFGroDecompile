package okio;

import com.ironsource.dc;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import oOOO0O0O.oO0oooOO.C8767HISPj7KHQ7;
import oOOO0O0O.oO0oooOO.C8771OooO0OO;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8806Wja3o2vx62;
import oOOO0O0O.oOo00oo0.C9911Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ByteString implements Serializable, Comparable<ByteString> {
    @NotNull
    public static final C8771OooO0OO Companion = new Object();
    @NotNull
    public static final ByteString EMPTY = new ByteString(new byte[0]);
    private static final long serialVersionUID = 1;
    @NotNull
    private final byte[] data;
    private transient int hashCode;
    @Nullable
    private transient String utf8;

    public ByteString(@NotNull byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "data");
        this.data = bArr;
    }

    public static /* synthetic */ void copyInto$default(ByteString byteString, int i, byte[] bArr, int i2, int i3, int i4, Object obj) {
        if (obj == null) {
            if ((i4 & 1) != 0) {
                i = 0;
            }
            if ((i4 & 4) != 0) {
                i2 = 0;
            }
            byteString.copyInto(i, bArr, i2, i3);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copyInto");
    }

    @Nullable
    public static final ByteString decodeBase64(@NotNull String str) {
        Companion.getClass();
        return C8771OooO0OO.HISPj7KHQ7(str);
    }

    @NotNull
    public static final ByteString decodeHex(@NotNull String str) {
        Companion.getClass();
        return C8771OooO0OO.Wja3o2vx62(str);
    }

    @NotNull
    public static final ByteString encodeString(@NotNull String str, @NotNull Charset charset) {
        Companion.getClass();
        C8255OooO0o0.OooOOO0(str, "<this>");
        C8255OooO0o0.OooOOO0(charset, dc.M);
        byte[] bytes = str.getBytes(charset);
        C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
        return new ByteString(bytes);
    }

    @NotNull
    public static final ByteString encodeUtf8(@NotNull String str) {
        Companion.getClass();
        return C8771OooO0OO.eyd3OXAZgV(str);
    }

    public static /* synthetic */ int indexOf$default(ByteString byteString, ByteString byteString2, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return byteString.indexOf(byteString2, i);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
    }

    public static /* synthetic */ int lastIndexOf$default(ByteString byteString, ByteString byteString2, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = C8806Wja3o2vx62.eyd3OXAZgV();
            }
            return byteString.lastIndexOf(byteString2, i);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
    }

    @NotNull
    public static final ByteString of(@NotNull ByteBuffer byteBuffer) {
        Companion.getClass();
        C8255OooO0o0.OooOOO0(byteBuffer, "<this>");
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return new ByteString(bArr);
    }

    @NotNull
    public static final ByteString read(@NotNull InputStream inputStream, int i) throws IOException {
        Companion.getClass();
        return C8771OooO0OO.BsUTWEAMAI(inputStream, i);
    }

    private final void readObject(ObjectInputStream objectInputStream) throws IOException {
        int readInt = objectInputStream.readInt();
        Companion.getClass();
        ByteString BsUTWEAMAI = C8771OooO0OO.BsUTWEAMAI(objectInputStream, readInt);
        Field declaredField = ByteString.class.getDeclaredField("data");
        declaredField.setAccessible(true);
        declaredField.set(this, BsUTWEAMAI.data);
    }

    public static /* synthetic */ ByteString substring$default(ByteString byteString, int i, int i2, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = C8806Wja3o2vx62.eyd3OXAZgV();
            }
            return byteString.substring(i, i2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.data.length);
        objectOutputStream.write(this.data);
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_getByte  reason: not valid java name */
    public final byte m4594deprecated_getByte(int i) {
        return getByte(i);
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_size  reason: not valid java name */
    public final int m4595deprecated_size() {
        return size();
    }

    @NotNull
    public ByteBuffer asByteBuffer() {
        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(this.data).asReadOnlyBuffer();
        C8255OooO0o0.OooOO0o(asReadOnlyBuffer, "wrap(data).asReadOnlyBuffer()");
        return asReadOnlyBuffer;
    }

    @NotNull
    public String base64() {
        return C8767HISPj7KHQ7.HISPj7KHQ7(getData$okio(), C8767HISPj7KHQ7.BASE64);
    }

    @NotNull
    public String base64Url() {
        return C8767HISPj7KHQ7.HISPj7KHQ7(getData$okio(), C8767HISPj7KHQ7.eyd3OXAZgV());
    }

    public void copyInto(int i, @NotNull byte[] bArr, int i2, int i3) {
        C8255OooO0o0.OooOOO0(bArr, "target");
        C8179OooO0oO.OooooOO(getData$okio(), i2, i, bArr, i3 + i);
    }

    @NotNull
    public ByteString digest$okio(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "algorithm");
        MessageDigest instance = MessageDigest.getInstance(str);
        instance.update(this.data, 0, size());
        byte[] digest = instance.digest();
        C8255OooO0o0.OooOO0o(digest, "digestBytes");
        return new ByteString(digest);
    }

    public final boolean endsWith(@NotNull ByteString byteString) {
        C8255OooO0o0.OooOOO0(byteString, "suffix");
        return rangeEquals(size() - byteString.size(), byteString, 0, byteString.size());
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == getData$okio().length && byteString.rangeEquals(0, getData$okio(), 0, getData$okio().length)) {
                return true;
            }
        }
        return false;
    }

    public final byte getByte(int i) {
        return internalGet$okio(i);
    }

    @NotNull
    public final byte[] getData$okio() {
        return this.data;
    }

    public final int getHashCode$okio() {
        return this.hashCode;
    }

    public int getSize$okio() {
        return getData$okio().length;
    }

    @Nullable
    public final String getUtf8$okio() {
        return this.utf8;
    }

    public int hashCode() {
        int hashCode$okio = getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int hashCode2 = Arrays.hashCode(getData$okio());
        setHashCode$okio(hashCode2);
        return hashCode2;
    }

    @NotNull
    public String hex() {
        char[] cArr = new char[(getData$okio().length * 2)];
        int i = 0;
        for (byte b2 : getData$okio()) {
            int i2 = i + 1;
            cArr[i] = C9911Wja3o2vx62.Wja3o2vx62()[(b2 >> 4) & 15];
            i += 2;
            cArr[i2] = C9911Wja3o2vx62.Wja3o2vx62()[b2 & 15];
        }
        return new String(cArr);
    }

    @NotNull
    public ByteString hmac$okio(@NotNull String str, @NotNull ByteString byteString) {
        C8255OooO0o0.OooOOO0(str, "algorithm");
        C8255OooO0o0.OooOOO0(byteString, "key");
        try {
            Mac instance = Mac.getInstance(str);
            instance.init(new SecretKeySpec(byteString.toByteArray(), str));
            byte[] doFinal = instance.doFinal(this.data);
            C8255OooO0o0.OooOO0o(doFinal, "mac.doFinal(data)");
            return new ByteString(doFinal);
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @NotNull
    public ByteString hmacSha1(@NotNull ByteString byteString) {
        C8255OooO0o0.OooOOO0(byteString, "key");
        return hmac$okio("HmacSHA1", byteString);
    }

    @NotNull
    public ByteString hmacSha256(@NotNull ByteString byteString) {
        C8255OooO0o0.OooOOO0(byteString, "key");
        return hmac$okio("HmacSHA256", byteString);
    }

    @NotNull
    public ByteString hmacSha512(@NotNull ByteString byteString) {
        C8255OooO0o0.OooOOO0(byteString, "key");
        return hmac$okio("HmacSHA512", byteString);
    }

    public final int indexOf(@NotNull ByteString byteString) {
        C8255OooO0o0.OooOOO0(byteString, "other");
        return indexOf$default(this, byteString, 0, 2, (Object) null);
    }

    @NotNull
    public byte[] internalArray$okio() {
        return getData$okio();
    }

    public byte internalGet$okio(int i) {
        return getData$okio()[i];
    }

    public final int lastIndexOf(@NotNull ByteString byteString) {
        C8255OooO0o0.OooOOO0(byteString, "other");
        return lastIndexOf$default(this, byteString, 0, 2, (Object) null);
    }

    @NotNull
    public final ByteString md5() {
        return digest$okio(SameMD5.TAG);
    }

    public boolean rangeEquals(int i, @NotNull ByteString byteString, int i2, int i3) {
        C8255OooO0o0.OooOOO0(byteString, "other");
        return byteString.rangeEquals(i2, getData$okio(), i, i3);
    }

    public final void setHashCode$okio(int i) {
        this.hashCode = i;
    }

    public final void setUtf8$okio(@Nullable String str) {
        this.utf8 = str;
    }

    @NotNull
    public final ByteString sha1() {
        return digest$okio("SHA-1");
    }

    @NotNull
    public final ByteString sha256() {
        return digest$okio("SHA-256");
    }

    @NotNull
    public final ByteString sha512() {
        return digest$okio("SHA-512");
    }

    public final int size() {
        return getSize$okio();
    }

    public final boolean startsWith(@NotNull ByteString byteString) {
        C8255OooO0o0.OooOOO0(byteString, "prefix");
        return rangeEquals(0, byteString, 0, byteString.size());
    }

    @NotNull
    public String string(@NotNull Charset charset) {
        C8255OooO0o0.OooOOO0(charset, dc.M);
        return new String(this.data, charset);
    }

    @NotNull
    public final ByteString substring() {
        return substring$default(this, 0, 0, 3, (Object) null);
    }

    @NotNull
    public ByteString toAsciiLowercase() {
        int i = 0;
        while (i < getData$okio().length) {
            byte b2 = getData$okio()[i];
            if (b2 < 65 || b2 > 90) {
                i++;
            } else {
                byte[] data$okio = getData$okio();
                byte[] copyOf = Arrays.copyOf(data$okio, data$okio.length);
                C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, size)");
                copyOf[i] = (byte) (b2 + 32);
                for (int i2 = i + 1; i2 < copyOf.length; i2++) {
                    byte b3 = copyOf[i2];
                    if (b3 >= 65 && b3 <= 90) {
                        copyOf[i2] = (byte) (b3 + 32);
                    }
                }
                return new ByteString(copyOf);
            }
        }
        return this;
    }

    @NotNull
    public ByteString toAsciiUppercase() {
        int i = 0;
        while (i < getData$okio().length) {
            byte b2 = getData$okio()[i];
            if (b2 < 97 || b2 > 122) {
                i++;
            } else {
                byte[] data$okio = getData$okio();
                byte[] copyOf = Arrays.copyOf(data$okio, data$okio.length);
                C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, size)");
                copyOf[i] = (byte) (b2 - 32);
                for (int i2 = i + 1; i2 < copyOf.length; i2++) {
                    byte b3 = copyOf[i2];
                    if (b3 >= 97 && b3 <= 122) {
                        copyOf[i2] = (byte) (b3 - 32);
                    }
                }
                return new ByteString(copyOf);
            }
        }
        return this;
    }

    @NotNull
    public byte[] toByteArray() {
        byte[] data$okio = getData$okio();
        byte[] copyOf = Arrays.copyOf(data$okio, data$okio.length);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, size)");
        return copyOf;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x012a, code lost:
        if (r7 == 64) goto L_0x01b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x012e, code lost:
        if (r7 == 64) goto L_0x01b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x013a, code lost:
        if (r7 == 64) goto L_0x01b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x0167, code lost:
        if (r7 == 64) goto L_0x01b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x016e, code lost:
        if (r7 == 64) goto L_0x01b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x0175, code lost:
        if (r7 == 64) goto L_0x01b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x01a8, code lost:
        if (r7 == 64) goto L_0x01b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x01ab, code lost:
        if (r7 == 64) goto L_0x01b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x01ae, code lost:
        if (r7 == 64) goto L_0x01b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x01b1, code lost:
        if (r7 == 64) goto L_0x01b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0043, code lost:
        r6 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x007f, code lost:
        if (r7 == 64) goto L_0x01b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0090, code lost:
        if (r7 == 64) goto L_0x01b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00bd, code lost:
        if (r7 == 64) goto L_0x01b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x00d0, code lost:
        if (r7 == 64) goto L_0x01b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x00f0, code lost:
        if (r7 == 64) goto L_0x01b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x00f8, code lost:
        if (r7 == 64) goto L_0x01b3;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
            r17 = this;
            r1 = 1
            byte[] r2 = r17.getData$okio()
            int r2 = r2.length
            if (r2 != 0) goto L_0x000e
            java.lang.String r0 = "[size=0]"
        L_0x000a:
            r3 = r17
            goto L_0x029b
        L_0x000e:
            byte[] r2 = r17.getData$okio()
            int r3 = r2.length
            r5 = 0
            r6 = 0
            r7 = 0
        L_0x0016:
            r9 = 64
            if (r5 >= r3) goto L_0x01b3
            byte r10 = r2[r5]
            r11 = 65533(0xfffd, float:9.1831E-41)
            r12 = 160(0xa0, float:2.24E-43)
            r13 = 127(0x7f, float:1.78E-43)
            r14 = 32
            r15 = 13
            r4 = 10
            r8 = 65536(0x10000, float:9.18355E-41)
            if (r10 < 0) goto L_0x0074
            int r16 = r7 + 1
            if (r7 != r9) goto L_0x0033
            goto L_0x01b3
        L_0x0033:
            if (r10 == r4) goto L_0x0041
            if (r10 == r15) goto L_0x0041
            if (r10 < 0) goto L_0x003c
            if (r10 >= r14) goto L_0x003c
            goto L_0x0043
        L_0x003c:
            if (r13 > r10) goto L_0x0041
            if (r10 >= r12) goto L_0x0041
            goto L_0x0043
        L_0x0041:
            if (r10 != r11) goto L_0x0046
        L_0x0043:
            r6 = -1
            goto L_0x01b3
        L_0x0046:
            if (r10 >= r8) goto L_0x004a
            r7 = r1
            goto L_0x004b
        L_0x004a:
            r7 = 2
        L_0x004b:
            int r6 = r6 + r7
            int r5 = r5 + r1
        L_0x004d:
            r7 = r16
            if (r5 >= r3) goto L_0x0016
            byte r10 = r2[r5]
            if (r10 < 0) goto L_0x0016
            int r5 = r5 + r1
            int r16 = r7 + 1
            if (r7 != r9) goto L_0x005c
            goto L_0x01b3
        L_0x005c:
            if (r10 == r4) goto L_0x006a
            if (r10 == r15) goto L_0x006a
            if (r10 < 0) goto L_0x0065
            if (r10 >= r14) goto L_0x0065
            goto L_0x006c
        L_0x0065:
            if (r13 > r10) goto L_0x006a
            if (r10 >= r12) goto L_0x006a
            goto L_0x006c
        L_0x006a:
            if (r10 != r11) goto L_0x006d
        L_0x006c:
            goto L_0x0043
        L_0x006d:
            if (r10 >= r8) goto L_0x0071
            r7 = r1
            goto L_0x0072
        L_0x0071:
            r7 = 2
        L_0x0072:
            int r6 = r6 + r7
            goto L_0x004d
        L_0x0074:
            int r0 = r10 >> 5
            r8 = -2
            r11 = 128(0x80, float:1.794E-43)
            if (r0 != r8) goto L_0x00c1
            int r0 = r5 + 1
            if (r3 > r0) goto L_0x0083
            if (r7 != r9) goto L_0x0043
            goto L_0x01b3
        L_0x0083:
            byte r0 = r2[r0]
            r8 = r0 & 192(0xc0, float:2.69E-43)
            if (r8 != r11) goto L_0x00bd
            r0 = r0 ^ 3968(0xf80, float:5.56E-42)
            int r8 = r10 << 6
            r0 = r0 ^ r8
            if (r0 >= r11) goto L_0x0094
            if (r7 != r9) goto L_0x0043
            goto L_0x01b3
        L_0x0094:
            int r8 = r7 + 1
            if (r7 != r9) goto L_0x009a
            goto L_0x01b3
        L_0x009a:
            if (r0 == r4) goto L_0x00a8
            if (r0 == r15) goto L_0x00a8
            if (r0 < 0) goto L_0x00a3
            if (r0 >= r14) goto L_0x00a3
            goto L_0x00ad
        L_0x00a3:
            if (r13 > r0) goto L_0x00a8
            if (r0 >= r12) goto L_0x00a8
            goto L_0x00ad
        L_0x00a8:
            r4 = 65533(0xfffd, float:9.1831E-41)
            if (r0 != r4) goto L_0x00ae
        L_0x00ad:
            goto L_0x0043
        L_0x00ae:
            r4 = 65536(0x10000, float:9.18355E-41)
            if (r0 >= r4) goto L_0x00b4
            r0 = r1
            goto L_0x00b5
        L_0x00b4:
            r0 = 2
        L_0x00b5:
            int r6 = r6 + r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r0 = 2
            int r5 = r5 + r0
        L_0x00ba:
            r7 = r8
            goto L_0x0016
        L_0x00bd:
            if (r7 != r9) goto L_0x0043
            goto L_0x01b3
        L_0x00c1:
            r0 = 2
            int r12 = r10 >> 4
            r13 = 57344(0xe000, float:8.0356E-41)
            r14 = 55296(0xd800, float:7.7486E-41)
            if (r12 != r8) goto L_0x0132
            int r8 = r5 + 2
            if (r3 > r8) goto L_0x00d4
            if (r7 != r9) goto L_0x0043
            goto L_0x01b3
        L_0x00d4:
            int r0 = r5 + 1
            byte r0 = r2[r0]
            r12 = r0 & 192(0xc0, float:2.69E-43)
            if (r12 != r11) goto L_0x012e
            byte r8 = r2[r8]
            r12 = r8 & 192(0xc0, float:2.69E-43)
            if (r12 != r11) goto L_0x012a
            r11 = -123008(0xfffffffffffe1f80, float:NaN)
            r8 = r8 ^ r11
            int r0 = r0 << 6
            r0 = r0 ^ r8
            int r8 = r10 << 12
            r0 = r0 ^ r8
            r8 = 2048(0x800, float:2.87E-42)
            if (r0 >= r8) goto L_0x00f4
            if (r7 != r9) goto L_0x0043
            goto L_0x01b3
        L_0x00f4:
            if (r14 > r0) goto L_0x00fc
            if (r0 >= r13) goto L_0x00fc
            if (r7 != r9) goto L_0x0043
            goto L_0x01b3
        L_0x00fc:
            int r8 = r7 + 1
            if (r7 != r9) goto L_0x0102
            goto L_0x01b3
        L_0x0102:
            if (r0 == r4) goto L_0x0116
            if (r0 == r15) goto L_0x0116
            if (r0 < 0) goto L_0x010d
            r4 = 32
            if (r0 >= r4) goto L_0x010d
            goto L_0x011b
        L_0x010d:
            r4 = 127(0x7f, float:1.78E-43)
            if (r4 > r0) goto L_0x0116
            r4 = 160(0xa0, float:2.24E-43)
            if (r0 >= r4) goto L_0x0116
            goto L_0x011b
        L_0x0116:
            r4 = 65533(0xfffd, float:9.1831E-41)
            if (r0 != r4) goto L_0x011d
        L_0x011b:
            goto L_0x0043
        L_0x011d:
            r4 = 65536(0x10000, float:9.18355E-41)
            if (r0 >= r4) goto L_0x0123
            r0 = r1
            goto L_0x0124
        L_0x0123:
            r0 = 2
        L_0x0124:
            int r6 = r6 + r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            int r5 = r5 + 3
            goto L_0x00ba
        L_0x012a:
            if (r7 != r9) goto L_0x0043
            goto L_0x01b3
        L_0x012e:
            if (r7 != r9) goto L_0x0043
            goto L_0x01b3
        L_0x0132:
            int r0 = r10 >> 3
            if (r0 != r8) goto L_0x01b1
            int r0 = r5 + 3
            if (r3 > r0) goto L_0x013e
            if (r7 != r9) goto L_0x0043
            goto L_0x01b3
        L_0x013e:
            int r8 = r5 + 1
            byte r8 = r2[r8]
            r12 = r8 & 192(0xc0, float:2.69E-43)
            if (r12 != r11) goto L_0x01ae
            r12 = 2
            int r16 = r5 + 2
            byte r12 = r2[r16]
            r15 = r12 & 192(0xc0, float:2.69E-43)
            if (r15 != r11) goto L_0x01ab
            byte r0 = r2[r0]
            r15 = r0 & 192(0xc0, float:2.69E-43)
            if (r15 != r11) goto L_0x01a8
            r11 = 3678080(0x381f80, float:5.154088E-39)
            r0 = r0 ^ r11
            int r11 = r12 << 6
            r0 = r0 ^ r11
            int r8 = r8 << 12
            r0 = r0 ^ r8
            int r8 = r10 << 18
            r0 = r0 ^ r8
            r8 = 1114111(0x10ffff, float:1.561202E-39)
            if (r0 <= r8) goto L_0x016a
            if (r7 != r9) goto L_0x0043
            goto L_0x01b3
        L_0x016a:
            if (r14 > r0) goto L_0x0171
            if (r0 >= r13) goto L_0x0171
            if (r7 != r9) goto L_0x0043
            goto L_0x01b3
        L_0x0171:
            r8 = 65536(0x10000, float:9.18355E-41)
            if (r0 >= r8) goto L_0x0178
            if (r7 != r9) goto L_0x0043
            goto L_0x01b3
        L_0x0178:
            int r8 = r7 + 1
            if (r7 != r9) goto L_0x017d
            goto L_0x01b3
        L_0x017d:
            if (r0 == r4) goto L_0x0193
            r4 = 13
            if (r0 == r4) goto L_0x0193
            if (r0 < 0) goto L_0x018a
            r4 = 32
            if (r0 >= r4) goto L_0x018a
            goto L_0x0198
        L_0x018a:
            r4 = 127(0x7f, float:1.78E-43)
            if (r4 > r0) goto L_0x0193
            r4 = 160(0xa0, float:2.24E-43)
            if (r0 >= r4) goto L_0x0193
            goto L_0x0198
        L_0x0193:
            r4 = 65533(0xfffd, float:9.1831E-41)
            if (r0 != r4) goto L_0x019a
        L_0x0198:
            goto L_0x0043
        L_0x019a:
            r4 = 65536(0x10000, float:9.18355E-41)
            if (r0 >= r4) goto L_0x01a0
            r0 = r1
            goto L_0x01a1
        L_0x01a0:
            r0 = 2
        L_0x01a1:
            int r6 = r6 + r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            int r5 = r5 + 4
            goto L_0x00ba
        L_0x01a8:
            if (r7 != r9) goto L_0x0043
            goto L_0x01b3
        L_0x01ab:
            if (r7 != r9) goto L_0x0043
            goto L_0x01b3
        L_0x01ae:
            if (r7 != r9) goto L_0x0043
            goto L_0x01b3
        L_0x01b1:
            if (r7 != r9) goto L_0x0043
        L_0x01b3:
            java.lang.String r0 = "…]"
            java.lang.String r1 = "[size="
            r2 = 93
            r3 = -1
            if (r6 != r3) goto L_0x024a
            byte[] r3 = r17.getData$okio()
            int r3 = r3.length
            if (r3 > r9) goto L_0x01da
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[hex="
            r0.<init>(r1)
            java.lang.String r1 = r17.hex()
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            goto L_0x000a
        L_0x01da:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            byte[] r1 = r17.getData$okio()
            int r1 = r1.length
            r2.append(r1)
            java.lang.String r1 = " hex="
            r2.append(r1)
            r3 = r17
            int r1 = oOOO0O0O.oO0oooOO.C8806Wja3o2vx62.R7N8DF4OVS(r3, r9)
            byte[] r4 = r17.getData$okio()
            int r4 = r4.length
            if (r1 > r4) goto L_0x022e
            if (r1 < 0) goto L_0x0222
            byte[] r4 = r17.getData$okio()
            int r4 = r4.length
            if (r1 != r4) goto L_0x0204
            r4 = r3
            goto L_0x0212
        L_0x0204:
            okio.ByteString r4 = new okio.ByteString
            byte[] r5 = r17.getData$okio()
            r6 = 0
            byte[] r1 = oOOO0O0O.oO0oO0.C8179OooO0oO.Ooooooo(r6, r1, r5)
            r4.<init>(r1)
        L_0x0212:
            java.lang.String r1 = r4.hex()
            r2.append(r1)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            goto L_0x029b
        L_0x0222:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "endIndex < beginIndex"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x022e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "endIndex > length("
            r0.<init>(r1)
            byte[] r1 = r17.getData$okio()
            int r1 = r1.length
            r2 = 41
            java.lang.String r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0Oo(r0, r1, r2)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L_0x024a:
            r3 = r17
            java.lang.String r4 = r17.utf8()
            r5 = 0
            java.lang.String r7 = r4.substring(r5, r6)
            java.lang.String r8 = "this as java.lang.String…ing(startIndex, endIndex)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r8)
            java.lang.String r8 = "\\"
            java.lang.String r9 = "\\\\"
            java.lang.String r7 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r7, r8, r9, r5)
            java.lang.String r8 = "\n"
            java.lang.String r9 = "\\n"
            java.lang.String r7 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r7, r8, r9, r5)
            java.lang.String r8 = "\r"
            java.lang.String r9 = "\\r"
            java.lang.String r5 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r7, r8, r9, r5)
            int r4 = r4.length()
            if (r6 >= r4) goto L_0x0295
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            byte[] r1 = r17.getData$okio()
            int r1 = r1.length
            r2.append(r1)
            java.lang.String r1 = " text="
            r2.append(r1)
            r2.append(r5)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            goto L_0x029b
        L_0x0295:
            java.lang.String r0 = "[text="
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.eyd3OXAZgV(r2, r0, r5)
        L_0x029b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.ByteString.toString():java.lang.String");
    }

    @NotNull
    public String utf8() {
        String utf8$okio = getUtf8$okio();
        if (utf8$okio != null) {
            return utf8$okio;
        }
        byte[] internalArray$okio = internalArray$okio();
        C8255OooO0o0.OooOOO0(internalArray$okio, "<this>");
        String str = new String(internalArray$okio, eyd3OXAZgV.HISPj7KHQ7);
        setUtf8$okio(str);
        return str;
    }

    public void write(@NotNull OutputStream outputStream) throws IOException {
        C8255OooO0o0.OooOOO0(outputStream, "out");
        outputStream.write(this.data);
    }

    public void write$okio(@NotNull C8803OyIbF7L6XB oyIbF7L6XB, int i, int i2) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "buffer");
        oyIbF7L6XB.o000000(getData$okio(), i, i2);
    }

    public static /* synthetic */ int indexOf$default(ByteString byteString, byte[] bArr, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return byteString.indexOf(bArr, i);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0031, code lost:
        if (r0 < r1) goto L_0x002a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        return -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        return 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0028, code lost:
        if (r7 < r8) goto L_0x002a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int compareTo(@org.jetbrains.annotations.NotNull okio.ByteString r10) {
        /*
            r9 = this;
            java.lang.String r0 = "other"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)
            int r0 = r9.size()
            int r1 = r10.size()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = r3
        L_0x0013:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L_0x002e
            byte r7 = r9.getByte(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.getByte(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L_0x0028
            int r4 = r4 + 1
            goto L_0x0013
        L_0x0028:
            if (r7 >= r8) goto L_0x002c
        L_0x002a:
            r3 = r5
            goto L_0x0034
        L_0x002c:
            r3 = r6
            goto L_0x0034
        L_0x002e:
            if (r0 != r1) goto L_0x0031
            goto L_0x0034
        L_0x0031:
            if (r0 >= r1) goto L_0x002c
            goto L_0x002a
        L_0x0034:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.ByteString.compareTo(okio.ByteString):int");
    }

    public final boolean endsWith(@NotNull byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "suffix");
        return rangeEquals(size() - bArr.length, bArr, 0, bArr.length);
    }

    public final int indexOf(@NotNull byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "other");
        return indexOf$default(this, bArr, 0, 2, (Object) null);
    }

    public final int lastIndexOf(@NotNull byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "other");
        return lastIndexOf$default(this, bArr, 0, 2, (Object) null);
    }

    public boolean rangeEquals(int i, @NotNull byte[] bArr, int i2, int i3) {
        C8255OooO0o0.OooOOO0(bArr, "other");
        return i >= 0 && i <= getData$okio().length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && C8806Wja3o2vx62.HISPj7KHQ7(getData$okio(), i, i2, bArr, i3);
    }

    public final boolean startsWith(@NotNull byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "prefix");
        return rangeEquals(0, bArr, 0, bArr.length);
    }

    @NotNull
    public final ByteString substring(int i) {
        return substring$default(this, i, 0, 2, (Object) null);
    }

    public static /* synthetic */ int lastIndexOf$default(ByteString byteString, byte[] bArr, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = C8806Wja3o2vx62.eyd3OXAZgV();
            }
            return byteString.lastIndexOf(bArr, i);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
    }

    public final int indexOf(@NotNull ByteString byteString, int i) {
        C8255OooO0o0.OooOOO0(byteString, "other");
        return indexOf(byteString.internalArray$okio(), i);
    }

    public final int lastIndexOf(@NotNull ByteString byteString, int i) {
        C8255OooO0o0.OooOOO0(byteString, "other");
        return lastIndexOf(byteString.internalArray$okio(), i);
    }

    @NotNull
    public ByteString substring(int i, int i2) {
        int R7N8DF4OVS = C8806Wja3o2vx62.R7N8DF4OVS(this, i2);
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0".toString());
        } else if (R7N8DF4OVS > getData$okio().length) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO0Oo(new StringBuilder("endIndex > length("), getData$okio().length, ')').toString());
        } else if (R7N8DF4OVS - i < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex".toString());
        } else if (i == 0 && R7N8DF4OVS == getData$okio().length) {
            return this;
        } else {
            return new ByteString(C8179OooO0oO.Ooooooo(i, R7N8DF4OVS, getData$okio()));
        }
    }

    public int indexOf(@NotNull byte[] bArr, int i) {
        C8255OooO0o0.OooOOO0(bArr, "other");
        int length = getData$okio().length - bArr.length;
        int max = Math.max(i, 0);
        if (max <= length) {
            while (!C8806Wja3o2vx62.HISPj7KHQ7(getData$okio(), max, 0, bArr, bArr.length)) {
                if (max != length) {
                    max++;
                }
            }
            return max;
        }
        return -1;
    }

    public int lastIndexOf(@NotNull byte[] bArr, int i) {
        C8255OooO0o0.OooOOO0(bArr, "other");
        for (int min = Math.min(C8806Wja3o2vx62.R7N8DF4OVS(this, i), getData$okio().length - bArr.length); -1 < min; min--) {
            if (C8806Wja3o2vx62.HISPj7KHQ7(getData$okio(), min, 0, bArr, bArr.length)) {
                return min;
            }
        }
        return -1;
    }

    @NotNull
    public static final ByteString of(@NotNull byte... bArr) {
        Companion.getClass();
        C8255OooO0o0.OooOOO0(bArr, "data");
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, size)");
        return new ByteString(copyOf);
    }

    @NotNull
    public static final ByteString of(@NotNull byte[] bArr, int i, int i2) {
        Companion.getClass();
        C8255OooO0o0.OooOOO0(bArr, "<this>");
        int BsUTWEAMAI = C8806Wja3o2vx62.BsUTWEAMAI(i2, bArr);
        C8806Wja3o2vx62.Wja3o2vx62((long) bArr.length, (long) i, (long) BsUTWEAMAI);
        return new ByteString(C8179OooO0oO.Ooooooo(i, BsUTWEAMAI + i, bArr));
    }
}
