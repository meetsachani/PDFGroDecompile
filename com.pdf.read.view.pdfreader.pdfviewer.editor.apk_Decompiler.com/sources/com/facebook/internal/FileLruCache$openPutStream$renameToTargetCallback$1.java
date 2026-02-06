package com.facebook.internal;

import java.io.File;

public final class FileLruCache$openPutStream$renameToTargetCallback$1 implements C3563OooO0Oo {
    public final /* synthetic */ String DxDJysLV5r;
    public final /* synthetic */ long HISPj7KHQ7;
    public final /* synthetic */ FileLruCache Wja3o2vx62;
    public final /* synthetic */ File eyd3OXAZgV;

    public FileLruCache$openPutStream$renameToTargetCallback$1(long j, FileLruCache fileLruCache, File file, String str) {
        this.HISPj7KHQ7 = j;
        this.Wja3o2vx62 = fileLruCache;
        this.eyd3OXAZgV = file;
        this.DxDJysLV5r = str;
    }

    public void onClose() {
        FileLruCache fileLruCache = this.Wja3o2vx62;
        int i = (this.HISPj7KHQ7 > fileLruCache.lastClearCacheTime.get() ? 1 : (this.HISPj7KHQ7 == fileLruCache.lastClearCacheTime.get() ? 0 : -1));
        File file = this.eyd3OXAZgV;
        if (i < 0) {
            file.delete();
        } else {
            FileLruCache.access$renameToTargetAndTrim(fileLruCache, this.DxDJysLV5r, file);
        }
    }
}
