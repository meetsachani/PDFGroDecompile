package oOOO0O0O.o0oo00Oo;

import android.net.Uri;
import com.grow.pdfpro.photopick.internal.entity.Item;
import com.grow.pdfpro.photopick.ui.MatisseActivity;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: oOOO0O0O.o0oo00Oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6457HISPj7KHQ7 implements Function1 {
    public final /* synthetic */ MatisseActivity o0000OO0;

    public C6457HISPj7KHQ7(MatisseActivity matisseActivity) {
        this.o0000OO0 = matisseActivity;
    }

    public final Object invoke(Object obj) {
        Item item;
        Uri uri = (Uri) obj;
        MatisseActivity matisseActivity = this.o0000OO0;
        Iterator it2 = matisseActivity.mSelectedCollection.Wja3o2vx62().iterator();
        while (true) {
            if (!it2.hasNext()) {
                item = null;
                break;
            }
            item = (Item) it2.next();
            if (item.getContentUri().equals(uri)) {
                break;
            }
        }
        if (item != null) {
            matisseActivity.mSelectedCollection.OooO0o(item);
            if (matisseActivity.mAdapter != null) {
                matisseActivity.mAdapter.notifyDataSetChanged();
            }
            matisseActivity.OooOOOo();
            matisseActivity.OooOOo0();
        }
        return null;
    }
}
