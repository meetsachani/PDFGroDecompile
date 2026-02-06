package com.facebook.internal;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.facebook.internal.ImageRequest;
import com.facebook.internal.WorkQueue;
import com.facebook.share.internal.ShareConstants;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ImageDownloader {
    private static final int CACHE_READ_QUEUE_MAX_CONCURRENT = 2;
    private static final int DOWNLOAD_QUEUE_MAX_CONCURRENT = 8;
    @NotNull
    public static final ImageDownloader INSTANCE = new Object();
    @NotNull
    private static final WorkQueue cacheReadQueue = new WorkQueue(2, (Executor) null, 2, (C8263OyIbF7L6XB) null);
    @NotNull
    private static final WorkQueue downloadQueue = new WorkQueue(8, (Executor) null, 2, (C8263OyIbF7L6XB) null);
    @Nullable
    private static Handler handler;
    @NotNull
    private static final Map<RequestKey, DownloaderContext> pendingRequests = new HashMap();

    public static final class DownloaderContext {
        private boolean isCancelled;
        @NotNull
        private ImageRequest request;
        @Nullable
        private WorkQueue.WorkItem workItem;

        public DownloaderContext(@NotNull ImageRequest imageRequest) {
            C8255OooO0o0.OooOOO0(imageRequest, "request");
            this.request = imageRequest;
        }

        @NotNull
        public final ImageRequest getRequest() {
            return this.request;
        }

        @Nullable
        public final WorkQueue.WorkItem getWorkItem() {
            return this.workItem;
        }

        public final boolean isCancelled() {
            return this.isCancelled;
        }

        public final void setCancelled(boolean z) {
            this.isCancelled = z;
        }

        public final void setRequest(@NotNull ImageRequest imageRequest) {
            C8255OooO0o0.OooOOO0(imageRequest, "<set-?>");
            this.request = imageRequest;
        }

        public final void setWorkItem(@Nullable WorkQueue.WorkItem workItem2) {
            this.workItem = workItem2;
        }
    }

    public static final class RequestKey {
        @NotNull
        public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
        private static final int HASH_MULTIPLIER = 37;
        private static final int HASH_SEED = 29;
        @NotNull
        private Object tag;
        @NotNull
        private Uri uri;

        public static final class Companion {
            public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            }
        }

        public RequestKey(@NotNull Uri uri2, @NotNull Object obj) {
            C8255OooO0o0.OooOOO0(uri2, ShareConstants.MEDIA_URI);
            C8255OooO0o0.OooOOO0(obj, "tag");
            this.uri = uri2;
            this.tag = obj;
        }

        public boolean equals(@Nullable Object obj) {
            if (obj == null || !(obj instanceof RequestKey)) {
                return false;
            }
            RequestKey requestKey = (RequestKey) obj;
            return requestKey.uri == this.uri && requestKey.tag == this.tag;
        }

        @NotNull
        public final Object getTag() {
            return this.tag;
        }

        @NotNull
        public final Uri getUri() {
            return this.uri;
        }

        public int hashCode() {
            return this.tag.hashCode() + ((this.uri.hashCode() + 1073) * 37);
        }

        public final void setTag(@NotNull Object obj) {
            C8255OooO0o0.OooOOO0(obj, "<set-?>");
            this.tag = obj;
        }

        public final void setUri(@NotNull Uri uri2) {
            C8255OooO0o0.OooOOO0(uri2, "<set-?>");
            this.uri = uri2;
        }
    }

    public static void HISPj7KHQ7(ImageRequest imageRequest, RequestKey requestKey, WorkQueue workQueue, Runnable runnable) {
        Map<RequestKey, DownloaderContext> map = pendingRequests;
        synchronized (map) {
            DownloaderContext downloaderContext = new DownloaderContext(imageRequest);
            map.put(requestKey, downloaderContext);
            downloaderContext.setWorkItem(WorkQueue.addActiveWorkItem$default(workQueue, runnable, false, 2, (Object) null));
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: android.graphics.Bitmap} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.io.IOException} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARNING: type inference failed for: r1v3, types: [java.io.Closeable] */
    /* JADX WARNING: type inference failed for: r1v4 */
    /* JADX WARNING: type inference failed for: r1v5 */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x006c, code lost:
        r10 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x006f, code lost:
        r5 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00bb, code lost:
        r2 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00c4, code lost:
        r2 = e;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x006c A[ExcHandler: all (th java.lang.Throwable), Splitter:B:3:0x001e] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void access$download(com.facebook.internal.ImageDownloader r10, com.facebook.internal.ImageDownloader.RequestKey r11) {
        /*
            r10.getClass()
            r0 = 0
            r1 = 0
            r2 = 1
            java.net.URL r3 = new java.net.URL     // Catch:{ IOException -> 0x00df, all -> 0x00dc }
            android.net.Uri r4 = r11.getUri()     // Catch:{ IOException -> 0x00df, all -> 0x00dc }
            java.lang.String r4 = r4.toString()     // Catch:{ IOException -> 0x00df, all -> 0x00dc }
            r3.<init>(r4)     // Catch:{ IOException -> 0x00df, all -> 0x00dc }
            java.net.URLConnection r3 = r3.openConnection()     // Catch:{ IOException -> 0x00df, all -> 0x00dc }
            java.lang.String r4 = "null cannot be cast to non-null type java.net.HttpURLConnection"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r3, r4)     // Catch:{ IOException -> 0x00df, all -> 0x00dc }
            java.net.HttpURLConnection r3 = (java.net.HttpURLConnection) r3     // Catch:{ IOException -> 0x00df, all -> 0x00dc }
            r3.setInstanceFollowRedirects(r0)     // Catch:{ IOException -> 0x006f, all -> 0x006c }
            int r4 = r3.getResponseCode()     // Catch:{ IOException -> 0x006f, all -> 0x006c }
            r5 = 200(0xc8, float:2.8E-43)
            if (r4 == r5) goto L_0x00ca
            r5 = 301(0x12d, float:4.22E-43)
            if (r4 == r5) goto L_0x0073
            r5 = 302(0x12e, float:4.23E-43)
            if (r4 == r5) goto L_0x0073
            java.io.InputStream r4 = r3.getErrorStream()     // Catch:{ IOException -> 0x006f, all -> 0x006c }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0053, all -> 0x004f }
            r5.<init>()     // Catch:{ IOException -> 0x0053, all -> 0x004f }
            if (r4 == 0) goto L_0x005a
            java.io.InputStreamReader r6 = new java.io.InputStreamReader     // Catch:{ IOException -> 0x0053, all -> 0x004f }
            r6.<init>(r4)     // Catch:{ IOException -> 0x0053, all -> 0x004f }
            r7 = 128(0x80, float:1.794E-43)
            char[] r8 = new char[r7]     // Catch:{ IOException -> 0x0053, all -> 0x004f }
        L_0x0045:
            int r9 = r6.read(r8, r0, r7)     // Catch:{ IOException -> 0x0053, all -> 0x004f }
            if (r9 <= 0) goto L_0x0056
            r5.append(r8, r0, r9)     // Catch:{ IOException -> 0x0053, all -> 0x004f }
            goto L_0x0045
        L_0x004f:
            r10 = move-exception
            r1 = r4
            goto L_0x00e3
        L_0x0053:
            r5 = move-exception
            goto L_0x00ea
        L_0x0056:
            com.facebook.internal.Utility.closeQuietly(r6)     // Catch:{ IOException -> 0x0053, all -> 0x004f }
            goto L_0x005f
        L_0x005a:
            java.lang.String r6 = "Unexpected error while downloading an image."
            r5.append(r6)     // Catch:{ IOException -> 0x0053, all -> 0x004f }
        L_0x005f:
            com.facebook.FacebookException r6 = new com.facebook.FacebookException     // Catch:{ IOException -> 0x0053, all -> 0x004f }
            java.lang.String r5 = r5.toString()     // Catch:{ IOException -> 0x0053, all -> 0x004f }
            r6.<init>((java.lang.String) r5)     // Catch:{ IOException -> 0x0053, all -> 0x004f }
            r5 = r1
        L_0x0069:
            r1 = r4
            goto L_0x00d4
        L_0x006c:
            r10 = move-exception
            goto L_0x00e3
        L_0x006f:
            r5 = move-exception
        L_0x0070:
            r4 = r1
            goto L_0x00ea
        L_0x0073:
            java.lang.String r2 = "location"
            java.lang.String r2 = r3.getHeaderField(r2)     // Catch:{ IOException -> 0x00bf, all -> 0x006c }
            boolean r4 = com.facebook.internal.Utility.isNullOrEmpty((java.lang.String) r2)     // Catch:{ IOException -> 0x00bf, all -> 0x006c }
            if (r4 != 0) goto L_0x00c6
            android.net.Uri r2 = android.net.Uri.parse(r2)     // Catch:{ IOException -> 0x00bf, all -> 0x006c }
            android.net.Uri r4 = r11.getUri()     // Catch:{ IOException -> 0x00bf, all -> 0x006c }
            com.facebook.internal.UrlRedirectCache.cacheUriRedirect(r4, r2)     // Catch:{ IOException -> 0x00bf, all -> 0x006c }
            java.util.Map<com.facebook.internal.ImageDownloader$RequestKey, com.facebook.internal.ImageDownloader$DownloaderContext> r4 = pendingRequests     // Catch:{ IOException -> 0x00c4, all -> 0x006c }
            monitor-enter(r4)     // Catch:{ IOException -> 0x00c4, all -> 0x006c }
            java.lang.Object r5 = r4.remove(r11)     // Catch:{ all -> 0x00c1 }
            com.facebook.internal.ImageDownloader$DownloaderContext r5 = (com.facebook.internal.ImageDownloader.DownloaderContext) r5     // Catch:{ all -> 0x00c1 }
            monitor-exit(r4)     // Catch:{ IOException -> 0x00c4, all -> 0x006c }
            if (r5 == 0) goto L_0x00c6
            boolean r4 = r5.isCancelled()     // Catch:{ IOException -> 0x00bf, all -> 0x006c }
            if (r4 != 0) goto L_0x00c6
            com.facebook.internal.ImageRequest r4 = r5.getRequest()     // Catch:{ IOException -> 0x00bf, all -> 0x006c }
            com.facebook.internal.ImageDownloader$RequestKey r5 = new com.facebook.internal.ImageDownloader$RequestKey     // Catch:{ IOException -> 0x00bf, all -> 0x006c }
            java.lang.String r6 = "redirectUri"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r6)     // Catch:{ IOException -> 0x00bf, all -> 0x006c }
            java.lang.Object r6 = r11.getTag()     // Catch:{ IOException -> 0x00bf, all -> 0x006c }
            r5.<init>(r2, r6)     // Catch:{ IOException -> 0x00bf, all -> 0x006c }
            com.facebook.internal.WorkQueue r2 = cacheReadQueue     // Catch:{ IOException -> 0x00bb, all -> 0x006c }
            com.facebook.internal.OooO0oO r6 = new com.facebook.internal.OooO0oO     // Catch:{ IOException -> 0x00bb, all -> 0x006c }
            r6.<init>(r5, r0)     // Catch:{ IOException -> 0x00bb, all -> 0x006c }
            HISPj7KHQ7(r4, r5, r2, r6)     // Catch:{ IOException -> 0x00bb, all -> 0x006c }
            goto L_0x00c6
        L_0x00b9:
            r5 = r2
            goto L_0x00bd
        L_0x00bb:
            r2 = move-exception
            goto L_0x00b9
        L_0x00bd:
            r2 = r0
            goto L_0x0070
        L_0x00bf:
            r5 = move-exception
            goto L_0x00bd
        L_0x00c1:
            r2 = move-exception
            monitor-exit(r4)     // Catch:{ IOException -> 0x00c4, all -> 0x006c }
            throw r2     // Catch:{ IOException -> 0x00c4, all -> 0x006c }
        L_0x00c4:
            r2 = move-exception
            goto L_0x00b9
        L_0x00c6:
            r2 = r0
            r5 = r1
            r6 = r5
            goto L_0x00d4
        L_0x00ca:
            java.io.InputStream r4 = com.facebook.internal.ImageResponseCache.interceptAndCacheImageStream(r3)     // Catch:{ IOException -> 0x006f, all -> 0x006c }
            android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeStream(r4)     // Catch:{ IOException -> 0x0053, all -> 0x004f }
            r6 = r1
            goto L_0x0069
        L_0x00d4:
            com.facebook.internal.Utility.closeQuietly(r1)
            com.facebook.internal.Utility.disconnectQuietly(r3)
            r1 = r5
            goto L_0x00f1
        L_0x00dc:
            r10 = move-exception
            r3 = r1
            goto L_0x00e3
        L_0x00df:
            r5 = move-exception
            r3 = r1
            r4 = r3
            goto L_0x00ea
        L_0x00e3:
            com.facebook.internal.Utility.closeQuietly(r1)
            com.facebook.internal.Utility.disconnectQuietly(r3)
            throw r10
        L_0x00ea:
            com.facebook.internal.Utility.closeQuietly(r4)
            com.facebook.internal.Utility.disconnectQuietly(r3)
            r6 = r5
        L_0x00f1:
            if (r2 == 0) goto L_0x00f6
            r10.Wja3o2vx62(r11, r6, r1, r0)
        L_0x00f6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.ImageDownloader.access$download(com.facebook.internal.ImageDownloader, com.facebook.internal.ImageDownloader$RequestKey):void");
    }

    public static final void access$readFromCache(ImageDownloader imageDownloader, RequestKey requestKey, boolean z) {
        InputStream inputStream;
        DownloaderContext remove;
        Uri redirectedUri;
        imageDownloader.getClass();
        ImageRequest imageRequest = null;
        boolean z2 = false;
        if (!z || (redirectedUri = UrlRedirectCache.getRedirectedUri(requestKey.getUri())) == null) {
            inputStream = null;
        } else {
            inputStream = ImageResponseCache.getCachedImageStream(redirectedUri);
            if (inputStream != null) {
                z2 = true;
            }
        }
        if (!z2) {
            inputStream = ImageResponseCache.getCachedImageStream(requestKey.getUri());
        }
        if (inputStream != null) {
            Bitmap decodeStream = BitmapFactory.decodeStream(inputStream);
            Utility.closeQuietly(inputStream);
            imageDownloader.Wja3o2vx62(requestKey, (Exception) null, decodeStream, z2);
            return;
        }
        Map<RequestKey, DownloaderContext> map = pendingRequests;
        synchronized (map) {
            remove = map.remove(requestKey);
        }
        if (remove != null) {
            imageRequest = remove.getRequest();
        }
        if (remove != null && !remove.isCancelled() && imageRequest != null) {
            HISPj7KHQ7(imageRequest, requestKey, downloadQueue, new C3566OooO0oo(requestKey));
        }
    }

    public static final boolean cancelRequest(@NotNull ImageRequest imageRequest) {
        boolean z;
        C8255OooO0o0.OooOOO0(imageRequest, "request");
        RequestKey requestKey = new RequestKey(imageRequest.getImageUri(), imageRequest.getCallerTag());
        Map<RequestKey, DownloaderContext> map = pendingRequests;
        synchronized (map) {
            try {
                DownloaderContext downloaderContext = map.get(requestKey);
                if (downloaderContext != null) {
                    WorkQueue.WorkItem workItem = downloaderContext.getWorkItem();
                    z = true;
                    if (workItem == null || !workItem.cancel()) {
                        downloaderContext.setCancelled(true);
                    } else {
                        map.remove(requestKey);
                    }
                } else {
                    z = false;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public static final void clearCache() {
        ImageResponseCache.clearCache();
        UrlRedirectCache.clearCache();
    }

    public static final void downloadAsync(@Nullable ImageRequest imageRequest) {
        if (imageRequest != null) {
            RequestKey requestKey = new RequestKey(imageRequest.getImageUri(), imageRequest.getCallerTag());
            Map<RequestKey, DownloaderContext> map = pendingRequests;
            synchronized (map) {
                try {
                    DownloaderContext downloaderContext = map.get(requestKey);
                    if (downloaderContext != null) {
                        downloaderContext.setRequest(imageRequest);
                        downloaderContext.setCancelled(false);
                        WorkQueue.WorkItem workItem = downloaderContext.getWorkItem();
                        if (workItem != null) {
                            workItem.moveToFront();
                            Unit unit = Unit.INSTANCE;
                        }
                    } else {
                        ImageDownloader imageDownloader = INSTANCE;
                        boolean isCachedRedirectAllowed = imageRequest.isCachedRedirectAllowed();
                        imageDownloader.getClass();
                        HISPj7KHQ7(imageRequest, requestKey, cacheReadQueue, new C3565OooO0oO(requestKey, isCachedRedirectAllowed));
                        Unit unit2 = Unit.INSTANCE;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final void prioritizeRequest(@NotNull ImageRequest imageRequest) {
        WorkQueue.WorkItem workItem;
        C8255OooO0o0.OooOOO0(imageRequest, "request");
        RequestKey requestKey = new RequestKey(imageRequest.getImageUri(), imageRequest.getCallerTag());
        Map<RequestKey, DownloaderContext> map = pendingRequests;
        synchronized (map) {
            try {
                DownloaderContext downloaderContext = map.get(requestKey);
                if (!(downloaderContext == null || (workItem = downloaderContext.getWorkItem()) == null)) {
                    workItem.moveToFront();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Wja3o2vx62(RequestKey requestKey, Exception exc, Bitmap bitmap, boolean z) {
        DownloaderContext remove;
        Handler handler2;
        Map<RequestKey, DownloaderContext> map = pendingRequests;
        synchronized (map) {
            remove = map.remove(requestKey);
        }
        if (remove != null && !remove.isCancelled()) {
            ImageRequest request = remove.getRequest();
            ImageRequest.Callback callback = request != null ? request.getCallback() : null;
            if (callback != null) {
                synchronized (this) {
                    try {
                        if (handler == null) {
                            handler = new Handler(Looper.getMainLooper());
                        }
                        handler2 = handler;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (handler2 != null) {
                    handler2.post(new OooO0o(0, request, exc, bitmap, callback, z));
                }
            }
        }
    }

    @NotNull
    public final Map<RequestKey, DownloaderContext> getPendingRequests() {
        return pendingRequests;
    }
}
