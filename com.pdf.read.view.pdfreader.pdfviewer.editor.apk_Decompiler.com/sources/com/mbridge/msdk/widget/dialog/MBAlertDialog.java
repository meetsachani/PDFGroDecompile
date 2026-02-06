package com.mbridge.msdk.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.c1;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.w0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.util.Locale;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class MBAlertDialog extends Dialog {
    private Button a;

    /* renamed from: b  reason: collision with root package name */
    private Button f6260b;
    private TextView c;
    private b d;
    private TextView e;

    public class a implements View.OnClickListener {
        final /* synthetic */ b a;

        public a(b bVar) {
            this.a = bVar;
        }

        public void onClick(View view) {
            b bVar = this.a;
            if (bVar != null) {
                bVar.b();
            }
            MBAlertDialog.this.cancel();
            MBAlertDialog.this.clear();
        }
    }

    public class b implements View.OnClickListener {
        final /* synthetic */ b a;

        public b(b bVar) {
            this.a = bVar;
        }

        public void onClick(View view) {
            b bVar = this.a;
            if (bVar != null) {
                bVar.a();
            }
            MBAlertDialog.this.cancel();
            MBAlertDialog.this.clear();
        }
    }

    public MBAlertDialog(Context context, b bVar) {
        super(context);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        requestWindowFeature(1);
        View inflate = LayoutInflater.from(context).inflate(g0.a(context, "mbridge_cm_alertview", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
        this.d = bVar;
        if (inflate != null) {
            setContentView(inflate);
            try {
                this.e = (TextView) inflate.findViewById(g0.a(context, "mbridge_video_common_alertview_titleview", "id"));
            } catch (Exception e2) {
                o0.a("MBAlertDialog", e2.getMessage());
            }
            try {
                this.c = (TextView) inflate.findViewById(g0.a(context, "mbridge_video_common_alertview_contentview", "id"));
                this.f6260b = (Button) inflate.findViewById(g0.a(context, "mbridge_video_common_alertview_confirm_button", "id"));
                this.a = (Button) inflate.findViewById(g0.a(context, "mbridge_video_common_alertview_cancel_button", "id"));
            } catch (Exception e3) {
                o0.a("MBAlertDialog", e3.getMessage());
            }
        }
        Button button = this.a;
        if (button != null) {
            button.setOnClickListener(new a(bVar));
        }
        Button button2 = this.f6260b;
        if (button2 != null) {
            button2.setOnClickListener(new b(bVar));
        }
        setCanceledOnTouchOutside(false);
        setCancelable(false);
    }

    private void a(int i) {
        String language = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(language) || !language.equals("zh")) {
            setTitle(i == com.mbridge.msdk.foundation.same.a.H ? "Confirm" : "Tips");
            setContent(i == com.mbridge.msdk.foundation.same.a.H ? "If you choose to continue, you will receive a reward after the end. Confirm closed?" : "If you choose to continue, you will receive a reward after the end. Whether to continue?");
            setConfirmText(i == com.mbridge.msdk.foundation.same.a.H ? "Close" : "Cancel");
            setCancelText("Continue");
            return;
        }
        setTitle(i == com.mbridge.msdk.foundation.same.a.H ? "确认关闭？" : "提示");
        setContent(i == com.mbridge.msdk.foundation.same.a.H ? "如果你选择继续，结束后将会获得奖励。确认关闭吗？" : "如果你选择继续，结束后将会获得奖励。是否继续？");
        setConfirmText(i == com.mbridge.msdk.foundation.same.a.H ? "确认关闭" : "取消");
        setCancelText("继续");
    }

    private void b() {
        String language = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(language) || !language.equals("zh")) {
            setTitle("Confirm to close? ");
            setContent("You will not be rewarded after closing the window");
            setConfirmText("Close it");
            setCancelText("Continue");
            return;
        }
        setTitle("确认关闭？");
        setContent("关闭后您将不会获得任何奖励噢~ ");
        setConfirmText("确认关闭");
        setCancelText("继续观看");
    }

    public void clear() {
        if (this.d != null) {
            this.d = null;
        }
    }

    public b getListener() {
        return this.d;
    }

    public void hideNavigationBar(Window window) {
        if (window != null) {
            window.setFlags(1024, 1024);
            window.addFlags(67108864);
            window.getDecorView().setSystemUiVisibility(4098);
            c1.a(window);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(-1, -1);
            window.setGravity(17);
        }
    }

    public void makeDownloadAlert(String str) {
        a.a(this, str);
    }

    public void makeIVAlertView(int i, String str) {
        try {
            Context context = getContext();
            String obj = w0.a(context, "MBridge_ConfirmTitle" + str, "").toString();
            Context context2 = getContext();
            String obj2 = w0.a(context2, "MBridge_ConfirmContent" + str, "").toString();
            Context context3 = getContext();
            String obj3 = w0.a(context3, "MBridge_CancelText" + str, "").toString();
            Context context4 = getContext();
            String obj4 = w0.a(context4, "MBridge_ConfirmText" + str, "").toString();
            if (!TextUtils.isEmpty(obj) || !TextUtils.isEmpty(obj2) || !TextUtils.isEmpty(obj3) || !TextUtils.isEmpty(obj4)) {
                a(obj, obj2, obj3, obj4);
            } else {
                a(i);
            }
        } catch (Exception e2) {
            o0.a("MBAlertDialog", e2.getMessage());
        }
    }

    public void makeInsAlert(String str) {
        a.b(this, str);
    }

    public void makePlayableAlertView() {
        g DxDJysLV5r = C5436HISPj7KHQ7.DxDJysLV5r(h.b());
        if (DxDJysLV5r != null) {
            a(DxDJysLV5r.s(), DxDJysLV5r.q(), DxDJysLV5r.r(), DxDJysLV5r.o());
        } else {
            a();
        }
    }

    public void makeRVAlertView(String str) {
        try {
            Context context = getContext();
            String obj = w0.a(context, "MBridge_ConfirmTitle" + str, "").toString();
            Context context2 = getContext();
            String obj2 = w0.a(context2, "MBridge_ConfirmContent" + str, "").toString();
            Context context3 = getContext();
            String obj3 = w0.a(context3, "MBridge_CancelText" + str, "").toString();
            Context context4 = getContext();
            String obj4 = w0.a(context4, "MBridge_ConfirmText" + str, "").toString();
            g d2 = h.b().d(c.m().b());
            if (!TextUtils.isEmpty(obj) || !TextUtils.isEmpty(obj2) || !TextUtils.isEmpty(obj3) || !TextUtils.isEmpty(obj4)) {
                String language = Locale.getDefault().getLanguage();
                if (TextUtils.isEmpty(obj)) {
                    if (d2 != null) {
                        obj = d2.s();
                    } else if (TextUtils.isEmpty(language) || !language.equals("zh")) {
                        setTitle("Confirm to close? ");
                    } else {
                        setTitle("确认关闭？");
                    }
                }
                if (TextUtils.isEmpty(obj2)) {
                    if (d2 != null) {
                        obj2 = d2.q();
                    } else if (TextUtils.isEmpty(language) || !language.equals("zh")) {
                        setContent("You will not be rewarded after closing the window");
                    } else {
                        setContent("关闭后您将不会获得任何奖励噢~ ");
                    }
                }
                if (TextUtils.isEmpty(obj4)) {
                    if (d2 != null) {
                        obj4 = d2.r();
                    } else if (TextUtils.isEmpty(language) || !language.equals("zh")) {
                        setConfirmText("Close it");
                    } else {
                        setConfirmText("确认关闭");
                    }
                }
                if (TextUtils.isEmpty(obj3)) {
                    if (d2 != null) {
                        obj3 = d2.p();
                    } else if (TextUtils.isEmpty(language) || !language.equals("zh")) {
                        setCancelText("Continue");
                    } else {
                        setCancelText("继续观看");
                    }
                }
                a(obj, obj2, obj4, obj3);
            } else if (d2 != null) {
                a(d2.s(), d2.q(), d2.r(), d2.p());
            } else {
                b();
            }
        } catch (Exception e2) {
            o0.a("MBAlertDialog", e2.getMessage());
        }
    }

    public void onlyShow() {
        super.show();
    }

    public void setCancelText(String str) {
        Button button = this.a;
        if (button != null) {
            button.setText(str);
        }
    }

    public void setConfirmText(String str) {
        Button button = this.f6260b;
        if (button != null) {
            button.setText(str);
        }
    }

    public void setContent(String str) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setTitle(String str) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void show() {
        super.show();
        try {
            getWindow().setFlags(8, 8);
            super.show();
            hideNavigationBar(getWindow());
            getWindow().clearFlags(8);
        } catch (Exception e2) {
            o0.b("MBAlertDialog", e2.getMessage());
            super.show();
        }
    }

    private void a(String str, String str2, String str3, String str4) {
        setTitle(str);
        setContent(str2);
        setConfirmText(str3);
        setCancelText(str4);
    }

    private void a() {
        String language = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(language) || !language.equals("zh")) {
            setTitle("Confirm to close? ");
            setContent("You will not be rewarded after closing the window");
            setConfirmText("Close it");
            setCancelText("Continue");
            return;
        }
        setTitle("确认关闭？");
        setContent("关闭后您将不会获得任何奖励噢~ ");
        setConfirmText("确认关闭");
        setCancelText("继续试玩");
    }
}
