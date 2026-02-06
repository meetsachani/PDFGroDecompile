package oOOO0O0O.oO00oO0o;

import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OoooO.C8038HISPj7KHQ7;
import oOOO0O0O.oO0OoooO.C8057Wja3o2vx62;
import oOOO0O0O.oO0OoooO.OooO0o;
import org.jetbrains.annotations.Nullable;

public final class cWbN6pumKk implements C8057Wja3o2vx62 {
    final /* synthetic */ MRAIDPresenter this$0;

    public cWbN6pumKk(MRAIDPresenter mRAIDPresenter) {
        this.this$0 = mRAIDPresenter;
    }

    public void onFailure(@Nullable C8038HISPj7KHQ7 hISPj7KHQ7, @Nullable Throwable th) {
        OooO.Companion.d("MRAIDPresenter", "send RI Failure");
        StringBuilder sb = new StringBuilder("Error RI API calls: ");
        sb.append(th != null ? th.getLocalizedMessage() : null);
        new NetworkUnreachable(sb.toString()).setLogEntry$vungle_ads_release(this.this$0.getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
    }

    public void onResponse(@Nullable C8038HISPj7KHQ7 hISPj7KHQ7, @Nullable OooO0o oooO0o) {
        OooO.Companion.d("MRAIDPresenter", "send RI success");
    }
}
