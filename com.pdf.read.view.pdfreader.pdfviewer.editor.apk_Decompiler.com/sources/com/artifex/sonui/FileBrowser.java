package com.artifex.sonui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.artifex.solib.a;
import com.artifex.sonui.AppFile;
import com.artifex.sonui.editor.BaseActivity;
import com.artifex.sonui.editor.SOEditText;
import com.artifex.sonui.editor.Utilities;
import com.facebook.cWbN6pumKk;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import oOOO0O0O.OooOO0O.HISPj7KHQ7;
import oOOO0O0O.o0O00000.Wja3o2vx62;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;

public class FileBrowser extends RelativeLayout {
    /* access modifiers changed from: private */
    public static AppFile c;
    ArrayList<AppFile> a;

    /* renamed from: b  reason: collision with root package name */
    ArrayList<AppFile> f3763b = new ArrayList<>();
    private AppCompatTextView btnSave;
    /* access modifiers changed from: private */
    public ConstraintLayout conStorageData;
    /* access modifiers changed from: private */
    public Handler d;
    /* access modifiers changed from: private */
    public ConstraintLayout dialogMainLayout;
    /* access modifiers changed from: private */
    public Runnable e;
    private ListView f;
    /* access modifiers changed from: private */
    public e g;
    /* access modifiers changed from: private */
    public AppFile h;
    private AppCompatImageView ivEdit;
    private LottieAnimationView ivHandAnimation;
    private BaseActivity k = null;
    /* access modifiers changed from: private */
    public SOEditText soEditText;

    public FileBrowser(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    private void a(ListView listView, View view, int i, long j) {
        final f fVar = (f) this.g.getItem(i);
        if (fVar == null) {
            return;
        }
        if (fVar.a.isCloud() && !AppFile.i()) {
            Utilities.showMessage((Activity) getContext(), getContext().getString(R.string.sodk_editor_connection_error_title), getContext().getString(R.string.sodk_editor_connection_error_body));
        } else if (fVar.a.d()) {
            checkCloudPermission(this.k, fVar.a, new AppFile.CloudPermissionChecked() {
                public void a(boolean z) {
                    if (z) {
                        FileBrowser.this.f3763b.add(fVar.a);
                        FileBrowser.c = fVar.a;
                        FileBrowser.this.d.post(FileBrowser.this.e);
                    }
                }
            });
        } else {
            this.soEditText.setText(Utilities.removeExtension(fVar.a.f3684b));
        }
    }

    private void b() {
        LayoutInflater.from(getContext()).inflate(R.layout.sodk_file_browser, this);
        this.soEditText = (SOEditText) findViewById(R.id.edit_text);
        this.conStorageData = (ConstraintLayout) findViewById(R.id.conStorageData);
        this.dialogMainLayout = (ConstraintLayout) findViewById(R.id.dialogMain);
        this.btnSave = (AppCompatTextView) findViewById(R.id.save_button);
        this.ivEdit = (AppCompatImageView) findViewById(R.id.ivEdit);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(R.id.ivHandAnimation);
        this.ivHandAnimation = lottieAnimationView;
        C8064SJowARcXwM.Wja3o2vx62(lottieAnimationView, getContext(), "file_save_hand_animation", 0, true);
        ArrayList<AppFile> arrayList = new ArrayList<>();
        this.a = arrayList;
        arrayList.add(new b(a.b(getContext()).getAbsolutePath(), getResources().getString(R.string.sodk_editor_my_documents)));
        if (a.d(getContext())) {
            this.a.add(new b(Utilities.getDownloadDirectory(getContext()).getAbsolutePath(), getResources().getString(R.string.sodk_editor_download)));
            this.a.add(new b(Utilities.getRootDirectory(getContext()).getAbsolutePath(), getResources().getString(R.string.sodk_editor_all)));
            String sDCardPath = Utilities.getSDCardPath(getContext());
            if (sDCardPath != null) {
                this.a.add(new b(sDCardPath, "SD Card"));
            }
        }
        c = null;
    }

    /* access modifiers changed from: private */
    public void c() {
        this.soEditText.setEnabled(c != null);
        this.soEditText.getText().toString().trim().length();
        Log.d("FileBrowser", "c: " + this.soEditText.getText());
    }

    public static void checkCloudPermission(final BaseActivity baseActivity, final AppFile appFile, final AppFile.CloudPermissionChecked cloudPermissionChecked) {
        if (!c.a("AppFileGoogleDrive", appFile)) {
            cloudPermissionChecked.a(true);
        } else if (baseActivity.getSharedPreferences("app_preferences", 0).getBoolean("skip_cloud_permission", false) || HISPj7KHQ7.HISPj7KHQ7(baseActivity, "android.permission.GET_ACCOUNTS") == 0) {
            cloudPermissionChecked.a(true);
        } else {
            Utilities.yesNoMessage(baseActivity, "Permission Required", "Google Drive access works better with account permission. Continue without it?", "Continue Anyway", "Request Permission", new Runnable() {
                public void run() {
                    BaseActivity.this.getSharedPreferences("app_preferences", 0).edit().putBoolean("skip_cloud_permission", true).apply();
                    cloudPermissionChecked.a(true);
                }
            }, new Runnable() {
                public void run() {
                    FileBrowser.requestPermissionOriginalFlow(BaseActivity.this, appFile, cloudPermissionChecked);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void d() {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.names_bar);
        linearLayout.removeAllViews();
        a((AppFile) null, getResources().getString(R.string.sodk_editor_storage), linearLayout);
        Iterator<AppFile> it2 = this.f3763b.iterator();
        while (it2.hasNext()) {
            linearLayout.addView(LayoutInflater.from(getContext()).inflate(R.layout.sodk_breadcrumb_slash, (ViewGroup) null));
            a(it2.next(), (String) null, linearLayout);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$a$0(AdapterView adapterView, View view, int i, long j) {
        a(this.f, view, i, j);
        if (this.ivHandAnimation.getVisibility() == 0) {
            this.ivHandAnimation.OyIbF7L6XB();
            this.ivHandAnimation.setVisibility(8);
            this.ivEdit.setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public void lambda$a$1(View view) {
        this.soEditText.requestFocus();
        ((InputMethodManager) getContext().getSystemService("input_method")).toggleSoftInput(2, 1);
    }

    /* access modifiers changed from: private */
    public static void requestPermissionOriginalFlow(BaseActivity baseActivity, AppFile appFile, AppFile.CloudPermissionChecked cloudPermissionChecked) {
    }

    public SOEditText getEditText() {
        return this.soEditText;
    }

    public String getFileName() {
        return this.soEditText.getText().toString().trim();
    }

    public AppFile getFolderAppFile() {
        return c;
    }

    private void a(AppFile appFile, String str, LinearLayout linearLayout) {
        Button button = (Button) LayoutInflater.from(getContext()).inflate(R.layout.sodk_breadcrumb_button, (ViewGroup) null);
        if (str == null) {
            str = appFile.b();
        }
        button.setText(str);
        button.setTag(appFile);
        button.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                AppFile appFile = (AppFile) view.getTag();
                if (appFile == null) {
                    FileBrowser.this.f3763b = new ArrayList<>();
                    appFile = null;
                } else {
                    ArrayList<AppFile> arrayList = new ArrayList<>();
                    Iterator<AppFile> it2 = FileBrowser.this.f3763b.iterator();
                    while (it2.hasNext()) {
                        AppFile next = it2.next();
                        arrayList.add(next);
                        if (next.isSameAs(appFile)) {
                            break;
                        }
                    }
                    FileBrowser.this.f3763b = arrayList;
                }
                FileBrowser.c = appFile;
                FileBrowser.this.d.post(FileBrowser.this.e);
            }
        });
        linearLayout.addView(button);
    }

    public void a(BaseActivity baseActivity, String str) {
        this.k = baseActivity;
        if (str != null && !str.isEmpty()) {
            this.soEditText.setText(Utilities.removeExtension(str));
        }
        this.soEditText.setSelectAllOnFocus(true);
        this.soEditText.addTextChangedListener(new TextWatcher() {
            public void afterTextChanged(Editable editable) {
                FileBrowser.this.c();
            }

            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        });
        ConstraintLayout constraintLayout = this.dialogMainLayout;
        if (!(constraintLayout == null || constraintLayout.getViewTreeObserver() == null)) {
            this.dialogMainLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                private int previousHeight = 0;

                public void onGlobalLayout() {
                    Rect rect = new Rect();
                    FileBrowser.this.dialogMainLayout.getWindowVisibleDisplayFrame(rect);
                    int height = FileBrowser.this.dialogMainLayout.getRootView().getHeight();
                    int height2 = height - rect.height();
                    if (this.previousHeight != height2) {
                        if (((double) height2) > ((double) height) * 0.15d) {
                            FileBrowser.this.conStorageData.setVisibility(8);
                        } else {
                            FileBrowser.this.conStorageData.setVisibility(0);
                        }
                        this.previousHeight = height2;
                    }
                }
            });
        }
        ListView listView = (ListView) findViewById(R.id.fileListView);
        this.f = listView;
        listView.setOnItemClickListener(new Wja3o2vx62(this));
        this.ivEdit.setOnClickListener(new cWbN6pumKk(this, 9));
        e eVar = new e(((Activity) getContext()).getLayoutInflater(), false);
        this.g = eVar;
        this.f.setAdapter(eVar);
        this.d = new Handler();
        AnonymousClass7 r2 = new Runnable() {
            public void run() {
                FileBrowser.this.findViewById(R.id.no_documents_found).setVisibility(8);
                FileBrowser.this.findViewById(R.id.enumerate_progress).setVisibility(8);
                FileBrowser.this.soEditText.clearFocus();
                Utilities.hideKeyboard(FileBrowser.this.getContext());
                FileBrowser.this.c();
                if (FileBrowser.c == null) {
                    FileBrowser.this.g.a();
                    for (int i = 0; i < FileBrowser.this.a.size(); i++) {
                        FileBrowser.this.g.a(new f(FileBrowser.this.a.get(i)));
                    }
                    AppFile.i = null;
                    FileBrowser.this.f3763b.clear();
                    FileBrowser.this.d();
                } else if (!FileBrowser.c.serviceAvailable()) {
                    FileBrowser.c = null;
                    FileBrowser.this.d.post(FileBrowser.this.e);
                    return;
                } else {
                    FileBrowser.this.findViewById(R.id.enumerate_progress).setVisibility(0);
                    FileBrowser.this.g.a();
                    FileBrowser.this.h = FileBrowser.c.enumerateDir(new AppFile.EnumerateListener() {
                        public void a(ArrayList<AppFile> arrayList) {
                            if (arrayList != null) {
                                ArrayList arrayList2 = new ArrayList();
                                Iterator<AppFile> it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    AppFile next = it2.next();
                                    if (next.d() || next.b(FileBrowser.this.getContext())) {
                                        arrayList2.add(next);
                                    }
                                }
                                arrayList2.sort(new Comparator<AppFile>() {
                                    public int compare(AppFile appFile, AppFile appFile2) {
                                        return appFile.b().compareToIgnoreCase(appFile2.b());
                                    }
                                });
                                Iterator it3 = arrayList2.iterator();
                                while (it3.hasNext()) {
                                    FileBrowser.this.g.a(new f((AppFile) it3.next()));
                                }
                                if (arrayList2.size() == 0) {
                                    FileBrowser.this.findViewById(R.id.no_documents_found).setVisibility(0);
                                } else {
                                    FileBrowser.this.findViewById(R.id.no_documents_found).setVisibility(8);
                                }
                                FileBrowser.this.findViewById(R.id.enumerate_progress).setVisibility(8);
                                return;
                            }
                            FileBrowser.c = null;
                            FileBrowser.this.d.post(FileBrowser.this.e);
                        }
                    });
                }
                FileBrowser.this.d();
            }
        };
        this.e = r2;
        this.d.post(r2);
    }
}
