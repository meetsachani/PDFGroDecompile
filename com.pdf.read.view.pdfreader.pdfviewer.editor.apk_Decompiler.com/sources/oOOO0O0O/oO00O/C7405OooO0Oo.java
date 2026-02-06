package oOOO0O0O.oO00o;

import com.vungle.ads.internal.downloader.DownloadRequest$Priority;
import com.vungle.ads.internal.model.AdAsset$FileType;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO00oO0.C7439HISPj7KHQ7;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0OOOo0.C7847OoooOO0;
import oOOO0O0O.oO0OOOo0.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO00o.OooO0Oo  reason: case insensitive filesystem */
public final class C7405OooO0Oo {
    @NotNull
    private final C7439HISPj7KHQ7 asset;
    @NotNull
    private final AtomicBoolean cancelled;
    @Nullable
    private C7847OoooOO0 downloadDuration;
    @Nullable
    private final C7753OooO0oO logEntry;
    @NotNull
    private final DownloadRequest$Priority priority;

    public C7405OooO0Oo(@NotNull DownloadRequest$Priority downloadRequest$Priority, @NotNull C7439HISPj7KHQ7 hISPj7KHQ7, @Nullable C7753OooO0oO oooO0oO) {
        C8255OooO0o0.OooOOO0(downloadRequest$Priority, "priority");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "asset");
        this.priority = downloadRequest$Priority;
        this.asset = hISPj7KHQ7;
        this.logEntry = oooO0oO;
        this.cancelled = new AtomicBoolean(false);
    }

    public final void cancel() {
        this.cancelled.set(true);
    }

    @NotNull
    public final C7439HISPj7KHQ7 getAsset() {
        return this.asset;
    }

    @Nullable
    public final C7753OooO0oO getLogEntry$vungle_ads_release() {
        return this.logEntry;
    }

    @NotNull
    /* renamed from: getPriority  reason: collision with other method in class */
    public final DownloadRequest$Priority m4405getPriority() {
        return this.priority;
    }

    public final boolean isCancelled() {
        return this.cancelled.get();
    }

    public final boolean isHtmlTemplate() {
        return C8255OooO0o0.OooO0o(this.asset.getAdIdentifier(), C7449OooOo0.KEY_VM);
    }

    public final boolean isMainVideo() {
        return C8255OooO0o0.OooO0o(this.asset.getAdIdentifier(), C7804OooO0Oo.KEY_MAIN_VIDEO);
    }

    public final boolean isTemplate() {
        return this.asset.getFileType() == AdAsset$FileType.ZIP || isHtmlTemplate();
    }

    public final void startRecord() {
        C7847OoooOO0 ooooOO0 = new C7847OoooOO0(Sdk$SDKMetric.SDKMetricType.TEMPLATE_DOWNLOAD_DURATION_MS);
        this.downloadDuration = ooooOO0;
        ooooOO0.markStart();
    }

    public final void stopRecord() {
        C7847OoooOO0 ooooOO0 = this.downloadDuration;
        if (ooooOO0 != null) {
            ooooOO0.markEnd();
            SJowARcXwM.INSTANCE.logMetric$vungle_ads_release(ooooOO0, this.logEntry, this.asset.getServerPath());
        }
    }

    @NotNull
    public String toString() {
        return "DownloadRequest{, priority=" + this.priority + ", url='" + this.asset.getServerPath() + "', path='" + this.asset.getLocalPath() + "', cancelled=" + this.cancelled + ", logEntry=" + this.logEntry + '}';
    }

    public final int getPriority() {
        return this.priority.getPriority();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7405OooO0Oo(DownloadRequest$Priority downloadRequest$Priority, C7439HISPj7KHQ7 hISPj7KHQ7, C7753OooO0oO oooO0oO, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(downloadRequest$Priority, hISPj7KHQ7, (i & 4) != 0 ? null : oooO0oO);
    }
}
