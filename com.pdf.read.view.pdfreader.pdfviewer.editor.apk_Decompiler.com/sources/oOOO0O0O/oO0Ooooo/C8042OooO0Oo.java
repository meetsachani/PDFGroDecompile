package oOOO0O0O.oO0OoooO;

import java.io.IOException;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import oOOO0O0O.oOo00ooO.C9914HISPj7KHQ7;
import okhttp3.Call;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OoooO.OooO0Oo  reason: case insensitive filesystem */
public final class C8042OooO0Oo implements C8038HISPj7KHQ7 {
    @NotNull
    public static final C8056SJowARcXwM Companion = new C8056SJowARcXwM((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "OkHttpCall";
    private volatile boolean canceled;
    @NotNull
    private final Call rawCall;
    @NotNull
    private final C9914HISPj7KHQ7 responseConverter;

    public C8042OooO0Oo(@NotNull Call call, @NotNull C9914HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(call, "rawCall");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "responseConverter");
        this.rawCall = call;
        this.responseConverter = hISPj7KHQ7;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oooOO.OooO0O0, java.lang.Object, oOOO0O0O.oO0oooOO.OooO00o] */
    private final ResponseBody buffer(ResponseBody responseBody) throws IOException {
        ? obj = new Object();
        responseBody.source().OooO0o(obj);
        return ResponseBody.Companion.create((C8770OooO0O0) obj, responseBody.contentType(), responseBody.contentLength());
    }

    public void cancel() {
        Call call;
        this.canceled = true;
        synchronized (this) {
            call = this.rawCall;
            Unit unit = Unit.INSTANCE;
        }
        call.cancel();
    }

    public void enqueue(@NotNull C8057Wja3o2vx62 wja3o2vx62) {
        Call call;
        C8255OooO0o0.OooOOO0(wja3o2vx62, "callback");
        synchronized (this) {
            call = this.rawCall;
            Unit unit = Unit.INSTANCE;
        }
        if (this.canceled) {
            call.cancel();
        }
        call.enqueue(new C8041OooO0OO(this, wja3o2vx62));
    }

    @Nullable
    public OooO0o execute() throws IOException {
        Call call;
        synchronized (this) {
            call = this.rawCall;
            Unit unit = Unit.INSTANCE;
        }
        if (this.canceled) {
            call.cancel();
        }
        return parseResponse(call.execute());
    }

    public boolean isCanceled() {
        boolean isCanceled;
        if (this.canceled) {
            return true;
        }
        synchronized (this) {
            isCanceled = this.rawCall.isCanceled();
        }
        return isCanceled;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x006c, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x006d, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0070, code lost:
        throw r1;
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oO0OoooO.OooO0o parseResponse(@org.jetbrains.annotations.NotNull okhttp3.Response r7) throws java.io.IOException {
        /*
            r6 = this;
            java.lang.String r0 = "rawResp"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            okhttp3.ResponseBody r0 = r7.body()
            r1 = 0
            if (r0 != 0) goto L_0x000d
            return r1
        L_0x000d:
            okhttp3.Response$Builder r7 = r7.newBuilder()
            oOOO0O0O.oO0OoooO.OooO0O0 r2 = new oOOO0O0O.oO0OoooO.OooO0O0
            okhttp3.MediaType r3 = r0.contentType()
            long r4 = r0.contentLength()
            r2.<init>(r3, r4)
            okhttp3.Response$Builder r7 = r7.body(r2)
            okhttp3.Response r7 = r7.build()
            int r2 = r7.code()
            r3 = 200(0xc8, float:2.8E-43)
            if (r2 < r3) goto L_0x005c
            r3 = 300(0x12c, float:4.2E-43)
            if (r2 < r3) goto L_0x0033
            goto L_0x005c
        L_0x0033:
            r3 = 204(0xcc, float:2.86E-43)
            if (r2 == r3) goto L_0x0052
            r3 = 205(0xcd, float:2.87E-43)
            if (r2 == r3) goto L_0x0052
            oOOO0O0O.oO0OoooO.OooO00o r1 = new oOOO0O0O.oO0OoooO.OooO00o
            r1.<init>(r0)
            oOOO0O0O.oOo00ooO.HISPj7KHQ7 r0 = r6.responseConverter     // Catch:{ all -> 0x004d }
            java.lang.Object r0 = r0.convert(r1)     // Catch:{ all -> 0x004d }
            oOOO0O0O.oO0OoooO.OooO0o0 r2 = oOOO0O0O.oO0OoooO.OooO0o.Companion     // Catch:{ all -> 0x004d }
            oOOO0O0O.oO0OoooO.OooO0o r7 = r2.success(r0, r7)     // Catch:{ all -> 0x004d }
            return r7
        L_0x004d:
            r7 = move-exception
            r1.throwIfCaught()
            throw r7
        L_0x0052:
            r0.close()
            oOOO0O0O.oO0OoooO.OooO0o0 r0 = oOOO0O0O.oO0OoooO.OooO0o.Companion
            oOOO0O0O.oO0OoooO.OooO0o r7 = r0.success(r1, r7)
            return r7
        L_0x005c:
            okhttp3.ResponseBody r2 = r6.buffer(r0)     // Catch:{ all -> 0x006a }
            oOOO0O0O.oO0OoooO.OooO0o0 r3 = oOOO0O0O.oO0OoooO.OooO0o.Companion     // Catch:{ all -> 0x006a }
            oOOO0O0O.oO0OoooO.OooO0o r7 = r3.error(r2, r7)     // Catch:{ all -> 0x006a }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r1)
            return r7
        L_0x006a:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x006c }
        L_0x006c:
            r1 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r7)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0OoooO.C8042OooO0Oo.parseResponse(okhttp3.Response):oOOO0O0O.oO0OoooO.OooO0o");
    }
}
