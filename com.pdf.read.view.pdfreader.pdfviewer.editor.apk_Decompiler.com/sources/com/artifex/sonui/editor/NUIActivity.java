package com.artifex.sonui.editor;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.artifex.solib.ConfigOptions;
import com.artifex.sonui.editor.NUIView;
import com.artifex.sonui.editor.SODocSession;
import com.facebook.appevents.Wja3o2vx62;
import com.google.ads.mediation.inmobi.InMobiNetworkKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.viewmodel.BaseViewModel;

public class NUIActivity extends BaseActivity {
    private static SODocSession a;

    /* renamed from: b  reason: collision with root package name */
    private Intent f3848b = null;
    private long c = 0;
    private int d = -1;
    protected NUIView mNUIView;

    private void a() {
        boolean z;
        Intent intent = getIntent();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            z = extras.getBoolean("SESSION", false);
            a(intent);
        } else {
            z = false;
        }
        if (!z || a != null) {
            a(intent, false);
        } else {
            super.finish();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$onNewIntent$0() {
        SODocSession.SODocSessionLoadListenerCustom sessionLoadListener = Utilities.getSessionLoadListener();
        if (sessionLoadListener != null) {
            sessionLoadListener.onSessionReject();
        }
        Utilities.setSessionLoadListener((SODocSession.SODocSessionLoadListenerCustom) null);
    }

    public static void setSession(SODocSession sODocSession) {
        a = sODocSession;
    }

    public Intent childIntent() {
        return this.f3848b;
    }

    public void doResumeActions() {
        NUIView nUIView = this.mNUIView;
        if (nUIView != null) {
            nUIView.onResume();
        }
    }

    public void finish() {
        if (this.mNUIView == null) {
            super.finish();
            return;
        }
        Utilities.dismissCurrentAlert();
        onBackPressed();
    }

    @Nullable
    public BaseViewModel getBaseViewModel() {
        return null;
    }

    public void initialise() {
        a();
    }

    public boolean isDocModified() {
        NUIView nUIView = this.mNUIView;
        return nUIView != null && nUIView.isDocModified();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        NUIView nUIView = this.mNUIView;
        if (nUIView != null) {
            nUIView.onActivityResult(i, i2, intent);
        }
    }

    public void onBackPressed() {
        NUIView nUIView = this.mNUIView;
        if (nUIView != null) {
            nUIView.onBackPressed();
        }
    }

    public void onBackPressedCallback(boolean z) {
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mNUIView.onConfigurationChange(configuration);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initialise();
    }

    public void onDestroy() {
        super.onDestroy();
        NUIView nUIView = this.mNUIView;
        if (nUIView != null) {
            nUIView.onDestroy();
        }
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        long eventTime = keyEvent.getEventTime();
        if (this.d == i && eventTime - this.c <= 100) {
            return true;
        }
        this.c = eventTime;
        this.d = i;
        return this.mNUIView.doKeyDown(i, keyEvent);
    }

    public void onNewIntent(final Intent intent) {
        ConfigOptions.a();
        if (isDocModified()) {
            Utilities.yesNoMessage(this, getString(R.string.sodk_editor_new_intent_title), getString(R.string.sodk_editor_new_intent_body), getString(R.string.sodk_editor_new_intent_yes_button), getString(R.string.sodk_editor_new_intent_no_button), new Runnable() {
                public void run() {
                    NUIView nUIView = NUIActivity.this.mNUIView;
                    if (nUIView != null) {
                        nUIView.endDocSession(true);
                    }
                    NUIActivity.this.a(intent);
                    NUIActivity.this.a(intent, true);
                }
            }, new Wja3o2vx62(7));
            return;
        }
        NUIView nUIView = this.mNUIView;
        if (nUIView != null) {
            nUIView.endDocSession(true);
        }
        a(intent);
        a(intent, true);
    }

    public void onPause() {
        NUIView nUIView = this.mNUIView;
        if (nUIView != null) {
            nUIView.onPause();
            this.mNUIView.releaseBitmaps();
        }
        if (Utilities.isChromebook(this)) {
            PrintHelperPdf.setPrinting(false);
        }
        super.onPause();
    }

    public void onResume() {
        this.f3848b = null;
        super.onResume();
        doResumeActions();
    }

    public void setConfigurableButtons() {
    }

    public void startActivity(Intent intent) {
        this.f3848b = intent;
        super.startActivity(intent, (Bundle) null);
    }

    public void startActivityForResult(@NonNull Intent intent, int i) {
        this.f3848b = intent;
        super.startActivityForResult(intent, i);
    }

    public void startActivityForResult(@NonNull Intent intent, int i, Bundle bundle) {
        this.f3848b = intent;
        super.startActivityForResult(intent, i, bundle);
    }

    /* access modifiers changed from: private */
    public void a(Intent intent) {
        ConfigOptions a2 = ConfigOptions.a();
        Bundle extras = intent.getExtras();
        if (intent.hasExtra("ENABLE_SAVE")) {
            a2.n(extras.getBoolean("ENABLE_SAVE", true));
        }
        if (intent.hasExtra("ENABLE_SAVEAS")) {
            a2.b(extras.getBoolean("ENABLE_SAVEAS", true));
        }
        if (intent.hasExtra("ENABLE_SAVEAS_PDF")) {
            a2.c(extras.getBoolean("ENABLE_SAVEAS_PDF", true));
        }
        if (intent.hasExtra("ENABLE_CUSTOM_SAVE")) {
            a2.o(extras.getBoolean("ENABLE_CUSTOM_SAVE", true));
        }
        if (intent.hasExtra("ALLOW_AUTO_OPEN")) {
            a2.q(extras.getBoolean("ALLOW_AUTO_OPEN", true));
        }
    }

    /* access modifiers changed from: private */
    public void a(Intent intent, boolean z) {
        String str;
        int i;
        boolean z2;
        String str2;
        SOFileState sOFileState;
        Bundle extras = intent.getExtras();
        boolean z3 = false;
        boolean z4 = extras != null && extras.getBoolean("SESSION", false);
        SODocSession sODocSession = a;
        setContentView(R.layout.sodk_editor_doc_view_activity);
        NUIView nUIView = (NUIView) findViewById(R.id.doc_view);
        this.mNUIView = nUIView;
        nUIView.setOnDoneListener(new NUIView.OnDoneListener() {
            public void done() {
                NUIActivity.super.finish();
            }
        });
        if (extras != null) {
            int i2 = extras.getInt("START_PAGE");
            sOFileState = SOFileState.fromString(extras.getString(InMobiNetworkKeys.STATE), SOFileDatabase.getDatabase());
            str2 = extras.getString("FOREIGN_DATA", (String) null);
            boolean z5 = extras.getBoolean("IS_TEMPLATE", true);
            String string = extras.getString("CUSTOM_DOC_DATA");
            if (sOFileState != null || z || (sOFileState = SOFileState.getAutoOpen(this)) == null) {
                z3 = z4;
            }
            str = string;
            z2 = z5;
            z4 = z3;
            i = i2;
        } else {
            z2 = true;
            i = 1;
            sOFileState = null;
            str2 = null;
            str = null;
        }
        if (str == null) {
            Utilities.setSessionLoadListener((SODocSession.SODocSessionLoadListenerCustom) null);
        }
        if (z4) {
            this.mNUIView.start(sODocSession, i, str2);
        } else if (sOFileState != null) {
            this.mNUIView.start(sOFileState, i);
        } else {
            this.mNUIView.start(intent.getData(), z2, i, str, intent.getType());
        }
    }
}
