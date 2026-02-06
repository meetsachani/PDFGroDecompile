package oOOO0O0O.o000o00;

import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import oOOO0O0O.o000OOo0.HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000o00.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C1576HISPj7KHQ7 {
    private static final String CONTENT_MIME_TYPES_INTEROP_KEY = "android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";
    private static final String CONTENT_MIME_TYPES_KEY = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";
    private static final String CONTENT_SELECTION_END_KEY = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END";
    private static final String CONTENT_SELECTION_HEAD_KEY = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD";
    private static final String CONTENT_SURROUNDING_TEXT_KEY = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT";
    private static final String[] EMPTY_STRING_ARRAY = new String[0];

    public static void HISPj7KHQ7(EditorInfo editorInfo, CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            HISPj7KHQ7.OooO00o(editorInfo, charSequence);
            return;
        }
        charSequence.getClass();
        if (i >= 30) {
            HISPj7KHQ7.OooO00o(editorInfo, charSequence);
            return;
        }
        int i2 = editorInfo.initialSelStart;
        int i3 = editorInfo.initialSelEnd;
        int i4 = i2 > i3 ? i3 : i2;
        if (i2 <= i3) {
            i2 = i3;
        }
        int length = charSequence.length();
        if (i4 < 0 || i2 > length) {
            Wja3o2vx62(editorInfo, (CharSequence) null, 0, 0);
            return;
        }
        int i5 = editorInfo.inputType & 4095;
        if (i5 == 129 || i5 == 225 || i5 == 18) {
            Wja3o2vx62(editorInfo, (CharSequence) null, 0, 0);
        } else if (length <= 2048) {
            Wja3o2vx62(editorInfo, charSequence, i4, i2);
        } else {
            int i6 = i2 - i4;
            int i7 = i6 > 1024 ? 0 : i6;
            int i8 = 2048 - i7;
            int min = Math.min(charSequence.length() - i2, i8 - Math.min(i4, (int) (((double) i8) * 0.8d)));
            int min2 = Math.min(i4, i8 - min);
            int i9 = i4 - min2;
            if (Character.isLowSurrogate(charSequence.charAt(i9))) {
                i9++;
                min2--;
            }
            if (Character.isHighSurrogate(charSequence.charAt((i2 + min) - 1))) {
                min--;
            }
            int i10 = min2 + i7;
            Wja3o2vx62(editorInfo, i7 != i6 ? TextUtils.concat(new CharSequence[]{charSequence.subSequence(i9, i9 + min2), charSequence.subSequence(i2, min + i2)}) : charSequence.subSequence(i9, i10 + min + i9), min2, i10);
        }
    }

    public static void Wja3o2vx62(EditorInfo editorInfo, CharSequence charSequence, int i, int i2) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence(CONTENT_SURROUNDING_TEXT_KEY, charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt(CONTENT_SELECTION_HEAD_KEY, i);
        editorInfo.extras.putInt(CONTENT_SELECTION_END_KEY, i2);
    }
}
