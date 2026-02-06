package oOOO0O0O.o000oo0o;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.os.Handler;
import com.facebook.appevents.DxDJysLV5r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o000OoOo.C1465BsUTWEAMAI;
import oOOO0O0O.o000OoOo.C1468OooO00o;
import oOOO0O0O.o000OoOo.C1469OooO0O0;
import oOOO0O0O.o000OoOo.C1476R7N8DF4OVS;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

/* renamed from: oOOO0O0O.o000oo0o.OooOo0  reason: case insensitive filesystem */
public final class C1779OooOo0 implements C1771OooO0o0 {
    private static final String S_TRACE_BUILD_TYPEFACE = "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface";
    public C4651Wja3o2vx62 HISPj7KHQ7;
    private final Context mContext;
    private Executor mExecutor;
    private final OooOo00 mFontProviderHelper;
    private final Object mLock = new Object();
    private Handler mMainHandler;
    private Runnable mMainHandlerLoadCallback;
    private ThreadPoolExecutor mMyThreadPoolExecutor;
    private ContentObserver mObserver;
    private final C1476R7N8DF4OVS mRequest;
    private C1780OooOo0O mRetryPolicy;

    public C1779OooOo0(Context context, C1476R7N8DF4OVS r7n8df4ovs, OooOo00 oooOo00) {
        eyd3OXAZgV.OooO0Oo(context, "Context cannot be null");
        this.mContext = context.getApplicationContext();
        this.mRequest = r7n8df4ovs;
        this.mFontProviderHelper = oooOo00;
    }

    public final C1469OooO0O0 BsUTWEAMAI() {
        try {
            OooOo00 oooOo00 = this.mFontProviderHelper;
            Context context = this.mContext;
            C1476R7N8DF4OVS r7n8df4ovs = this.mRequest;
            oooOo00.getClass();
            Object[] objArr = {r7n8df4ovs};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            C1468OooO00o HISPj7KHQ72 = C1465BsUTWEAMAI.HISPj7KHQ7(context, Collections.unmodifiableList(arrayList));
            if (HISPj7KHQ72.eyd3OXAZgV() == 0) {
                C1469OooO0O0[] HISPj7KHQ73 = HISPj7KHQ72.HISPj7KHQ7();
                if (HISPj7KHQ73 != null && HISPj7KHQ73.length != 0) {
                    return HISPj7KHQ73[0];
                }
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            throw new RuntimeException("fetchFonts failed (" + HISPj7KHQ72.eyd3OXAZgV() + ")");
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("provider not found", e);
        }
    }

    public final void DxDJysLV5r() {
        synchronized (this.mLock) {
            try {
                if (this.HISPj7KHQ7 != null) {
                    if (this.mExecutor == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15, TimeUnit.SECONDS, new LinkedBlockingDeque(), new C1767HISPj7KHQ7("emojiCompat", 0));
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                        this.mMyThreadPoolExecutor = threadPoolExecutor;
                        this.mExecutor = threadPoolExecutor;
                    }
                    this.mExecutor.execute(new DxDJysLV5r(this, 19));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void HISPj7KHQ7(C4651Wja3o2vx62 wja3o2vx62) {
        synchronized (this.mLock) {
            this.HISPj7KHQ7 = wja3o2vx62;
        }
        DxDJysLV5r();
    }

    public final void R7N8DF4OVS(ThreadPoolExecutor threadPoolExecutor) {
        synchronized (this.mLock) {
            this.mExecutor = threadPoolExecutor;
        }
    }

    public final void Wja3o2vx62() {
        synchronized (this.mLock) {
            try {
                this.HISPj7KHQ7 = null;
                ContentObserver contentObserver = this.mObserver;
                if (contentObserver != null) {
                    OooOo00 oooOo00 = this.mFontProviderHelper;
                    Context context = this.mContext;
                    oooOo00.getClass();
                    context.getContentResolver().unregisterContentObserver(contentObserver);
                    this.mObserver = null;
                }
                Handler handler = this.mMainHandler;
                if (handler != null) {
                    handler.removeCallbacks(this.mMainHandlerLoadCallback);
                }
                this.mMainHandler = null;
                ThreadPoolExecutor threadPoolExecutor = this.mMyThreadPoolExecutor;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.mExecutor = null;
                this.mMyThreadPoolExecutor = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:?, code lost:
        r1 = BsUTWEAMAI();
        r2 = r1.HISPj7KHQ7();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0018, code lost:
        if (r2 != 2) goto L_0x0025;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001a, code lost:
        r3 = r4.mLock;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001c, code lost:
        monitor-enter(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        monitor-exit(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0022, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0025, code lost:
        if (r2 != 0) goto L_0x008a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        r2 = oOOO0O0O.o000OoOO.C1459OyIbF7L6XB.HISPj7KHQ7;
        android.os.Trace.beginSection(S_TRACE_BUILD_TYPEFACE);
        r0 = r4.mFontProviderHelper;
        r2 = r4.mContext;
        r0.getClass();
        r0 = oOOO0O0O.o000Oo00.SJowARcXwM.HISPj7KHQ7(r2, new oOOO0O0O.o000OoOo.C1469OooO0O0[]{r1}, 0);
        r1 = oOOO0O0O.o000Oo00.C1451OooO0o0.BsUTWEAMAI(r4.mContext, r1.eyd3OXAZgV());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0048, code lost:
        if (r1 == null) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x004a, code lost:
        if (r0 == null) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        android.os.Trace.beginSection("EmojiCompat.MetadataRepo.create");
        r2 = new oOOO0O0O.o000oo0o.C1786OooOoo0(r0, oOOO0O0O.o000oo0o.C1782OooOoO.HISPj7KHQ7(r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        android.os.Trace.endSection();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
        android.os.Trace.endSection();
        r0 = r4.mLock;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0062, code lost:
        monitor-enter(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:?, code lost:
        r1 = r4.HISPj7KHQ7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0065, code lost:
        if (r1 == null) goto L_0x006d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0067, code lost:
        r1.OoooO0(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x006b, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x006d, code lost:
        monitor-exit(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:?, code lost:
        Wja3o2vx62();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:?, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0074, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        r1 = oOOO0O0O.o000OoOO.C1459OyIbF7L6XB.HISPj7KHQ7;
        android.os.Trace.endSection();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x007a, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0082, code lost:
        throw new java.lang.RuntimeException("Unable to open file.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0083, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:?, code lost:
        r1 = oOOO0O0O.o000OoOO.C1459OyIbF7L6XB.HISPj7KHQ7;
        android.os.Trace.endSection();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0089, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00a0, code lost:
        throw new java.lang.RuntimeException("fetchFonts result is not OK. (" + r2 + ")");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00a3, code lost:
        monitor-enter(r4.mLock);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:?, code lost:
        r1 = r4.HISPj7KHQ7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00a6, code lost:
        if (r1 != null) goto L_0x00a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x00a8, code lost:
        r1.OoooO00(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x00ac, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x00af, code lost:
        Wja3o2vx62();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x00b4, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void eyd3OXAZgV() {
        /*
            r4 = this;
            java.lang.String r0 = "fetchFonts result is not OK. ("
            java.lang.Object r1 = r4.mLock
            monitor-enter(r1)
            oOOO0O0O.o0Oo0Oo.Wja3o2vx62 r2 = r4.HISPj7KHQ7     // Catch:{ all -> 0x000b }
            if (r2 != 0) goto L_0x000e
            monitor-exit(r1)     // Catch:{ all -> 0x000b }
            return
        L_0x000b:
            r0 = move-exception
            goto L_0x00b5
        L_0x000e:
            monitor-exit(r1)     // Catch:{ all -> 0x000b }
            oOOO0O0O.o000OoOo.OooO0O0 r1 = r4.BsUTWEAMAI()     // Catch:{ all -> 0x0022 }
            int r2 = r1.HISPj7KHQ7()     // Catch:{ all -> 0x0022 }
            r3 = 2
            if (r2 != r3) goto L_0x0025
            java.lang.Object r3 = r4.mLock     // Catch:{ all -> 0x0022 }
            monitor-enter(r3)     // Catch:{ all -> 0x0022 }
            monitor-exit(r3)     // Catch:{ all -> 0x001f }
            goto L_0x0025
        L_0x001f:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x001f }
            throw r0     // Catch:{ all -> 0x0022 }
        L_0x0022:
            r0 = move-exception
            goto L_0x00a1
        L_0x0025:
            if (r2 != 0) goto L_0x008a
            java.lang.String r0 = "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface"
            int r2 = oOOO0O0O.o000OoOO.C1459OyIbF7L6XB.HISPj7KHQ7     // Catch:{ all -> 0x0083 }
            android.os.Trace.beginSection(r0)     // Catch:{ all -> 0x0083 }
            oOOO0O0O.o000oo0o.OooOo00 r0 = r4.mFontProviderHelper     // Catch:{ all -> 0x0083 }
            android.content.Context r2 = r4.mContext     // Catch:{ all -> 0x0083 }
            r0.getClass()     // Catch:{ all -> 0x0083 }
            oOOO0O0O.o000OoOo.OooO0O0[] r0 = new oOOO0O0O.o000OoOo.C1469OooO0O0[]{r1}     // Catch:{ all -> 0x0083 }
            r3 = 0
            android.graphics.Typeface r0 = oOOO0O0O.o000Oo00.SJowARcXwM.HISPj7KHQ7(r2, r0, r3)     // Catch:{ all -> 0x0083 }
            android.content.Context r2 = r4.mContext     // Catch:{ all -> 0x0083 }
            android.net.Uri r1 = r1.eyd3OXAZgV()     // Catch:{ all -> 0x0083 }
            java.nio.MappedByteBuffer r1 = oOOO0O0O.o000Oo00.C1451OooO0o0.BsUTWEAMAI(r2, r1)     // Catch:{ all -> 0x0083 }
            if (r1 == 0) goto L_0x007b
            if (r0 == 0) goto L_0x007b
            java.lang.String r2 = "EmojiCompat.MetadataRepo.create"
            android.os.Trace.beginSection(r2)     // Catch:{ all -> 0x0074 }
            oOOO0O0O.o000oo0o.OooOoo0 r2 = new oOOO0O0O.o000oo0o.OooOoo0     // Catch:{ all -> 0x0074 }
            oOOO0O0O.o000oo.Wja3o2vx62 r1 = oOOO0O0O.o000oo0o.C1782OooOoO.HISPj7KHQ7(r1)     // Catch:{ all -> 0x0074 }
            r2.<init>(r0, r1)     // Catch:{ all -> 0x0074 }
            android.os.Trace.endSection()     // Catch:{ all -> 0x0083 }
            android.os.Trace.endSection()     // Catch:{ all -> 0x0022 }
            java.lang.Object r0 = r4.mLock     // Catch:{ all -> 0x0022 }
            monitor-enter(r0)     // Catch:{ all -> 0x0022 }
            oOOO0O0O.o0Oo0Oo.Wja3o2vx62 r1 = r4.HISPj7KHQ7     // Catch:{ all -> 0x006b }
            if (r1 == 0) goto L_0x006d
            r1.OoooO0(r2)     // Catch:{ all -> 0x006b }
            goto L_0x006d
        L_0x006b:
            r1 = move-exception
            goto L_0x0072
        L_0x006d:
            monitor-exit(r0)     // Catch:{ all -> 0x006b }
            r4.Wja3o2vx62()     // Catch:{ all -> 0x0022 }
            goto L_0x00b2
        L_0x0072:
            monitor-exit(r0)     // Catch:{ all -> 0x006b }
            throw r1     // Catch:{ all -> 0x0022 }
        L_0x0074:
            r0 = move-exception
            int r1 = oOOO0O0O.o000OoOO.C1459OyIbF7L6XB.HISPj7KHQ7     // Catch:{ all -> 0x0083 }
            android.os.Trace.endSection()     // Catch:{ all -> 0x0083 }
            throw r0     // Catch:{ all -> 0x0083 }
        L_0x007b:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch:{ all -> 0x0083 }
            java.lang.String r1 = "Unable to open file."
            r0.<init>(r1)     // Catch:{ all -> 0x0083 }
            throw r0     // Catch:{ all -> 0x0083 }
        L_0x0083:
            r0 = move-exception
            int r1 = oOOO0O0O.o000OoOO.C1459OyIbF7L6XB.HISPj7KHQ7     // Catch:{ all -> 0x0022 }
            android.os.Trace.endSection()     // Catch:{ all -> 0x0022 }
            throw r0     // Catch:{ all -> 0x0022 }
        L_0x008a:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch:{ all -> 0x0022 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0022 }
            r3.<init>(r0)     // Catch:{ all -> 0x0022 }
            r3.append(r2)     // Catch:{ all -> 0x0022 }
            java.lang.String r0 = ")"
            r3.append(r0)     // Catch:{ all -> 0x0022 }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x0022 }
            r1.<init>(r0)     // Catch:{ all -> 0x0022 }
            throw r1     // Catch:{ all -> 0x0022 }
        L_0x00a1:
            java.lang.Object r2 = r4.mLock
            monitor-enter(r2)
            oOOO0O0O.o0Oo0Oo.Wja3o2vx62 r1 = r4.HISPj7KHQ7     // Catch:{ all -> 0x00ac }
            if (r1 == 0) goto L_0x00ae
            r1.OoooO00(r0)     // Catch:{ all -> 0x00ac }
            goto L_0x00ae
        L_0x00ac:
            r0 = move-exception
            goto L_0x00b3
        L_0x00ae:
            monitor-exit(r2)     // Catch:{ all -> 0x00ac }
            r4.Wja3o2vx62()
        L_0x00b2:
            return
        L_0x00b3:
            monitor-exit(r2)     // Catch:{ all -> 0x00ac }
            throw r0
        L_0x00b5:
            monitor-exit(r1)     // Catch:{ all -> 0x000b }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000oo0o.C1779OooOo0.eyd3OXAZgV():void");
    }
}
