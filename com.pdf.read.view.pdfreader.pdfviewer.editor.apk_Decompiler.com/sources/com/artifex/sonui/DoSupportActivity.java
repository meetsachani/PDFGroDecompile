package com.artifex.sonui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.Button;
import com.artifex.solib.k;
import com.artifex.sonui.editor.BaseActivity;
import com.artifex.sonui.editor.SOEditText;
import com.artifex.sonui.editor.SOTextView;
import com.artifex.sonui.editor.Utilities;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.Arrays;
import java.util.Locale;
import oOOO0O0O.OooOoO0.C0474R7N8DF4OVS;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oOOOOoo.C9380OyIbF7L6XB;
import oOOO0O0O.oOOOOooO.C9466OooO00o;
import oOOO0O0O.oOOOOooo.C9549cWbN6pumKk;
import oOOO0O0O.oOOOo00.C5679OooOOOo;
import zendesk.commonui.i;
import zendesk.core.Zendesk;
import zendesk.support.Support;
import zendesk.support.guide.HelpCenterActivity;
import zendesk.support.request.HISPj7KHQ7;
import zendesk.support.request.RequestActivity;
import zendesk.support.requestlist.RequestListActivity;

public class DoSupportActivity extends BaseActivity {
    private static final String EMAIL_KEY = "zen_email_address";
    /* access modifiers changed from: private */
    public String emailAddress = "";

    /* access modifiers changed from: private */
    public void getEmail(final Runnable runnable, final Runnable runnable2) {
        C0474R7N8DF4OVS r7n8df4ovs = new C0474R7N8DF4OVS(new ContextThemeWrapper(this, C6676OooO0o.o00o0O("sodk_editor_alert_dialog_style")));
        final SOEditText sOEditText = new SOEditText(this);
        sOEditText.setInputType(32);
        r7n8df4ovs.R7N8DF4OVS(getString(C6676OooO0o.o00Ooo("sodk_support_email_body")));
        r7n8df4ovs.OooO00o(getString(C6676OooO0o.o00Ooo("sodk_support_email_title")));
        r7n8df4ovs.OooO0O0(sOEditText);
        sOEditText.setText(this.emailAddress);
        r7n8df4ovs.OyIbF7L6XB(getString(C6676OooO0o.o00Ooo("sodk_editor_OK")), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                DoSupportActivity.this.newEmailAddress(sOEditText.getText().toString());
                Runnable runnable = runnable;
                if (runnable != null) {
                    runnable.run();
                }
            }
        });
        r7n8df4ovs.cWbN6pumKk(getString(C6676OooO0o.o00Ooo("sodk_editor_cancel")), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                Runnable runnable = runnable2;
                if (runnable != null) {
                    runnable.run();
                }
            }
        });
        r7n8df4ovs.HISPj7KHQ7().show();
    }

    /* access modifiers changed from: private */
    public void newEmailAddress(String str) {
        this.emailAddress = str;
        Locale locale = Locale.US;
        String str2 = this.emailAddress;
        ((SOTextView) findViewById(C6676OooO0o.ooOO("email_text"))).setText("your email: " + str2);
        findViewById(C6676OooO0o.ooOO("email_wrapper")).setVisibility(0);
        Utilities.setStringPreference(Utilities.getPreferencesObject(this, Utilities.generalStore), EMAIL_KEY, this.emailAddress);
        setIdentity(this.emailAddress);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oOOOOoo.SJowARcXwM, java.lang.Object] */
    private void setIdentity(String str) {
        ? obj = new Object();
        obj.DxDJysLV5r(str);
        obj.eyd3OXAZgV(str);
        Zendesk.INSTANCE.setIdentity(new C9380OyIbF7L6XB(obj));
    }

    public static void show(Activity activity) {
        activity.startActivity(new Intent(activity, DoSupportActivity.class));
    }

    public void finish() {
        super.finish();
        getWindow().setSoftInputMode(3);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(C6676OooO0o.o00Oo0("sodk_support"));
        Zendesk zendesk2 = Zendesk.INSTANCE;
        zendesk2.init(this, "https://artifex-smartoffice.zendesk.com", "778d80bf032957688af3214087b41113dc9f9512040742b5", "mobile_sdk_client_b7a128fe029aec072dbc");
        String str = "";
        String stringPreference = Utilities.getStringPreference(Utilities.getPreferencesObject(this, Utilities.generalStore), EMAIL_KEY, str);
        this.emailAddress = stringPreference;
        setIdentity(stringPreference);
        Support.INSTANCE.init(zendesk2);
        String[] d = k.d(this);
        String str2 = d != null ? d[1] : str;
        try {
            str = getPackageManager().getPackageInfo(getApplicationInfo().packageName, 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        String string = getApplicationContext().getString(C6676OooO0o.o00Ooo("sodk_app_name"));
        if (!str.isEmpty()) {
            string = C2371HISPj7KHQ7.OyIbF7L6XB(C3038OoooO.OooO0o(string, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, getApplicationContext().getString(C6676OooO0o.o00Ooo("sodk_editor_version_title")), MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR), str);
        }
        if (!str2.isEmpty()) {
            string = C3038OoooO.OooO0o(string, " (", str2, ")");
        }
        Locale locale = Locale.US;
        String str3 = "Android " + Build.VERSION.RELEASE + ", Version " + Build.VERSION.SDK_INT;
        final C9466OooO00o oooO00o = new C9466OooO00o(80110747L, string);
        final C9466OooO00o oooO00o2 = new C9466OooO00o(80110767L, str3);
        ((Button) findViewById(C6676OooO0o.ooOO("done_button"))).setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                DoSupportActivity.this.finish();
            }
        });
        ((Button) findViewById(C6676OooO0o.ooOO("faq_button"))).setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                int i = HelpCenterActivity.o0000o0O;
                C9549cWbN6pumKk cwbn6pumkk = new C9549cWbN6pumKk();
                cwbn6pumkk.OooO00o();
                cwbn6pumkk.OooO0O0();
                cwbn6pumkk.OyIbF7L6XB(this, new i[0]);
            }
        });
        ((Button) findViewById(C6676OooO0o.ooOO("view_button"))).setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (DoSupportActivity.this.emailAddress.isEmpty()) {
                    DoSupportActivity.this.getEmail(new Runnable() {
                        public void run() {
                            int i = RequestListActivity.o0000oO0;
                            C5679OooOOOo oooOOOo = new C5679OooOOOo();
                            Activity activity = this;
                            activity.startActivity(oooOOOo.Wja3o2vx62(activity, Arrays.asList(new i[0])));
                        }
                    }, (Runnable) null);
                    return;
                }
                int i = RequestListActivity.o0000oO0;
                C5679OooOOOo oooOOOo = new C5679OooOOOo();
                Activity activity = this;
                activity.startActivity(oooOOOo.Wja3o2vx62(activity, Arrays.asList(new i[0])));
            }
        });
        ((Button) findViewById(C6676OooO0o.ooOO("contact_button"))).setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (DoSupportActivity.this.emailAddress.isEmpty()) {
                    DoSupportActivity.this.getEmail(new Runnable() {
                        public void run() {
                            int i = RequestActivity.o0000o0;
                            HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7();
                            AnonymousClass4 r1 = AnonymousClass4.this;
                            hISPj7KHQ7.Wja3o2vx62(Arrays.asList(new C9466OooO00o[]{oooO00o, oooO00o2}));
                            Activity activity = this;
                            activity.startActivity(hISPj7KHQ7.HISPj7KHQ7(activity, Arrays.asList(new i[0])));
                        }
                    }, (Runnable) null);
                    return;
                }
                int i = RequestActivity.o0000o0;
                HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7();
                hISPj7KHQ7.Wja3o2vx62(Arrays.asList(new C9466OooO00o[]{oooO00o, oooO00o2}));
                Activity activity = this;
                activity.startActivity(hISPj7KHQ7.HISPj7KHQ7(activity, Arrays.asList(new i[0])));
            }
        });
        ((SOTextView) findViewById(C6676OooO0o.ooOO("version_text"))).setText(string);
        ((SOTextView) findViewById(C6676OooO0o.ooOO("email_text"))).setText(this.emailAddress);
        if (this.emailAddress.isEmpty()) {
            findViewById(C6676OooO0o.ooOO("email_wrapper")).setVisibility(8);
        }
        ((Button) findViewById(C6676OooO0o.ooOO("email_button"))).setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                DoSupportActivity.this.getEmail((Runnable) null, (Runnable) null);
            }
        });
    }

    public void onResume() {
        super.onResume();
        getWindow().setSoftInputMode(3);
    }
}
