package com.artifex.sonui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.artifex.sonui.editor.BaseActivity;
import com.artifex.sonui.editor.SOEditText;
import com.artifex.sonui.editor.SOEditTextOnEditorActionListener;
import com.artifex.sonui.editor.Utilities;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7;
import kotlin.Unit;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o00ooOO.C3394OooOoO;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;

public class ChoosePathActivity extends BaseActivity {
    /* access modifiers changed from: private */
    public static a a;

    /* renamed from: b  reason: collision with root package name */
    private static int f3732b;
    private static String c;
    /* access modifiers changed from: private */
    public static boolean d;

    public interface a {
        void a();

        void a(FileBrowser fileBrowser);
    }

    public static void a(Activity activity, int i, boolean z, a aVar, String str) {
        a = aVar;
        f3732b = i;
        c = str;
        d = false;
        activity.startActivity(new Intent(activity, ChoosePathActivity.class));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(FileBrowser fileBrowser) {
        if (!isFinishing() && !isDestroyed()) {
            C6378HISPj7KHQ7.OooOo0();
            C6378HISPj7KHQ7.OooOo0o(2);
            Utilities.hideKeyboard(this);
            d = true;
            a.a(fileBrowser);
            if (!isFinishing() && !isDestroyed()) {
                finish();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(FileBrowser fileBrowser, SOEditText sOEditText, View view) {
        if (fileBrowser.getFolderAppFile() == null) {
            C4651Wja3o2vx62.OoooOOo(this, getString(R.string.please_select_folder));
        } else if (C3595DxDJysLV5r.OooOOO0(sOEditText.getEditableText().toString())) {
            showAutoInterstitialAd(Boolean.FALSE, new C3419BsUTWEAMAI(11, this, fileBrowser));
        } else {
            C4651Wja3o2vx62.OoooOOo(this, getString(R.string.please_enter_a_file_name));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit lambda$showAutoInterstitialAd$2(Runnable runnable) {
        if (isFinishing() || isDestroyed()) {
            return null;
        }
        runnable.run();
        return null;
    }

    private void showAutoInterstitialAd(Boolean bool, Runnable runnable) {
        if (eyd3OXAZgV.HISPj7KHQ7().getControl().getEditDocumentScreen().getInterstitialEnabled()) {
            int i = HISPj7KHQ7.HISPj7KHQ7;
            HISPj7KHQ7.OooO0oO(this, R.string.screen_edit_document, bool.booleanValue(), new oOOO0O0O.o0O00000.HISPj7KHQ7(0, this, runnable));
        } else if (!isFinishing() && !isDestroyed()) {
            runnable.run();
        }
    }

    public void finish() {
        if (!d) {
            a.a();
        }
        super.finish();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView((int) R.layout.sodk_choose_path);
        StatusbarColorUpdate(getColor(R.color.color_app_white));
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(R.string.screen_choose_path, this);
        String str = c;
        final FileBrowser fileBrowser = (FileBrowser) findViewById(R.id.file_browser);
        fileBrowser.a(this, str);
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.save_button);
        SOEditText sOEditText = (SOEditText) findViewById(R.id.edit_text);
        appCompatTextView.setText(f3732b == 3 ? getString(R.string.sodk_editor_copy) : getString(R.string.sodk_editor_save));
        appCompatTextView.setOnClickListener(new C3394OooOoO(this, fileBrowser, sOEditText, 1));
        findViewById(R.id.cancel_button).setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Utilities.hideKeyboard(ChoosePathActivity.this);
                ChoosePathActivity.d = true;
                ChoosePathActivity.this.finish();
                if (ChoosePathActivity.a != null) {
                    ChoosePathActivity.a.a();
                }
            }
        });
        SOEditText editText = fileBrowser.getEditText();
        editText.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() != 0 || i != 66) {
                    return false;
                }
                Utilities.hideKeyboard(ChoosePathActivity.this);
                ChoosePathActivity.d = true;
                ChoosePathActivity.this.finish();
                ChoosePathActivity.a.a(fileBrowser);
                return true;
            }
        });
        editText.setOnEditorActionListener(new SOEditTextOnEditorActionListener() {
            public boolean onEditorAction(SOEditText sOEditText, int i, KeyEvent keyEvent) {
                if (i != 6) {
                    return false;
                }
                Utilities.hideKeyboard(ChoosePathActivity.this);
                ChoosePathActivity.d = true;
                ChoosePathActivity.this.finish();
                ChoosePathActivity.a.a(fileBrowser);
                return true;
            }
        });
    }
}
