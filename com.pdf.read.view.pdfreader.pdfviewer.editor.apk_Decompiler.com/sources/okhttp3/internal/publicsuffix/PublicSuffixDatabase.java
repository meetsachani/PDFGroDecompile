package okhttp3.internal.publicsuffix;

import com.ironsource.d9;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOoo.C8307DxDJysLV5r;
import oOOO0O0O.oO0oOOoo.C8310OooO00o;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;
import oOOO0O0O.oO0oOOoo.C8324eyd3OXAZgV;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Marker;

public final class PublicSuffixDatabase {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final char EXCEPTION_MARKER = '!';
    @NotNull
    private static final List<String> PREVAILING_RULE = C8368OooOo0o.Oooo0o0(Marker.ANY_MARKER);
    @NotNull
    public static final String PUBLIC_SUFFIX_RESOURCE = "publicsuffixes.gz";
    @NotNull
    private static final byte[] WILDCARD_LABEL = {42};
    /* access modifiers changed from: private */
    @NotNull
    public static final PublicSuffixDatabase instance = new PublicSuffixDatabase();
    @NotNull
    private final AtomicBoolean listRead = new AtomicBoolean(false);
    private byte[] publicSuffixExceptionListBytes;
    private byte[] publicSuffixListBytes;
    @NotNull
    private final CountDownLatch readCompleteLatch = new CountDownLatch(1);

    public static final class Companion {
        private Companion() {
        }

        /* access modifiers changed from: private */
        public final String binarySearch(byte[] bArr, byte[][] bArr2, int i) {
            int i2;
            int i3;
            boolean z;
            int and;
            byte[] bArr3 = bArr;
            byte[][] bArr4 = bArr2;
            int length = bArr3.length;
            int i4 = 0;
            while (i4 < length) {
                int i5 = (i4 + length) / 2;
                while (i5 > -1 && bArr3[i5] != 10) {
                    i5--;
                }
                int i6 = i5 + 1;
                int i7 = 1;
                while (true) {
                    i2 = i6 + i7;
                    if (bArr3[i2] == 10) {
                        break;
                    }
                    i7++;
                }
                int i8 = i2 - i6;
                int i9 = i;
                boolean z2 = false;
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (z2) {
                        i3 = 46;
                        z = false;
                    } else {
                        boolean z3 = z2;
                        i3 = Util.and(bArr4[i9][i10], 255);
                        z = z3;
                    }
                    and = i3 - Util.and(bArr3[i6 + i11], 255);
                    if (and == 0) {
                        i11++;
                        i10++;
                        if (i11 == i8) {
                            break;
                        } else if (bArr4[i9].length != i10) {
                            z2 = z;
                        } else if (i9 == bArr4.length - 1) {
                            break;
                        } else {
                            i9++;
                            z2 = true;
                            i10 = -1;
                        }
                    } else {
                        break;
                    }
                }
                if (and >= 0) {
                    if (and <= 0) {
                        int i12 = i8 - i11;
                        int length2 = bArr4[i9].length - i10;
                        int length3 = bArr4.length;
                        for (int i13 = i9 + 1; i13 < length3; i13++) {
                            length2 += bArr4[i13].length;
                        }
                        if (length2 >= i12) {
                            if (length2 <= i12) {
                                Charset charset = StandardCharsets.UTF_8;
                                C8255OooO0o0.OooOO0o(charset, "UTF_8");
                                return new String(bArr3, i6, i8, charset);
                            }
                        }
                    }
                    i4 = i2 + 1;
                }
                length = i5;
            }
            return null;
        }

        @NotNull
        public final PublicSuffixDatabase get() {
            return PublicSuffixDatabase.instance;
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00be  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.util.List<java.lang.String> findMatchingRule(java.util.List<java.lang.String> r13) {
        /*
            r12 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r12.listRead
            boolean r0 = r0.get()
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L_0x0016
            java.util.concurrent.atomic.AtomicBoolean r0 = r12.listRead
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L_0x0016
            r12.readTheListUninterruptibly()
            goto L_0x0023
        L_0x0016:
            java.util.concurrent.CountDownLatch r0 = r12.readCompleteLatch     // Catch:{ InterruptedException -> 0x001c }
            r0.await()     // Catch:{ InterruptedException -> 0x001c }
            goto L_0x0023
        L_0x001c:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L_0x0023:
            byte[] r0 = r12.publicSuffixListBytes
            if (r0 == 0) goto L_0x00f1
            int r0 = r13.size()
            byte[][] r3 = new byte[r0][]
            r4 = r1
        L_0x002e:
            if (r4 >= r0) goto L_0x004a
            java.lang.Object r5 = r13.get(r4)
            java.lang.String r5 = (java.lang.String) r5
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r7 = "UTF_8"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r7)
            byte[] r5 = r5.getBytes(r6)
            java.lang.String r6 = "this as java.lang.String).getBytes(charset)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)
            r3[r4] = r5
            int r4 = r4 + r2
            goto L_0x002e
        L_0x004a:
            r13 = r1
        L_0x004b:
            r4 = 0
            java.lang.String r5 = "publicSuffixListBytes"
            if (r13 >= r0) goto L_0x0065
            int r6 = r13 + 1
            okhttp3.internal.publicsuffix.PublicSuffixDatabase$Companion r7 = Companion
            byte[] r8 = r12.publicSuffixListBytes
            if (r8 == 0) goto L_0x0061
            java.lang.String r13 = r7.binarySearch(r8, r3, r13)
            if (r13 == 0) goto L_0x005f
            goto L_0x0066
        L_0x005f:
            r13 = r6
            goto L_0x004b
        L_0x0061:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r5)
            throw r4
        L_0x0065:
            r13 = r4
        L_0x0066:
            if (r0 <= r2) goto L_0x008c
            java.lang.Object r6 = r3.clone()
            byte[][] r6 = (byte[][]) r6
            int r7 = r6.length
            int r7 = r7 - r2
            r8 = r1
        L_0x0071:
            if (r8 >= r7) goto L_0x008c
            int r9 = r8 + 1
            byte[] r10 = WILDCARD_LABEL
            r6[r8] = r10
            okhttp3.internal.publicsuffix.PublicSuffixDatabase$Companion r10 = Companion
            byte[] r11 = r12.publicSuffixListBytes
            if (r11 == 0) goto L_0x0088
            java.lang.String r8 = r10.binarySearch(r11, r6, r8)
            if (r8 == 0) goto L_0x0086
            goto L_0x008d
        L_0x0086:
            r8 = r9
            goto L_0x0071
        L_0x0088:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r5)
            throw r4
        L_0x008c:
            r8 = r4
        L_0x008d:
            if (r8 == 0) goto L_0x00aa
            int r0 = r0 - r2
            r5 = r1
        L_0x0091:
            if (r5 >= r0) goto L_0x00aa
            int r6 = r5 + 1
            okhttp3.internal.publicsuffix.PublicSuffixDatabase$Companion r7 = Companion
            byte[] r9 = r12.publicSuffixExceptionListBytes
            if (r9 == 0) goto L_0x00a4
            java.lang.String r5 = r7.binarySearch(r9, r3, r5)
            if (r5 == 0) goto L_0x00a2
            goto L_0x00ab
        L_0x00a2:
            r5 = r6
            goto L_0x0091
        L_0x00a4:
            java.lang.String r13 = "publicSuffixExceptionListBytes"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r13)
            throw r4
        L_0x00aa:
            r5 = r4
        L_0x00ab:
            r0 = 46
            if (r5 == 0) goto L_0x00be
            java.lang.String r13 = "!"
            java.lang.String r13 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OoooOoO(r5, r13)
            char[] r2 = new char[r2]
            r2[r1] = r0
            java.util.List r13 = oOOO0O0O.oO0oOo00.OooOO0.o0000OO0(r13, r2)
            return r13
        L_0x00be:
            if (r13 != 0) goto L_0x00c5
            if (r8 != 0) goto L_0x00c5
            java.util.List<java.lang.String> r13 = PREVAILING_RULE
            return r13
        L_0x00c5:
            if (r13 != 0) goto L_0x00c9
            r13 = r4
            goto L_0x00d1
        L_0x00c9:
            char[] r3 = new char[r2]
            r3[r1] = r0
            java.util.List r13 = oOOO0O0O.oO0oOo00.OooOO0.o0000OO0(r13, r3)
        L_0x00d1:
            if (r13 != 0) goto L_0x00d5
            kotlin.collections.EmptyList r13 = kotlin.collections.EmptyList.INSTANCE
        L_0x00d5:
            if (r8 != 0) goto L_0x00d8
            goto L_0x00e0
        L_0x00d8:
            char[] r2 = new char[r2]
            r2[r1] = r0
            java.util.List r4 = oOOO0O0O.oO0oOo00.OooOO0.o0000OO0(r8, r2)
        L_0x00e0:
            if (r4 != 0) goto L_0x00e4
            kotlin.collections.EmptyList r4 = kotlin.collections.EmptyList.INSTANCE
        L_0x00e4:
            int r0 = r13.size()
            int r1 = r4.size()
            if (r0 <= r1) goto L_0x00ef
            goto L_0x00f0
        L_0x00ef:
            r13 = r4
        L_0x00f0:
            return r13
        L_0x00f1:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "Unable to load publicsuffixes.gz resource from the classpath."
            java.lang.String r0 = r0.toString()
            r13.<init>(r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.publicsuffix.PublicSuffixDatabase.findMatchingRule(java.util.List):java.util.List");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0041, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0042, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0045, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void readTheList() throws java.io.IOException {
        /*
            r4 = this;
            java.lang.Class<okhttp3.internal.publicsuffix.PublicSuffixDatabase> r0 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.class
            java.lang.String r1 = "publicsuffixes.gz"
            java.io.InputStream r0 = r0.getResourceAsStream(r1)
            if (r0 != 0) goto L_0x000b
            return
        L_0x000b:
            oOOO0O0O.oO0oooOO.OooOOOO r1 = new oOOO0O0O.oO0oooOO.OooOOOO
            oOOO0O0O.oO0oooOO.OooOOo0 r0 = oOOO0O0O.o00O0O.SJowARcXwM.OooOooo(r0)
            r1.<init>(r0)
            oOOO0O0O.oO0oooOO.OooOoOO r0 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r1)
            int r1 = r0.readInt()     // Catch:{ all -> 0x003f }
            long r1 = (long) r1     // Catch:{ all -> 0x003f }
            byte[] r1 = r0.Oooo0(r1)     // Catch:{ all -> 0x003f }
            int r2 = r0.readInt()     // Catch:{ all -> 0x003f }
            long r2 = (long) r2     // Catch:{ all -> 0x003f }
            byte[] r2 = r0.Oooo0(r2)     // Catch:{ all -> 0x003f }
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x003f }
            r3 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r3)
            monitor-enter(r4)
            r4.publicSuffixListBytes = r1     // Catch:{ all -> 0x003c }
            r4.publicSuffixExceptionListBytes = r2     // Catch:{ all -> 0x003c }
            monitor-exit(r4)
            java.util.concurrent.CountDownLatch r0 = r4.readCompleteLatch
            r0.countDown()
            return
        L_0x003c:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        L_0x003f:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0041 }
        L_0x0041:
            r2 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.publicsuffix.PublicSuffixDatabase.readTheList():void");
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0027 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void readTheListUninterruptibly() {
        /*
            r5 = this;
            r0 = 0
        L_0x0001:
            r5.readTheList()     // Catch:{ InterruptedIOException -> 0x0027, IOException -> 0x0010 }
            if (r0 == 0) goto L_0x000d
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L_0x000d:
            return
        L_0x000e:
            r1 = move-exception
            goto L_0x002c
        L_0x0010:
            r1 = move-exception
            okhttp3.internal.platform.Platform$Companion r2 = okhttp3.internal.platform.Platform.Companion     // Catch:{ all -> 0x000e }
            okhttp3.internal.platform.Platform r2 = r2.get()     // Catch:{ all -> 0x000e }
            java.lang.String r3 = "Failed to read public suffix list"
            r4 = 5
            r2.log(r3, r4, r1)     // Catch:{ all -> 0x000e }
            if (r0 == 0) goto L_0x0026
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L_0x0026:
            return
        L_0x0027:
            java.lang.Thread.interrupted()     // Catch:{ all -> 0x000e }
            r0 = 1
            goto L_0x0001
        L_0x002c:
            if (r0 == 0) goto L_0x0035
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L_0x0035:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.publicsuffix.PublicSuffixDatabase.readTheListUninterruptibly():void");
    }

    private final List<String> splitDomain(String str) {
        List<String> o0000OO0 = OooOO0.o0000OO0(str, new char[]{'.'});
        return C8255OooO0o0.OooO0o(oOOO0O0O.oO0oO0.OooOO0.o000OO(o0000OO0), "") ? oOOO0O0O.oO0oO0.OooOO0.o00000Oo(o0000OO0) : o0000OO0;
    }

    @Nullable
    public final String getEffectiveTldPlusOne(@NotNull String str) {
        int size;
        int size2;
        C8255OooO0o0.OooOOO0(str, d9.i.D);
        String unicode = IDN.toUnicode(str);
        C8255OooO0o0.OooOO0o(unicode, "unicodeDomain");
        List<String> splitDomain = splitDomain(unicode);
        List<String> findMatchingRule = findMatchingRule(splitDomain);
        if (splitDomain.size() == findMatchingRule.size() && findMatchingRule.get(0).charAt(0) != '!') {
            return null;
        }
        if (findMatchingRule.get(0).charAt(0) == '!') {
            size = splitDomain.size();
            size2 = findMatchingRule.size();
        } else {
            size = splitDomain.size();
            size2 = findMatchingRule.size() + 1;
        }
        int i = size - size2;
        C8310OooO00o o000000 = oOOO0O0O.oO0oO0.OooOO0.o000000(splitDomain(str));
        if (i >= 0) {
            if (i != 0) {
                o000000 = o000000 instanceof C8307DxDJysLV5r ? ((C8307DxDJysLV5r) o000000).HISPj7KHQ7(i) : new C8324eyd3OXAZgV(o000000, i);
            }
            return C8313OooO0Oo.BsUTWEAMAI(o000000, ".");
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Requested element count ", i, " is less than zero.").toString());
    }

    public final void setListBytes(@NotNull byte[] bArr, @NotNull byte[] bArr2) {
        C8255OooO0o0.OooOOO0(bArr, "publicSuffixListBytes");
        C8255OooO0o0.OooOOO0(bArr2, "publicSuffixExceptionListBytes");
        this.publicSuffixListBytes = bArr;
        this.publicSuffixExceptionListBytes = bArr2;
        this.listRead.set(true);
        this.readCompleteLatch.countDown();
    }
}
