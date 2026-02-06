package oOOO0O0O.o0000Oo0;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0000o0O.C1302OooO0oo;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.o0000o0O.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0O0 implements C1238OooOooo {
    private final ClipboardManager clipboardManager;

    public OooO0O0(Context context) {
        Object systemService = context.getSystemService("clipboard");
        if (systemService != null) {
            this.clipboardManager = (ClipboardManager) systemService;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.content.ClipboardManager");
    }

    public final DxDJysLV5r HISPj7KHQ7() {
        ClipData primaryClip = this.clipboardManager.getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            return null;
        }
        int i = 0;
        ClipData.Item itemAt = primaryClip.getItemAt(0);
        CharSequence text = itemAt != null ? itemAt.getText() : null;
        if (text == null) {
            return null;
        }
        if (!(text instanceof Spanned)) {
            return new DxDJysLV5r(text.toString(), (List) null, 6);
        }
        Spanned spanned = (Spanned) text;
        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, text.length(), Annotation.class);
        ArrayList arrayList = new ArrayList();
        C8255OooO0o0.OooOO0o(annotationArr, "annotations");
        int length = annotationArr.length - 1;
        if (length >= 0) {
            while (true) {
                Annotation annotation = annotationArr[i];
                if (C8255OooO0o0.OooO0o(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                    int spanStart = spanned.getSpanStart(annotation);
                    int spanEnd = spanned.getSpanEnd(annotation);
                    String value = annotation.getValue();
                    C8255OooO0o0.OooOO0o(value, "span.value");
                    arrayList.add(new eyd3OXAZgV(new Oooo000(value).HISPj7KHQ7(), spanStart, spanEnd));
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return new DxDJysLV5r(text.toString(), arrayList, 4);
    }

    public final boolean Wja3o2vx62() {
        ClipDescription primaryClipDescription = this.clipboardManager.getPrimaryClipDescription();
        if (primaryClipDescription != null) {
            return primaryClipDescription.hasMimeType("text/plain");
        }
        return false;
    }

    public final void eyd3OXAZgV(DxDJysLV5r dxDJysLV5r) {
        CharSequence charSequence;
        ClipboardManager clipboardManager2 = this.clipboardManager;
        if (dxDJysLV5r.eyd3OXAZgV().isEmpty()) {
            charSequence = dxDJysLV5r.BsUTWEAMAI();
        } else {
            SpannableString spannableString = new SpannableString(dxDJysLV5r.BsUTWEAMAI());
            C1243Oooo0OO oooo0OO = new C1243Oooo0OO();
            List eyd3OXAZgV = dxDJysLV5r.eyd3OXAZgV();
            int size = eyd3OXAZgV.size();
            for (int i = 0; i < size; i++) {
                eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) eyd3OXAZgV.get(i);
                int Wja3o2vx62 = eyd3oxazgv.Wja3o2vx62();
                int eyd3OXAZgV2 = eyd3oxazgv.eyd3OXAZgV();
                oooo0OO.R7N8DF4OVS();
                oooo0OO.eyd3OXAZgV((C1302OooO0oo) eyd3oxazgv.HISPj7KHQ7());
                spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", oooo0OO.BsUTWEAMAI()), Wja3o2vx62, eyd3OXAZgV2, 33);
            }
            charSequence = spannableString;
        }
        clipboardManager2.setPrimaryClip(ClipData.newPlainText("plain text", charSequence));
    }
}
