package oOOO0O0O.OoooO0;

import android.app.Activity;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1563R7N8DF4OVS;

/* renamed from: oOOO0O0O.OoooO0.OooOoO  reason: case insensitive filesystem */
public abstract class C0687OooOoO {
    /* JADX INFO: finally extract failed */
    public static boolean HISPj7KHQ7(DragEvent dragEvent, TextView textView, Activity activity) {
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            C1550OoooOo0.OooO00o(textView, new C1563R7N8DF4OVS(dragEvent.getClipData(), 3).HISPj7KHQ7());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean Wja3o2vx62(DragEvent dragEvent, View view, Activity activity) {
        activity.requestDragAndDropPermissions(dragEvent);
        C1550OoooOo0.OooO00o(view, new C1563R7N8DF4OVS(dragEvent.getClipData(), 3).HISPj7KHQ7());
        return true;
    }
}
