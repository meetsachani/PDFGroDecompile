package okhttp3.internal.http2;

import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.ironsource.jn;
import com.ironsource.ko;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.Oooo000;
import okhttp3.internal.Util;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

public final class Hpack {
    @NotNull
    public static final Hpack INSTANCE;
    @NotNull
    private static final Map<ByteString, Integer> NAME_TO_FIRST_INDEX;
    private static final int PREFIX_4_BITS = 15;
    private static final int PREFIX_5_BITS = 31;
    private static final int PREFIX_6_BITS = 63;
    private static final int PREFIX_7_BITS = 127;
    private static final int SETTINGS_HEADER_TABLE_SIZE = 4096;
    private static final int SETTINGS_HEADER_TABLE_SIZE_LIMIT = 16384;
    @NotNull
    private static final Header[] STATIC_HEADER_TABLE;

    public static final class Reader {
        @NotNull
        public Header[] dynamicTable;
        public int dynamicTableByteCount;
        public int headerCount;
        @NotNull
        private final List<Header> headerList;
        private final int headerTableSizeSetting;
        private int maxDynamicTableByteCount;
        private int nextHeaderIndex;
        @NotNull
        private final C8770OooO0O0 source;

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public Reader(@NotNull Oooo000 oooo000, int i) {
            this(oooo000, i, 0, 4, (C8263OyIbF7L6XB) null);
            C8255OooO0o0.OooOOO0(oooo000, "source");
        }

        private final void adjustDynamicTableByteCount() {
            int i = this.maxDynamicTableByteCount;
            int i2 = this.dynamicTableByteCount;
            if (i >= i2) {
                return;
            }
            if (i == 0) {
                clearDynamicTable();
            } else {
                evictToRecoverBytes(i2 - i);
            }
        }

        private final void clearDynamicTable() {
            C8179OooO0oO.o00O0O(0, this.dynamicTable.length, (Object) null, this.dynamicTable);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private final int dynamicTableIndex(int i) {
            return this.nextHeaderIndex + 1 + i;
        }

        private final int evictToRecoverBytes(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.dynamicTable.length;
                while (true) {
                    length--;
                    i2 = this.nextHeaderIndex;
                    if (length < i2 || i <= 0) {
                        Header[] headerArr = this.dynamicTable;
                        System.arraycopy(headerArr, i2 + 1, headerArr, i2 + 1 + i3, this.headerCount);
                        this.nextHeaderIndex += i3;
                    } else {
                        Header header = this.dynamicTable[length];
                        C8255OooO0o0.OooOO0(header);
                        int i4 = header.hpackSize;
                        i -= i4;
                        this.dynamicTableByteCount -= i4;
                        this.headerCount--;
                        i3++;
                    }
                }
                Header[] headerArr2 = this.dynamicTable;
                System.arraycopy(headerArr2, i2 + 1, headerArr2, i2 + 1 + i3, this.headerCount);
                this.nextHeaderIndex += i3;
            }
            return i3;
        }

        private final ByteString getName(int i) throws IOException {
            if (isStaticHeader(i)) {
                return Hpack.INSTANCE.getSTATIC_HEADER_TABLE()[i].name;
            }
            int dynamicTableIndex = dynamicTableIndex(i - Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length);
            if (dynamicTableIndex >= 0) {
                Header[] headerArr = this.dynamicTable;
                if (dynamicTableIndex < headerArr.length) {
                    Header header = headerArr[dynamicTableIndex];
                    C8255OooO0o0.OooOO0(header);
                    return header.name;
                }
            }
            throw new IOException(C8255OooO0o0.OoooOoO(Integer.valueOf(i + 1), "Header index too large "));
        }

        private final void insertIntoDynamicTable(int i, Header header) {
            this.headerList.add(header);
            int i2 = header.hpackSize;
            if (i != -1) {
                Header header2 = this.dynamicTable[dynamicTableIndex(i)];
                C8255OooO0o0.OooOO0(header2);
                i2 -= header2.hpackSize;
            }
            int i3 = this.maxDynamicTableByteCount;
            if (i2 > i3) {
                clearDynamicTable();
                return;
            }
            int evictToRecoverBytes = evictToRecoverBytes((this.dynamicTableByteCount + i2) - i3);
            if (i == -1) {
                int i4 = this.headerCount + 1;
                Header[] headerArr = this.dynamicTable;
                if (i4 > headerArr.length) {
                    Header[] headerArr2 = new Header[(headerArr.length * 2)];
                    System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                    this.nextHeaderIndex = this.dynamicTable.length - 1;
                    this.dynamicTable = headerArr2;
                }
                int i5 = this.nextHeaderIndex;
                this.nextHeaderIndex = i5 - 1;
                this.dynamicTable[i5] = header;
                this.headerCount++;
            } else {
                this.dynamicTable[dynamicTableIndex(i) + evictToRecoverBytes + i] = header;
            }
            this.dynamicTableByteCount += i2;
        }

        private final boolean isStaticHeader(int i) {
            return i >= 0 && i <= Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length - 1;
        }

        private final int readByte() throws IOException {
            return Util.and(this.source.readByte(), 255);
        }

        private final void readIndexedHeader(int i) throws IOException {
            if (isStaticHeader(i)) {
                this.headerList.add(Hpack.INSTANCE.getSTATIC_HEADER_TABLE()[i]);
                return;
            }
            int dynamicTableIndex = dynamicTableIndex(i - Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length);
            if (dynamicTableIndex >= 0) {
                Header[] headerArr = this.dynamicTable;
                if (dynamicTableIndex < headerArr.length) {
                    Header header = headerArr[dynamicTableIndex];
                    C8255OooO0o0.OooOO0(header);
                    this.headerList.add(header);
                    return;
                }
            }
            throw new IOException(C8255OooO0o0.OoooOoO(Integer.valueOf(i + 1), "Header index too large "));
        }

        private final void readLiteralHeaderWithIncrementalIndexingIndexedName(int i) throws IOException {
            insertIntoDynamicTable(-1, new Header(getName(i), readByteString()));
        }

        private final void readLiteralHeaderWithIncrementalIndexingNewName() throws IOException {
            insertIntoDynamicTable(-1, new Header(Hpack.INSTANCE.checkLowercase(readByteString()), readByteString()));
        }

        private final void readLiteralHeaderWithoutIndexingIndexedName(int i) throws IOException {
            this.headerList.add(new Header(getName(i), readByteString()));
        }

        private final void readLiteralHeaderWithoutIndexingNewName() throws IOException {
            this.headerList.add(new Header(Hpack.INSTANCE.checkLowercase(readByteString()), readByteString()));
        }

        @NotNull
        public final List<Header> getAndResetHeaderList() {
            List<Header> o0000oo0 = OooOO0.o0000oo0(this.headerList);
            this.headerList.clear();
            return o0000oo0;
        }

        public final int maxDynamicTableByteCount() {
            return this.maxDynamicTableByteCount;
        }

        /* JADX WARNING: type inference failed for: r0v4, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object, oOOO0O0O.oO0oooOO.OooO00o] */
        @NotNull
        public final ByteString readByteString() throws IOException {
            int readByte = readByte();
            boolean z = (readByte & 128) == 128;
            long readInt = (long) readInt(readByte, 127);
            if (!z) {
                return this.source.OoooOOO(readInt);
            }
            ? obj = new Object();
            Huffman.INSTANCE.decode(this.source, readInt, obj);
            return obj.o0ooOOo();
        }

        public final void readHeaders() throws IOException {
            while (!this.source.Oooooo0()) {
                int and = Util.and(this.source.readByte(), 255);
                if (and == 128) {
                    throw new IOException("index == 0");
                } else if ((and & 128) == 128) {
                    readIndexedHeader(readInt(and, 127) - 1);
                } else if (and == 64) {
                    readLiteralHeaderWithIncrementalIndexingNewName();
                } else if ((and & 64) == 64) {
                    readLiteralHeaderWithIncrementalIndexingIndexedName(readInt(and, 63) - 1);
                } else if ((and & 32) == 32) {
                    int readInt = readInt(and, 31);
                    this.maxDynamicTableByteCount = readInt;
                    if (readInt < 0 || readInt > this.headerTableSizeSetting) {
                        throw new IOException(C8255OooO0o0.OoooOoO(Integer.valueOf(this.maxDynamicTableByteCount), "Invalid dynamic table size update "));
                    }
                    adjustDynamicTableByteCount();
                } else if (and == 16 || and == 0) {
                    readLiteralHeaderWithoutIndexingNewName();
                } else {
                    readLiteralHeaderWithoutIndexingIndexedName(readInt(and, 15) - 1);
                }
            }
        }

        public final int readInt(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int readByte = readByte();
                if ((readByte & 128) == 0) {
                    return i2 + (readByte << i4);
                }
                i2 += (readByte & 127) << i4;
                i4 += 7;
            }
        }

        public Reader(@NotNull Oooo000 oooo000, int i, int i2) {
            C8255OooO0o0.OooOOO0(oooo000, "source");
            this.headerTableSizeSetting = i;
            this.maxDynamicTableByteCount = i2;
            this.headerList = new ArrayList();
            this.source = SJowARcXwM.OooO0Oo(oooo000);
            this.dynamicTable = new Header[8];
            this.nextHeaderIndex = 7;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Reader(Oooo000 oooo000, int i, int i2, int i3, C8263OyIbF7L6XB oyIbF7L6XB) {
            this(oooo000, i, (i3 & 4) != 0 ? i : i2);
        }
    }

    public static final class Writer {
        @NotNull
        public Header[] dynamicTable;
        public int dynamicTableByteCount;
        private boolean emitDynamicTableSizeUpdate;
        public int headerCount;
        public int headerTableSizeSetting;
        public int maxDynamicTableByteCount;
        private int nextHeaderIndex;
        @NotNull
        private final C8803OyIbF7L6XB out;
        private int smallestHeaderTableSizeSetting;
        private final boolean useCompression;

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public Writer(int i, @NotNull C8803OyIbF7L6XB oyIbF7L6XB) {
            this(i, false, oyIbF7L6XB, 2, (C8263OyIbF7L6XB) null);
            C8255OooO0o0.OooOOO0(oyIbF7L6XB, "out");
        }

        private final void adjustDynamicTableByteCount() {
            int i = this.maxDynamicTableByteCount;
            int i2 = this.dynamicTableByteCount;
            if (i >= i2) {
                return;
            }
            if (i == 0) {
                clearDynamicTable();
            } else {
                evictToRecoverBytes(i2 - i);
            }
        }

        private final void clearDynamicTable() {
            C8179OooO0oO.o00O0O(0, this.dynamicTable.length, (Object) null, this.dynamicTable);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private final int evictToRecoverBytes(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.dynamicTable.length;
                while (true) {
                    length--;
                    i2 = this.nextHeaderIndex;
                    if (length < i2 || i <= 0) {
                        Header[] headerArr = this.dynamicTable;
                        System.arraycopy(headerArr, i2 + 1, headerArr, i2 + 1 + i3, this.headerCount);
                        Header[] headerArr2 = this.dynamicTable;
                        int i4 = this.nextHeaderIndex;
                        Arrays.fill(headerArr2, i4 + 1, i4 + 1 + i3, (Object) null);
                        this.nextHeaderIndex += i3;
                    } else {
                        Header header = this.dynamicTable[length];
                        C8255OooO0o0.OooOO0(header);
                        i -= header.hpackSize;
                        int i5 = this.dynamicTableByteCount;
                        Header header2 = this.dynamicTable[length];
                        C8255OooO0o0.OooOO0(header2);
                        this.dynamicTableByteCount = i5 - header2.hpackSize;
                        this.headerCount--;
                        i3++;
                    }
                }
                Header[] headerArr3 = this.dynamicTable;
                System.arraycopy(headerArr3, i2 + 1, headerArr3, i2 + 1 + i3, this.headerCount);
                Header[] headerArr22 = this.dynamicTable;
                int i42 = this.nextHeaderIndex;
                Arrays.fill(headerArr22, i42 + 1, i42 + 1 + i3, (Object) null);
                this.nextHeaderIndex += i3;
            }
            return i3;
        }

        private final void insertIntoDynamicTable(Header header) {
            int i = header.hpackSize;
            int i2 = this.maxDynamicTableByteCount;
            if (i > i2) {
                clearDynamicTable();
                return;
            }
            evictToRecoverBytes((this.dynamicTableByteCount + i) - i2);
            int i3 = this.headerCount + 1;
            Header[] headerArr = this.dynamicTable;
            if (i3 > headerArr.length) {
                Header[] headerArr2 = new Header[(headerArr.length * 2)];
                System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                this.nextHeaderIndex = this.dynamicTable.length - 1;
                this.dynamicTable = headerArr2;
            }
            int i4 = this.nextHeaderIndex;
            this.nextHeaderIndex = i4 - 1;
            this.dynamicTable[i4] = header;
            this.headerCount++;
            this.dynamicTableByteCount += i;
        }

        public final void resizeHeaderTable(int i) {
            this.headerTableSizeSetting = i;
            int min = Math.min(i, 16384);
            int i2 = this.maxDynamicTableByteCount;
            if (i2 != min) {
                if (min < i2) {
                    this.smallestHeaderTableSizeSetting = Math.min(this.smallestHeaderTableSizeSetting, min);
                }
                this.emitDynamicTableSizeUpdate = true;
                this.maxDynamicTableByteCount = min;
                adjustDynamicTableByteCount();
            }
        }

        /* JADX WARNING: type inference failed for: r2v2, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object, oOOO0O0O.oO0oooOO.OooO00o] */
        public final void writeByteString(@NotNull ByteString byteString) throws IOException {
            C8255OooO0o0.OooOOO0(byteString, "data");
            if (this.useCompression) {
                Huffman huffman = Huffman.INSTANCE;
                if (huffman.encodedLength(byteString) < byteString.size()) {
                    ? obj = new Object();
                    huffman.encode(byteString, obj);
                    ByteString o0ooOOo = obj.o0ooOOo();
                    writeInt(o0ooOOo.size(), 127, 128);
                    this.out.o0Oo0oo(o0ooOOo);
                    return;
                }
            }
            writeInt(byteString.size(), 127, 0);
            this.out.o0Oo0oo(byteString);
        }

        public final void writeHeaders(@NotNull List<Header> list) throws IOException {
            int i;
            int i2;
            C8255OooO0o0.OooOOO0(list, "headerBlock");
            if (this.emitDynamicTableSizeUpdate) {
                int i3 = this.smallestHeaderTableSizeSetting;
                if (i3 < this.maxDynamicTableByteCount) {
                    writeInt(i3, 31, 32);
                }
                this.emitDynamicTableSizeUpdate = false;
                this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
                writeInt(this.maxDynamicTableByteCount, 31, 32);
            }
            int size = list.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                Header header = list.get(i4);
                ByteString asciiLowercase = header.name.toAsciiLowercase();
                ByteString byteString = header.value;
                Hpack hpack = Hpack.INSTANCE;
                Integer num = hpack.getNAME_TO_FIRST_INDEX().get(asciiLowercase);
                if (num != null) {
                    int intValue = num.intValue();
                    i = intValue + 1;
                    if (2 <= i && i < 8) {
                        if (C8255OooO0o0.OooO0o(hpack.getSTATIC_HEADER_TABLE()[intValue].value, byteString)) {
                            i2 = i;
                        } else if (C8255OooO0o0.OooO0o(hpack.getSTATIC_HEADER_TABLE()[i].value, byteString)) {
                            i2 = i;
                            i = intValue + 2;
                        }
                    }
                    i2 = i;
                    i = -1;
                } else {
                    i2 = -1;
                    i = -1;
                }
                if (i == -1) {
                    int i6 = this.nextHeaderIndex + 1;
                    int length = this.dynamicTable.length;
                    while (true) {
                        if (i6 >= length) {
                            break;
                        }
                        int i7 = i6 + 1;
                        Header header2 = this.dynamicTable[i6];
                        C8255OooO0o0.OooOO0(header2);
                        if (C8255OooO0o0.OooO0o(header2.name, asciiLowercase)) {
                            Header header3 = this.dynamicTable[i6];
                            C8255OooO0o0.OooOO0(header3);
                            if (C8255OooO0o0.OooO0o(header3.value, byteString)) {
                                i = Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length + (i6 - this.nextHeaderIndex);
                                break;
                            } else if (i2 == -1) {
                                i2 = Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length + (i6 - this.nextHeaderIndex);
                            }
                        }
                        i6 = i7;
                    }
                }
                if (i != -1) {
                    writeInt(i, 127, 128);
                } else if (i2 == -1) {
                    this.out.o00000o0(64);
                    writeByteString(asciiLowercase);
                    writeByteString(byteString);
                    insertIntoDynamicTable(header);
                } else if (!asciiLowercase.startsWith(Header.PSEUDO_PREFIX) || C8255OooO0o0.OooO0o(Header.TARGET_AUTHORITY, asciiLowercase)) {
                    writeInt(i2, 63, 64);
                    writeByteString(byteString);
                    insertIntoDynamicTable(header);
                } else {
                    writeInt(i2, 15, 0);
                    writeByteString(byteString);
                }
                i4 = i5;
            }
        }

        public final void writeInt(int i, int i2, int i3) {
            if (i < i2) {
                this.out.o00000o0(i | i3);
                return;
            }
            this.out.o00000o0(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.out.o00000o0(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.out.o00000o0(i4);
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public Writer(@NotNull C8803OyIbF7L6XB oyIbF7L6XB) {
            this(0, false, oyIbF7L6XB, 3, (C8263OyIbF7L6XB) null);
            C8255OooO0o0.OooOOO0(oyIbF7L6XB, "out");
        }

        public Writer(int i, boolean z, @NotNull C8803OyIbF7L6XB oyIbF7L6XB) {
            C8255OooO0o0.OooOOO0(oyIbF7L6XB, "out");
            this.headerTableSizeSetting = i;
            this.useCompression = z;
            this.out = oyIbF7L6XB;
            this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
            this.maxDynamicTableByteCount = i;
            Header[] headerArr = new Header[8];
            this.dynamicTable = headerArr;
            this.nextHeaderIndex = headerArr.length - 1;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Writer(int i, boolean z, C8803OyIbF7L6XB oyIbF7L6XB, int i2, C8263OyIbF7L6XB oyIbF7L6XB2) {
            this((i2 & 1) != 0 ? 4096 : i, (i2 & 2) != 0 ? true : z, oyIbF7L6XB);
        }
    }

    static {
        Hpack hpack = new Hpack();
        INSTANCE = hpack;
        Header header = r2;
        Header header2 = new Header(Header.TARGET_AUTHORITY, "");
        Header header3 = r3;
        ByteString byteString = Header.TARGET_METHOD;
        Header header4 = new Header(byteString, ko.a);
        Header header5 = r5;
        Header header6 = new Header(byteString, ko.f4878b);
        Header header7 = r5;
        ByteString byteString2 = Header.TARGET_PATH;
        Header header8 = new Header(byteString2, RemoteSettings.FORWARD_SLASH_STRING);
        Header header9 = r7;
        Header header10 = new Header(byteString2, "/index.html");
        Header header11 = r7;
        ByteString byteString3 = Header.TARGET_SCHEME;
        Header header12 = new Header(byteString3, "http");
        Header header13 = r9;
        Header header14 = new Header(byteString3, TournamentShareDialogURIBuilder.scheme);
        Header header15 = r9;
        ByteString byteString4 = Header.RESPONSE_STATUS;
        Header header16 = new Header(byteString4, "200");
        Header header17 = r10;
        Header header18 = new Header(byteString4, "204");
        Header header19 = r11;
        Header header20 = new Header(byteString4, "206");
        Header header21 = r12;
        Header header22 = new Header(byteString4, "304");
        Header header23 = r13;
        Header header24 = new Header(byteString4, "400");
        Header header25 = r15;
        Hpack hpack2 = hpack;
        Header header26 = new Header(byteString4, "404");
        ByteString byteString5 = byteString4;
        Header header27 = r0;
        Header header28 = header;
        Header header29 = new Header(byteString5, "500");
        String str = "";
        Header header30 = r0;
        Header header31 = new Header("accept-charset", str);
        Header header32 = r0;
        Header header33 = new Header("accept-encoding", "gzip, deflate");
        Header header34 = r0;
        Header header35 = new Header("accept-language", str);
        Header header36 = r0;
        Header header37 = new Header("accept-ranges", str);
        Header header38 = r0;
        Header header39 = new Header("accept", str);
        Header header40 = r0;
        Header header41 = new Header("access-control-allow-origin", str);
        Header header42 = r0;
        Header header43 = new Header(IronSourceSegment.AGE, str);
        Header header44 = r0;
        Header header45 = new Header("allow", str);
        Header header46 = r0;
        Header header47 = new Header("authorization", str);
        Header header48 = r0;
        Header header49 = new Header("cache-control", str);
        Header header50 = r0;
        Header header51 = new Header("content-disposition", str);
        Header header52 = r0;
        Header header53 = new Header("content-encoding", str);
        Header header54 = r0;
        Header header55 = new Header("content-language", str);
        Header header56 = r0;
        Header header57 = new Header("content-length", str);
        Header header58 = r0;
        Header header59 = new Header("content-location", str);
        Header header60 = r0;
        Header header61 = new Header("content-range", str);
        Header header62 = r0;
        Header header63 = new Header("content-type", str);
        Header header64 = r0;
        Header header65 = new Header("cookie", str);
        Header header66 = r0;
        Header header67 = new Header("date", str);
        Header header68 = r0;
        Header header69 = new Header(DownloadModel.ETAG, str);
        Header header70 = r0;
        Header header71 = new Header("expect", str);
        Header header72 = r0;
        Header header73 = new Header("expires", str);
        Header header74 = r0;
        Header header75 = new Header(Constants.MessagePayloadKeys.FROM, str);
        Header header76 = r0;
        Header header77 = new Header("host", str);
        Header header78 = r0;
        Header header79 = new Header("if-match", str);
        Header header80 = r0;
        Header header81 = new Header("if-modified-since", str);
        Header header82 = r0;
        Header header83 = new Header("if-none-match", str);
        Header header84 = r0;
        Header header85 = new Header("if-range", str);
        Header header86 = r0;
        Header header87 = new Header("if-unmodified-since", str);
        Header header88 = r0;
        Header header89 = new Header("last-modified", str);
        Header header90 = r0;
        Header header91 = new Header("link", str);
        Header header92 = r0;
        Header header93 = new Header(FirebaseAnalytics.Param.LOCATION, str);
        Header header94 = r0;
        Header header95 = new Header("max-forwards", str);
        Header header96 = r0;
        Header header97 = new Header("proxy-authenticate", str);
        Header header98 = r0;
        Header header99 = new Header("proxy-authorization", str);
        Header header100 = r0;
        Header header101 = new Header("range", str);
        Header header102 = r0;
        Header header103 = new Header("referer", str);
        Header header104 = r0;
        Header header105 = new Header(ToolBar.REFRESH, str);
        Header header106 = r0;
        Header header107 = new Header("retry-after", str);
        Header header108 = r0;
        Header header109 = new Header(jn.a, str);
        Header header110 = r0;
        Header header111 = new Header("set-cookie", str);
        Header header112 = r0;
        Header header113 = new Header("strict-transport-security", str);
        Header header114 = r0;
        Header header115 = new Header("transfer-encoding", str);
        Header header116 = r0;
        Header header117 = new Header("user-agent", str);
        Header header118 = r0;
        Header header119 = new Header("vary", str);
        Header header120 = r0;
        Header header121 = new Header("via", str);
        Header header122 = r0;
        Header header123 = new Header("www-authenticate", str);
        STATIC_HEADER_TABLE = new Header[]{header28, header3, header5, header7, header9, header11, header13, header15, header17, header19, header21, header23, header25, header27, header30, header32, header34, header36, header38, header40, header42, header44, header46, header48, header50, header52, header54, header56, header58, header60, header62, header64, header66, header68, header70, header72, header74, header76, header78, header80, header82, header84, header86, header88, header90, header92, header94, header96, header98, header100, header102, header104, header106, header108, header110, header112, header114, header116, header118, header120, header122};
        NAME_TO_FIRST_INDEX = hpack2.nameToFirstIndex();
    }

    private Hpack() {
    }

    private final Map<ByteString, Integer> nameToFirstIndex() {
        Header[] headerArr = STATIC_HEADER_TABLE;
        LinkedHashMap linkedHashMap = new LinkedHashMap(headerArr.length);
        int length = headerArr.length;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            Header[] headerArr2 = STATIC_HEADER_TABLE;
            if (!linkedHashMap.containsKey(headerArr2[i].name)) {
                linkedHashMap.put(headerArr2[i].name, Integer.valueOf(i));
            }
            i = i2;
        }
        Map<ByteString, Integer> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        C8255OooO0o0.OooOO0o(unmodifiableMap, "unmodifiableMap(result)");
        return unmodifiableMap;
    }

    @NotNull
    public final ByteString checkLowercase(@NotNull ByteString byteString) throws IOException {
        C8255OooO0o0.OooOOO0(byteString, "name");
        int size = byteString.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            byte b2 = byteString.getByte(i);
            if (65 > b2 || b2 > 90) {
                i = i2;
            } else {
                throw new IOException(C8255OooO0o0.OoooOoO(byteString.utf8(), "PROTOCOL_ERROR response malformed: mixed case name: "));
            }
        }
        return byteString;
    }

    @NotNull
    public final Map<ByteString, Integer> getNAME_TO_FIRST_INDEX() {
        return NAME_TO_FIRST_INDEX;
    }

    @NotNull
    public final Header[] getSTATIC_HEADER_TABLE() {
        return STATIC_HEADER_TABLE;
    }
}
