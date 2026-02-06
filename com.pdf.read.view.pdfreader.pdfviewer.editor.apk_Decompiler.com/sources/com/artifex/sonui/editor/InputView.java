package com.artifex.sonui.editor;

import android.content.Context;
import android.content.res.Configuration;
import android.text.Editable;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import com.artifex.solib.SODoc;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class InputView extends View implements KeyEvent.Callback {
    private a a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public SODoc f3839b;
    /* access modifiers changed from: private */
    public NUIDocView c;

    public class a extends BaseInputConnection {
        public SpannableStringBuilder a;
        private ExtractedTextRequest c = null;
        private InputMethodManager d;
        private View e;
        private String f = "";
        private int g = 0;
        private int h = 0;
        private String i = "";
        private int j = 0;

        public a(View view, boolean z, InputMethodManager inputMethodManager) {
            super(view, z);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            this.a = spannableStringBuilder;
            spannableStringBuilder.clear();
            this.a.clearSpans();
            Selection.setSelection(this.a, 0);
            this.g = 0;
            this.h = 0;
            this.j = 0;
            this.i = "";
            this.d = inputMethodManager;
            this.e = view;
        }

        private void b() {
            this.f = "";
            InputView.this.c.setIsComposing(false);
        }

        private void c() {
            this.a.clear();
            this.a.clearSpans();
            this.i = "";
            this.h = 0;
            this.g = 0;
            this.j = 0;
        }

        private void d() {
            ExtractedTextRequest extractedTextRequest = this.c;
            if (extractedTextRequest != null) {
                ExtractedText extractedText = new ExtractedText();
                SpannableStringBuilder spannableStringBuilder = this.a;
                if (spannableStringBuilder != null) {
                    int length = spannableStringBuilder.length();
                    extractedText.partialEndOffset = -1;
                    extractedText.partialStartOffset = -1;
                    extractedText.text = (extractedTextRequest.flags & 1) != 0 ? this.a.subSequence(0, length) : TextUtils.substring(this.a, 0, length);
                    extractedText.flags = 0;
                    extractedText.startOffset = 0;
                    extractedText.selectionStart = Selection.getSelectionStart(this.a);
                    extractedText.selectionEnd = Selection.getSelectionEnd(this.a);
                } else {
                    extractedText.flags = 0;
                    extractedText.startOffset = 0;
                    extractedText.selectionStart = 0;
                    extractedText.selectionEnd = 0;
                }
                this.d.updateExtractedText(this.e, extractedTextRequest.token, extractedText);
            }
        }

        public void a() {
            b();
            c();
            this.d.restartInput(this.e);
        }

        public void closeConnection() {
            super.closeConnection();
            b();
        }

        public boolean commitText(CharSequence charSequence, int i2) {
            a(charSequence, "");
            return super.commitText(charSequence, i2);
        }

        public boolean deleteSurroundingText(int i2, int i3) {
            InputView.this.c.onTyping();
            int selectionStart = Selection.getSelectionStart(this.a);
            int selectionEnd = Selection.getSelectionEnd(this.a);
            if (!(selectionStart == -1 || selectionEnd == -1)) {
                if (selectionStart > selectionEnd) {
                    selectionStart = selectionEnd;
                }
                int min = Math.min(i2, selectionStart);
                int min2 = Math.min(i3, this.a.length() - selectionEnd);
                try {
                    boolean deleteSurroundingText = super.deleteSurroundingText(min, min2);
                    if (min2 == 0) {
                        for (int i4 = 0; i4 < min; i4++) {
                            this.h--;
                            this.j--;
                            InputView.this.f3839b.N();
                        }
                    }
                    d();
                    return deleteSurroundingText;
                } catch (ArrayIndexOutOfBoundsException unused) {
                    a();
                }
            }
            return true;
        }

        public boolean finishComposingText() {
            boolean z;
            boolean finishComposingText = super.finishComposingText();
            String str = this.f + this.i;
            InputView.this.c.setIsComposing(false);
            if (str.length() > 0) {
                z = true;
                InputView.this.f3839b.setSelectionText(str, 0, true);
                this.h = str.length() + this.h;
                this.i = "";
            } else {
                z = false;
            }
            d();
            this.g = 0;
            b();
            if (z) {
                InputView.this.c.onTyping();
            }
            return finishComposingText;
        }

        public Editable getEditable() {
            return this.a;
        }

        public ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i2) {
            ExtractedText extractedText = new ExtractedText();
            this.c = extractedTextRequest;
            SpannableStringBuilder spannableStringBuilder = this.a;
            if (spannableStringBuilder == null) {
                return null;
            }
            int length = spannableStringBuilder.length();
            extractedText.partialEndOffset = -1;
            extractedText.partialStartOffset = -1;
            extractedText.text = (extractedTextRequest.flags & 1) != 0 ? this.a.subSequence(0, length) : TextUtils.substring(this.a, 0, length);
            extractedText.flags = 0;
            extractedText.startOffset = 0;
            extractedText.selectionStart = Selection.getSelectionStart(this.a);
            extractedText.selectionEnd = Selection.getSelectionEnd(this.a);
            return extractedText;
        }

        public boolean sendKeyEvent(KeyEvent keyEvent) {
            int i2;
            int keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 1) {
                switch (keyCode) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                        InputView.this.c.onTyping();
                        b();
                        c();
                        break;
                    default:
                        if (keyCode != 66) {
                            if (keyCode == 67 && (i2 = this.h) > 0) {
                                this.h = i2 - 1;
                                this.j--;
                                break;
                            }
                        } else {
                            a(this.f, "\n");
                            a();
                            break;
                        }
                }
            }
            return super.sendKeyEvent(keyEvent);
        }

        public boolean setComposingRegion(int i2, int i3) {
            if (i2 < this.a.length() || i3 < this.a.length()) {
                i2 = Math.min(Math.max(i2, 0), this.a.length() - 1);
                i3 = Math.min(Math.max(i3, 0), this.a.length() - 1);
                this.g = Math.min(i2, i3) - this.h;
                int min = Math.min(this.j, this.a.length());
                if (min != this.j) {
                    this.j = min;
                }
                this.i = "";
                if (Math.max(i2, i3) < this.j - 1) {
                    this.i = this.a.subSequence(Math.max(i2, i3), this.j).toString();
                }
            } else {
                this.g = this.a.length() - this.h;
            }
            return super.setComposingRegion(i2, i3);
        }

        public boolean setComposingText(CharSequence charSequence, int i2) {
            boolean composingText = super.setComposingText(charSequence, i2);
            InputView.this.c.onTyping();
            InputView.this.c.setIsComposing(true);
            this.f = charSequence.toString();
            SODoc b2 = InputView.this.f3839b;
            b2.setSelectionText(this.f + this.i, this.g, false);
            this.h = this.h + this.g;
            this.g = 0;
            this.j = this.i.length() + this.f.length() + this.h;
            d();
            return composingText;
        }

        private void a(CharSequence charSequence, String str) {
            InputView.this.c.onTyping();
            InputView.this.c.setIsComposing(false);
            StringBuilder sb = new StringBuilder();
            sb.append(charSequence.toString());
            String OooO0oO = C2371HISPj7KHQ7.OooO0oO(sb, this.i, str);
            InputView.this.f3839b.setSelectionText(OooO0oO, this.g, true);
            int length = OooO0oO.length() + this.g + this.h;
            this.h = length;
            this.j = length;
            this.g = 0;
            this.i = "";
            d();
            b();
        }
    }

    public InputView(Context context, SODoc sODoc, NUIDocView nUIDocView) {
        super(context);
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.f3839b = sODoc;
        this.c = nUIDocView;
        this.a = new a(this, true, (InputMethodManager) context.getSystemService("input_method"));
    }

    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        Configuration configuration = getResources().getConfiguration();
        editorInfo.imeOptions = 0;
        if (configuration.keyboard != 3) {
            editorInfo.imeOptions = 268435456;
        }
        editorInfo.inputType = 1;
        editorInfo.initialCapsMode = this.a.getCursorCapsMode(1);
        editorInfo.privateImeOptions = null;
        editorInfo.initialSelStart = Selection.getSelectionStart(this.a.a);
        editorInfo.initialSelEnd = Selection.getSelectionEnd(this.a.a);
        editorInfo.actionLabel = null;
        editorInfo.actionId = 0;
        editorInfo.extras = null;
        editorInfo.hintText = null;
        return this.a;
    }

    public void resetEditable() {
        this.a.a();
    }

    public void setFocus() {
        requestFocus();
    }
}
