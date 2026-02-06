package zendesk.support.guide;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.util.List;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oOo000Oo.C9738HISPj7KHQ7;
import oOOO0O0O.oOo000Oo.C9741cWbN6pumKk;
import zendesk.support.Article;
import zendesk.support.guide.ViewArticleActivity;

public final class Wja3o2vx62 extends C9741cWbN6pumKk {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ ViewArticleActivity Wja3o2vx62;

    public /* synthetic */ Wja3o2vx62(ViewArticleActivity viewArticleActivity, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = viewArticleActivity;
    }

    public final void HISPj7KHQ7(C9738HISPj7KHQ7 hISPj7KHQ7) {
        switch (this.HISPj7KHQ7) {
            case 0:
                this.Wja3o2vx62.OooO0oo(ViewArticleActivity.LoadingState.ERRORED);
                return;
            default:
                ViewArticleActivity viewArticleActivity = this.Wja3o2vx62;
                viewArticleActivity.adapter.clear();
                viewArticleActivity.OooO0oo(ViewArticleActivity.LoadingState.ERRORED_ATTACHMENT);
                C7543eyd3OXAZgV.BsUTWEAMAI("ViewArticleActivity", hISPj7KHQ7);
                return;
        }
    }

    public final void Wja3o2vx62(Object obj) {
        switch (this.HISPj7KHQ7) {
            case 0:
                ArticleViewModel articleViewModel = new ArticleViewModel((Article) obj);
                ViewArticleActivity viewArticleActivity = this.Wja3o2vx62;
                viewArticleActivity.article = articleViewModel;
                viewArticleActivity.OooO0oO();
                return;
            default:
                ViewArticleActivity viewArticleActivity2 = this.Wja3o2vx62;
                viewArticleActivity2.adapter.clear();
                viewArticleActivity2.adapter.addAll((List) obj);
                ListView OooO00o = viewArticleActivity2.attachmentListView;
                ListAdapter adapter = OooO00o.getAdapter();
                if (adapter != null) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(OooO00o.getWidth(), 0);
                    View view = null;
                    int i = 0;
                    for (int i2 = 0; i2 < adapter.getCount(); i2++) {
                        view = adapter.getView(i2, view, OooO00o);
                        if (i2 == 0) {
                            view.setLayoutParams(new ViewGroup.LayoutParams(makeMeasureSpec, -2));
                        }
                        view.measure(makeMeasureSpec, 0);
                        i += view.getMeasuredHeight();
                    }
                    ViewGroup.LayoutParams layoutParams = OooO00o.getLayoutParams();
                    layoutParams.height = ((adapter.getCount() - 1) * OooO00o.getDividerHeight()) + i;
                    OooO00o.setLayoutParams(layoutParams);
                    OooO00o.requestLayout();
                }
                viewArticleActivity2.OooO0oo(ViewArticleActivity.LoadingState.DISPLAYING);
                return;
        }
    }
}
