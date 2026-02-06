package oOOO0O0O.o0oOo0OO;

import android.net.Uri;
import androidx.activity.result.ActivityResult;
import com.grow.common.utilities.feedback.presentation.feedback.view.activity.FeedBackActivity;
import java.util.Collection;
import java.util.Map;
import oOOO0O0O.Oooo0.HISPj7KHQ7;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oOo0OO.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C6351HISPj7KHQ7 implements HISPj7KHQ7 {
    public final /* synthetic */ FeedBackActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6351HISPj7KHQ7(FeedBackActivity feedBackActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = feedBackActivity;
    }

    public final void HISPj7KHQ7(Object obj) {
        FeedBackActivity feedBackActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                FeedBackActivity.OooOO0(feedBackActivity, (Uri) obj);
                return;
            case 1:
                Map map = (Map) obj;
                int i = FeedBackActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(map, "permissions");
                Iterable<Map.Entry> entrySet = map.entrySet();
                if (!(entrySet instanceof Collection) || !((Collection) entrySet).isEmpty()) {
                    for (Map.Entry value : entrySet) {
                        if (!((Boolean) value.getValue()).booleanValue()) {
                            return;
                        }
                    }
                }
                feedBackActivity.OooOoo0();
                return;
            default:
                int i2 = FeedBackActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((ActivityResult) obj, "it");
                C8255OooO0o0.OooOOO0(feedBackActivity, "<this>");
                if (Wja3o2vx62.checkSelfPermission(feedBackActivity, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
                    feedBackActivity.OooOoo0();
                    return;
                }
                return;
        }
    }
}
