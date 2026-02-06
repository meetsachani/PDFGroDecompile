package oOOO0O0O.o00OoOo;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;
import kotlin.Unit;
import oOOO0O0O.o00OoOO0.C2464BsUTWEAMAI;
import oOOO0O0O.o00OoOO0.C2465DxDJysLV5r;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;
import oOOO0O0O.o00Ooo0o.C2629cWbN6pumKk;
import oOOO0O0O.o00OooO.C2632Wja3o2vx62;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OoOo.OooO00o  reason: case insensitive filesystem */
public final class C2518OooO00o implements C2629cWbN6pumKk, C2464BsUTWEAMAI {
    private final Context context;
    private final String copyFromAssetPath;
    private final File copyFromFile;
    private final Callable<InputStream> copyFromInputStream;
    private C2465DxDJysLV5r databaseConfiguration;
    private final int databaseVersion;
    private final C2629cWbN6pumKk delegate;
    private boolean verified;

    public C2518OooO00o(Context context2, String str, File file, Callable callable, int i, C2629cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "delegate");
        this.context = context2;
        this.copyFromAssetPath = str;
        this.copyFromFile = file;
        this.copyFromInputStream = callable;
        this.databaseVersion = i;
        this.delegate = cwbn6pumkk;
    }

    public final void DxDJysLV5r(boolean z) {
        Throwable th;
        String databaseName = this.delegate.getDatabaseName();
        if (databaseName != null) {
            File databasePath = this.context.getDatabasePath(databaseName);
            C2465DxDJysLV5r dxDJysLV5r = this.databaseConfiguration;
            if (dxDJysLV5r != null) {
                C2632Wja3o2vx62 wja3o2vx62 = new C2632Wja3o2vx62(databaseName, this.context.getFilesDir(), dxDJysLV5r.OooOO0o);
                try {
                    wja3o2vx62.HISPj7KHQ7(wja3o2vx62.processLock);
                    if (!databasePath.exists()) {
                        Wja3o2vx62(databasePath);
                        wja3o2vx62.eyd3OXAZgV();
                        return;
                    }
                    try {
                        FileChannel channel = new FileInputStream(databasePath).getChannel();
                        try {
                            ByteBuffer allocate = ByteBuffer.allocate(4);
                            String str = "databaseConfiguration";
                            channel.tryLock(60, 4, true);
                            channel.position(60);
                            if (channel.read(allocate) == 4) {
                                allocate.rewind();
                                int i = allocate.getInt();
                                C8255OooO0o0.OooOOo0(channel, (Throwable) null);
                                int i2 = this.databaseVersion;
                                if (i == i2) {
                                    wja3o2vx62.eyd3OXAZgV();
                                    return;
                                }
                                C2465DxDJysLV5r dxDJysLV5r2 = this.databaseConfiguration;
                                if (dxDJysLV5r2 == null) {
                                    C8255OooO0o0.Ooooo00(str);
                                    throw null;
                                } else if (C6676OooO0o.o0ooOoO(dxDJysLV5r2, i, i2)) {
                                    wja3o2vx62.eyd3OXAZgV();
                                } else {
                                    if (this.context.deleteDatabase(databaseName)) {
                                        try {
                                            Wja3o2vx62(databasePath);
                                            Unit unit = Unit.INSTANCE;
                                        } catch (IOException e) {
                                            Log.w("ROOM", "Unable to copy database file.", e);
                                        }
                                    } else {
                                        Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                                    }
                                    wja3o2vx62.eyd3OXAZgV();
                                }
                            } else {
                                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
                            }
                        } catch (Throwable th2) {
                            Throwable th3 = th2;
                            C8255OooO0o0.OooOOo0(channel, th);
                            throw th3;
                        }
                    } catch (IOException e2) {
                        Log.w("ROOM", "Unable to read database version.", e2);
                        wja3o2vx62.eyd3OXAZgV();
                    }
                } catch (IOException e3) {
                    throw new RuntimeException("Unable to copy database file.", e3);
                } catch (Throwable th4) {
                    wja3o2vx62.eyd3OXAZgV();
                    throw th4;
                }
            } else {
                C8255OooO0o0.Ooooo00("databaseConfiguration");
                throw null;
            }
        } else {
            throw new IllegalStateException("Required value was null.".toString());
        }
    }

    /* JADX INFO: finally extract failed */
    public final void Wja3o2vx62(File file) {
        ReadableByteChannel readableByteChannel;
        if (this.copyFromAssetPath != null) {
            readableByteChannel = Channels.newChannel(this.context.getAssets().open(this.copyFromAssetPath));
        } else if (this.copyFromFile != null) {
            readableByteChannel = new FileInputStream(this.copyFromFile).getChannel();
        } else {
            Callable<InputStream> callable = this.copyFromInputStream;
            if (callable != null) {
                try {
                    readableByteChannel = Channels.newChannel(callable.call());
                } catch (Exception e) {
                    throw new IOException("inputStreamCallable exception on call", e);
                }
            } else {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
        }
        File createTempFile = File.createTempFile("room-copy-helper", ".tmp", this.context.getCacheDir());
        createTempFile.deleteOnExit();
        FileChannel channel = new FileOutputStream(createTempFile).getChannel();
        C8255OooO0o0.OooOO0(channel);
        C8255OooO0o0.OooOOO0(readableByteChannel, "input");
        try {
            channel.transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
            channel.force(false);
            readableByteChannel.close();
            channel.close();
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                throw new IOException("Failed to create directories for " + file.getAbsolutePath());
            } else if (this.databaseConfiguration == null) {
                C8255OooO0o0.Ooooo00("databaseConfiguration");
                throw null;
            } else if (!createTempFile.renameTo(file)) {
                throw new IOException("Failed to move intermediate file (" + createTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
            }
        } catch (Throwable th) {
            readableByteChannel.close();
            channel.close();
            throw th;
        }
    }

    public final synchronized void close() {
        this.delegate.close();
        this.verified = false;
    }

    public final void eyd3OXAZgV(C2465DxDJysLV5r dxDJysLV5r) {
        this.databaseConfiguration = dxDJysLV5r;
    }

    public final String getDatabaseName() {
        return this.delegate.getDatabaseName();
    }

    public final C2629cWbN6pumKk getDelegate() {
        return this.delegate;
    }

    public final C2628Wja3o2vx62 getWritableDatabase() {
        if (!this.verified) {
            DxDJysLV5r(true);
            this.verified = true;
        }
        return this.delegate.getWritableDatabase();
    }

    public final void setWriteAheadLoggingEnabled(boolean z) {
        this.delegate.setWriteAheadLoggingEnabled(z);
    }
}
