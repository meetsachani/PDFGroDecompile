package okhttp3.internal.cache2;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8771OooO0OO;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.Oooo0;
import oOOO0O0O.oO0oooOO.Oooo000;
import okhttp3.internal.Util;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Relay {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final long FILE_HEADER_SIZE = 32;
    @NotNull
    public static final ByteString PREFIX_CLEAN = C8771OooO0OO.eyd3OXAZgV("OkHttp cache v1\n");
    @NotNull
    public static final ByteString PREFIX_DIRTY = C8771OooO0OO.eyd3OXAZgV("OkHttp DIRTY :(\n");
    private static final int SOURCE_FILE = 2;
    private static final int SOURCE_UPSTREAM = 1;
    @NotNull
    private final C8803OyIbF7L6XB buffer;
    private final long bufferMaxSize;
    private boolean complete;
    @Nullable
    private RandomAccessFile file;
    @NotNull
    private final ByteString metadata;
    private int sourceCount;
    @Nullable
    private Oooo000 upstream;
    @NotNull
    private final C8803OyIbF7L6XB upstreamBuffer;
    private long upstreamPos;
    @Nullable
    private Thread upstreamReader;

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Relay edit(@NotNull File file, @NotNull Oooo000 oooo000, @NotNull ByteString byteString, long j) throws IOException {
            C8255OooO0o0.OooOOO0(file, "file");
            C8255OooO0o0.OooOOO0(oooo000, "upstream");
            C8255OooO0o0.OooOOO0(byteString, TtmlNode.TAG_METADATA);
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            Relay relay = new Relay(randomAccessFile, oooo000, 0, byteString, j, (C8263OyIbF7L6XB) null);
            randomAccessFile.setLength(0);
            relay.writeHeader(Relay.PREFIX_DIRTY, -1, -1);
            return relay;
        }

        /* JADX WARNING: type inference failed for: r0v3, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
        /* JADX WARNING: type inference failed for: r0v5, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
        @NotNull
        public final Relay read(@NotNull File file) throws IOException {
            C8255OooO0o0.OooOOO0(file, "file");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            FileChannel channel = randomAccessFile.getChannel();
            C8255OooO0o0.OooOO0o(channel, "randomAccessFile.channel");
            FileOperator fileOperator = new FileOperator(channel);
            ? obj = new Object();
            fileOperator.read(0, obj, Relay.FILE_HEADER_SIZE);
            ByteString byteString = Relay.PREFIX_CLEAN;
            if (C8255OooO0o0.OooO0o(obj.OoooOOO((long) byteString.size()), byteString)) {
                long readLong = obj.readLong();
                long readLong2 = obj.readLong();
                ? obj2 = new Object();
                fileOperator.read(readLong + Relay.FILE_HEADER_SIZE, obj2, readLong2);
                return new Relay(randomAccessFile, (Oooo000) null, readLong, obj2.o0ooOOo(), 0, (C8263OyIbF7L6XB) null);
            }
            throw new IOException("unreadable cache file");
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public final class RelaySource implements Oooo000 {
        @Nullable
        private FileOperator fileOperator;
        private long sourcePos;
        final /* synthetic */ Relay this$0;
        @NotNull
        private final Oooo0 timeout = new Object();

        /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oO0oooOO.Oooo0, java.lang.Object] */
        public RelaySource(Relay relay) {
            C8255OooO0o0.OooOOO0(relay, "this$0");
            this.this$0 = relay;
            RandomAccessFile file = relay.getFile();
            C8255OooO0o0.OooOO0(file);
            FileChannel channel = file.getChannel();
            C8255OooO0o0.OooOO0o(channel, "file!!.channel");
            this.fileOperator = new FileOperator(channel);
        }

        public void close() throws IOException {
            if (this.fileOperator != null) {
                RandomAccessFile randomAccessFile = null;
                this.fileOperator = null;
                Relay relay = this.this$0;
                synchronized (relay) {
                    try {
                        relay.setSourceCount(relay.getSourceCount() - 1);
                        if (relay.getSourceCount() == 0) {
                            RandomAccessFile file = relay.getFile();
                            relay.setFile((RandomAccessFile) null);
                            randomAccessFile = file;
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (randomAccessFile != null) {
                    Util.closeQuietly((Closeable) randomAccessFile);
                }
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0075, code lost:
            if (r0 != true) goto L_0x0098;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x0077, code lost:
            r10 = java.lang.Math.min(r2, r1.this$0.getUpstreamPos() - r1.sourcePos);
            r2 = r1.fileOperator;
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2);
            r2.read(r1.sourcePos + okhttp3.internal.cache2.Relay.FILE_HEADER_SIZE, r22, r10);
            r1.sourcePos += r10;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x0097, code lost:
            return r10;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
            r0 = r1.this$0.getUpstream();
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0);
            r11 = r0.read(r1.this$0.getUpstreamBuffer(), r1.this$0.getBufferMaxSize());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x00b4, code lost:
            if (r11 != -1) goto L_0x00d2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x00b6, code lost:
            r0 = r1.this$0;
            r0.commit(r0.getUpstreamPos());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:0x00bf, code lost:
            r2 = r1.this$0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:0x00c1, code lost:
            monitor-enter(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:?, code lost:
            r2.setUpstreamReader((java.lang.Thread) null);
            r2.notifyAll();
            r0 = kotlin.Unit.INSTANCE;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:39:0x00ca, code lost:
            monitor-exit(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:40:0x00cb, code lost:
            return -1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:44:0x00cf, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:46:?, code lost:
            r19 = java.lang.Math.min(r11, r2);
            r1.this$0.getUpstreamBuffer().OyIbF7L6XB(0, r22, r19);
            r1.sourcePos += r19;
            r13 = r1.fileOperator;
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r13);
            r13.write(r1.this$0.getUpstreamPos() + okhttp3.internal.cache2.Relay.FILE_HEADER_SIZE, r1.this$0.getUpstreamBuffer().clone(), r11);
            r2 = r1.this$0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:47:0x0109, code lost:
            monitor-enter(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:49:?, code lost:
            r2.getBuffer().write(r2.getUpstreamBuffer(), r11);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:50:0x0123, code lost:
            if (r2.getBuffer().o000oOoO() <= r2.getBufferMaxSize()) goto L_0x013c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:51:0x0125, code lost:
            r2.getBuffer().skip(r2.getBuffer().o000oOoO() - r2.getBufferMaxSize());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:52:0x013a, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:54:0x013c, code lost:
            r2.setUpstreamPos(r2.getUpstreamPos() + r11);
            r0 = kotlin.Unit.INSTANCE;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:56:?, code lost:
            monitor-exit(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:57:0x0147, code lost:
            r2 = r1.this$0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:58:0x0149, code lost:
            monitor-enter(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:60:?, code lost:
            r2.setUpstreamReader((java.lang.Thread) null);
            r2.notifyAll();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:61:0x0150, code lost:
            monitor-exit(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:62:0x0151, code lost:
            return r19;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:68:0x0156, code lost:
            throw r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:69:0x0157, code lost:
            r2 = r1.this$0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:70:0x0159, code lost:
            monitor-enter(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:72:?, code lost:
            r2.setUpstreamReader((java.lang.Thread) null);
            r2.notifyAll();
            r3 = kotlin.Unit.INSTANCE;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:74:0x0163, code lost:
            throw r0;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public long read(@org.jetbrains.annotations.NotNull oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB r22, long r23) throws java.io.IOException {
            /*
                r21 = this;
                r1 = r21
                r2 = r23
                java.lang.String r0 = "sink"
                r5 = r22
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
                okhttp3.internal.cache2.FileOperator r0 = r1.fileOperator
                if (r0 == 0) goto L_0x0169
                okhttp3.internal.cache2.Relay r8 = r1.this$0
                monitor-enter(r8)
            L_0x0012:
                long r6 = r8.getUpstreamPos()     // Catch:{ all -> 0x0053 }
                long r9 = r1.sourcePos     // Catch:{ all -> 0x0053 }
                int r0 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
                r4 = 2
                r6 = -1
                if (r0 == 0) goto L_0x0056
                long r9 = r8.getUpstreamPos()     // Catch:{ all -> 0x0053 }
                oOOO0O0O.oO0oooOO.OyIbF7L6XB r0 = r8.getBuffer()     // Catch:{ all -> 0x0053 }
                long r11 = r0.o000oOoO()     // Catch:{ all -> 0x0053 }
                long r9 = r9 - r11
                long r11 = r1.sourcePos     // Catch:{ all -> 0x0053 }
                int r0 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
                if (r0 >= 0) goto L_0x0034
                r0 = r4
                goto L_0x0072
            L_0x0034:
                long r6 = r8.getUpstreamPos()     // Catch:{ all -> 0x0053 }
                long r11 = r1.sourcePos     // Catch:{ all -> 0x0053 }
                long r6 = r6 - r11
                long r11 = java.lang.Math.min(r2, r6)     // Catch:{ all -> 0x0053 }
                oOOO0O0O.oO0oooOO.OyIbF7L6XB r2 = r8.getBuffer()     // Catch:{ all -> 0x0053 }
                long r3 = r1.sourcePos     // Catch:{ all -> 0x0053 }
                long r3 = r3 - r9
                r5 = r22
                r6 = r11
                r2.OyIbF7L6XB(r3, r5, r6)     // Catch:{ all -> 0x0053 }
                long r2 = r1.sourcePos     // Catch:{ all -> 0x0053 }
                long r2 = r2 + r11
                r1.sourcePos = r2     // Catch:{ all -> 0x0053 }
                monitor-exit(r8)
                return r11
            L_0x0053:
                r0 = move-exception
                goto L_0x0167
            L_0x0056:
                boolean r0 = r8.getComplete()     // Catch:{ all -> 0x0053 }
                if (r0 == 0) goto L_0x005e
                monitor-exit(r8)
                return r6
            L_0x005e:
                java.lang.Thread r0 = r8.getUpstreamReader()     // Catch:{ all -> 0x0053 }
                if (r0 == 0) goto L_0x006a
                oOOO0O0O.oO0oooOO.Oooo0 r0 = r1.timeout     // Catch:{ all -> 0x0053 }
                r0.waitUntilNotified(r8)     // Catch:{ all -> 0x0053 }
                goto L_0x0012
            L_0x006a:
                java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x0053 }
                r8.setUpstreamReader(r0)     // Catch:{ all -> 0x0053 }
                r0 = 1
            L_0x0072:
                monitor-exit(r8)
                r8 = 32
                if (r0 != r4) goto L_0x0098
                okhttp3.internal.cache2.Relay r0 = r1.this$0
                long r6 = r0.getUpstreamPos()
                long r10 = r1.sourcePos
                long r6 = r6 - r10
                long r10 = java.lang.Math.min(r2, r6)
                okhttp3.internal.cache2.FileOperator r2 = r1.fileOperator
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)
                long r3 = r1.sourcePos
                long r3 = r3 + r8
                r5 = r22
                r6 = r10
                r2.read(r3, r5, r6)
                long r2 = r1.sourcePos
                long r2 = r2 + r10
                r1.sourcePos = r2
                return r10
            L_0x0098:
                r10 = 0
                okhttp3.internal.cache2.Relay r0 = r1.this$0     // Catch:{ all -> 0x00cf }
                oOOO0O0O.oO0oooOO.Oooo000 r0 = r0.getUpstream()     // Catch:{ all -> 0x00cf }
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)     // Catch:{ all -> 0x00cf }
                okhttp3.internal.cache2.Relay r4 = r1.this$0     // Catch:{ all -> 0x00cf }
                oOOO0O0O.oO0oooOO.OyIbF7L6XB r4 = r4.getUpstreamBuffer()     // Catch:{ all -> 0x00cf }
                okhttp3.internal.cache2.Relay r11 = r1.this$0     // Catch:{ all -> 0x00cf }
                long r11 = r11.getBufferMaxSize()     // Catch:{ all -> 0x00cf }
                long r11 = r0.read(r4, r11)     // Catch:{ all -> 0x00cf }
                int r0 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
                if (r0 != 0) goto L_0x00d2
                okhttp3.internal.cache2.Relay r0 = r1.this$0     // Catch:{ all -> 0x00cf }
                long r2 = r0.getUpstreamPos()     // Catch:{ all -> 0x00cf }
                r0.commit(r2)     // Catch:{ all -> 0x00cf }
                okhttp3.internal.cache2.Relay r2 = r1.this$0
                monitor-enter(r2)
                r2.setUpstreamReader(r10)     // Catch:{ all -> 0x00cc }
                r2.notifyAll()     // Catch:{ all -> 0x00cc }
                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x00cc }
                monitor-exit(r2)
                return r6
            L_0x00cc:
                r0 = move-exception
                monitor-exit(r2)
                throw r0
            L_0x00cf:
                r0 = move-exception
                goto L_0x0157
            L_0x00d2:
                long r19 = java.lang.Math.min(r11, r2)     // Catch:{ all -> 0x00cf }
                okhttp3.internal.cache2.Relay r0 = r1.this$0     // Catch:{ all -> 0x00cf }
                oOOO0O0O.oO0oooOO.OyIbF7L6XB r2 = r0.getUpstreamBuffer()     // Catch:{ all -> 0x00cf }
                r3 = 0
                r5 = r22
                r6 = r19
                r2.OyIbF7L6XB(r3, r5, r6)     // Catch:{ all -> 0x00cf }
                long r2 = r1.sourcePos     // Catch:{ all -> 0x00cf }
                long r2 = r2 + r19
                r1.sourcePos = r2     // Catch:{ all -> 0x00cf }
                okhttp3.internal.cache2.FileOperator r13 = r1.fileOperator     // Catch:{ all -> 0x00cf }
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r13)     // Catch:{ all -> 0x00cf }
                okhttp3.internal.cache2.Relay r0 = r1.this$0     // Catch:{ all -> 0x00cf }
                long r2 = r0.getUpstreamPos()     // Catch:{ all -> 0x00cf }
                long r14 = r2 + r8
                okhttp3.internal.cache2.Relay r0 = r1.this$0     // Catch:{ all -> 0x00cf }
                oOOO0O0O.oO0oooOO.OyIbF7L6XB r0 = r0.getUpstreamBuffer()     // Catch:{ all -> 0x00cf }
                oOOO0O0O.oO0oooOO.OyIbF7L6XB r16 = r0.clone()     // Catch:{ all -> 0x00cf }
                r17 = r11
                r13.write(r14, r16, r17)     // Catch:{ all -> 0x00cf }
                okhttp3.internal.cache2.Relay r2 = r1.this$0     // Catch:{ all -> 0x00cf }
                monitor-enter(r2)     // Catch:{ all -> 0x00cf }
                oOOO0O0O.oO0oooOO.OyIbF7L6XB r0 = r2.getBuffer()     // Catch:{ all -> 0x013a }
                oOOO0O0O.oO0oooOO.OyIbF7L6XB r3 = r2.getUpstreamBuffer()     // Catch:{ all -> 0x013a }
                r0.write(r3, r11)     // Catch:{ all -> 0x013a }
                oOOO0O0O.oO0oooOO.OyIbF7L6XB r0 = r2.getBuffer()     // Catch:{ all -> 0x013a }
                long r3 = r0.o000oOoO()     // Catch:{ all -> 0x013a }
                long r5 = r2.getBufferMaxSize()     // Catch:{ all -> 0x013a }
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 <= 0) goto L_0x013c
                oOOO0O0O.oO0oooOO.OyIbF7L6XB r0 = r2.getBuffer()     // Catch:{ all -> 0x013a }
                oOOO0O0O.oO0oooOO.OyIbF7L6XB r3 = r2.getBuffer()     // Catch:{ all -> 0x013a }
                long r3 = r3.o000oOoO()     // Catch:{ all -> 0x013a }
                long r5 = r2.getBufferMaxSize()     // Catch:{ all -> 0x013a }
                long r3 = r3 - r5
                r0.skip(r3)     // Catch:{ all -> 0x013a }
                goto L_0x013c
            L_0x013a:
                r0 = move-exception
                goto L_0x0155
            L_0x013c:
                long r3 = r2.getUpstreamPos()     // Catch:{ all -> 0x013a }
                long r3 = r3 + r11
                r2.setUpstreamPos(r3)     // Catch:{ all -> 0x013a }
                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x013a }
                monitor-exit(r2)     // Catch:{ all -> 0x00cf }
                okhttp3.internal.cache2.Relay r2 = r1.this$0
                monitor-enter(r2)
                r2.setUpstreamReader(r10)     // Catch:{ all -> 0x0152 }
                r2.notifyAll()     // Catch:{ all -> 0x0152 }
                monitor-exit(r2)
                return r19
            L_0x0152:
                r0 = move-exception
                monitor-exit(r2)
                throw r0
            L_0x0155:
                monitor-exit(r2)     // Catch:{ all -> 0x00cf }
                throw r0     // Catch:{ all -> 0x00cf }
            L_0x0157:
                okhttp3.internal.cache2.Relay r2 = r1.this$0
                monitor-enter(r2)
                r2.setUpstreamReader(r10)     // Catch:{ all -> 0x0164 }
                r2.notifyAll()     // Catch:{ all -> 0x0164 }
                kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0164 }
                monitor-exit(r2)
                throw r0
            L_0x0164:
                r0 = move-exception
                monitor-exit(r2)
                throw r0
            L_0x0167:
                monitor-exit(r8)
                throw r0
            L_0x0169:
                java.lang.String r0 = "Check failed."
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r0 = r0.toString()
                r2.<init>(r0)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache2.Relay.RelaySource.read(oOOO0O0O.oO0oooOO.OyIbF7L6XB, long):long");
        }

        @NotNull
        public Oooo0 timeout() {
            return this.timeout;
        }
    }

    static {
        ByteString.Companion.getClass();
    }

    public /* synthetic */ Relay(RandomAccessFile randomAccessFile, Oooo000 oooo000, long j, ByteString byteString, long j2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(randomAccessFile, oooo000, j, byteString, j2);
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    /* access modifiers changed from: private */
    public final void writeHeader(ByteString byteString, long j, long j2) throws IOException {
        ? obj = new Object();
        obj.o0Oo0oo(byteString);
        obj.o000OO(j);
        obj.o000OO(j2);
        if (obj.o000oOoO() == FILE_HEADER_SIZE) {
            RandomAccessFile randomAccessFile = this.file;
            C8255OooO0o0.OooOO0(randomAccessFile);
            FileChannel channel = randomAccessFile.getChannel();
            C8255OooO0o0.OooOO0o(channel, "file!!.channel");
            new FileOperator(channel).write(0, obj, FILE_HEADER_SIZE);
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    private final void writeMetadata(long j) throws IOException {
        ? obj = new Object();
        obj.o0Oo0oo(this.metadata);
        RandomAccessFile randomAccessFile = this.file;
        C8255OooO0o0.OooOO0(randomAccessFile);
        FileChannel channel = randomAccessFile.getChannel();
        C8255OooO0o0.OooOO0o(channel, "file!!.channel");
        new FileOperator(channel).write(FILE_HEADER_SIZE + j, obj, (long) this.metadata.size());
    }

    public final void commit(long j) throws IOException {
        writeMetadata(j);
        RandomAccessFile randomAccessFile = this.file;
        C8255OooO0o0.OooOO0(randomAccessFile);
        randomAccessFile.getChannel().force(false);
        writeHeader(PREFIX_CLEAN, j, (long) this.metadata.size());
        RandomAccessFile randomAccessFile2 = this.file;
        C8255OooO0o0.OooOO0(randomAccessFile2);
        randomAccessFile2.getChannel().force(false);
        synchronized (this) {
            setComplete(true);
            Unit unit = Unit.INSTANCE;
        }
        Oooo000 oooo000 = this.upstream;
        if (oooo000 != null) {
            Util.closeQuietly((Closeable) oooo000);
        }
        this.upstream = null;
    }

    @NotNull
    public final C8803OyIbF7L6XB getBuffer() {
        return this.buffer;
    }

    public final long getBufferMaxSize() {
        return this.bufferMaxSize;
    }

    public final boolean getComplete() {
        return this.complete;
    }

    @Nullable
    public final RandomAccessFile getFile() {
        return this.file;
    }

    public final int getSourceCount() {
        return this.sourceCount;
    }

    @Nullable
    public final Oooo000 getUpstream() {
        return this.upstream;
    }

    @NotNull
    public final C8803OyIbF7L6XB getUpstreamBuffer() {
        return this.upstreamBuffer;
    }

    public final long getUpstreamPos() {
        return this.upstreamPos;
    }

    @Nullable
    public final Thread getUpstreamReader() {
        return this.upstreamReader;
    }

    public final boolean isClosed() {
        return this.file == null;
    }

    @NotNull
    public final ByteString metadata() {
        return this.metadata;
    }

    @Nullable
    public final Oooo000 newSource() {
        synchronized (this) {
            if (getFile() == null) {
                return null;
            }
            setSourceCount(getSourceCount() + 1);
            return new RelaySource(this);
        }
    }

    public final void setComplete(boolean z) {
        this.complete = z;
    }

    public final void setFile(@Nullable RandomAccessFile randomAccessFile) {
        this.file = randomAccessFile;
    }

    public final void setSourceCount(int i) {
        this.sourceCount = i;
    }

    public final void setUpstream(@Nullable Oooo000 oooo000) {
        this.upstream = oooo000;
    }

    public final void setUpstreamPos(long j) {
        this.upstreamPos = j;
    }

    public final void setUpstreamReader(@Nullable Thread thread) {
        this.upstreamReader = thread;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v3, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    private Relay(RandomAccessFile randomAccessFile, Oooo000 oooo000, long j, ByteString byteString, long j2) {
        this.file = randomAccessFile;
        this.upstream = oooo000;
        this.upstreamPos = j;
        this.metadata = byteString;
        this.bufferMaxSize = j2;
        this.upstreamBuffer = new Object();
        this.complete = oooo000 == null;
        this.buffer = new Object();
    }
}
