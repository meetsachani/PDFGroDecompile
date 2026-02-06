package com.artifex.sonui.editor;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.viewmodel.BaseViewModel;
import java.util.Locale;

public class BaseActivity extends ParentBaseActivity {
    private static BaseActivity mCurrentActivity;
    private static PermissionResultHandler mPermissionResultHandler;
    private static ResultHandler mResultHandler;
    private static ResumeHandler mResumeHandler;

    public interface PermissionResultHandler {
        boolean handle(int i, String[] strArr, int[] iArr);
    }

    public interface ResultHandler {
        boolean handle(int i, int i2, Intent intent);
    }

    public interface ResumeHandler {
        void handle();
    }

    public static BaseActivity getCurrentActivity() {
        return mCurrentActivity;
    }

    private void setLocale(String str) {
        setLocale(new Locale(str));
    }

    public static void setPermissionResultHandler(PermissionResultHandler permissionResultHandler) {
        mPermissionResultHandler = permissionResultHandler;
    }

    public static void setResultHandler(ResultHandler resultHandler) {
        mResultHandler = resultHandler;
    }

    public static void setResumeHandler(ResumeHandler resumeHandler) {
        mResumeHandler = resumeHandler;
    }

    @Nullable
    public BaseViewModel getBaseViewModel() {
        return null;
    }

    public boolean isSlideShow() {
        return false;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        ResultHandler resultHandler = mResultHandler;
        if (resultHandler == null || !resultHandler.handle(i, i2, intent)) {
            super.onActivityResult(i, i2, intent);
        }
    }

    public void onBackPressedCallback(boolean z) {
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public void onPause() {
        mCurrentActivity = null;
        super.onPause();
    }

    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        PermissionResultHandler permissionResultHandler = mPermissionResultHandler;
        if (permissionResultHandler == null || !permissionResultHandler.handle(i, strArr, iArr)) {
            super.onRequestPermissionsResult(i, strArr, iArr);
        }
    }

    public void onResume() {
        mCurrentActivity = this;
        super.onResume();
        ResumeHandler resumeHandler = mResumeHandler;
        if (resumeHandler != null) {
            resumeHandler.handle();
        }
    }

    private void setLocale(Locale locale) {
        Locale.setDefault(locale);
        Configuration configuration = getBaseContext().getResources().getConfiguration();
        configuration.locale = locale;
        getBaseContext().getResources().updateConfiguration(configuration, getBaseContext().getResources().getDisplayMetrics());
    }
}
