package com.mbridge.msdk.playercommon.exoplayer2.upstream.cache;

import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.Cache;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.AtomicFile;
import com.mbridge.msdk.playercommon.exoplayer2.util.ReusableBufferedOutputStream;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Random;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

class CachedContentIndex {
    public static final String FILE_NAME = "cached_content_index.exi";
    private static final int FLAG_ENCRYPTED_INDEX = 1;
    private static final int VERSION = 2;
    private final AtomicFile atomicFile;
    private ReusableBufferedOutputStream bufferedOutputStream;
    private boolean changed;
    private final Cipher cipher;
    private final boolean encrypt;
    private final SparseArray<String> idToKey;
    private final HashMap<String, CachedContent> keyToContent;
    private final SecretKeySpec secretKeySpec;

    public CachedContentIndex(File file) {
        this(file, (byte[]) null);
    }

    private void add(CachedContent cachedContent) {
        this.keyToContent.put(cachedContent.key, cachedContent);
        this.idToKey.put(cachedContent.id, cachedContent.key);
    }

    private CachedContent addNew(String str) {
        CachedContent cachedContent = new CachedContent(getNewId(this.idToKey), str);
        add(cachedContent);
        this.changed = true;
        return cachedContent;
    }

    private static Cipher getCipher() throws NoSuchPaddingException, NoSuchAlgorithmException {
        if (Util.SDK_INT == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", BouncyCastleProvider.PROVIDER_NAME);
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    public static int getNewId(SparseArray<String> sparseArray) {
        int size = sparseArray.size();
        int i = 0;
        int keyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (keyAt >= 0) {
            return keyAt;
        }
        while (i < size && i == sparseArray.keyAt(i)) {
            i++;
        }
        return i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:53:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00a2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean readFile() {
        /*
            r9 = this;
            r0 = 0
            r1 = 0
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream     // Catch:{ IOException -> 0x00a0, all -> 0x0099 }
            com.mbridge.msdk.playercommon.exoplayer2.util.AtomicFile r3 = r9.atomicFile     // Catch:{ IOException -> 0x00a0, all -> 0x0099 }
            java.io.InputStream r3 = r3.openRead()     // Catch:{ IOException -> 0x00a0, all -> 0x0099 }
            r2.<init>(r3)     // Catch:{ IOException -> 0x00a0, all -> 0x0099 }
            java.io.DataInputStream r3 = new java.io.DataInputStream     // Catch:{ IOException -> 0x00a0, all -> 0x0099 }
            r3.<init>(r2)     // Catch:{ IOException -> 0x00a0, all -> 0x0099 }
            int r1 = r3.readInt()     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            if (r1 < 0) goto L_0x0095
            r4 = 2
            if (r1 <= r4) goto L_0x001d
            goto L_0x0095
        L_0x001d:
            int r5 = r3.readInt()     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            r6 = 1
            r5 = r5 & r6
            if (r5 == 0) goto L_0x0057
            javax.crypto.Cipher r5 = r9.cipher     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            if (r5 != 0) goto L_0x002d
            com.mbridge.msdk.playercommon.exoplayer2.util.Util.closeQuietly((java.io.Closeable) r3)
            return r0
        L_0x002d:
            r5 = 16
            byte[] r5 = new byte[r5]     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            r3.readFully(r5)     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            javax.crypto.spec.IvParameterSpec r7 = new javax.crypto.spec.IvParameterSpec     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            r7.<init>(r5)     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            javax.crypto.Cipher r5 = r9.cipher     // Catch:{ InvalidKeyException -> 0x0050, InvalidAlgorithmParameterException -> 0x004e }
            javax.crypto.spec.SecretKeySpec r8 = r9.secretKeySpec     // Catch:{ InvalidKeyException -> 0x0050, InvalidAlgorithmParameterException -> 0x004e }
            r5.init(r4, r8, r7)     // Catch:{ InvalidKeyException -> 0x0050, InvalidAlgorithmParameterException -> 0x004e }
            java.io.DataInputStream r4 = new java.io.DataInputStream     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            javax.crypto.CipherInputStream r5 = new javax.crypto.CipherInputStream     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            javax.crypto.Cipher r7 = r9.cipher     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            r5.<init>(r2, r7)     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            r4.<init>(r5)     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            r3 = r4
            goto L_0x005d
        L_0x004e:
            r1 = move-exception
            goto L_0x0051
        L_0x0050:
            r1 = move-exception
        L_0x0051:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            r2.<init>(r1)     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            throw r2     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
        L_0x0057:
            boolean r2 = r9.encrypt     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            if (r2 == 0) goto L_0x005d
            r9.changed = r6     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
        L_0x005d:
            int r2 = r3.readInt()     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            r4 = r0
            r5 = r4
        L_0x0063:
            if (r4 >= r2) goto L_0x0076
            com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CachedContent r7 = com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CachedContent.readFromStream(r1, r3)     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            r9.add(r7)     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            int r7 = r7.headerHashCode(r1)     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            int r5 = r5 + r7
            int r4 = r4 + 1
            goto L_0x0063
        L_0x0074:
            r0 = move-exception
            goto L_0x0091
        L_0x0076:
            int r1 = r3.readInt()     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            int r2 = r3.read()     // Catch:{ IOException -> 0x0093, all -> 0x0074 }
            r4 = -1
            if (r2 != r4) goto L_0x0083
            r2 = r6
            goto L_0x0084
        L_0x0083:
            r2 = r0
        L_0x0084:
            if (r1 != r5) goto L_0x008d
            if (r2 != 0) goto L_0x0089
            goto L_0x008d
        L_0x0089:
            com.mbridge.msdk.playercommon.exoplayer2.util.Util.closeQuietly((java.io.Closeable) r3)
            return r6
        L_0x008d:
            com.mbridge.msdk.playercommon.exoplayer2.util.Util.closeQuietly((java.io.Closeable) r3)
            return r0
        L_0x0091:
            r1 = r3
            goto L_0x009a
        L_0x0093:
            r1 = r3
            goto L_0x00a0
        L_0x0095:
            com.mbridge.msdk.playercommon.exoplayer2.util.Util.closeQuietly((java.io.Closeable) r3)
            return r0
        L_0x0099:
            r0 = move-exception
        L_0x009a:
            if (r1 == 0) goto L_0x009f
            com.mbridge.msdk.playercommon.exoplayer2.util.Util.closeQuietly((java.io.Closeable) r1)
        L_0x009f:
            throw r0
        L_0x00a0:
            if (r1 == 0) goto L_0x00a5
            com.mbridge.msdk.playercommon.exoplayer2.util.Util.closeQuietly((java.io.Closeable) r1)
        L_0x00a5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CachedContentIndex.readFile():boolean");
    }

    private void writeFile() throws Cache.CacheException {
        DataOutputStream dataOutputStream;
        Throwable th;
        Throwable th2;
        IOException e;
        DataOutputStream dataOutputStream2 = null;
        try {
            OutputStream startWrite = this.atomicFile.startWrite();
            ReusableBufferedOutputStream reusableBufferedOutputStream = this.bufferedOutputStream;
            if (reusableBufferedOutputStream == null) {
                this.bufferedOutputStream = new ReusableBufferedOutputStream(startWrite);
            } else {
                reusableBufferedOutputStream.reset(startWrite);
            }
            dataOutputStream = new DataOutputStream(this.bufferedOutputStream);
            try {
                dataOutputStream.writeInt(2);
                dataOutputStream.writeInt(this.encrypt ? 1 : 0);
                if (this.encrypt) {
                    byte[] bArr = new byte[16];
                    new Random().nextBytes(bArr);
                    dataOutputStream.write(bArr);
                    try {
                        this.cipher.init(1, this.secretKeySpec, new IvParameterSpec(bArr));
                        dataOutputStream.flush();
                        dataOutputStream = new DataOutputStream(new CipherOutputStream(this.bufferedOutputStream, this.cipher));
                    } catch (InvalidKeyException e2) {
                        e = e2;
                        throw new IllegalStateException(e);
                    } catch (InvalidAlgorithmParameterException e3) {
                        e = e3;
                        throw new IllegalStateException(e);
                    }
                }
            } catch (IOException e4) {
                e = e4;
                try {
                    throw new Cache.CacheException((Throwable) e);
                } catch (Throwable th3) {
                    DataOutputStream dataOutputStream3 = dataOutputStream;
                    th2 = th3;
                    dataOutputStream2 = dataOutputStream3;
                    Throwable th4 = th2;
                    dataOutputStream = dataOutputStream2;
                    th = th4;
                    Util.closeQuietly((Closeable) dataOutputStream);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                Util.closeQuietly((Closeable) dataOutputStream);
                throw th;
            }
            try {
                dataOutputStream.writeInt(this.keyToContent.size());
                int i = 0;
                for (CachedContent next : this.keyToContent.values()) {
                    next.writeToStream(dataOutputStream);
                    i += next.headerHashCode(2);
                }
                dataOutputStream.writeInt(i);
                this.atomicFile.endWrite(dataOutputStream);
                Util.closeQuietly((Closeable) null);
            } catch (IOException e5) {
                DataOutputStream dataOutputStream4 = dataOutputStream;
                e = e5;
                dataOutputStream2 = dataOutputStream4;
                IOException iOException = e;
                dataOutputStream = dataOutputStream2;
                e = iOException;
                throw new Cache.CacheException((Throwable) e);
            }
        } catch (IOException e6) {
            e = e6;
            IOException iOException2 = e;
            dataOutputStream = dataOutputStream2;
            e = iOException2;
            throw new Cache.CacheException((Throwable) e);
        } catch (Throwable th6) {
            th2 = th6;
            Throwable th42 = th2;
            dataOutputStream = dataOutputStream2;
            th = th42;
            Util.closeQuietly((Closeable) dataOutputStream);
            throw th;
        }
    }

    public void applyContentMetadataMutations(String str, ContentMetadataMutations contentMetadataMutations) {
        if (getOrAdd(str).applyMetadataMutations(contentMetadataMutations)) {
            this.changed = true;
        }
    }

    public int assignIdForKey(String str) {
        return getOrAdd(str).id;
    }

    public CachedContent get(String str) {
        return this.keyToContent.get(str);
    }

    public Collection<CachedContent> getAll() {
        return this.keyToContent.values();
    }

    public ContentMetadata getContentMetadata(String str) {
        CachedContent cachedContent = get(str);
        return cachedContent != null ? cachedContent.getMetadata() : DefaultContentMetadata.EMPTY;
    }

    public String getKeyForId(int i) {
        return this.idToKey.get(i);
    }

    public Set<String> getKeys() {
        return this.keyToContent.keySet();
    }

    public CachedContent getOrAdd(String str) {
        CachedContent cachedContent = this.keyToContent.get(str);
        return cachedContent == null ? addNew(str) : cachedContent;
    }

    public void load() {
        Assertions.checkState(!this.changed);
        if (!readFile()) {
            this.atomicFile.delete();
            this.keyToContent.clear();
            this.idToKey.clear();
        }
    }

    public void maybeRemove(String str) {
        CachedContent cachedContent = this.keyToContent.get(str);
        if (cachedContent != null && cachedContent.isEmpty() && !cachedContent.isLocked()) {
            this.keyToContent.remove(str);
            this.idToKey.remove(cachedContent.id);
            this.changed = true;
        }
    }

    public void removeEmpty() {
        int size = this.keyToContent.size();
        String[] strArr = new String[size];
        this.keyToContent.keySet().toArray(strArr);
        for (int i = 0; i < size; i++) {
            maybeRemove(strArr[i]);
        }
    }

    public void store() throws Cache.CacheException {
        if (this.changed) {
            writeFile();
            this.changed = false;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public CachedContentIndex(File file, byte[] bArr) {
        this(file, bArr, bArr != null);
    }

    public CachedContentIndex(File file, byte[] bArr, boolean z) {
        this.encrypt = z;
        boolean z2 = true;
        if (bArr != null) {
            Assertions.checkArgument(bArr.length != 16 ? false : z2);
            try {
                this.cipher = getCipher();
                this.secretKeySpec = new SecretKeySpec(bArr, "AES");
            } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                throw new IllegalStateException(e);
            }
        } else {
            Assertions.checkState(!z);
            this.cipher = null;
            this.secretKeySpec = null;
        }
        this.keyToContent = new HashMap<>();
        this.idToKey = new SparseArray<>();
        this.atomicFile = new AtomicFile(new File(file, FILE_NAME));
    }
}
