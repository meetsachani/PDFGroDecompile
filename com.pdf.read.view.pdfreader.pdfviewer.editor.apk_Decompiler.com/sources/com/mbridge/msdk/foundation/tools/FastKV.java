package com.mbridge.msdk.foundation.tools;

import com.google.firebase.sessions.settings.RemoteSettings;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class FastKV {
    static final int ASYNC_BLOCKING = 1;
    private static final String A_SUFFIX = ".kva";
    private static final int BASE_GC_BYTES_THRESHOLD = 4096;
    private static final int BASE_GC_KEYS_THRESHOLD = 80;
    private static final String BOTH_FILES_ERROR = "both files error";
    private static final String B_SUFFIX = ".kvb";
    private static final String C_SUFFIX = ".kvc";
    private static final int DATA_SIZE_LIMIT = 536870912;
    private static final int DATA_START = 12;
    private static final int DOUBLE_LIMIT;
    private static final byte[] EMPTY_ARRAY = new byte[0];
    static final String GC_FINISH = "gc finish";
    private static final int INTERNAL_LIMIT = 2048;
    private static final String MAP_FAILED = "map failed";
    static final int NON_BLOCKING = 0;
    private static final String OPEN_FILE_FAILED = "open file failed";
    private static final int PAGE_SIZE;
    private static final String PARSE_DATA_FAILED = "parse dara failed";
    static final int SYNC_BLOCKING = 2;
    private static final String TEMP_SUFFIX = ".tmp";
    static final String TRUNCATE_FINISH = "truncate finish";
    private static final int TRUNCATE_THRESHOLD;
    private static final int[] TYPE_SIZE = {0, 1, 4, 4, 8, 8};
    private MappedByteBuffer aBuffer;
    private FileChannel aChannel;
    private boolean autoCommit = true;
    private MappedByteBuffer bBuffer;
    private FileChannel bChannel;
    private long checksum;
    private final Map<String, h> data = new HashMap();
    private int dataEnd;
    private final Map<String, b> encoderMap;
    private final Executor executor = new c0();
    private z fastBuffer;
    private int invalidBytes;
    private final ArrayList<d> invalids = new ArrayList<>();
    private final c logger = a0.f5623b;
    private final String name;
    private final String path;
    private int removeStart;
    private boolean sizeChanged;
    private String tempExternalName;
    private int updateSize;
    private int updateStart;
    private int writingMode;

    public static class Builder {
        private static final Map<String, FastKV> INSTANCE_MAP = new ConcurrentHashMap();
        private b[] encoders;
        private final String name;
        private final String path;
        private int writingMode = 0;

        public Builder(String str, String str2) {
            if (str == null || str.isEmpty()) {
                throw new IllegalArgumentException("path is empty");
            } else if (str2 == null || str2.isEmpty()) {
                throw new IllegalArgumentException("name is empty");
            } else {
                this.path = !str.endsWith(RemoteSettings.FORWARD_SLASH_STRING) ? str.concat(RemoteSettings.FORWARD_SLASH_STRING) : str;
                this.name = str2;
            }
        }

        public Builder asyncBlocking() {
            this.writingMode = 1;
            return this;
        }

        public Builder blocking() {
            this.writingMode = 2;
            return this;
        }

        public FastKV build() {
            String str = this.path + this.name;
            Map<String, FastKV> map = INSTANCE_MAP;
            FastKV fastKV = map.get(str);
            if (fastKV == null) {
                synchronized (Builder.class) {
                    try {
                        fastKV = map.get(str);
                        if (fastKV == null) {
                            fastKV = new FastKV(this.path, this.name, this.encoders, this.writingMode);
                            map.put(str, fastKV);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return fastKV;
        }

        public Builder encoder(b[] bVarArr) {
            this.encoders = bVarArr;
            return this;
        }
    }

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            boolean unused = FastKV.this.writeToCFile();
        }
    }

    public interface b<T> {
        T a(byte[] bArr, int i, int i2);

        String a();

        byte[] a(T t);
    }

    public interface c {
        void a(String str, Exception exc);

        void a(String str, String str2);

        void b(String str, Exception exc);
    }

    public static class d implements Comparable<d> {
        int a;

        /* renamed from: b  reason: collision with root package name */
        int f5615b;

        public d(int i, int i2) {
            this.f5615b = i;
            this.a = i2;
        }

        /* renamed from: a */
        public int compareTo(d dVar) {
            return this.f5615b - dVar.f5615b;
        }
    }

    static {
        int a2 = a1.a();
        PAGE_SIZE = a2;
        int max = Math.max(a2 << 1, 16384);
        DOUBLE_LIMIT = max;
        TRUNCATE_THRESHOLD = max << 1;
    }

    public FastKV(String str, String str2, b[] bVarArr, int i) {
        this.path = str;
        this.name = str2;
        this.writingMode = i;
        HashMap hashMap = new HashMap();
        x0 x0Var = x0.a;
        hashMap.put(x0Var.a(), x0Var);
        if (bVarArr != null && bVarArr.length > 0) {
            for (b bVar : bVarArr) {
                String a2 = bVar.a();
                if (hashMap.containsKey(a2)) {
                    error(C0810OooO0o.OooO0o("duplicate encoder tag:", a2));
                } else {
                    hashMap.put(a2, bVar);
                }
            }
        }
        this.encoderMap = hashMap;
        loadData();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r0v4, types: [com.mbridge.msdk.foundation.tools.n] */
    /* JADX WARNING: type inference failed for: r0v5, types: [com.mbridge.msdk.foundation.tools.g] */
    /* JADX WARNING: type inference failed for: r0v6, types: [com.mbridge.msdk.foundation.tools.o] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void addObject(java.lang.String r7, java.lang.Object r8, byte[] r9, byte r10) {
        /*
            r6 = this;
            int r2 = r6.saveArray(r7, r9, r10)
            if (r2 == 0) goto L_0x0046
            java.lang.String r0 = r6.tempExternalName
            if (r0 == 0) goto L_0x000d
            r1 = 1
        L_0x000b:
            r5 = r1
            goto L_0x000f
        L_0x000d:
            r1 = 0
            goto L_0x000b
        L_0x000f:
            if (r5 == 0) goto L_0x0019
            r8 = 0
            r6.tempExternalName = r8
            r8 = 32
            r4 = r8
            r3 = r0
            goto L_0x001c
        L_0x0019:
            int r9 = r9.length
            r3 = r8
            r4 = r9
        L_0x001c:
            r8 = 6
            if (r10 != r8) goto L_0x002a
            com.mbridge.msdk.foundation.tools.o r8 = new com.mbridge.msdk.foundation.tools.o
            int r1 = r6.updateStart
            java.lang.String r3 = (java.lang.String) r3
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            goto L_0x003e
        L_0x002a:
            r8 = 7
            if (r10 != r8) goto L_0x0036
            com.mbridge.msdk.foundation.tools.g r8 = new com.mbridge.msdk.foundation.tools.g
            int r1 = r6.updateStart
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            goto L_0x003e
        L_0x0036:
            com.mbridge.msdk.foundation.tools.n r8 = new com.mbridge.msdk.foundation.tools.n
            int r1 = r6.updateStart
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5)
        L_0x003e:
            java.util.Map<java.lang.String, com.mbridge.msdk.foundation.tools.h> r9 = r6.data
            r9.put(r7, r8)
            r6.updateChange()
        L_0x0046:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.FastKV.addObject(java.lang.String, java.lang.Object, byte[], byte):void");
    }

    private void addOrUpdate(String str, Object obj, byte[] bArr, p pVar, byte b2) {
        if (pVar == null) {
            addObject(str, obj, bArr, b2);
        } else if (pVar.f5642b || pVar.e != bArr.length) {
            updateObject(str, obj, bArr, pVar);
        } else {
            updateBytes(pVar.a, bArr);
            pVar.d = obj;
        }
        checkIfCommit();
    }

    private int bytesThreshold() {
        int i = this.dataEnd;
        if (i <= 16384) {
            return 4096;
        }
        return i <= 65536 ? 8192 : 16384;
    }

    private void checkGC() {
        if (this.invalidBytes < (bytesThreshold() << 1)) {
            if (this.invalids.size() < (this.dataEnd < 16384 ? 80 : 160)) {
                return;
            }
        }
        gc(0);
    }

    private void checkIfCommit() {
        if (this.writingMode != 0 && this.autoCommit) {
            commitToCFile();
        }
    }

    private void checkKey(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("key is empty");
        }
    }

    private void checkKeySize(int i) {
        if (i > 255) {
            throw new IllegalArgumentException("key's length must less than 256");
        }
    }

    private void checkValueSize(int i, boolean z) {
        if (z) {
            if (i != 32) {
                throw new IllegalStateException("name size not match");
            }
        } else if (i < 0 || i >= 2048) {
            throw new IllegalStateException("value size out of bound");
        }
    }

    private void clearData() {
        this.dataEnd = 12;
        this.checksum = 0;
        clearInvalid();
        this.data.clear();
        z zVar = this.fastBuffer;
        if (zVar == null || zVar.a.length != PAGE_SIZE) {
            this.fastBuffer = new z(PAGE_SIZE);
            return;
        }
        zVar.b(0, 0);
        this.fastBuffer.a(4, 0);
    }

    private void clearInvalid() {
        this.invalidBytes = 0;
        this.invalids.clear();
    }

    private boolean commitToCFile() {
        int i = this.writingMode;
        if (i == 1) {
            this.executor.execute(new a());
        } else if (i == 2) {
            return writeToCFile();
        }
        return true;
    }

    private void copyBuffer(MappedByteBuffer mappedByteBuffer, MappedByteBuffer mappedByteBuffer2, int i) {
        if (mappedByteBuffer.capacity() != mappedByteBuffer2.capacity()) {
            try {
                MappedByteBuffer map = (mappedByteBuffer2 == this.bBuffer ? this.bChannel : this.aChannel).map(FileChannel.MapMode.READ_WRITE, 0, (long) mappedByteBuffer.capacity());
                map.order(ByteOrder.LITTLE_ENDIAN);
                if (mappedByteBuffer2 == this.bBuffer) {
                    this.bBuffer = map;
                } else {
                    this.aBuffer = map;
                }
                mappedByteBuffer2 = map;
            } catch (IOException e) {
                error((Exception) e);
                toBlockingMode();
                return;
            }
        }
        mappedByteBuffer.rewind();
        mappedByteBuffer2.rewind();
        mappedByteBuffer.limit(i);
        mappedByteBuffer2.put(mappedByteBuffer);
        mappedByteBuffer.limit(mappedByteBuffer.capacity());
    }

    private void countInvalid(int i, int i2) {
        this.invalidBytes = (i2 - i) + this.invalidBytes;
        this.invalids.add(new d(i, i2));
    }

    private void deleteCFiles() {
        try {
            String str = this.path;
            a1.a(new File(str, this.name + C_SUFFIX));
            String str2 = this.path;
            a1.a(new File(str2, this.name + TEMP_SUFFIX));
        } catch (Exception e) {
            error(e);
        }
    }

    private void ensureSize(int i) {
        int length = this.fastBuffer.a.length;
        int i2 = this.dataEnd + i;
        if (i2 >= length) {
            int i3 = this.invalidBytes;
            if (i3 <= i || i3 <= bytesThreshold()) {
                int newCapacity = getNewCapacity(length, i2);
                byte[] bArr = new byte[newCapacity];
                System.arraycopy(this.fastBuffer.a, 0, bArr, 0, this.dataEnd);
                this.fastBuffer.a = bArr;
                if (this.writingMode == 0) {
                    try {
                        FileChannel fileChannel = this.aChannel;
                        FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                        long j = (long) newCapacity;
                        MappedByteBuffer map = fileChannel.map(mapMode, 0, j);
                        this.aBuffer = map;
                        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                        map.order(byteOrder);
                        MappedByteBuffer map2 = this.bChannel.map(mapMode, 0, j);
                        this.bBuffer = map2;
                        map2.order(byteOrder);
                    } catch (IOException e) {
                        error(new Exception(MAP_FAILED, e));
                        this.fastBuffer.b(0, this.dataEnd - 12);
                        this.fastBuffer.a(4, this.checksum);
                        toBlockingMode();
                    }
                }
            } else {
                gc(i);
            }
        }
    }

    private void error(Exception exc) {
        c cVar = this.logger;
        if (cVar != null) {
            cVar.b(this.name, exc);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void fastPutString(java.lang.String r10, java.lang.String r11, com.mbridge.msdk.foundation.tools.o r12) {
        /*
            r9 = this;
            int r4 = com.mbridge.msdk.foundation.tools.z.b((java.lang.String) r11)
            r0 = 6
            if (r12 != 0) goto L_0x003a
            int r12 = com.mbridge.msdk.foundation.tools.z.b((java.lang.String) r10)
            r9.checkKeySize(r12)
            int r1 = r12 + 4
            int r2 = r1 + r4
            r9.updateSize = r2
            r9.preparePutBytes()
            com.mbridge.msdk.foundation.tools.z r2 = r9.fastBuffer
            r2.a((byte) r0)
            r9.putKey(r10, r12)
            r9.putStringValue(r11, r4)
            java.util.Map<java.lang.String, com.mbridge.msdk.foundation.tools.h> r12 = r9.data
            com.mbridge.msdk.foundation.tools.o r6 = new com.mbridge.msdk.foundation.tools.o
            int r2 = r9.updateStart
            int r3 = r2 + r1
            r5 = 0
            r0 = r6
            r1 = r2
            r2 = r3
            r3 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r12.put(r10, r6)
            r9.updateChange()
            goto L_0x00dc
        L_0x003a:
            int r10 = r12.a
            int r1 = r12.c
            int r1 = r10 - r1
            int r2 = r12.e
            r3 = 0
            r5 = 0
            if (r2 != r4) goto L_0x0071
            long r0 = r9.checksum
            com.mbridge.msdk.foundation.tools.z r6 = r9.fastBuffer
            long r6 = r6.a((int) r10, (int) r2)
            long r0 = r0 ^ r6
            r9.checksum = r0
            int r10 = r11.length()
            if (r4 != r10) goto L_0x0061
            com.mbridge.msdk.foundation.tools.z r10 = r9.fastBuffer
            byte[] r10 = r10.a
            int r0 = r12.a
            r11.getBytes(r3, r4, r10, r0)
            goto L_0x006a
        L_0x0061:
            com.mbridge.msdk.foundation.tools.z r10 = r9.fastBuffer
            int r0 = r12.a
            r10.f5652b = r0
            r10.c((java.lang.String) r11)
        L_0x006a:
            int r10 = r12.a
            r9.updateStart = r10
            r9.updateSize = r4
            goto L_0x00b5
        L_0x0071:
            int r10 = r1 + r4
            r9.updateSize = r10
            r9.preparePutBytes()
            com.mbridge.msdk.foundation.tools.z r10 = r9.fastBuffer
            r10.a((byte) r0)
            int r10 = r1 + -3
            com.mbridge.msdk.foundation.tools.z r2 = r9.fastBuffer
            byte[] r6 = r2.a
            int r7 = r12.c
            r8 = 1
            int r7 = r7 + r8
            int r2 = r2.f5652b
            java.lang.System.arraycopy(r6, r7, r6, r2, r10)
            com.mbridge.msdk.foundation.tools.z r2 = r9.fastBuffer
            int r6 = r2.f5652b
            int r6 = r6 + r10
            r2.f5652b = r6
            r9.putStringValue(r11, r4)
            int r10 = r12.c
            int r2 = r12.a
            int r6 = r12.e
            int r2 = r2 + r6
            r9.remove(r0, r10, r2)
            boolean r10 = r12.f5642b
            if (r10 == 0) goto L_0x00a9
            java.lang.Object r10 = r12.d
            r5 = r10
            java.lang.String r5 = (java.lang.String) r5
        L_0x00a9:
            r12.f5642b = r3
            int r10 = r9.updateStart
            r12.c = r10
            int r10 = r10 + r1
            r12.a = r10
            r12.e = r4
            r3 = r8
        L_0x00b5:
            r12.d = r11
            r9.updateChange()
            if (r3 == 0) goto L_0x00bf
            r9.checkGC()
        L_0x00bf:
            if (r5 == 0) goto L_0x00dc
            java.io.File r10 = new java.io.File
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = r9.path
            r11.append(r12)
            java.lang.String r12 = r9.name
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            r10.<init>(r11, r5)
            com.mbridge.msdk.foundation.tools.a1.a((java.io.File) r10)
        L_0x00dc:
            r9.checkIfCommit()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.FastKV.fastPutString(java.lang.String, java.lang.String, com.mbridge.msdk.foundation.tools.o):void");
    }

    private byte[] getArrayFromFile(g gVar) {
        try {
            byte[] c2 = a1.c(new File(this.path + this.name, (String) gVar.d));
            return c2 != null ? c2 : EMPTY_ARRAY;
        } catch (Exception e) {
            error(e);
            return EMPTY_ARRAY;
        }
    }

    private int getNewCapacity(int i, int i2) {
        if (i2 <= DATA_SIZE_LIMIT) {
            int i3 = PAGE_SIZE;
            if (i2 <= i3) {
                return i3;
            }
            while (i < i2) {
                int i4 = DOUBLE_LIMIT;
                i = i <= i4 ? i << 1 : i + i4;
            }
            return i;
        }
        throw new IllegalStateException("data size out of limit");
    }

    private Object getObjectFromFile(n nVar) {
        try {
            byte[] c2 = a1.c(new File(this.path + this.name, (String) nVar.d));
            if (c2 != null) {
                byte b2 = c2[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                String str = new String(c2, 1, b2, StandardCharsets.UTF_8);
                b bVar = this.encoderMap.get(str);
                if (bVar != null) {
                    int i = b2 + 1;
                    return bVar.a(c2, i, c2.length - i);
                }
                warning(new Exception("No encoder for tag:".concat(str)));
                return null;
            }
            warning(new Exception("Read object data failed"));
            return null;
        } catch (Exception e) {
            error(e);
            return null;
        }
    }

    private String getStringFromFile(o oVar) {
        try {
            byte[] c2 = a1.c(new File(this.path + this.name, (String) oVar.d));
            if (c2 != null) {
                return c2.length == 0 ? "" : new String(c2, StandardCharsets.UTF_8);
            }
        } catch (Exception e) {
            error(e);
        }
        return "";
    }

    private void info(String str) {
        c cVar = this.logger;
        if (cVar != null) {
            cVar.a(this.name, str);
        }
    }

    private boolean isABFileEqual() {
        z zVar = new z(this.dataEnd);
        this.bBuffer.rewind();
        this.bBuffer.get(zVar.a, 0, this.dataEnd);
        byte[] bArr = this.fastBuffer.a;
        byte[] bArr2 = zVar.a;
        for (int i = 0; i < this.dataEnd; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    private synchronized void loadData() {
        try {
            long nanoTime = System.nanoTime();
            if (!loadFromCFile() && this.writingMode == 0) {
                loadFromABFile();
            }
            if (this.fastBuffer == null) {
                this.fastBuffer = new z(PAGE_SIZE);
            }
            if (this.logger != null) {
                info("loading finish, data len:" + this.dataEnd + ", get keys:" + this.data.size() + ", use time:" + ((System.nanoTime() - nanoTime) / 1000000) + " ms");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void loadFromABFile() {
        FastKV fastKV = this;
        File file = new File(fastKV.path, C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), fastKV.name, A_SUFFIX));
        File file2 = new File(fastKV.path, C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), fastKV.name, B_SUFFIX));
        try {
            if (a1.d(file)) {
                if (a1.d(file2)) {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                    long length = randomAccessFile.length();
                    long length2 = randomAccessFile2.length();
                    fastKV.aChannel = randomAccessFile.getChannel();
                    fastKV.bChannel = randomAccessFile2.getChannel();
                    try {
                        FileChannel fileChannel = fastKV.aChannel;
                        FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                        int i = (length > 0 ? 1 : (length == 0 ? 0 : -1));
                        MappedByteBuffer map = fileChannel.map(mapMode, 0, i > 0 ? length : (long) PAGE_SIZE);
                        fastKV.aBuffer = map;
                        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                        map.order(byteOrder);
                        int i2 = (length2 > 0 ? 1 : (length2 == 0 ? 0 : -1));
                        MappedByteBuffer map2 = fastKV.bChannel.map(mapMode, 0, i2 > 0 ? length2 : (long) PAGE_SIZE);
                        fastKV.bBuffer = map2;
                        map2.order(byteOrder);
                        fastKV.fastBuffer = new z(fastKV.aBuffer.capacity());
                        if (i == 0 && i2 == 0) {
                            fastKV.dataEnd = 12;
                            return;
                        }
                        int i3 = fastKV.aBuffer.getInt();
                        long j = fastKV.aBuffer.getLong();
                        int i4 = fastKV.bBuffer.getInt();
                        long j2 = fastKV.bBuffer.getLong();
                        if (i3 >= 0) {
                            if (((long) i3) <= length - 12) {
                                fastKV = this;
                                fastKV.dataEnd = i3 + 12;
                                fastKV.aBuffer.rewind();
                                fastKV.aBuffer.get(fastKV.fastBuffer.a, 0, fastKV.dataEnd);
                                if (j == fastKV.fastBuffer.a(12, i3) && parseData() == 0) {
                                    fastKV.checksum = j;
                                    if (length != length2 || !isABFileEqual()) {
                                        fastKV.warning(new Exception("B file error"));
                                        fastKV.copyBuffer(fastKV.aBuffer, fastKV.bBuffer, fastKV.dataEnd);
                                        return;
                                    }
                                    return;
                                }
                            } else {
                                fastKV = this;
                            }
                        }
                        if (i4 >= 0 && ((long) i4) <= length2 - 12) {
                            fastKV.data.clear();
                            clearInvalid();
                            fastKV.dataEnd = i4 + 12;
                            if (fastKV.fastBuffer.a.length != fastKV.bBuffer.capacity()) {
                                fastKV.fastBuffer = new z(fastKV.bBuffer.capacity());
                            }
                            fastKV.bBuffer.rewind();
                            fastKV.bBuffer.get(fastKV.fastBuffer.a, 0, fastKV.dataEnd);
                            if (j2 == fastKV.fastBuffer.a(12, i4) && parseData() == 0) {
                                fastKV.warning(new Exception("A file error"));
                                fastKV.copyBuffer(fastKV.bBuffer, fastKV.aBuffer, fastKV.dataEnd);
                                fastKV.checksum = j2;
                                return;
                            }
                        }
                        fastKV.error(BOTH_FILES_ERROR);
                        resetData();
                        return;
                    } catch (IOException e) {
                        fastKV.error((Exception) e);
                        toBlockingMode();
                        fastKV.tryBlockingIO(file, file2);
                        return;
                    }
                }
            }
            fastKV.error(new Exception(OPEN_FILE_FAILED));
            toBlockingMode();
        } catch (Exception e2) {
            fastKV.error(e2);
            clearData();
            toBlockingMode();
        }
    }

    private boolean loadFromCFile() {
        File file = new File(this.path, C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.name, C_SUFFIX));
        File file2 = new File(this.path, C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.name, TEMP_SUFFIX));
        boolean z = false;
        try {
            if (!file.exists()) {
                file = file2.exists() ? file2 : null;
            }
            if (file != null) {
                if (!loadWithBlockingIO(file)) {
                    clearData();
                    deleteCFiles();
                    return false;
                } else if (this.writingMode != 0) {
                    return false;
                } else {
                    if (writeToABFile(this.fastBuffer)) {
                        info("recover from c file");
                        try {
                            deleteCFiles();
                            return true;
                        } catch (Exception e) {
                            e = e;
                            z = true;
                            error(e);
                            return z;
                        }
                    } else {
                        this.writingMode = 1;
                        return false;
                    }
                }
            } else if (this.writingMode == 0) {
                return false;
            } else {
                File file3 = new File(this.path, this.name + A_SUFFIX);
                File file4 = new File(this.path, this.name + B_SUFFIX);
                if (!file3.exists() || !file4.exists()) {
                    return false;
                }
                tryBlockingIO(file3, file4);
                return false;
            }
        } catch (Exception e2) {
            e = e2;
            error(e);
            return z;
        }
    }

    private boolean loadWithBlockingIO(File file) throws IOException {
        long length = file.length();
        if (length != 0 && length <= 536870912) {
            int i = (int) length;
            int newCapacity = getNewCapacity(PAGE_SIZE, i);
            z zVar = this.fastBuffer;
            if (zVar == null || zVar.a.length != newCapacity) {
                zVar = new z(new byte[newCapacity]);
                this.fastBuffer = zVar;
            } else {
                zVar.f5652b = 0;
            }
            a1.a(file, zVar.a, i);
            int d2 = zVar.d();
            long e = zVar.e();
            this.dataEnd = d2 + 12;
            if (d2 >= 0 && d2 <= i - 12 && e == zVar.a(12, d2) && parseData() == 0) {
                this.checksum = e;
                return true;
            }
        }
        return false;
    }

    private void mergeInvalids() {
        int size = this.invalids.size() - 1;
        d dVar = this.invalids.get(size);
        while (size > 0) {
            int i = size - 1;
            d dVar2 = this.invalids.get(i);
            if (dVar.f5615b == dVar2.a) {
                dVar2.a = dVar.a;
                this.invalids.remove(size);
            }
            dVar = dVar2;
            size = i;
        }
    }

    private int parseData() {
        z zVar = this.fastBuffer;
        zVar.f5652b = 12;
        while (true) {
            try {
                int i = zVar.f5652b;
                int i2 = this.dataEnd;
                boolean z = false;
                if (i < i2) {
                    byte a2 = zVar.a();
                    byte b2 = (byte) (a2 & 63);
                    boolean z2 = true;
                    if (b2 >= 1 && b2 <= 8) {
                        byte a3 = zVar.a() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                        if (a2 < 0) {
                            zVar.f5652b += a3;
                            int f = b2 <= 5 ? TYPE_SIZE[b2] : zVar.f() & 65535;
                            z zVar2 = this.fastBuffer;
                            int i3 = zVar2.f5652b + f;
                            zVar2.f5652b = i3;
                            countInvalid(i, i3);
                        } else {
                            String e = zVar.e(a3);
                            int i4 = zVar.f5652b;
                            if (b2 > 5) {
                                short f2 = 65535 & zVar.f();
                                if ((a2 & 64) == 0) {
                                    z2 = false;
                                }
                                checkValueSize(f2, z2);
                                if (b2 == 6) {
                                    this.data.put(e, new o(i, i4 + 2, zVar.e(f2), f2, z2));
                                } else if (b2 == 7) {
                                    this.data.put(e, new g(i, i4 + 2, z2 ? zVar.e(f2) : zVar.b((int) f2), f2, z2));
                                } else if (z2) {
                                    this.data.put(e, new n(i, i4 + 2, zVar.e(f2), f2, true));
                                } else {
                                    byte a4 = zVar.a() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                                    String e2 = zVar.e(a4);
                                    b bVar = this.encoderMap.get(e2);
                                    int i5 = f2 - (a4 + 1);
                                    if (i5 >= 0) {
                                        if (bVar != null) {
                                            try {
                                                Object a5 = bVar.a(zVar.a, zVar.f5652b, i5);
                                                if (a5 != null) {
                                                    this.data.put(e, new n(i, i4 + 2, a5, f2, false));
                                                }
                                            } catch (Exception e3) {
                                                error(e3);
                                            }
                                        } else {
                                            error("object with tag: " + e2 + " without encoder");
                                        }
                                        zVar.f5652b += i5;
                                    } else {
                                        throw new Exception(PARSE_DATA_FAILED);
                                    }
                                }
                            } else if (b2 == 1) {
                                Map<String, h> map = this.data;
                                if (zVar.a() == 1) {
                                    z = true;
                                }
                                map.put(e, new i(i4, z));
                            } else if (b2 == 2) {
                                this.data.put(e, new l(i4, zVar.d()));
                            } else if (b2 == 3) {
                                this.data.put(e, new k(i4, zVar.c()));
                            } else if (b2 != 4) {
                                this.data.put(e, new j(i4, zVar.b()));
                            } else {
                                this.data.put(e, new m(i4, zVar.e()));
                            }
                        }
                    }
                } else if (i == i2) {
                    return 0;
                } else {
                    warning(new Exception(PARSE_DATA_FAILED));
                    return -1;
                }
            } catch (Exception e4) {
                warning(e4);
                return -1;
            }
        }
        throw new Exception(PARSE_DATA_FAILED);
    }

    private void preparePutBytes() {
        ensureSize(this.updateSize);
        int i = this.dataEnd;
        this.updateStart = i;
        this.dataEnd = this.updateSize + i;
        this.fastBuffer.f5652b = i;
        this.sizeChanged = true;
    }

    private void putKey(String str, int i) {
        this.fastBuffer.a((byte) i);
        if (i == str.length()) {
            z zVar = this.fastBuffer;
            str.getBytes(0, i, zVar.a, zVar.f5652b);
            this.fastBuffer.f5652b += i;
            return;
        }
        this.fastBuffer.c(str);
    }

    private void putStringValue(String str, int i) {
        this.fastBuffer.a((short) i);
        if (i == str.length()) {
            z zVar = this.fastBuffer;
            str.getBytes(0, i, zVar.a, zVar.f5652b);
            return;
        }
        this.fastBuffer.c(str);
    }

    private void resetBuffer(MappedByteBuffer mappedByteBuffer) throws IOException {
        int capacity = mappedByteBuffer.capacity();
        int i = PAGE_SIZE;
        if (capacity != i) {
            FileChannel fileChannel = mappedByteBuffer == this.aBuffer ? this.aChannel : this.bChannel;
            long j = (long) i;
            fileChannel.truncate(j);
            MappedByteBuffer map = fileChannel.map(FileChannel.MapMode.READ_WRITE, 0, j);
            map.order(ByteOrder.LITTLE_ENDIAN);
            if (mappedByteBuffer == this.aBuffer) {
                this.aBuffer = map;
            } else {
                this.bBuffer = map;
            }
            mappedByteBuffer = map;
        }
        mappedByteBuffer.putInt(0, 0);
        mappedByteBuffer.putLong(4, 0);
    }

    private void resetData() {
        if (this.writingMode == 0) {
            try {
                resetBuffer(this.aBuffer);
                resetBuffer(this.bBuffer);
            } catch (IOException unused) {
                toBlockingMode();
            }
        }
        clearData();
        a1.a(new File(this.path + this.name));
    }

    private int saveArray(String str, byte[] bArr, byte b2) {
        this.tempExternalName = null;
        if (bArr.length < 2048) {
            return wrapArray(str, bArr, b2);
        }
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("large value, key: ", str, ", size: ");
        OooOOO0.append(bArr.length);
        info(OooOOO0.toString());
        String b3 = a1.b();
        if (a1.a(new File(this.path + this.name, b3), bArr)) {
            this.tempExternalName = b3;
            byte[] bArr2 = new byte[32];
            b3.getBytes(0, 32, bArr2, 0);
            return wrapArray(str, bArr2, (byte) (b2 | 64));
        }
        error("save large value failed");
        return 0;
    }

    private long shiftCheckSum(long j, int i) {
        int i2 = (i & 7) << 3;
        return (j >>> (64 - i2)) | (j << i2);
    }

    private void syncABBuffer(MappedByteBuffer mappedByteBuffer) {
        if (this.sizeChanged && mappedByteBuffer != this.aBuffer) {
            mappedByteBuffer.putInt(0, this.dataEnd - 12);
        }
        mappedByteBuffer.putLong(4, this.checksum);
        int i = this.removeStart;
        if (i != 0) {
            mappedByteBuffer.put(i, this.fastBuffer.a[i]);
        }
        if (this.updateSize != 0) {
            mappedByteBuffer.position(this.updateStart);
            mappedByteBuffer.put(this.fastBuffer.a, this.updateStart, this.updateSize);
        }
    }

    private void toBlockingMode() {
        this.writingMode = 1;
        a1.a((Closeable) this.aChannel);
        a1.a((Closeable) this.bChannel);
        this.aChannel = null;
        this.bChannel = null;
        this.aBuffer = null;
        this.bBuffer = null;
    }

    private void truncate(int i) {
        int i2 = PAGE_SIZE;
        int newCapacity = getNewCapacity(i2, i + i2);
        byte[] bArr = this.fastBuffer.a;
        if (newCapacity < bArr.length) {
            byte[] bArr2 = new byte[newCapacity];
            System.arraycopy(bArr, 0, bArr2, 0, this.dataEnd);
            this.fastBuffer.a = bArr2;
            if (this.writingMode == 0) {
                try {
                    long j = (long) newCapacity;
                    this.aChannel.truncate(j);
                    FileChannel fileChannel = this.aChannel;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    MappedByteBuffer map = fileChannel.map(mapMode, 0, j);
                    this.aBuffer = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    this.bChannel.truncate(j);
                    MappedByteBuffer map2 = this.bChannel.map(mapMode, 0, j);
                    this.bBuffer = map2;
                    map2.order(byteOrder);
                } catch (IOException e) {
                    error(new Exception(MAP_FAILED, e));
                    toBlockingMode();
                }
            }
            info(TRUNCATE_FINISH);
        }
    }

    private void tryBlockingIO(File file, File file2) {
        try {
            if (loadWithBlockingIO(file)) {
                return;
            }
        } catch (IOException e) {
            warning(e);
        }
        clearData();
        try {
            if (loadWithBlockingIO(file2)) {
                return;
            }
        } catch (IOException e2) {
            warning(e2);
        }
        clearData();
    }

    private void updateBoolean(byte b2, int i) {
        long shiftCheckSum = this.checksum ^ shiftCheckSum(1, i);
        this.checksum = shiftCheckSum;
        if (this.writingMode == 0) {
            this.aBuffer.putLong(4, shiftCheckSum);
            this.aBuffer.put(i, b2);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.put(i, b2);
        } else {
            this.fastBuffer.a(4, shiftCheckSum);
        }
        this.fastBuffer.a[i] = b2;
    }

    private void updateBytes(int i, byte[] bArr) {
        int length = bArr.length;
        this.checksum ^= this.fastBuffer.a(i, length);
        z zVar = this.fastBuffer;
        zVar.f5652b = i;
        zVar.a(bArr);
        long a2 = this.checksum ^ this.fastBuffer.a(i, length);
        this.checksum = a2;
        if (this.writingMode == 0) {
            this.aBuffer.putInt(0, -1);
            this.aBuffer.putLong(4, this.checksum);
            this.aBuffer.position(i);
            this.aBuffer.put(bArr);
            this.aBuffer.putInt(0, this.dataEnd - 12);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.position(i);
            this.bBuffer.put(bArr);
            return;
        }
        this.fastBuffer.a(4, a2);
    }

    private void updateChange() {
        this.checksum ^= this.fastBuffer.a(this.updateStart, this.updateSize);
        if (this.writingMode == 0) {
            this.aBuffer.putInt(0, -1);
            syncABBuffer(this.aBuffer);
            this.aBuffer.putInt(0, this.dataEnd - 12);
            syncABBuffer(this.bBuffer);
        } else {
            if (this.sizeChanged) {
                this.fastBuffer.b(0, this.dataEnd - 12);
            }
            this.fastBuffer.a(4, this.checksum);
        }
        this.sizeChanged = false;
        this.removeStart = 0;
        this.updateSize = 0;
    }

    private void updateInt32(int i, long j, int i2) {
        long shiftCheckSum = shiftCheckSum(j, i2) ^ this.checksum;
        this.checksum = shiftCheckSum;
        if (this.writingMode == 0) {
            this.aBuffer.putLong(4, shiftCheckSum);
            this.aBuffer.putInt(i2, i);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.putInt(i2, i);
        } else {
            this.fastBuffer.a(4, shiftCheckSum);
        }
        this.fastBuffer.b(i2, i);
    }

    private void updateInt64(long j, long j2, int i) {
        long shiftCheckSum = shiftCheckSum(j2, i) ^ this.checksum;
        this.checksum = shiftCheckSum;
        if (this.writingMode == 0) {
            this.aBuffer.putLong(4, shiftCheckSum);
            this.aBuffer.putLong(i, j);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.putLong(i, j);
        } else {
            this.fastBuffer.a(4, shiftCheckSum);
        }
        this.fastBuffer.a(i, j);
    }

    private void updateObject(String str, Object obj, byte[] bArr, p pVar) {
        int saveArray = saveArray(str, bArr, pVar.a());
        if (saveArray != 0) {
            String str2 = pVar.f5642b ? (String) pVar.d : null;
            remove(pVar.a(), pVar.c, pVar.a + pVar.e);
            String str3 = this.tempExternalName;
            boolean z = str3 != null;
            pVar.c = this.updateStart;
            pVar.a = saveArray;
            pVar.f5642b = z;
            if (z) {
                pVar.d = str3;
                pVar.e = 32;
                this.tempExternalName = null;
            } else {
                pVar.d = obj;
                pVar.e = bArr.length;
            }
            updateChange();
            checkGC();
            if (str2 != null) {
                a1.a(new File(this.path + this.name, str2));
            }
        }
    }

    private void updateOffset(int i, int[] iArr) {
        for (h next : this.data.values()) {
            int i2 = next.a;
            if (i2 > i) {
                int i3 = iArr[(a1.a(iArr, i2) << 1) + 1];
                next.a -= i3;
                if (next.a() >= 6) {
                    ((p) next).c -= i3;
                }
            }
        }
    }

    private void warning(Exception exc) {
        c cVar = this.logger;
        if (cVar != null) {
            cVar.a(this.name, exc);
        }
    }

    private int wrapArray(String str, byte[] bArr, byte b2) {
        wrapHeader(str, b2, bArr.length + 2);
        this.fastBuffer.a((short) bArr.length);
        z zVar = this.fastBuffer;
        int i = zVar.f5652b;
        zVar.a(bArr);
        return i;
    }

    private void wrapHeader(String str, byte b2) {
        wrapHeader(str, b2, TYPE_SIZE[b2]);
    }

    private boolean writeToABFile(z zVar) {
        int length = zVar.a.length;
        File file = new File(this.path, C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.name, A_SUFFIX));
        File file2 = new File(this.path, C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.name, B_SUFFIX));
        try {
            if (!a1.d(file) || !a1.d(file2)) {
                throw new Exception(OPEN_FILE_FAILED);
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
            long j = (long) length;
            randomAccessFile.setLength(j);
            randomAccessFile2.setLength(j);
            this.aChannel = randomAccessFile.getChannel();
            this.bChannel = randomAccessFile2.getChannel();
            FileChannel fileChannel = this.aChannel;
            FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
            MappedByteBuffer map = fileChannel.map(mapMode, 0, j);
            this.aBuffer = map;
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            map.order(byteOrder);
            MappedByteBuffer map2 = this.bChannel.map(mapMode, 0, j);
            this.bBuffer = map2;
            map2.order(byteOrder);
            this.aBuffer.put(zVar.a, 0, this.dataEnd);
            this.bBuffer.put(zVar.a, 0, this.dataEnd);
            return true;
        } catch (Exception e) {
            error(e);
            return false;
        }
    }

    /* access modifiers changed from: private */
    public synchronized boolean writeToCFile() {
        try {
            String str = this.path;
            File file = new File(str, this.name + TEMP_SUFFIX);
            if (a1.d(file)) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.setLength((long) this.dataEnd);
                randomAccessFile.write(this.fastBuffer.a, 0, this.dataEnd);
                randomAccessFile.close();
                String str2 = this.path;
                File file2 = new File(str2, this.name + C_SUFFIX);
                if (file2.exists()) {
                    if (file2.delete()) {
                    }
                }
                if (file.renameTo(file2)) {
                    return true;
                }
                warning(new Exception("rename failed"));
            }
        } catch (Exception e) {
            error(e);
        } catch (Throwable th) {
            throw th;
        }
        return false;
    }

    public synchronized void clear() {
        resetData();
        if (this.writingMode != 0) {
            deleteCFiles();
        }
    }

    public synchronized boolean commit() {
        this.autoCommit = true;
        return commitToCFile();
    }

    public synchronized boolean contains(String str) {
        return this.data.containsKey(str);
    }

    public synchronized void disableAutoCommit() {
        this.autoCommit = false;
    }

    public synchronized void force() {
        if (this.writingMode == 0) {
            this.aBuffer.force();
            this.bBuffer.force();
        }
    }

    public void gc(int i) {
        Collections.sort(this.invalids);
        mergeInvalids();
        d dVar = this.invalids.get(0);
        int i2 = dVar.f5615b;
        int i3 = this.dataEnd;
        int i4 = i3 - this.invalidBytes;
        int i5 = i4 - 12;
        int i6 = i4 - i2;
        int i7 = i3 - i2;
        boolean z = i5 < i7 + i6;
        if (!z) {
            this.checksum ^= this.fastBuffer.a(i2, i7);
        }
        int size = this.invalids.size();
        int i8 = size - 1;
        int i9 = this.dataEnd - this.invalids.get(i8).a;
        int[] iArr = new int[((i9 > 0 ? size : i8) << 1)];
        int i10 = dVar.f5615b;
        int i11 = dVar.a;
        for (int i12 = 1; i12 < size; i12++) {
            d dVar2 = this.invalids.get(i12);
            int i13 = dVar2.f5615b - i11;
            byte[] bArr = this.fastBuffer.a;
            System.arraycopy(bArr, i11, bArr, i10, i13);
            int i14 = (i12 - 1) << 1;
            iArr[i14] = i11;
            iArr[i14 + 1] = i11 - i10;
            i10 += i13;
            i11 = dVar2.a;
        }
        if (i9 > 0) {
            byte[] bArr2 = this.fastBuffer.a;
            System.arraycopy(bArr2, i11, bArr2, i10, i9);
            int i15 = i8 << 1;
            iArr[i15] = i11;
            iArr[i15 + 1] = i11 - i10;
        }
        clearInvalid();
        if (z) {
            this.checksum = this.fastBuffer.a(12, i5);
        } else {
            this.checksum ^= this.fastBuffer.a(i2, i6);
        }
        this.dataEnd = i4;
        if (this.writingMode == 0) {
            this.aBuffer.putInt(0, -1);
            this.aBuffer.putLong(4, this.checksum);
            this.aBuffer.position(i2);
            this.aBuffer.put(this.fastBuffer.a, i2, i6);
            this.aBuffer.putInt(0, i5);
            this.bBuffer.putInt(0, i5);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.position(i2);
            this.bBuffer.put(this.fastBuffer.a, i2, i6);
        } else {
            this.fastBuffer.b(0, i5);
            this.fastBuffer.a(4, this.checksum);
        }
        updateOffset(i2, iArr);
        int i16 = i4 + i;
        if (this.fastBuffer.a.length - i16 > TRUNCATE_THRESHOLD) {
            truncate(i16);
        }
        info(GC_FINISH);
    }

    public synchronized Map<String, Object> getAll() {
        Object obj;
        int size = this.data.size();
        if (size == 0) {
            return new HashMap();
        }
        HashMap hashMap = new HashMap(((size * 4) / 3) + 1);
        for (Map.Entry next : this.data.entrySet()) {
            String str = (String) next.getKey();
            h hVar = (h) next.getValue();
            switch (hVar.a()) {
                case 1:
                    obj = Boolean.valueOf(((i) hVar).f5634b);
                    break;
                case 2:
                    obj = Integer.valueOf(((l) hVar).f5638b);
                    break;
                case 3:
                    obj = Float.valueOf(((k) hVar).f5637b);
                    break;
                case 4:
                    obj = Long.valueOf(((m) hVar).f5640b);
                    break;
                case 5:
                    obj = Double.valueOf(((j) hVar).f5636b);
                    break;
                case 6:
                    o oVar = (o) hVar;
                    if (!oVar.f5642b) {
                        obj = oVar.d;
                        break;
                    } else {
                        obj = getStringFromFile(oVar);
                        break;
                    }
                case 7:
                    g gVar = (g) hVar;
                    if (!gVar.f5642b) {
                        obj = gVar.d;
                        break;
                    } else {
                        obj = getArrayFromFile(gVar);
                        break;
                    }
                case 8:
                    n nVar = (n) hVar;
                    if (!nVar.f5642b) {
                        obj = nVar.d;
                        break;
                    } else {
                        obj = getObjectFromFile(nVar);
                        break;
                    }
                default:
                    obj = null;
                    break;
            }
            hashMap.put(str, obj);
        }
        return hashMap;
    }

    public byte[] getArray(String str) {
        return getArray(str, EMPTY_ARRAY);
    }

    public synchronized boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    public double getDouble(String str) {
        return getDouble(str, 0.0d);
    }

    public float getFloat(String str) {
        return getFloat(str, 0.0f);
    }

    public int getInt(String str) {
        return getInt(str, 0);
    }

    public synchronized long getLong(String str) {
        long j;
        m mVar = (m) this.data.get(str);
        if (mVar == null) {
            j = 0;
        } else {
            j = mVar.f5640b;
        }
        return j;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0019, code lost:
        return r2.f5642b ? getObjectFromFile(r2) : r2.d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized <T> T getObject(java.lang.String r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            java.util.Map<java.lang.String, com.mbridge.msdk.foundation.tools.h> r0 = r1.data     // Catch:{ all -> 0x0014 }
            java.lang.Object r2 = r0.get(r2)     // Catch:{ all -> 0x0014 }
            com.mbridge.msdk.foundation.tools.n r2 = (com.mbridge.msdk.foundation.tools.n) r2     // Catch:{ all -> 0x0014 }
            if (r2 == 0) goto L_0x001a
            boolean r0 = r2.f5642b     // Catch:{ all -> 0x0014 }
            if (r0 == 0) goto L_0x0016
            java.lang.Object r2 = r1.getObjectFromFile(r2)     // Catch:{ all -> 0x0014 }
            goto L_0x0018
        L_0x0014:
            r2 = move-exception
            goto L_0x001d
        L_0x0016:
            java.lang.Object r2 = r2.d     // Catch:{ all -> 0x0014 }
        L_0x0018:
            monitor-exit(r1)
            return r2
        L_0x001a:
            monitor-exit(r1)
            r2 = 0
            return r2
        L_0x001d:
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.FastKV.getObject(java.lang.String):java.lang.Object");
    }

    public String getString(String str) {
        return getString(str, "");
    }

    public synchronized Set<String> getStringSet(String str) {
        return (Set) getObject(str);
    }

    public void putAll(Map<String, Object> map) {
        putAll(map, (Map<Class, b>) null);
    }

    public synchronized void putArray(String str, byte[] bArr) {
        try {
            checkKey(str);
            if (bArr == null) {
                remove(str);
            } else {
                addOrUpdate(str, bArr, bArr, (g) this.data.get(str), (byte) 7);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putBoolean(String str, boolean z) {
        try {
            checkKey(str);
            i iVar = (i) this.data.get(str);
            if (iVar == null) {
                wrapHeader(str, (byte) 1);
                z zVar = this.fastBuffer;
                int i = zVar.f5652b;
                zVar.a(z ? (byte) 1 : 0);
                updateChange();
                this.data.put(str, new i(i, z));
                checkIfCommit();
            } else if (iVar.f5634b != z) {
                iVar.f5634b = z;
                updateBoolean(z ? (byte) 1 : 0, iVar.a);
                checkIfCommit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putDouble(String str, double d2) {
        try {
            checkKey(str);
            j jVar = (j) this.data.get(str);
            if (jVar == null) {
                wrapHeader(str, (byte) 5);
                z zVar = this.fastBuffer;
                int i = zVar.f5652b;
                zVar.a(Double.doubleToRawLongBits(d2));
                updateChange();
                this.data.put(str, new j(i, d2));
                checkIfCommit();
            } else if (jVar.f5636b != d2) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(d2);
                jVar.f5636b = d2;
                updateInt64(doubleToRawLongBits, Double.doubleToRawLongBits(jVar.f5636b) ^ doubleToRawLongBits, jVar.a);
                checkIfCommit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putFloat(String str, float f) {
        try {
            checkKey(str);
            k kVar = (k) this.data.get(str);
            if (kVar == null) {
                wrapHeader(str, (byte) 3);
                z zVar = this.fastBuffer;
                int i = zVar.f5652b;
                zVar.g(Float.floatToRawIntBits(f));
                updateChange();
                this.data.put(str, new k(i, f));
                checkIfCommit();
            } else if (kVar.f5637b != f) {
                int floatToRawIntBits = Float.floatToRawIntBits(f);
                kVar.f5637b = f;
                updateInt32(floatToRawIntBits, ((long) (Float.floatToRawIntBits(kVar.f5637b) ^ floatToRawIntBits)) & 4294967295L, kVar.a);
                checkIfCommit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putInt(String str, int i) {
        try {
            checkKey(str);
            l lVar = (l) this.data.get(str);
            if (lVar == null) {
                wrapHeader(str, (byte) 2);
                z zVar = this.fastBuffer;
                int i2 = zVar.f5652b;
                zVar.g(i);
                updateChange();
                this.data.put(str, new l(i2, i));
                checkIfCommit();
            } else {
                int i3 = lVar.f5638b;
                if (i3 != i) {
                    lVar.f5638b = i;
                    updateInt32(i, ((long) (i3 ^ i)) & 4294967295L, lVar.a);
                    checkIfCommit();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putLong(String str, long j) {
        try {
            checkKey(str);
            m mVar = (m) this.data.get(str);
            if (mVar == null) {
                wrapHeader(str, (byte) 4);
                z zVar = this.fastBuffer;
                int i = zVar.f5652b;
                zVar.a(j);
                updateChange();
                this.data.put(str, new m(i, j));
                checkIfCommit();
            } else {
                long j2 = mVar.f5640b;
                if (j2 != j) {
                    mVar.f5640b = j;
                    updateInt64(j, j ^ j2, mVar.a);
                    checkIfCommit();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized <T> void putObject(String str, T t, b<T> bVar) {
        byte[] bArr;
        checkKey(str);
        if (bVar != null) {
            String a2 = bVar.a();
            if (a2 == null || a2.isEmpty() || a2.length() > 50) {
                throw new IllegalArgumentException("Invalid encoder tag:" + a2);
            } else if (!this.encoderMap.containsKey(a2)) {
                throw new IllegalArgumentException("Encoder hasn't been registered");
            } else if (t == null) {
                remove(str);
            } else {
                try {
                    bArr = bVar.a(t);
                } catch (Exception e) {
                    error(e);
                    bArr = null;
                }
                if (bArr == null) {
                    remove(str);
                    return;
                }
                int b2 = z.b(a2);
                z zVar = new z(b2 + 1 + bArr.length);
                zVar.a((byte) b2);
                zVar.c(a2);
                zVar.a(bArr);
                addOrUpdate(str, t, zVar.a, (n) this.data.get(str), (byte) 8);
            }
        } else {
            throw new IllegalArgumentException("Encoder is null");
        }
    }

    public synchronized void putString(String str, String str2) {
        try {
            checkKey(str);
            if (str2 == null) {
                remove(str);
            } else {
                o oVar = (o) this.data.get(str);
                if (str2.length() * 3 < 2048) {
                    fastPutString(str, str2, oVar);
                } else {
                    addOrUpdate(str, str2, str2.isEmpty() ? EMPTY_ARRAY : str2.getBytes(StandardCharsets.UTF_8), oVar, (byte) 6);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putStringSet(String str, Set<String> set) {
        if (set == null) {
            try {
                remove(str);
            } catch (Throwable th) {
                throw th;
            }
        } else {
            putObject(str, set, x0.a);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v9, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void remove(java.lang.String r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            java.util.Map<java.lang.String, com.mbridge.msdk.foundation.tools.h> r0 = r6.data     // Catch:{ all -> 0x002b }
            java.lang.Object r0 = r0.get(r7)     // Catch:{ all -> 0x002b }
            com.mbridge.msdk.foundation.tools.h r0 = (com.mbridge.msdk.foundation.tools.h) r0     // Catch:{ all -> 0x002b }
            if (r0 == 0) goto L_0x0094
            java.util.Map<java.lang.String, com.mbridge.msdk.foundation.tools.h> r1 = r6.data     // Catch:{ all -> 0x002b }
            r1.remove(r7)     // Catch:{ all -> 0x002b }
            byte r1 = r0.a()     // Catch:{ all -> 0x002b }
            r2 = 5
            r3 = 0
            if (r1 > r2) goto L_0x002d
            int r7 = com.mbridge.msdk.foundation.tools.z.b((java.lang.String) r7)     // Catch:{ all -> 0x002b }
            int r0 = r0.a     // Catch:{ all -> 0x002b }
            int r7 = r7 + 2
            int r7 = r0 - r7
            int[] r2 = TYPE_SIZE     // Catch:{ all -> 0x002b }
            r2 = r2[r1]     // Catch:{ all -> 0x002b }
            int r0 = r0 + r2
            r6.remove(r1, r7, r0)     // Catch:{ all -> 0x002b }
            goto L_0x0042
        L_0x002b:
            r7 = move-exception
            goto L_0x0096
        L_0x002d:
            com.mbridge.msdk.foundation.tools.p r0 = (com.mbridge.msdk.foundation.tools.p) r0     // Catch:{ all -> 0x002b }
            int r7 = r0.c     // Catch:{ all -> 0x002b }
            int r2 = r0.a     // Catch:{ all -> 0x002b }
            int r4 = r0.e     // Catch:{ all -> 0x002b }
            int r2 = r2 + r4
            r6.remove(r1, r7, r2)     // Catch:{ all -> 0x002b }
            boolean r7 = r0.f5642b     // Catch:{ all -> 0x002b }
            if (r7 == 0) goto L_0x0042
            java.lang.Object r7 = r0.d     // Catch:{ all -> 0x002b }
            r3 = r7
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x002b }
        L_0x0042:
            r7 = r1 | -128(0xffffffffffffff80, float:NaN)
            byte r7 = (byte) r7     // Catch:{ all -> 0x002b }
            int r0 = r6.writingMode     // Catch:{ all -> 0x002b }
            r1 = 4
            if (r0 != 0) goto L_0x0067
            java.nio.MappedByteBuffer r0 = r6.aBuffer     // Catch:{ all -> 0x002b }
            long r4 = r6.checksum     // Catch:{ all -> 0x002b }
            r0.putLong(r1, r4)     // Catch:{ all -> 0x002b }
            java.nio.MappedByteBuffer r0 = r6.aBuffer     // Catch:{ all -> 0x002b }
            int r2 = r6.removeStart     // Catch:{ all -> 0x002b }
            r0.put(r2, r7)     // Catch:{ all -> 0x002b }
            java.nio.MappedByteBuffer r0 = r6.bBuffer     // Catch:{ all -> 0x002b }
            long r4 = r6.checksum     // Catch:{ all -> 0x002b }
            r0.putLong(r1, r4)     // Catch:{ all -> 0x002b }
            java.nio.MappedByteBuffer r0 = r6.bBuffer     // Catch:{ all -> 0x002b }
            int r1 = r6.removeStart     // Catch:{ all -> 0x002b }
            r0.put(r1, r7)     // Catch:{ all -> 0x002b }
            goto L_0x006e
        L_0x0067:
            com.mbridge.msdk.foundation.tools.z r7 = r6.fastBuffer     // Catch:{ all -> 0x002b }
            long r4 = r6.checksum     // Catch:{ all -> 0x002b }
            r7.a((int) r1, (long) r4)     // Catch:{ all -> 0x002b }
        L_0x006e:
            r7 = 0
            r6.removeStart = r7     // Catch:{ all -> 0x002b }
            if (r3 == 0) goto L_0x008e
            java.io.File r7 = new java.io.File     // Catch:{ all -> 0x002b }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x002b }
            r0.<init>()     // Catch:{ all -> 0x002b }
            java.lang.String r1 = r6.path     // Catch:{ all -> 0x002b }
            r0.append(r1)     // Catch:{ all -> 0x002b }
            java.lang.String r1 = r6.name     // Catch:{ all -> 0x002b }
            r0.append(r1)     // Catch:{ all -> 0x002b }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x002b }
            r7.<init>(r0, r3)     // Catch:{ all -> 0x002b }
            com.mbridge.msdk.foundation.tools.a1.a((java.io.File) r7)     // Catch:{ all -> 0x002b }
        L_0x008e:
            r6.checkGC()     // Catch:{ all -> 0x002b }
            r6.checkIfCommit()     // Catch:{ all -> 0x002b }
        L_0x0094:
            monitor-exit(r6)
            return
        L_0x0096:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.FastKV.remove(java.lang.String):void");
    }

    public synchronized String toString() {
        return "FastKV: path:" + this.path + " name:" + this.name;
    }

    private void wrapHeader(String str, byte b2, int i) {
        int b3 = z.b(str);
        checkKeySize(b3);
        this.updateSize = b3 + 2 + i;
        preparePutBytes();
        this.fastBuffer.a(b2);
        putKey(str, b3);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001b, code lost:
        return r2.f5642b ? getArrayFromFile(r2) : (byte[]) r2.d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized byte[] getArray(java.lang.String r2, byte[] r3) {
        /*
            r1 = this;
            monitor-enter(r1)
            java.util.Map<java.lang.String, com.mbridge.msdk.foundation.tools.h> r0 = r1.data     // Catch:{ all -> 0x0014 }
            java.lang.Object r2 = r0.get(r2)     // Catch:{ all -> 0x0014 }
            com.mbridge.msdk.foundation.tools.g r2 = (com.mbridge.msdk.foundation.tools.g) r2     // Catch:{ all -> 0x0014 }
            if (r2 == 0) goto L_0x001c
            boolean r3 = r2.f5642b     // Catch:{ all -> 0x0014 }
            if (r3 == 0) goto L_0x0016
            byte[] r2 = r1.getArrayFromFile(r2)     // Catch:{ all -> 0x0014 }
            goto L_0x001a
        L_0x0014:
            r2 = move-exception
            goto L_0x001e
        L_0x0016:
            java.lang.Object r2 = r2.d     // Catch:{ all -> 0x0014 }
            byte[] r2 = (byte[]) r2     // Catch:{ all -> 0x0014 }
        L_0x001a:
            monitor-exit(r1)
            return r2
        L_0x001c:
            monitor-exit(r1)
            return r3
        L_0x001e:
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.FastKV.getArray(java.lang.String, byte[]):byte[]");
    }

    public synchronized boolean getBoolean(String str, boolean z) {
        i iVar = (i) this.data.get(str);
        if (iVar != null) {
            z = iVar.f5634b;
        }
        return z;
    }

    public synchronized double getDouble(String str, double d2) {
        j jVar = (j) this.data.get(str);
        if (jVar != null) {
            d2 = jVar.f5636b;
        }
        return d2;
    }

    public synchronized float getFloat(String str, float f) {
        k kVar = (k) this.data.get(str);
        if (kVar != null) {
            f = kVar.f5637b;
        }
        return f;
    }

    public synchronized int getInt(String str, int i) {
        l lVar = (l) this.data.get(str);
        if (lVar != null) {
            i = lVar.f5638b;
        }
        return i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001b, code lost:
        return r2.f5642b ? getStringFromFile(r2) : (java.lang.String) r2.d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized java.lang.String getString(java.lang.String r2, java.lang.String r3) {
        /*
            r1 = this;
            monitor-enter(r1)
            java.util.Map<java.lang.String, com.mbridge.msdk.foundation.tools.h> r0 = r1.data     // Catch:{ all -> 0x0014 }
            java.lang.Object r2 = r0.get(r2)     // Catch:{ all -> 0x0014 }
            com.mbridge.msdk.foundation.tools.o r2 = (com.mbridge.msdk.foundation.tools.o) r2     // Catch:{ all -> 0x0014 }
            if (r2 == 0) goto L_0x001c
            boolean r3 = r2.f5642b     // Catch:{ all -> 0x0014 }
            if (r3 == 0) goto L_0x0016
            java.lang.String r2 = r1.getStringFromFile(r2)     // Catch:{ all -> 0x0014 }
            goto L_0x001a
        L_0x0014:
            r2 = move-exception
            goto L_0x001e
        L_0x0016:
            java.lang.Object r2 = r2.d     // Catch:{ all -> 0x0014 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0014 }
        L_0x001a:
            monitor-exit(r1)
            return r2
        L_0x001c:
            monitor-exit(r1)
            return r3
        L_0x001e:
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.FastKV.getString(java.lang.String, java.lang.String):java.lang.String");
    }

    public synchronized void putAll(Map<String, Object> map, Map<Class, b> map2) {
        try {
            for (Map.Entry next : map.entrySet()) {
                String str = (String) next.getKey();
                Object value = next.getValue();
                if (str != null && !str.isEmpty()) {
                    if (value instanceof String) {
                        putString(str, (String) value);
                    } else if (value instanceof Boolean) {
                        putBoolean(str, ((Boolean) value).booleanValue());
                    } else if (value instanceof Integer) {
                        putInt(str, ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        putLong(str, ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        putFloat(str, ((Float) value).floatValue());
                    } else if (value instanceof Double) {
                        putDouble(str, ((Double) value).doubleValue());
                    } else if (value instanceof Set) {
                        Set set = (Set) value;
                        if (!set.isEmpty() && (set.iterator().next() instanceof String)) {
                            putStringSet(str, set);
                        }
                    } else if (value instanceof byte[]) {
                        putArray(str, (byte[]) value);
                    } else if (map2 != null) {
                        b bVar = map2.get(value.getClass());
                        if (bVar != null) {
                            putObject(str, value, bVar);
                        } else {
                            warning(new Exception("missing encoder for type:" + value.getClass()));
                        }
                    } else {
                        warning(new Exception("missing encoders"));
                    }
                }
            }
        } finally {
        }
    }

    private void error(String str) {
        c cVar = this.logger;
        if (cVar != null) {
            cVar.b(this.name, new Exception(str));
        }
    }

    public synchronized long getLong(String str, long j) {
        m mVar = (m) this.data.get(str);
        if (mVar != null) {
            j = mVar.f5640b;
        }
        return j;
    }

    private void remove(byte b2, int i, int i2) {
        countInvalid(i, i2);
        byte b3 = (byte) (b2 | Byte.MIN_VALUE);
        byte[] bArr = this.fastBuffer.a;
        this.checksum = ((((long) (bArr[i] ^ b3)) & 255) << ((i & 7) << 3)) ^ this.checksum;
        bArr[i] = b3;
        this.removeStart = i;
    }
}
