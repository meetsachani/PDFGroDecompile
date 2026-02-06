package oOOO0O0O.o000o00O;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import oOOO0O0O.o000Oooo.C1514OooO0Oo;

/* renamed from: oOOO0O0O.o000o00O.OooO0O0  reason: case insensitive filesystem */
public final class C1587OooO0O0 {
    private static final String LOG_TAG = "ReceiveContent";

    public static C1514OooO0Oo HISPj7KHQ7(View view, C1514OooO0Oo oooO0Oo) {
        CharSequence charSequence;
        if (Log.isLoggable(LOG_TAG, 3)) {
            Log.d(LOG_TAG, "onReceive: " + oooO0Oo);
        }
        if (oooO0Oo.eyd3OXAZgV() == 2) {
            return oooO0Oo;
        }
        ClipData HISPj7KHQ7 = oooO0Oo.HISPj7KHQ7();
        int Wja3o2vx62 = oooO0Oo.Wja3o2vx62();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z = false;
        for (int i = 0; i < HISPj7KHQ7.getItemCount(); i++) {
            ClipData.Item itemAt = HISPj7KHQ7.getItemAt(i);
            if ((Wja3o2vx62 & 1) != 0) {
                charSequence = itemAt.coerceToText(context);
                if (charSequence instanceof Spanned) {
                    charSequence = charSequence.toString();
                }
            } else {
                charSequence = itemAt.coerceToStyledText(context);
            }
            if (charSequence != null) {
                if (!z) {
                    int selectionStart = Selection.getSelectionStart(editable);
                    int selectionEnd = Selection.getSelectionEnd(editable);
                    int max = Math.max(0, Math.min(selectionStart, selectionEnd));
                    int max2 = Math.max(0, Math.max(selectionStart, selectionEnd));
                    Selection.setSelection(editable, max2);
                    editable.replace(max, max2, charSequence);
                    z = true;
                } else {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), charSequence);
                }
            }
        }
        return null;
    }
}
