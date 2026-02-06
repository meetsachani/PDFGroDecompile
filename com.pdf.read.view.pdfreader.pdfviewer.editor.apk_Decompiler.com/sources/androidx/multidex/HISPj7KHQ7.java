package androidx.multidex;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.facebook.internal.AnalyticsEvents;
import com.ironsource.d9;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00OOOOo.DxDJysLV5r;
import oOOO0O0O.o00OOOOo.eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import okhttp3.internal.http2.Http2Stream;

public final class HISPj7KHQ7 implements Closeable {
    private static final int BUFFER_SIZE = 16384;
    private static final String DEX_PREFIX = "classes";
    private static final String EXTRACTED_NAME_EXT = ".classes";
    private static final String KEY_CRC = "crc";
    private static final String KEY_DEX_CRC = "dex.crc.";
    private static final String KEY_DEX_NUMBER = "dex.number";
    private static final String KEY_DEX_TIME = "dex.time.";
    private static final String KEY_TIME_STAMP = "timestamp";
    private static final String LOCK_FILENAME = "MultiDex.lock";
    private static final int MAX_EXTRACT_ATTEMPTS = 3;
    private static final long NO_VALUE = -1;
    private static final String PREFS_FILE = "multidex.version";
    private static final String TAG = "MultiDex";
    private final FileLock cacheLock;
    private final File dexDir;
    private final FileChannel lockChannel;
    private final RandomAccessFile lockRaf;
    private final File sourceApk;
    private final long sourceCrc;

    public HISPj7KHQ7(File file, File file2) {
        Log.i(TAG, "MultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")");
        this.sourceApk = file;
        this.dexDir = file2;
        this.sourceCrc = DxDJysLV5r(file);
        File file3 = new File(file2, LOCK_FILENAME);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.lockRaf = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.lockChannel = channel;
            try {
                Log.i(TAG, "Blocking on lock " + file3.getPath());
                this.cacheLock = channel.lock();
                Log.i(TAG, file3.getPath() + " locked");
            } catch (IOException e) {
                e = e;
                Wja3o2vx62(this.lockChannel);
                throw e;
            } catch (RuntimeException e2) {
                e = e2;
                Wja3o2vx62(this.lockChannel);
                throw e;
            } catch (Error e3) {
                e = e3;
                Wja3o2vx62(this.lockChannel);
                throw e;
            }
        } catch (IOException e4) {
            e = e4;
            Wja3o2vx62(this.lockRaf);
            throw e;
        } catch (RuntimeException e5) {
            e = e5;
            Wja3o2vx62(this.lockRaf);
            throw e;
        } catch (Error e6) {
            e = e6;
            Wja3o2vx62(this.lockRaf);
            throw e;
        }
    }

    /* JADX INFO: finally extract failed */
    public static long DxDJysLV5r(File file) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, CampaignEx.JSON_KEY_AD_R);
        try {
            eyd3OXAZgV HISPj7KHQ7 = DxDJysLV5r.HISPj7KHQ7(randomAccessFile);
            CRC32 crc32 = new CRC32();
            long j = HISPj7KHQ7.Wja3o2vx62;
            randomAccessFile.seek(HISPj7KHQ7.HISPj7KHQ7);
            byte[] bArr = new byte[16384];
            int read = randomAccessFile.read(bArr, 0, (int) Math.min(Http2Stream.EMIT_BUFFER_SIZE, j));
            while (true) {
                if (read == -1) {
                    break;
                }
                crc32.update(bArr, 0, read);
                j -= (long) read;
                if (j == 0) {
                    break;
                }
                read = randomAccessFile.read(bArr, 0, (int) Math.min(Http2Stream.EMIT_BUFFER_SIZE, j));
            }
            long value = crc32.getValue();
            randomAccessFile.close();
            return value == -1 ? value - 1 : value;
        } catch (Throwable th) {
            randomAccessFile.close();
            throw th;
        }
    }

    public static void OooOOO(Context context, long j, long j2, ArrayList arrayList) {
        SharedPreferences.Editor edit = context.getSharedPreferences(PREFS_FILE, 4).edit();
        edit.putLong("timestamp", j);
        edit.putLong(KEY_CRC, j2);
        edit.putInt(KEY_DEX_NUMBER, arrayList.size() + 1);
        Iterator it2 = arrayList.iterator();
        int i = 2;
        while (it2.hasNext()) {
            MultiDexExtractor$ExtractedDex multiDexExtractor$ExtractedDex = (MultiDexExtractor$ExtractedDex) it2.next();
            edit.putLong(C2371HISPj7KHQ7.cWbN6pumKk(i, KEY_DEX_CRC), multiDexExtractor$ExtractedDex.crc);
            edit.putLong(KEY_DEX_TIME + i, multiDexExtractor$ExtractedDex.lastModified());
            i++;
        }
        edit.commit();
    }

    public static void Wja3o2vx62(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e) {
            Log.w(TAG, "Failed to close resource", e);
        }
    }

    public static void eyd3OXAZgV(ZipFile zipFile, ZipEntry zipEntry, File file, String str) {
        ZipOutputStream zipOutputStream;
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File createTempFile = File.createTempFile(C0810OooO0o.OooO0o("tmp-", str), ".zip", file.getParentFile());
        Log.i(TAG, "Extracting " + createTempFile.getPath());
        try {
            zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(createTempFile)));
            ZipEntry zipEntry2 = new ZipEntry("classes.dex");
            zipEntry2.setTime(zipEntry.getTime());
            zipOutputStream.putNextEntry(zipEntry2);
            byte[] bArr = new byte[16384];
            for (int read = inputStream.read(bArr); read != -1; read = inputStream.read(bArr)) {
                zipOutputStream.write(bArr, 0, read);
            }
            zipOutputStream.closeEntry();
            zipOutputStream.close();
            if (createTempFile.setReadOnly()) {
                Log.i(TAG, "Renaming to " + file.getPath());
                if (createTempFile.renameTo(file)) {
                    Wja3o2vx62(inputStream);
                    createTempFile.delete();
                    return;
                }
                throw new IOException("Failed to rename \"" + createTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            }
            throw new IOException("Failed to mark readonly \"" + createTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
        } catch (Throwable th) {
            Wja3o2vx62(inputStream);
            createTempFile.delete();
            throw th;
        }
    }

    public final ArrayList OooO0O0(Context context) {
        Log.i(TAG, "loading existing secondary dex files");
        String str = this.sourceApk.getName() + EXTRACTED_NAME_EXT;
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_FILE, 4);
        int i = sharedPreferences.getInt(KEY_DEX_NUMBER, 1);
        ArrayList arrayList = new ArrayList(i - 1);
        int i2 = 2;
        while (i2 <= i) {
            MultiDexExtractor$ExtractedDex multiDexExtractor$ExtractedDex = new MultiDexExtractor$ExtractedDex(this.dexDir, str + i2 + ".zip");
            if (multiDexExtractor$ExtractedDex.isFile()) {
                multiDexExtractor$ExtractedDex.crc = DxDJysLV5r(multiDexExtractor$ExtractedDex);
                long j = sharedPreferences.getLong(KEY_DEX_CRC + i2, -1);
                long j2 = sharedPreferences.getLong(KEY_DEX_TIME + i2, -1);
                long lastModified = multiDexExtractor$ExtractedDex.lastModified();
                if (j2 == lastModified && j == multiDexExtractor$ExtractedDex.crc) {
                    arrayList.add(multiDexExtractor$ExtractedDex);
                    i2++;
                } else {
                    StringBuilder sb = new StringBuilder("Invalid extracted dex: ");
                    sb.append(multiDexExtractor$ExtractedDex);
                    sb.append(" (key \"\"), expected modification time: ");
                    sb.append(j2);
                    OooOOO0.OooOOo(sb, ", modification time: ", lastModified, ", expected crc: ");
                    sb.append(j);
                    sb.append(", file crc: ");
                    sb.append(multiDexExtractor$ExtractedDex.crc);
                    throw new IOException(sb.toString());
                }
            } else {
                throw new IOException("Missing extracted secondary dex file '" + multiDexExtractor$ExtractedDex.getPath() + "'");
            }
        }
        return arrayList;
    }

    /* JADX WARNING: type inference failed for: r6v0, types: [java.io.FileFilter, java.lang.Object] */
    public final ArrayList OooO0oo() {
        MultiDexExtractor$ExtractedDex multiDexExtractor$ExtractedDex;
        boolean z;
        String str = this.sourceApk.getName() + EXTRACTED_NAME_EXT;
        File[] listFiles = this.dexDir.listFiles(new Object());
        String str2 = TAG;
        if (listFiles == null) {
            Log.w(str2, "Failed to list secondary dex dir content (" + this.dexDir.getPath() + ").");
        } else {
            for (File file : listFiles) {
                Log.i(str2, "Trying to delete old file " + file.getPath() + " of size " + file.length());
                if (!file.delete()) {
                    Log.w(str2, "Failed to delete old file " + file.getPath());
                } else {
                    Log.i(str2, "Deleted old file " + file.getPath());
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(this.sourceApk);
        try {
            int i = 2;
            ZipEntry entry = zipFile.getEntry(DEX_PREFIX + 2 + ".dex");
            while (entry != null) {
                multiDexExtractor$ExtractedDex = new MultiDexExtractor$ExtractedDex(this.dexDir, str + i + ".zip");
                arrayList.add(multiDexExtractor$ExtractedDex);
                Log.i(str2, "Extraction is needed for file " + multiDexExtractor$ExtractedDex);
                int i2 = 0;
                boolean z2 = false;
                while (i2 < 3 && !z2) {
                    int i3 = i2 + 1;
                    eyd3OXAZgV(zipFile, entry, multiDexExtractor$ExtractedDex, str);
                    multiDexExtractor$ExtractedDex.crc = DxDJysLV5r(multiDexExtractor$ExtractedDex);
                    z = true;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Extraction ");
                    sb.append(z ? AnalyticsEvents.PARAMETER_SHARE_OUTCOME_SUCCEEDED : d9.h.t);
                    sb.append(" '");
                    sb.append(multiDexExtractor$ExtractedDex.getAbsolutePath());
                    sb.append("': length ");
                    String str3 = str2;
                    try {
                        sb.append(multiDexExtractor$ExtractedDex.length());
                        sb.append(" - crc: ");
                        sb.append(multiDexExtractor$ExtractedDex.crc);
                        str2 = str3;
                        Log.i(str2, sb.toString());
                        if (!z) {
                            multiDexExtractor$ExtractedDex.delete();
                            if (multiDexExtractor$ExtractedDex.exists()) {
                                Log.w(str2, "Failed to delete corrupted secondary dex '" + multiDexExtractor$ExtractedDex.getPath() + "'");
                            }
                        }
                        int i4 = i3;
                        z2 = z;
                        i2 = i4;
                    } catch (Throwable th) {
                        th = th;
                        str2 = str3;
                        Throwable th2 = th;
                        try {
                            zipFile.close();
                        } catch (IOException e) {
                            Log.w(str2, "Failed to close resource", e);
                        }
                        throw th2;
                    }
                }
                if (z2) {
                    i++;
                    entry = zipFile.getEntry(DEX_PREFIX + i + ".dex");
                } else {
                    throw new IOException("Could not create zip file " + multiDexExtractor$ExtractedDex.getAbsolutePath() + " for secondary dex (" + i + ")");
                }
            }
            try {
                zipFile.close();
            } catch (IOException e2) {
                Log.w(str2, "Failed to close resource", e2);
            }
            return arrayList;
        } catch (IOException e3) {
            Log.w(str2, "Failed to read crc from " + multiDexExtractor$ExtractedDex.getAbsolutePath(), e3);
            z = false;
        } catch (Throwable th3) {
            th = th3;
            Throwable th22 = th;
            zipFile.close();
            throw th22;
        }
    }

    public final ArrayList OyIbF7L6XB(Context context, boolean z) {
        ArrayList arrayList;
        ArrayList OooO0oo;
        Log.i(TAG, "MultiDexExtractor.load(" + this.sourceApk.getPath() + ", " + z + ", )");
        if (this.cacheLock.isValid()) {
            if (!z) {
                File file = this.sourceApk;
                long j = this.sourceCrc;
                SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_FILE, 4);
                long j2 = sharedPreferences.getLong("timestamp", -1);
                long lastModified = file.lastModified();
                if (lastModified == -1) {
                    lastModified--;
                }
                if (j2 == lastModified && sharedPreferences.getLong(KEY_CRC, -1) == j) {
                    try {
                        arrayList = OooO0O0(context);
                    } catch (IOException e) {
                        Log.w(TAG, "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e);
                        OooO0oo = OooO0oo();
                        long lastModified2 = this.sourceApk.lastModified();
                        if (lastModified2 == -1) {
                            lastModified2--;
                        }
                        OooOOO(context, lastModified2, this.sourceCrc, OooO0oo);
                    }
                    Log.i(TAG, "load found " + arrayList.size() + " secondary dex files");
                    return arrayList;
                }
            }
            if (z) {
                Log.i(TAG, "Forced extraction must be performed.");
            } else {
                Log.i(TAG, "Detected that extraction must be performed.");
            }
            OooO0oo = OooO0oo();
            long lastModified3 = this.sourceApk.lastModified();
            if (lastModified3 == -1) {
                lastModified3--;
            }
            OooOOO(context, lastModified3, this.sourceCrc, OooO0oo);
            arrayList = OooO0oo;
            Log.i(TAG, "load found " + arrayList.size() + " secondary dex files");
            return arrayList;
        }
        throw new IllegalStateException("MultiDexExtractor was closed");
    }

    public final void close() {
        this.cacheLock.release();
        this.lockChannel.close();
        this.lockRaf.close();
    }
}
