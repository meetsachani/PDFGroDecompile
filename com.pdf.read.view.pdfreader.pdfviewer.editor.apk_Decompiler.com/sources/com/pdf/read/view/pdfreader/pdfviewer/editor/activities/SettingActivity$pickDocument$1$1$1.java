package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.content.ContentResolver;
import android.database.Cursor;
import android.database.CursorIndexOutOfBoundsException;
import android.net.Uri;
import android.os.Environment;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV;
import java.io.File;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SettingActivity$pickDocument$1$1$1", f = "SettingActivity.kt", l = {}, m = "invokeSuspend")
public final class SettingActivity$pickDocument$1$1$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Uri $uri;
    int label;
    final /* synthetic */ SettingActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SettingActivity$pickDocument$1$1$1(SettingActivity settingActivity, Uri uri, C9872eyd3OXAZgV<? super SettingActivity$pickDocument$1$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = settingActivity;
        this.$uri = uri;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new SettingActivity$pickDocument$1$1$1(this.this$0, this.$uri, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            SettingActivity settingActivity = this.this$0;
            Uri uri = this.$uri;
            int i = SettingActivity.o0000OOO;
            settingActivity.getClass();
            try {
                ContentResolver contentResolver = settingActivity.getContentResolver();
                C8255OooO0o0.OooOO0o(contentResolver, "getContentResolver(...)");
                C8255OooO0o0.OooOOO0(uri, "contentUri");
                String str = null;
                try {
                    String[] strArr = {"_display_name"};
                    Cursor query = contentResolver.query(uri, strArr, (String) null, (String[]) null, (String) null);
                    if (query != null && query.moveToFirst()) {
                        String string = query.getString(query.getColumnIndex(strArr[0]));
                        query.close();
                        str = string;
                    }
                } catch (SecurityException e) {
                    e.printStackTrace();
                } catch (CursorIndexOutOfBoundsException e2) {
                    e2.printStackTrace();
                }
                String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
                File file = new File(absolutePath + "/Download/DocumentReader/");
                if (!file.exists()) {
                    file.mkdirs();
                }
                eyd3OXAZgV.HISPj7KHQ7(settingActivity, uri, file + RemoteSettings.FORWARD_SLASH_STRING + str);
                settingActivity.finish();
            } catch (Exception unused) {
                String string2 = settingActivity.getString(R.string.error_document_processing);
                C8255OooO0o0.OooOO0o(string2, "getString(...)");
                HISPj7KHQ7.OooO0Oo(settingActivity, string2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SettingActivity$pickDocument$1$1$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
