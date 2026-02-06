package oOOO0O0O.oOo00o0o;

import com.vungle.ads.MraidJsError;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.File;
import oOOO0O0O.oO00o.C7400DxDJysLV5r;
import oOOO0O0O.oO00o.C7405OooO0Oo;
import oOOO0O0O.oO00o.C7407OyIbF7L6XB;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO00O.OooO00o;
import oOOO0O0O.oO0OOO0O.OooOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OyIbF7L6XB implements C7407OyIbF7L6XB {
    final /* synthetic */ C7449OooOo0 $advertisement;
    final /* synthetic */ VungleThreadPoolExecutor $executor;
    final /* synthetic */ File $jsPath;
    final /* synthetic */ File $mraidJsFile;

    public OyIbF7L6XB(VungleThreadPoolExecutor vungleThreadPoolExecutor, C7449OooOo0 oooOo0, File file, File file2) {
        this.$executor = vungleThreadPoolExecutor;
        this.$advertisement = oooOo0;
        this.$jsPath = file;
        this.$mraidJsFile = file2;
    }

    /* access modifiers changed from: private */
    /* renamed from: onError$lambda-0  reason: not valid java name */
    public static final void m4448onError$lambda0(C7400DxDJysLV5r dxDJysLV5r, C7405OooO0Oo oooO0Oo, C7449OooOo0 oooOo0, File file) {
        Throwable cause;
        C8255OooO0o0.OooOOO0(oooO0Oo, "$downloadRequest");
        C8255OooO0o0.OooOOO0(file, "$jsPath");
        try {
            StringBuilder sb = new StringBuilder("download mraid js error: ");
            C7753OooO0oO oooO0oO = null;
            sb.append(dxDJysLV5r != null ? Integer.valueOf(dxDJysLV5r.getServerCode()) : null);
            sb.append(". Failed to load ");
            sb.append(oooO0Oo.getAsset().getServerPath());
            sb.append(", reason: ");
            sb.append((dxDJysLV5r == null || (cause = dxDJysLV5r.getCause()) == null) ? null : cause.getMessage());
            String sb2 = sb.toString();
            OooO.Companion.d("MraidJsLoader", sb2);
            MraidJsError mraidJsError = new MraidJsError(Sdk$SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR, sb2);
            if (oooOo0 != null) {
                oooO0oO = oooOo0.getLogEntry$vungle_ads_release();
            }
            mraidJsError.setLogEntry$vungle_ads_release(oooO0oO).logErrorNoReturnValue$vungle_ads_release();
            OooO00o.deleteContents(file);
        } catch (Exception e) {
            OooO.Companion.e("MraidJsLoader", "Failed to delete js assets", e);
        } catch (Throwable th) {
            OooO00o.INSTANCE.notifyListeners(12);
            throw th;
        }
        OooO00o.INSTANCE.notifyListeners(12);
    }

    /* access modifiers changed from: private */
    /* renamed from: onSuccess$lambda-1  reason: not valid java name */
    public static final void m4449onSuccess$lambda1(File file, File file2, C7449OooOo0 oooOo0, File file3) {
        C8255OooO0o0.OooOOO0(file, "$file");
        C8255OooO0o0.OooOOO0(file2, "$mraidJsFile");
        C8255OooO0o0.OooOOO0(file3, "$jsPath");
        try {
            if (!file.exists() || file.length() <= 0) {
                Sdk$SDKError.Reason reason = Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED;
                new MraidJsError(reason, "Mraid js downloaded but write failure: " + file2.getAbsolutePath()).setLogEntry$vungle_ads_release(oooOo0 != null ? oooOo0.getLogEntry$vungle_ads_release() : null).logErrorNoReturnValue$vungle_ads_release();
                OooO00o.deleteContents(file3);
                OooO00o.INSTANCE.notifyListeners(12);
                return;
            }
            OooO00o.INSTANCE.notifyListeners(10);
        } catch (Exception e) {
            OooO.Companion.e("MraidJsLoader", "Failed to delete js assets", e);
            OooO00o.INSTANCE.notifyListeners(12);
        }
    }

    public void onError(@Nullable C7400DxDJysLV5r dxDJysLV5r, @NotNull C7405OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "downloadRequest");
        this.$executor.execute(new OooOOO(dxDJysLV5r, oooO0Oo, this.$advertisement, this.$jsPath, 3));
    }

    public void onSuccess(@NotNull File file, @NotNull C7405OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(file, "file");
        C8255OooO0o0.OooOOO0(oooO0Oo, "downloadRequest");
        this.$executor.execute(new OooOOO(file, this.$mraidJsFile, this.$advertisement, this.$jsPath, 2));
    }
}
