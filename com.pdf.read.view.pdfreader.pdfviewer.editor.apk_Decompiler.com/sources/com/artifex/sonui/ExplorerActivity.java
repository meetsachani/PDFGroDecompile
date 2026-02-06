package com.artifex.sonui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.supportv1.v4.app.FragmentActivity;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import com.artifex.solib.ConfigOptions;
import com.artifex.sonui.AppFile;
import com.artifex.sonui.ChoosePathActivity;
import com.artifex.sonui.SOFileGrid;
import com.artifex.sonui.SortOrderMenu;
import com.artifex.sonui.editor.BaseActivity;
import com.artifex.sonui.editor.NUIActivity;
import com.artifex.sonui.editor.PrintHelperPdf;
import com.artifex.sonui.editor.SODocSession;
import com.artifex.sonui.editor.SOEditText;
import com.artifex.sonui.editor.SOFileDatabase;
import com.artifex.sonui.editor.SOFileState;
import com.artifex.sonui.editor.SOTextView;
import com.artifex.sonui.editor.ToolbarButton;
import com.artifex.sonui.editor.Utilities;
import com.artifex.sonui.i;
import com.google.ads.mediation.inmobi.InMobiNetworkKeys;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.ironsource.d9;
import com.ironsource.m5;
import java.io.File;
import java.io.FileFilter;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.OooOO0O.HISPj7KHQ7;
import oOOO0O0O.OooOO0O.eyd3OXAZgV;
import oOOO0O0O.OooOooo.o00O0O;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import org.slf4j.Marker;

public class ExplorerActivity extends BaseActivity {
    public static final k[] a = new k[6];

    /* renamed from: b  reason: collision with root package name */
    public static final k[] f3738b = new k[12];
    /* access modifiers changed from: private */
    public static AppFile j;
    /* access modifiers changed from: private */
    public ToolbarButton A;
    /* access modifiers changed from: private */
    public ToolbarButton B;
    /* access modifiers changed from: private */
    public ToolbarButton C;
    private ArrayList<Button> D = new ArrayList<>();
    private boolean E = false;
    /* access modifiers changed from: private */
    public boolean F = false;
    /* access modifiers changed from: private */
    public boolean G = false;
    private int H = 0;
    /* access modifiers changed from: private */
    public AppFile I = null;
    private d J;
    private a K;
    /* access modifiers changed from: private */
    public boolean L = false;
    /* access modifiers changed from: private */
    public AppFile M = null;
    /* access modifiers changed from: private */
    public boolean N = false;
    private TextWatcher O = null;
    SOTextView c;
    List<AppFile> d;
    List<AppFile> e = new ArrayList();
    ArrayList<AppFile> f = new ArrayList<>();
    protected boolean g = true;
    /* access modifiers changed from: private */
    public ExplorerListView h;
    /* access modifiers changed from: private */
    public e i;
    /* access modifiers changed from: private */
    public Handler k;
    /* access modifiers changed from: private */
    public Runnable l;
    private SOFileGrid m;
    /* access modifiers changed from: private */
    public j n;
    /* access modifiers changed from: private */
    public int o;
    private o00O0O p;
    /* access modifiers changed from: private */
    public SOEditText q;
    /* access modifiers changed from: private */
    public SOTextView r;
    private SOTextView s;
    /* access modifiers changed from: private */
    public SortOrderMenu t;
    /* access modifiers changed from: private */
    public int u = 1;
    private ConfigOptions v;
    private ArrayList<ToolbarButton> w;
    /* access modifiers changed from: private */
    public ToolbarButton x;
    /* access modifiers changed from: private */
    public ToolbarButton y;
    /* access modifiers changed from: private */
    public ToolbarButton z;

    public interface a {
        void a(AppFile appFile);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00a9, code lost:
        return 0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00a1 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00a7 A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int a(com.artifex.sonui.AppFile r4, com.artifex.sonui.AppFile r5) {
        /*
            r3 = this;
            int r0 = r3.u
            java.lang.String r1 = "000"
            switch(r0) {
                case 2: goto L_0x00ab;
                case 3: goto L_0x0095;
                case 4: goto L_0x0083;
                case 5: goto L_0x0060;
                case 6: goto L_0x003d;
                case 7: goto L_0x0029;
                case 8: goto L_0x0015;
                default: goto L_0x0007;
            }
        L_0x0007:
            java.lang.String r4 = r4.b()
            java.lang.String r5 = r5.b()
            int r4 = r4.compareToIgnoreCase(r5)
            goto L_0x00b7
        L_0x0015:
            long r0 = r4.e()
            long r4 = r5.e()
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x0023
            goto L_0x00a7
        L_0x0023:
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 <= 0) goto L_0x00a9
            goto L_0x00a1
        L_0x0029:
            long r0 = r4.e()
            long r4 = r5.e()
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x0037
            goto L_0x00a1
        L_0x0037:
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 <= 0) goto L_0x00a9
            goto L_0x00a7
        L_0x003d:
            boolean r0 = r4.d()
            if (r0 != 0) goto L_0x004c
            java.lang.String r4 = r4.b()
            java.lang.String r4 = com.artifex.solib.a.g(r4)
            goto L_0x004d
        L_0x004c:
            r4 = r1
        L_0x004d:
            boolean r0 = r5.d()
            if (r0 != 0) goto L_0x005b
            java.lang.String r5 = r5.b()
            java.lang.String r1 = com.artifex.solib.a.g(r5)
        L_0x005b:
            int r4 = r1.compareToIgnoreCase(r4)
            goto L_0x00b7
        L_0x0060:
            boolean r0 = r4.d()
            if (r0 != 0) goto L_0x006f
            java.lang.String r4 = r4.b()
            java.lang.String r4 = com.artifex.solib.a.g(r4)
            goto L_0x0070
        L_0x006f:
            r4 = r1
        L_0x0070:
            boolean r0 = r5.d()
            if (r0 != 0) goto L_0x007e
            java.lang.String r5 = r5.b()
            java.lang.String r1 = com.artifex.solib.a.g(r5)
        L_0x007e:
            int r4 = r4.compareToIgnoreCase(r1)
            goto L_0x00b7
        L_0x0083:
            long r0 = r4.f()
            long r4 = r5.f()
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x0090
            goto L_0x00a7
        L_0x0090:
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 <= 0) goto L_0x00a9
            goto L_0x00a1
        L_0x0095:
            long r0 = r4.f()
            long r4 = r5.f()
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x00a3
        L_0x00a1:
            r4 = 1
            goto L_0x00b7
        L_0x00a3:
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 <= 0) goto L_0x00a9
        L_0x00a7:
            r4 = -1
            goto L_0x00b7
        L_0x00a9:
            r4 = 0
            goto L_0x00b7
        L_0x00ab:
            java.lang.String r5 = r5.b()
            java.lang.String r4 = r4.b()
            int r4 = r5.compareToIgnoreCase(r4)
        L_0x00b7:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.ExplorerActivity.a(com.artifex.sonui.AppFile, com.artifex.sonui.AppFile):int");
    }

    private void f() {
        ArrayList<ToolbarButton> arrayList = new ArrayList<>();
        this.w = arrayList;
        arrayList.add(this.x);
        this.w.add(this.y);
        this.w.add(this.A);
        this.w.add(this.C);
        if (this.B != null) {
            if (this.v.h()) {
                this.B.setVisibility(0);
                this.w.add(this.B);
            } else {
                this.B.setVisibility(8);
            }
        }
        if (this.z == null) {
            return;
        }
        if (this.v.m() || this.v.n()) {
            this.z.setVisibility(0);
            this.w.add(this.z);
            return;
        }
        this.z.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public void h() {
        this.E = true;
        setContentView(C6676OooO0o.o00Oo0("sodk_explorer"));
        File b2 = com.artifex.solib.a.b((Context) this);
        if (!b2.exists()) {
            b2.mkdir();
        }
        this.c = (SOTextView) findViewById(C6676OooO0o.ooOO("preview_page_counter"));
        this.x = (ToolbarButton) findViewById(C6676OooO0o.ooOO("preview_copy_button"));
        this.y = (ToolbarButton) findViewById(C6676OooO0o.ooOO("preview_delete_button"));
        this.z = (ToolbarButton) findViewById(C6676OooO0o.ooOO("preview_print_button"));
        this.A = (ToolbarButton) findViewById(C6676OooO0o.ooOO("preview_rename_button"));
        this.B = (ToolbarButton) findViewById(C6676OooO0o.ooOO("preview_share_button"));
        this.C = (ToolbarButton) findViewById(C6676OooO0o.ooOO("preview_present_button"));
        this.G = true;
        a(this.x);
        a(this.y);
        a(this.z);
        a(this.A);
        a(this.B);
        a(this.C);
        d dVar = this.J;
        if (dVar != null) {
            dVar.b();
        }
        f();
        com.artifex.solib.a.a((Context) this);
        SOFileDatabase.init(this);
        j = null;
        o();
        SortOrderMenu sortOrderMenu = (SortOrderMenu) findViewById(C6676OooO0o.ooOO("sort_menu"));
        this.t = sortOrderMenu;
        sortOrderMenu.setSortOrderListener(new SortOrderMenu.SortOrderListener() {
            public void a(int i) {
                int unused = ExplorerActivity.this.u = i;
                ExplorerActivity.this.s();
            }
        });
        a(1);
        b(1);
        int color = getColor(C6676OooO0o.OoooooO("sodk_filegrid_template_text"));
        SOFileGrid sOFileGrid = (SOFileGrid) findViewById(C6676OooO0o.ooOO("create_new_grid"));
        final j jVar = new j(getBaseContext(), a, color);
        sOFileGrid.setAdapter(jVar);
        sOFileGrid.setListener(new SOFileGrid.Listener() {
            public void a(int i) {
                ExplorerActivity.this.a((k) jVar.getItem(i));
            }
        });
        SOFileGrid sOFileGrid2 = (SOFileGrid) findViewById(C6676OooO0o.ooOO("templates_grid"));
        final j jVar2 = new j(getBaseContext(), f3738b, color);
        sOFileGrid2.setAdapter(jVar2);
        sOFileGrid2.setListener(new SOFileGrid.Listener() {
            public void a(int i) {
                ExplorerActivity.this.a((k) jVar2.getItem(i));
            }
        });
        k[] n2 = n();
        this.m = (SOFileGrid) findViewById(C6676OooO0o.ooOO("recent_grid"));
        j jVar3 = new j(getBaseContext(), n2, getColor(C6676OooO0o.OoooooO("sodk_filegrid_default_text")));
        this.n = jVar3;
        this.m.setAdapter(jVar3);
        this.m.setListener(new SOFileGrid.Listener() {
            public void a(int i) {
                final AppFile appFile = ((k) ExplorerActivity.this.n.getItem(i)).f;
                appFile.copyFromRemote(this, new AppFile.AppFileListener() {
                    public void a(AppFile.a aVar) {
                        if (aVar == AppFile.a.Success) {
                            ExplorerActivity.this.c(appFile);
                        } else if (aVar != AppFile.a.Cancel) {
                            AnonymousClass34 r4 = AnonymousClass34.this;
                            Utilities.showMessage(this, ExplorerActivity.this.getString(C6676OooO0o.o00Ooo("sodk_editor_error")), ExplorerActivity.this.getString(C6676OooO0o.o00Ooo("sodk_editor_error_copying_from_remote")));
                        }
                    }
                });
            }
        });
        findViewById(C6676OooO0o.ooOO("storage_icon")).setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                ExplorerActivity.this.u();
            }
        });
        new MyLinearLayoutManager(this).setOrientation(0);
        C2371HISPj7KHQ7.OooOOo(findViewById(C6676OooO0o.ooOO("preview_pager")));
        throw null;
    }

    /* access modifiers changed from: private */
    public void j() {
        View findViewById = findViewById(C6676OooO0o.ooOO("menu_panel"));
        View findViewById2 = findViewById(C6676OooO0o.ooOO("right_panel"));
        findViewById(C6676OooO0o.ooOO("menu_cover")).setVisibility(0);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) findViewById2.getLayoutParams();
        layoutParams.rightMargin = -findViewById.getLayoutParams().width;
        findViewById2.setLayoutParams(layoutParams);
        findViewById.setTranslationX(0.0f);
        findViewById.setVisibility(0);
    }

    /* access modifiers changed from: private */
    public void k() {
        View findViewById = findViewById(C6676OooO0o.ooOO("menu_panel"));
        View findViewById2 = findViewById(C6676OooO0o.ooOO("right_panel"));
        findViewById(C6676OooO0o.ooOO("menu_cover")).setVisibility(8);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) findViewById2.getLayoutParams();
        layoutParams.rightMargin = 0;
        findViewById2.setLayoutParams(layoutParams);
        if (Utilities.isPhoneDevice(this)) {
            findViewById.setVisibility(8);
        }
    }

    private void m() {
    }

    private void o() {
        k[] kVarArr = a;
        kVarArr[0] = new k("document-blank.docx", "docx-2007.png", "Document.docx");
        kVarArr[1] = new k("presentation-blank.pptx", "pptx-2007.png", "Presentation.pptx");
        kVarArr[2] = new k("spreadsheet-blank.xlsx", "xlsx-2007.png", "Spreadsheet.xlsx");
        kVarArr[3] = new k("document-office2003.doc", "doc-1997.png", "2003 document.doc", "Document.docx");
        kVarArr[4] = new k("presentation-office2003.ppt", "ppt-1997.png", "2003 presentation.ppt", "Presentation.pptx");
        kVarArr[5] = new k("spreadsheet-office2003.xls", "xls-1997.png", "2003 spreadsheet.xls", "Spreadsheet.xlsx");
        k[] kVarArr2 = f3738b;
        kVarArr2[0] = new k("template-docx-a.docx", "template-docx-a.png", "Resume.docx");
        kVarArr2[1] = new k("template-docx-b.docx", "template-docx-b.png", "Report II.docx");
        kVarArr2[2] = new k("template-pptx-a.pptx", "template-pptx-a.png", "Dark II.pptx");
        kVarArr2[3] = new k("template-pptx-b.pptx", "template-pptx-b.png", "Light II.pptx");
        kVarArr2[4] = new k("template-xlsx-a.xlsx", "template-xlsx-a.png", "Expenses II.xlsx");
        kVarArr2[5] = new k("template-xlsx-b.xlsx", "template-xlsx-b.png", "Invoice.xlsx");
        kVarArr2[6] = new k("document-letter.docx", "document-letter.png", "Letter.docx");
        kVarArr2[7] = new k("document-report.docx", "document-report.png", "Report I.docx");
        kVarArr2[8] = new k("presentation-dark-amber.pptx", "presentation-dark-amber.png", "Dark I.pptx");
        kVarArr2[9] = new k("presentation-light-bubbles.pptx", "presentation-light-bubbles.png", "Light I.pptx");
        kVarArr2[10] = new k("spreadsheet-chart-data.xlsx", "spreadsheet-chart-data.png", "Chart.xlsx");
        kVarArr2[11] = new k("spreadsheet-expense-budget.xlsx", "spreadsheet-expense-budget.png", "Expenses I.xlsx");
    }

    /* access modifiers changed from: private */
    public void v() {
        LinearLayout linearLayout = (LinearLayout) findViewById(C6676OooO0o.ooOO("names_bar"));
        linearLayout.removeAllViews();
        this.D = new ArrayList<>();
        a((AppFile) null, getString(C6676OooO0o.o00Ooo("sodk_editor_storage")), linearLayout);
        for (AppFile a2 : this.e) {
            linearLayout.addView((SOTextView) LayoutInflater.from(this).inflate(C6676OooO0o.o00Oo0("sodk_breadcrumb_slash"), (ViewGroup) null));
            a(a2, (String) null, linearLayout);
        }
    }

    public void onActivityResult(int i2, int i3, Intent intent) {
        int i4;
        a aVar = this.K;
        if (aVar == null || i2 != aVar.a()) {
            super.onActivityResult(i2, i3, intent);
            return;
        }
        boolean a2 = this.K.a(i2, i3, intent, this);
        View findViewById = findViewById(C6676OooO0o.ooOO("main_explorer_layout"));
        if (a2) {
            SOFileState autoOpen = SOFileState.getAutoOpen(this);
            i4 = 0;
            if (autoOpen != null) {
                SOFileState.clearAutoOpen(this);
                a(autoOpen, 0);
            }
        } else {
            i4 = 4;
        }
        if (findViewById != null) {
            findViewById.setVisibility(i4);
        }
    }

    public void onBackPressed() {
        if (findViewById(C6676OooO0o.ooOO("preview_panel")).getVisibility() != 0) {
            View findViewById = findViewById(C6676OooO0o.ooOO("menu_panel"));
            if (Utilities.isPhoneDevice(this) && findViewById.getVisibility() == 0) {
                k();
            } else if (findViewById(C6676OooO0o.ooOO("storage_panel")).getVisibility() != 0 || this.D.size() <= 1) {
                moveTaskToBack(true);
            } else {
                ((Button) C2371HISPj7KHQ7.BsUTWEAMAI(2, this.D)).performClick();
            }
        } else {
            throw null;
        }
    }

    public void onClickBuyPro(View view) {
    }

    public void onClickControlCopy(View view) {
        d(((f) view.getTag()).a);
    }

    public void onClickControlDelete(View view) {
        final AppFile appFile = ((f) view.getTag()).a;
        String b2 = appFile.b();
        boolean d2 = appFile.d();
        int o00Ooo = C6676OooO0o.o00Ooo("sodk_editor_delete");
        if (d2) {
            Utilities.showMessage(this, getString(o00Ooo), String.format(getString(C6676OooO0o.o00Ooo("sodk_editor_is_a_directory")), new Object[]{b2}));
            return;
        }
        Utilities.yesNoMessage(this, getString(o00Ooo), String.format(getString(C6676OooO0o.o00Ooo("sodk_editor_do_you_really_want_to_delete")), new Object[]{b2}), getString(o00Ooo), getString(C6676OooO0o.o00Ooo("sodk_editor_cancel")), new Runnable() {
            public void run() {
                appFile.deleteFile(this, new AppFile.AppFileListener() {
                    public void a(AppFile.a aVar) {
                        ExplorerActivity.this.s();
                    }
                });
            }
        }, (Runnable) null);
    }

    public void onClickControlLogout(View view) {
        final AppFile appFile = ((f) view.getTag()).a;
        Utilities.yesNoMessage(this, String.format(getString(C6676OooO0o.o00Ooo("sodk_editor_confirm_logout_title")), new Object[]{appFile.b()}), String.format(getString(C6676OooO0o.o00Ooo("sodk_editor_confirm_logout_message")), new Object[0]), getString(C6676OooO0o.o00Ooo("sodk_editor_log_out")), getString(C6676OooO0o.o00Ooo("sodk_editor_cancel")), new Runnable() {
            public void run() {
                appFile.Logout(new AppFile.LogoutListener() {
                    public void a() {
                        ChooseDocListItemView.a((ViewGroup) ExplorerActivity.this.h);
                    }
                });
            }
        }, new Runnable() {
            public void run() {
                ChooseDocListItemView.a((ViewGroup) ExplorerActivity.this.h);
            }
        });
    }

    public void onClickControlRename(View view) {
        a(((f) view.getTag()).a, false);
    }

    public void onClickControlShare(View view) {
        b(((f) view.getTag()).a, true);
    }

    public void onClickCreateHeader(View view) {
        b(1);
    }

    public void onClickCreateNew(View view) {
        k();
        a(3);
    }

    public void onClickGettingStarted(View view) {
        c(getString(2131623936));
    }

    public void onClickMenuCover(View view) {
        k();
    }

    public void onClickPreviewGoBack(View view) {
        throw null;
    }

    public void onClickRecent(View view) {
        k();
        t();
        a(2);
    }

    public void onClickRestorePurchase(View view) {
    }

    public void onClickStorage(View view) {
        k();
        a(1);
        s();
    }

    public void onClickSubscribeMonth(View view) {
    }

    public void onClickSubscribeYear(View view) {
    }

    public void onClickSupport(View view) {
        String str;
        try {
            DoSupportActivity.class.getMethod(m5.v, new Class[]{Activity.class}).invoke((Object) null, new Object[]{this});
            return;
        } catch (LinkageError unused) {
            str = "onClickSupport:  LinkageError";
        } catch (NoSuchMethodException unused2) {
            str = "onClickSupport: NoSuchMethodException";
        } catch (SecurityException unused3) {
            str = "onClickSupport: SecurityException";
        } catch (IllegalAccessException unused4) {
            str = "onClickSupport: IllegalAccessException";
        } catch (InvocationTargetException unused5) {
            str = "onClickSupport: InvocationTargetException";
        } catch (ClassNotFoundException unused6) {
            return;
        }
        Log.e("ExplorerActivity", str);
    }

    public void onClickTemplatesHeader(View view) {
        b(2);
    }

    public void onClickUserGuide(View view) {
        c(getString(C6676OooO0o.o00Ooo("USER_GUIDE")));
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m();
        l();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a();
    }

    public void onDestroy() {
        d dVar = this.J;
        if (dVar != null) {
            dVar.a();
        }
        super.onDestroy();
    }

    public void onPause() {
        if (Utilities.isChromebook(this)) {
            PrintHelperPdf.setPrinting(false);
        }
        r();
        super.onPause();
    }

    public void onPreviewCopy(View view) {
        d(this.M);
    }

    public void onPreviewDelete(View view) {
        String format = String.format(getString(C6676OooO0o.o00Ooo("sodk_editor_do_you_really_want_to_delete")), new Object[]{this.M.b()});
        int o00Ooo = C6676OooO0o.o00Ooo("sodk_editor_delete");
        Utilities.yesNoMessage(this, getString(o00Ooo), format, getString(o00Ooo), getString(C6676OooO0o.o00Ooo("sodk_editor_cancel")), new Runnable() {
            public void run() {
                o00O0O unused = ExplorerActivity.this.getClass();
                throw null;
            }
        }, (Runnable) null);
    }

    public void onPreviewPrint(View view) {
        if (this.v.m() || this.v.n()) {
            g gVar = (g) Utilities.getDataLeakHandlers();
            if (gVar != null) {
                try {
                    Utilities.setFileStateForPrint(SOFileState.toString(SOFileDatabase.getDatabase().getValue(this.M.c())));
                    gVar.initDataLeakHandlers(this);
                    throw null;
                } catch (Exception unused) {
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }
    }

    public void onPreviewRename(View view) {
        a(this.M, true);
    }

    public void onPreviewShare(View view) {
        if (this.v.h()) {
            b(this.M, false);
        }
    }

    public void onPreviewSlideshow(View view) {
        Utilities.hideKeyboard(this);
        throw null;
    }

    public void onResume() {
        super.onResume();
        c();
    }

    private void d(final AppFile appFile) {
        ChoosePathActivity.a(this, 3, false, new ChoosePathActivity.a() {
            public void a() {
            }

            public void a(FileBrowser fileBrowser) {
                String fileName = fileBrowser.getFileName();
                if (!Utilities.isValidFilename(fileName)) {
                    Utilities.showMessage(this, "", ExplorerActivity.this.getString(C6676OooO0o.o00Ooo("sodk_editor_invalid_file_name")));
                    return;
                }
                final AppFile child = fileBrowser.getFolderAppFile().child(C0810OooO0o.OooO0oo(fileName, ".", com.artifex.solib.a.g(appFile.b())));
                if (appFile.isSameAs(child)) {
                    Utilities.showMessage(this, "", ExplorerActivity.this.getString(C6676OooO0o.o00Ooo("sodk_editor_copy_same_file")));
                } else {
                    child.exists(new AppFile.ExistsListener() {
                        public void a(boolean z) {
                            if (z) {
                                Activity activity = this;
                                Utilities.yesNoMessage(activity, activity.getString(C6676OooO0o.o00Ooo("sodk_editor_replace_file_title")), this.getString(C6676OooO0o.o00Ooo("sodk_editor_replace_file_body")), this.getString(C6676OooO0o.o00Ooo("sodk_editor_yes")), this.getString(C6676OooO0o.o00Ooo("sodk_editor_no")), new Runnable() {
                                    public void run() {
                                        AnonymousClass1 r0 = AnonymousClass1.this;
                                        AnonymousClass27 r1 = AnonymousClass27.this;
                                        ExplorerActivity.this.b(appFile, child);
                                    }
                                }, new Runnable() {
                                    public void run() {
                                    }
                                });
                                return;
                            }
                            AnonymousClass27 r8 = AnonymousClass27.this;
                            ExplorerActivity.this.b(appFile, child);
                        }
                    });
                }
            }
        }, appFile.b());
    }

    /* access modifiers changed from: private */
    public void e() {
        File[] listFiles;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        arrayList.add(new b(com.artifex.solib.a.b((Context) this).getAbsolutePath(), getString(C6676OooO0o.o00Ooo("sodk_editor_my_documents"))));
        if (this.g) {
            File filesDir = getFilesDir();
            if (filesDir.exists() && (listFiles = filesDir.listFiles(new FileFilter() {
                public boolean accept(File file) {
                    String name = file.getName();
                    return !name.startsWith(".") && Utilities.isDocTypeSupported(this, name);
                }
            })) != null && listFiles.length > 0) {
                this.d.add(new b(filesDir.getAbsolutePath(), getString(C6676OooO0o.o00Ooo("sodk_editor_my_documents2"))));
            }
        }
        if (com.artifex.solib.a.d((Context) this)) {
            this.d.add(new b(Utilities.getDownloadDirectory(this).getAbsolutePath(), getString(C6676OooO0o.o00Ooo("sodk_editor_download"))));
            this.d.add(new b(Utilities.getRootDirectory(this).getAbsolutePath(), getString(C6676OooO0o.o00Ooo("sodk_editor_all"))));
            String sDCardPath = Utilities.getSDCardPath(this);
            if (sDCardPath != null) {
                this.d.add(new b(sDCardPath, "SD Card"));
            }
        }
        AppFile a2 = c.a("root", "Google Drive", true, true);
        if (a2 != null) {
            this.d.add(a2);
        }
        AppFile b2 = c.b("0", "Box", true, true);
        if (b2 != null) {
            this.d.add(b2);
        }
        AppFile c2 = c.c(RemoteSettings.FORWARD_SLASH_STRING, "Dropbox", true, true);
        if (c2 != null) {
            this.d.add(c2);
        }
    }

    /* access modifiers changed from: private */
    public void g() {
        int size = this.w.size();
        int maxWidth = ToolbarButton.getMaxWidth((ToolbarButton[]) this.w.toArray(new ToolbarButton[size]));
        this.H = maxWidth;
        ArrayList<ToolbarButton> arrayList = this.w;
        ToolbarButton.setAllSameSize(maxWidth, (ToolbarButton[]) arrayList.toArray(new ToolbarButton[arrayList.size()]));
        ((LinearLayout) findViewById(C6676OooO0o.ooOO("box5"))).setWeightSum((float) size);
    }

    /* access modifiers changed from: private */
    public void i() {
        int i2;
        SOTextView sOTextView;
        this.i.a();
        if (!this.f.isEmpty()) {
            Iterator<AppFile> it2 = this.f.iterator();
            while (it2.hasNext()) {
                AppFile next = it2.next();
                if (b(next)) {
                    this.i.a(new f(next));
                }
            }
        }
        if (this.i.getCount() == 0) {
            sOTextView = this.r;
            i2 = 0;
        } else {
            sOTextView = this.r;
            i2 = 8;
        }
        sOTextView.setVisibility(i2);
    }

    private void l() {
        final View findViewById = findViewById(C6676OooO0o.ooOO("main_explorer_layout"));
        if (findViewById != null) {
            findViewById.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                public void onGlobalLayout() {
                    findViewById.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    boolean isPhoneDevice = Utilities.isPhoneDevice(this);
                    int ooOO = C6676OooO0o.ooOO("device_files_header");
                    int ooOO2 = C6676OooO0o.ooOO("menu3");
                    int ooOO3 = C6676OooO0o.ooOO("menu2");
                    int ooOO4 = C6676OooO0o.ooOO("menu");
                    int ooOO5 = C6676OooO0o.ooOO("menu_and_search");
                    int ooOO6 = C6676OooO0o.ooOO("buy_pro_container");
                    int Ooooooo = C6676OooO0o.Ooooooo("sodk_recent_files_top_margin");
                    int ooOO7 = C6676OooO0o.ooOO("recent_file_container");
                    int ooOO8 = C6676OooO0o.ooOO("menu_panel");
                    int ooOO9 = C6676OooO0o.ooOO("create_new_container");
                    String str = "box2";
                    if (isPhoneDevice) {
                        ExplorerActivity.this.findViewById(ooOO8).getLayoutParams().width = (int) ExplorerActivity.this.getBaseContext().getResources().getDimension(C6676OooO0o.Ooooooo("sodk_menu_panel_width"));
                        ExplorerActivity.this.findViewById(ooOO8).setVisibility(8);
                        ExplorerActivity.this.findViewById(ooOO4).setVisibility(0);
                        ExplorerActivity.this.findViewById(ooOO3).setVisibility(0);
                        ExplorerActivity.this.findViewById(ooOO2).setVisibility(0);
                        ExplorerActivity.this.findViewById(ooOO).setVisibility(8);
                        ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("device_files_container")).setBackgroundResource(C6676OooO0o.o0OoOo0("sodk_explorer_my_documents_phone"));
                        int dimension = (int) ExplorerActivity.this.getBaseContext().getResources().getDimension(C6676OooO0o.Ooooooo("sodk_my_doc_padding_phone"));
                        ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("storage_panel")).setPadding(dimension, 0, dimension, 0);
                        ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("sort_menu")).setTranslationY((float) ((int) ExplorerActivity.this.getBaseContext().getResources().getDimension(C6676OooO0o.Ooooooo("sodk_sort_menu_y_trans_phone"))));
                        ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("recent_files_header")).setVisibility(8);
                        ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("recent_file_grid")).setBackgroundResource(C6676OooO0o.o0OoOo0("sodk_explorer_recent_file_grid_wrapper_phone"));
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ExplorerActivity.this.findViewById(ooOO7).getLayoutParams();
                        Resources resources = ExplorerActivity.this.getBaseContext().getResources();
                        int Ooooooo2 = C6676OooO0o.Ooooooo("sodk_recent_files_margin_phone");
                        int dimension2 = (int) resources.getDimension(Ooooooo2);
                        layoutParams.setMargins(dimension2, (int) ExplorerActivity.this.getBaseContext().getResources().getDimension(Ooooooo), dimension2, dimension2);
                        ExplorerActivity.this.findViewById(ooOO7).setLayoutParams(layoutParams);
                        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) ((LinearLayout) ExplorerActivity.this.findViewById(ooOO6)).getLayoutParams();
                        int dimension3 = (int) ExplorerActivity.this.getBaseContext().getResources().getDimension(Ooooooo2);
                        layoutParams2.setMargins(dimension3, (int) ExplorerActivity.this.getBaseContext().getResources().getDimension(Ooooooo), dimension3, dimension3);
                        ExplorerActivity.this.findViewById(ooOO6).setLayoutParams(layoutParams2);
                        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ExplorerActivity.this.findViewById(ooOO9).getLayoutParams();
                        int dimension4 = (int) ExplorerActivity.this.getBaseContext().getResources().getDimension(C6676OooO0o.Ooooooo("sodk_create_new_margin_phone"));
                        layoutParams3.setMargins(dimension4, (int) ExplorerActivity.this.getBaseContext().getResources().getDimension(C6676OooO0o.Ooooooo("sodk_create_new_top_margin")), dimension4, dimension4);
                        ExplorerActivity.this.findViewById(ooOO9).setLayoutParams(layoutParams3);
                        ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("create_new_sub_panel")).setBackgroundResource(C6676OooO0o.o0OoOo0("sodk_explorer_file_grid_wrapper_phone"));
                        ExplorerActivity.this.findViewById(ooOO9).setBackgroundResource(C6676OooO0o.o0OoOo0("sodk_explorer_create_panel_bg_phone"));
                        ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("create_new_header")).setBackgroundResource(C6676OooO0o.o0OoOo0("sodk_create_new_header_bg_phone"));
                        ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("templates_header")).setBackgroundResource(C6676OooO0o.o0OoOo0("sodk_templates_header_bg_phone"));
                        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) ExplorerActivity.this.findViewById(ooOO5).getLayoutParams();
                        layoutParams4.gravity = 0;
                        ExplorerActivity.this.findViewById(ooOO5).setLayoutParams(layoutParams4);
                        if (ExplorerActivity.this.G) {
                            ExplorerActivity.this.x.hideText();
                            ExplorerActivity.this.y.hideText();
                            ExplorerActivity.this.z.hideText();
                            ExplorerActivity.this.A.hideText();
                            ExplorerActivity.this.B.hideText();
                            ExplorerActivity.this.C.hideText();
                        }
                        ((SOTextView) ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("preview_short_name"))).setTextSize(2, 10.0f);
                        ((SOTextView) ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("preview_long_name"))).setTextSize(2, 10.0f);
                        ExplorerActivity.this.c.setTextSize(2, 10.0f);
                        int convertDpToPixel = Utilities.convertDpToPixel(1.0f);
                        ExplorerActivity.this.findViewById(C6676OooO0o.ooOO(str)).setPadding(convertDpToPixel, convertDpToPixel, convertDpToPixel, convertDpToPixel);
                    } else {
                        ExplorerActivity.this.findViewById(ooOO8).getLayoutParams().width = (int) ExplorerActivity.this.getBaseContext().getResources().getDimension(C6676OooO0o.Ooooooo("sodk_menu_panel_width_phone"));
                        ExplorerActivity.this.findViewById(ooOO8).setVisibility(0);
                        ExplorerActivity.this.findViewById(ooOO4).setVisibility(8);
                        ExplorerActivity.this.findViewById(ooOO3).setVisibility(8);
                        ExplorerActivity.this.findViewById(ooOO2).setVisibility(8);
                        ExplorerActivity.this.findViewById(ooOO).setVisibility(0);
                        ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("device_files_container")).setBackgroundResource(C6676OooO0o.o0OoOo0("sodk_explorer_my_documents"));
                        int dimension5 = (int) ExplorerActivity.this.getBaseContext().getResources().getDimension(C6676OooO0o.Ooooooo("sodk_my_doc_padding"));
                        ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("storage_panel")).setPadding(dimension5, 0, dimension5, 0);
                        ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("sort_menu")).setTranslationY((float) ((int) ExplorerActivity.this.getBaseContext().getResources().getDimension(C6676OooO0o.Ooooooo("sodk_sort_menu_y_trans"))));
                        ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("recent_files_header")).setVisibility(0);
                        ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("recent_file_grid")).setBackgroundResource(C6676OooO0o.o0OoOo0("sodk_explorer_recent_file_grid_wrapper"));
                        LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) ExplorerActivity.this.findViewById(ooOO7).getLayoutParams();
                        Resources resources2 = ExplorerActivity.this.getBaseContext().getResources();
                        int Ooooooo3 = C6676OooO0o.Ooooooo("sodk_recent_files_margin");
                        int dimension6 = (int) resources2.getDimension(Ooooooo3);
                        layoutParams5.setMargins(dimension6, (int) ExplorerActivity.this.getBaseContext().getResources().getDimension(Ooooooo), dimension6, dimension6);
                        ExplorerActivity.this.findViewById(ooOO7).setLayoutParams(layoutParams5);
                        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) ((LinearLayout) ExplorerActivity.this.findViewById(ooOO6)).getLayoutParams();
                        int dimension7 = (int) ExplorerActivity.this.getBaseContext().getResources().getDimension(Ooooooo3);
                        layoutParams6.setMargins(dimension7, (int) ExplorerActivity.this.getBaseContext().getResources().getDimension(Ooooooo), dimension7, dimension7);
                        ExplorerActivity.this.findViewById(ooOO6).setLayoutParams(layoutParams6);
                        LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) ExplorerActivity.this.findViewById(ooOO9).getLayoutParams();
                        int dimension8 = (int) ExplorerActivity.this.getBaseContext().getResources().getDimension(C6676OooO0o.Ooooooo("sodk_create_new_margin"));
                        layoutParams7.setMargins(dimension8, (int) ExplorerActivity.this.getBaseContext().getResources().getDimension(C6676OooO0o.Ooooooo("sodk_create_new_top_margin")), dimension8, dimension8);
                        ExplorerActivity.this.findViewById(ooOO9).setLayoutParams(layoutParams7);
                        ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("create_new_sub_panel")).setBackgroundResource(C6676OooO0o.o0OoOo0("sodk_explorer_file_grid_wrapper"));
                        ExplorerActivity.this.findViewById(ooOO9).setBackgroundResource(C6676OooO0o.o0OoOo0("sodk_explorer_create_panel_bg"));
                        ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("create_new_header")).setBackgroundResource(C6676OooO0o.o0OoOo0("sodk_create_new_header_bg"));
                        ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("templates_header")).setBackgroundResource(C6676OooO0o.o0OoOo0("sodk_templates_header_bg"));
                        LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) ExplorerActivity.this.findViewById(ooOO5).getLayoutParams();
                        layoutParams8.gravity = 5;
                        ExplorerActivity.this.findViewById(ooOO5).setLayoutParams(layoutParams8);
                        if (ExplorerActivity.this.G) {
                            ExplorerActivity.this.x.showText();
                            ExplorerActivity.this.y.showText();
                            ExplorerActivity.this.z.showText();
                            ExplorerActivity.this.A.showText();
                            ExplorerActivity.this.B.showText();
                            ExplorerActivity.this.C.showText();
                        }
                        ((SOTextView) ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("preview_short_name"))).setTextSize(2, 18.0f);
                        ((SOTextView) ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("preview_long_name"))).setTextSize(2, 18.0f);
                        ExplorerActivity.this.c.setTextSize(2, 18.0f);
                        int convertDpToPixel2 = Utilities.convertDpToPixel(10.0f);
                        ExplorerActivity.this.findViewById(C6676OooO0o.ooOO(str)).setPadding(convertDpToPixel2, convertDpToPixel2, convertDpToPixel2, convertDpToPixel2);
                        ExplorerActivity.this.k();
                    }
                    int width = ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("main_explorer_layout")).getWidth();
                    int convertDpToPixel3 = Utilities.convertDpToPixel((float) this.getResources().getInteger(C6676OooO0o.o00O0O("sodk_editor_explorer_left_width")));
                    ((LinearLayout.LayoutParams) ExplorerActivity.this.findViewById(ooOO8).getLayoutParams()).width = convertDpToPixel3;
                    ((LinearLayout.LayoutParams) ExplorerActivity.this.findViewById(C6676OooO0o.ooOO("right_panel")).getLayoutParams()).width = width - convertDpToPixel3;
                    findViewById.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                        public void onGlobalLayout() {
                            findViewById.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                            ExplorerActivity.this.t.a(0);
                        }
                    });
                    ExplorerActivity.this.g();
                }
            });
        }
    }

    private k[] n() {
        String foreignData;
        SOFileDatabase database = SOFileDatabase.getDatabase();
        ArrayList<SOFileDatabase.StateAndKey> statesAndKeys = database.getStatesAndKeys();
        Collections.sort(statesAndKeys, new Comparator<SOFileDatabase.StateAndKey>() {
            /* renamed from: a */
            public int compare(SOFileDatabase.StateAndKey stateAndKey, SOFileDatabase.StateAndKey stateAndKey2) {
                int i = (stateAndKey.state.getLastAccess() > stateAndKey2.state.getLastAccess() ? 1 : (stateAndKey.state.getLastAccess() == stateAndKey2.state.getLastAccess() ? 0 : -1));
                if (i < 0) {
                    return 1;
                }
                return i > 0 ? -1 : 0;
            }
        });
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < statesAndKeys.size(); i2++) {
            SOFileDatabase.StateAndKey stateAndKey = statesAndKeys.get(i2);
            SOFileState sOFileState = stateAndKey.state;
            if (sOFileState != null) {
                if (!sOFileState.getUserPath().contains(com.artifex.solib.a.c((Context) this)) && (foreignData = sOFileState.getForeignData()) != null) {
                    AppFile e2 = AppFile.e(foreignData);
                    if (!e2.isCloud()) {
                        String c2 = e2.c();
                        String thumbnail = sOFileState.getThumbnail();
                        if (com.artifex.solib.a.b(c2) && com.artifex.solib.a.b(thumbnail)) {
                            String b2 = e2.b();
                            arrayList.add(new k(b2, thumbnail, b2, e2.getDisplayPath(), e2));
                        }
                    }
                }
            }
            database.deleteEntry(stateAndKey.key);
            sOFileState.deleteThumbnailFile();
        }
        k[] kVarArr = new k[arrayList.size()];
        arrayList.toArray(kVarArr);
        return kVarArr;
    }

    private void p() {
        this.O = new TextWatcher() {
            public void afterTextChanged(Editable editable) {
            }

            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                try {
                    if (!ExplorerActivity.this.w().isEmpty() || ExplorerActivity.j != null) {
                        ExplorerActivity.this.i();
                        return;
                    }
                    ExplorerActivity.this.f.clear();
                    ExplorerActivity.this.i.a();
                    if (ExplorerActivity.this.d != null) {
                        for (int i4 = 0; i4 < ExplorerActivity.this.d.size(); i4++) {
                            ExplorerActivity.this.i.a(new f(ExplorerActivity.this.d.get(i4)));
                        }
                    }
                    ExplorerActivity.this.r.setVisibility(8);
                } catch (Exception e) {
                    Log.e("ExplorerActivity", "onTextChanged: " + e.getMessage());
                }
            }
        };
    }

    private void q() {
        if (this.O == null) {
            p();
        }
        SOEditText sOEditText = this.q;
        if (sOEditText != null) {
            sOEditText.addTextChangedListener(this.O);
        }
    }

    private void r() {
        TextWatcher textWatcher;
        SOEditText sOEditText = this.q;
        if (sOEditText != null && (textWatcher = this.O) != null) {
            sOEditText.removeTextChangedListener(textWatcher);
        }
    }

    /* access modifiers changed from: private */
    public void s() {
        Handler handler = this.k;
        if (handler != null) {
            handler.post(this.l);
        }
    }

    private void t() {
        int i2;
        SOTextView sOTextView;
        k[] n2 = n();
        j jVar = new j(getBaseContext(), n2, getBaseContext().getColor(C6676OooO0o.OoooooO("sodk_filegrid_default_text")));
        this.n = jVar;
        this.m.setAdapter(jVar);
        if (n2.length == 0) {
            sOTextView = this.s;
            i2 = 0;
        } else {
            sOTextView = this.s;
            i2 = 8;
        }
        sOTextView.setVisibility(i2);
    }

    /* access modifiers changed from: private */
    public void u() {
        Button button;
        int size = this.D.size();
        if (size >= 2 && (button = this.D.get(size - 2)) != null) {
            button.performClick();
        }
    }

    /* access modifiers changed from: private */
    public String w() {
        SOEditText sOEditText = this.q;
        return (sOEditText == null || sOEditText.getText() == null) ? "" : this.q.getText().toString();
    }

    public String b(String str) {
        return str;
    }

    public void c() {
        q();
        d dVar = this.J;
        if (dVar != null) {
            dVar.b();
        }
        f();
        if (this.o == 2) {
            t();
        }
        if (!this.E) {
            return;
        }
        if (this.N) {
            a(this.o, true);
            this.N = false;
        } else if (this.o == 1) {
            s();
        }
    }

    /* access modifiers changed from: private */
    public void c(AppFile appFile) {
        Utilities.hideKeyboard(this);
        this.N = false;
        a(4);
        this.M = appFile;
        int c2 = appFile.c(getBaseContext());
        ((ImageView) findViewById(C6676OooO0o.ooOO("preview_icon"))).setImageResource(appFile.j());
        Drawable drawable = ((ImageView) findViewById(C6676OooO0o.ooOO("preview_file_size_icon"))).getDrawable();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(c2, mode);
        ((ImageView) findViewById(C6676OooO0o.ooOO("preview_last_viewed_icon"))).getDrawable().setColorFilter(c2, mode);
        SOTextView sOTextView = (SOTextView) findViewById(C6676OooO0o.ooOO("preview_long_name"));
        String displayPath = appFile.getDisplayPath();
        String absolutePath = com.artifex.solib.a.b((Context) this).getAbsolutePath();
        if (displayPath.startsWith(absolutePath)) {
            displayPath = getString(C6676OooO0o.o00Ooo("sodk_editor_my_documents")) + displayPath.substring(absolutePath.length());
        }
        String absolutePath2 = getFilesDir().getAbsolutePath();
        if (displayPath.startsWith(absolutePath2)) {
            displayPath = getString(C6676OooO0o.o00Ooo("sodk_editor_my_documents2")) + displayPath.substring(absolutePath2.length());
        }
        sOTextView.setText(displayPath);
        Context baseContext = getBaseContext();
        int OoooooO = C6676OooO0o.OoooooO("sodk_explorer_preview_text_color");
        sOTextView.setTextColor(baseContext.getColor(OoooooO));
        SOTextView sOTextView2 = (SOTextView) findViewById(C6676OooO0o.ooOO("preview_short_name"));
        sOTextView2.setText(appFile.b());
        sOTextView2.setTextColor(getBaseContext().getColor(OoooooO));
        ((SOTextView) findViewById(C6676OooO0o.ooOO("preview_file_size_string"))).setText(String.format("%.1f KB", new Object[]{Float.valueOf(((float) appFile.e()) / 1000.0f)}));
        long f2 = appFile.f();
        SOFileState value = SOFileDatabase.getDatabase().getValue(appFile.c());
        if (value != null) {
            f2 = value.getLastAccess();
        }
        ((SOTextView) findViewById(C6676OooO0o.ooOO("preview_last_viewed_string"))).setText(new SimpleDateFormat("d/M/yyyy HH:mm").format(new Date(f2)));
        this.z.setEnabled(true);
        new i((o00O0O) null, new i.b() {
            public void a(SODocSession sODocSession, int i) {
                o00O0O unused = ExplorerActivity.this.getClass();
                throw null;
            }
        }, new i.c() {
            public void a(int i, int i2, int i3) {
                if (!ExplorerActivity.this.N) {
                    if (i2 == i3) {
                        i = i2;
                    }
                    ExplorerActivity.this.c.setText(String.format(ExplorerActivity.this.getString(C6676OooO0o.o00Ooo("sodk_editor_page_d_of_d")), new Object[]{Integer.valueOf(i), Integer.valueOf(i3)}));
                }
            }
        }, new i.a() {
            public void a() {
                ExplorerActivity.this.onClickPreviewGoBack((View) null);
            }

            public void a(int i, int i2) {
                ExplorerActivity.this.z.setEnabled(false);
                BaseActivity currentActivity = BaseActivity.getCurrentActivity();
                Utilities.showMessageAndWait(BaseActivity.getCurrentActivity(), currentActivity.getString(C6676OooO0o.o00Ooo("sodk_editor_unable_to_load_document_title")), Utilities.getOpenErrorDescription(currentActivity, i), new Runnable() {
                    public void run() {
                        ExplorerActivity.this.onClickPreviewGoBack((View) null);
                    }
                });
            }
        });
        throw null;
    }

    /* access modifiers changed from: private */
    public void e(AppFile appFile) {
        boolean b2 = com.artifex.solib.a.b(appFile.c());
        int o00Ooo = C6676OooO0o.o00Ooo("sodk_editor_no_documents_found");
        int o00Ooo2 = C6676OooO0o.o00Ooo("sodk_editor_share_error_title");
        if (b2) {
            File file = new File(b(appFile.c()));
            try {
                Uri HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7(this, getPackageName() + ".provider", file);
                String mimeType = Utilities.getMimeType(HISPj7KHQ7.toString());
                Intent intent = new Intent();
                intent.setAction("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.STREAM", HISPj7KHQ7);
                intent.setType(mimeType);
                intent.addFlags(1);
                startActivity(Intent.createChooser(intent, getString(C6676OooO0o.o00Ooo("sodk_editor_share_with"))));
            } catch (Exception unused) {
                Utilities.showMessage(this, getString(o00Ooo2), getString(o00Ooo));
            }
        } else {
            Utilities.showMessage(this, getString(o00Ooo2), getString(o00Ooo));
        }
    }

    public void b() {
        if (HISPj7KHQ7.HISPj7KHQ7(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            BaseActivity.setPermissionResultHandler(new BaseActivity.PermissionResultHandler() {
                public boolean handle(int i, String[] strArr, int[] iArr) {
                    BaseActivity.setPermissionResultHandler((BaseActivity.PermissionResultHandler) null);
                    if (i != 1) {
                        return false;
                    }
                    if (iArr.length > 0 && iArr[0] == 0) {
                        ExplorerActivity.this.h();
                    } else if (this.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                        Utilities.yesNoMessage(this, ExplorerActivity.this.getString(C6676OooO0o.o00Ooo("sodk_editor_permission_denied")), ExplorerActivity.this.getString(C6676OooO0o.o00Ooo("sodk_editor_permission_why")), ExplorerActivity.this.getString(C6676OooO0o.o00Ooo("sodk_editor_yes")), ExplorerActivity.this.getString(C6676OooO0o.o00Ooo("sodk_editor_no")), new Runnable() {
                            public void run() {
                                ExplorerActivity.this.b();
                            }
                        }, new Runnable() {
                            public void run() {
                                AnonymousClass10 r0 = AnonymousClass10.this;
                                Utilities.showMessageAndWait(this, ExplorerActivity.this.getString(C6676OooO0o.o00Ooo("sodk_editor_permission_denied")), ExplorerActivity.this.getString(C6676OooO0o.o00Ooo("sodk_editor_permission_final")), new Runnable() {
                                    public void run() {
                                        this.finish();
                                    }
                                });
                            }
                        });
                    } else {
                        this.finish();
                    }
                    return true;
                }
            });
            String[] strArr = {"android.permission.WRITE_EXTERNAL_STORAGE"};
            if (this instanceof oOOO0O0O.OooOO0.HISPj7KHQ7) {
                oOOO0O0O.OooOO0.HISPj7KHQ7 hISPj7KHQ7 = (oOOO0O0O.OooOO0.HISPj7KHQ7) this;
                FragmentActivity.HISPj7KHQ7(1);
            }
            requestPermissions(strArr, 1);
            return;
        }
        h();
    }

    public static String a(String str) {
        StringBuilder sb;
        String str2;
        StringBuilder sb2;
        boolean contains = str.contains(Marker.ANY_MARKER);
        String str3 = "";
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt == '*') {
                sb = C2371HISPj7KHQ7.OooOO0o(str3, ".*");
            } else if (charAt == '\\') {
                sb = C2371HISPj7KHQ7.OooOO0o(str3, "\\\\");
            } else {
                if ("?.+[{}()^$|/".indexOf(charAt) >= 0) {
                    sb2 = C2371HISPj7KHQ7.OooOO0O(str3);
                    str2 = "\\";
                } else {
                    str2 = str3;
                    sb2 = new StringBuilder();
                }
                str3 = OooOOO0.OooO0OO(sb2, str2, charAt);
            }
            str3 = sb.toString();
        }
        return !contains ? OooOOO0.OooO00o(".*", str3, ".*") : str3;
    }

    private void b(int i2) {
        int ooOO = C6676OooO0o.ooOO("templates_sub_panel");
        int ooOO2 = C6676OooO0o.ooOO("templates_header");
        int ooOO3 = C6676OooO0o.ooOO("create_new_sub_panel");
        int ooOO4 = C6676OooO0o.ooOO("create_new_header");
        if (i2 == 1) {
            findViewById(ooOO4).setSelected(true);
            findViewById(ooOO3).setVisibility(0);
            findViewById(ooOO2).setSelected(false);
            findViewById(ooOO).setVisibility(8);
        } else if (i2 == 2) {
            findViewById(ooOO4).setSelected(false);
            findViewById(ooOO3).setVisibility(8);
            findViewById(ooOO2).setSelected(true);
            findViewById(ooOO).setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public void b(AppFile appFile, AppFile appFile2) {
        if (appFile.isCloud() || appFile2.isCloud()) {
            final AppFile duplicate = appFile.duplicate();
            final AppFile duplicate2 = appFile2.duplicate();
            duplicate.copyFromRemote(this, new AppFile.AppFileListener() {
                public void a(AppFile.a aVar) {
                    AppFile appFile = duplicate2;
                    appFile.c = duplicate.c;
                    appFile.copyToRemote(this, new AppFile.AppFileListener() {
                        public void a(AppFile.a aVar) {
                            ExplorerActivity.this.s();
                        }
                    });
                }
            });
            return;
        }
        com.artifex.solib.a.a(appFile.g(), appFile2.g(), true);
        s();
    }

    private void c(String str) {
        String b2 = com.artifex.solib.a.b(getBaseContext(), str);
        if (b2 != null) {
            a(b2, 1);
            return;
        }
        Utilities.showMessage(this, "", getString(C6676OooO0o.o00Ooo("sodk_editor_error_opening")) + str);
    }

    private void b(final AppFile appFile, boolean z2) {
        if (!z2) {
            e(appFile);
        } else {
            appFile.copyFromRemote(this, new AppFile.AppFileListener() {
                public void a(AppFile.a aVar) {
                    if (aVar == AppFile.a.Success) {
                        ExplorerActivity.this.e(appFile);
                    } else if (aVar != AppFile.a.Cancel) {
                        Activity activity = this;
                        Utilities.showMessage(activity, activity.getString(C6676OooO0o.o00Ooo("sodk_editor_share_error_title")), this.getString(C6676OooO0o.o00Ooo("sodk_editor_share_error_body")));
                    }
                }
            });
        }
    }

    private boolean b(AppFile appFile) {
        String w2 = w();
        if (w2.isEmpty()) {
            return true;
        }
        return appFile.b().toLowerCase().matches(a(w2.toLowerCase()));
    }

    public void a() {
        AppNUIActivity.a();
        this.v = ConfigOptions.a();
        getIntent().getExtras();
        b();
        com.artifex.sonui.a.a.a(this, true);
    }

    /* access modifiers changed from: private */
    public void a(int i2) {
        a(i2, true);
    }

    private void a(int i2, boolean z2) {
        Utilities.hideKeyboard(this);
        this.t.setVisibility(4);
        int ooOO = C6676OooO0o.ooOO("gettingStarted");
        int ooOO2 = C6676OooO0o.ooOO("create_new");
        int ooOO3 = C6676OooO0o.ooOO("recent");
        int ooOO4 = C6676OooO0o.ooOO(d9.a.k);
        int ooOO5 = C6676OooO0o.ooOO("buy_pro_panel");
        int ooOO6 = C6676OooO0o.ooOO("create_new_panel");
        int ooOO7 = C6676OooO0o.ooOO("recent_panel");
        int ooOO8 = C6676OooO0o.ooOO("preview_panel");
        int ooOO9 = C6676OooO0o.ooOO("storage_panel");
        if (i2 == 1) {
            this.t.a(0);
            this.t.setVisibility(0);
            findViewById(ooOO4).setSelected(true);
            findViewById(ooOO3).setSelected(false);
            findViewById(ooOO2).setSelected(false);
            findViewById(ooOO9).setVisibility(0);
            findViewById(ooOO8).setVisibility(8);
            findViewById(ooOO7).setVisibility(8);
            findViewById(ooOO6).setVisibility(8);
            findViewById(ooOO5).setVisibility(8);
            findViewById(ooOO).setVisibility(0);
            this.o = i2;
            if (z2) {
                s();
            }
        } else if (i2 == 2) {
            findViewById(ooOO4).setSelected(false);
            findViewById(ooOO3).setSelected(true);
            findViewById(ooOO2).setSelected(false);
            findViewById(ooOO9).setVisibility(8);
            findViewById(ooOO8).setVisibility(8);
            findViewById(ooOO7).setVisibility(0);
            findViewById(ooOO6).setVisibility(8);
            findViewById(ooOO5).setVisibility(8);
            findViewById(ooOO).setVisibility(0);
            this.o = i2;
            t();
        } else if (i2 == 3) {
            findViewById(ooOO4).setSelected(false);
            findViewById(ooOO3).setSelected(false);
            findViewById(ooOO2).setSelected(true);
            findViewById(ooOO9).setVisibility(8);
            findViewById(ooOO8).setVisibility(8);
            findViewById(ooOO7).setVisibility(8);
            findViewById(ooOO6).setVisibility(0);
            findViewById(ooOO5).setVisibility(8);
            findViewById(ooOO).setVisibility(0);
            this.o = i2;
        } else if (i2 == 4) {
            findViewById(ooOO9).setVisibility(8);
            findViewById(ooOO8).setVisibility(0);
            findViewById(ooOO7).setVisibility(8);
            findViewById(ooOO6).setVisibility(8);
            findViewById(ooOO5).setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public void a(ListView listView, View view, int i2, long j2) {
        if (!this.L) {
            this.L = true;
            f fVar = (f) this.i.getItem(i2);
            if (fVar == null) {
                return;
            }
            if (!fVar.a.isCloud() || AppFile.i()) {
                boolean d2 = fVar.a.d();
                final AppFile appFile = fVar.a;
                if (d2) {
                    AppFile.checkCloudPermission(this, appFile, new AppFile.CloudPermissionChecked() {
                        public void a(boolean z) {
                            if (z) {
                                ExplorerActivity.this.e.add(appFile);
                                AppFile unused = ExplorerActivity.j = appFile;
                                ExplorerActivity.this.k.post(ExplorerActivity.this.l);
                            }
                            boolean unused2 = ExplorerActivity.this.L = false;
                        }
                    });
                } else {
                    appFile.copyFromRemote(this, new AppFile.AppFileListener() {
                        public void a(AppFile.a aVar) {
                            if (aVar == AppFile.a.Success) {
                                ExplorerActivity.this.c(appFile);
                            } else if (aVar != AppFile.a.Cancel) {
                                Utilities.showMessage(this, ExplorerActivity.this.getString(C6676OooO0o.o00Ooo("sodk_editor_error")), ExplorerActivity.this.getString(C6676OooO0o.o00Ooo("sodk_editor_error_copying_from_remote")));
                            }
                            boolean unused = ExplorerActivity.this.L = false;
                        }
                    });
                }
            } else {
                Utilities.showMessage(this, getString(C6676OooO0o.o00Ooo("sodk_editor_connection_error_title")), getString(C6676OooO0o.o00Ooo("sodk_editor_connection_error_body")));
                this.L = false;
            }
        }
    }

    private void a(AppFile appFile, String str, LinearLayout linearLayout) {
        Button button = (Button) LayoutInflater.from(this).inflate(C6676OooO0o.o00Oo0("sodk_breadcrumb_button"), (ViewGroup) null);
        if (str == null) {
            str = appFile.b();
        }
        button.setText(str);
        button.setTag(appFile);
        button.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                AppFile appFile = (AppFile) view.getTag();
                if (appFile == null) {
                    ExplorerActivity.this.e = new ArrayList();
                    appFile = null;
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (AppFile next : ExplorerActivity.this.e) {
                        arrayList.add(next);
                        if (next.isSameAs(appFile)) {
                            break;
                        }
                    }
                    ExplorerActivity.this.e = arrayList;
                }
                AppFile unused = ExplorerActivity.j = appFile;
                ExplorerActivity.this.k.post(ExplorerActivity.this.l);
            }
        });
        linearLayout.addView(button);
        this.D.add(button);
    }

    /* access modifiers changed from: private */
    public void a(AppFile appFile, String str, a aVar) {
        final SOFileDatabase database = SOFileDatabase.getDatabase();
        final SOFileState value = database.getValue(appFile.c);
        final AppFile appFile2 = appFile;
        final String str2 = str;
        final a aVar2 = aVar;
        appFile.rename(str, this, new AppFile.AppFileListener() {
            public void a(AppFile.a aVar) {
                SOFileState sOFileState = value;
                if (sOFileState != null) {
                    String thumbnail = sOFileState.getThumbnail();
                    database.deleteEntry(appFile2.c);
                    AppFile appFile = appFile2;
                    appFile.f3684b = str2;
                    value.setUserPath(appFile.c);
                    value.setOpenedPath(appFile2.c);
                    String uniqueThumbFilePath = SOFileDatabase.uniqueThumbFilePath();
                    com.artifex.solib.a.a(thumbnail, uniqueThumbFilePath);
                    value.setThumbnail(uniqueThumbFilePath);
                    value.setForeignData(appFile2.toString());
                }
                aVar2.a(appFile2);
            }
        });
    }

    /* access modifiers changed from: private */
    public void a(AppFile appFile, boolean z2) {
        String b2 = appFile.b();
        final String g2 = com.artifex.solib.a.g(b2);
        if (g2 != null && !g2.isEmpty()) {
            b2 = b2.substring(0, (b2.length() - g2.length()) - 1);
        }
        final SOEditText sOEditText = new SOEditText(this);
        sOEditText.setText(b2);
        sOEditText.setSelection(b2.length());
        sOEditText.setSingleLine();
        String format = String.format(getString(C6676OooO0o.o00Ooo("sodk_editor_enter_a_new_name")), new Object[]{b2});
        AlertDialog.Builder builder = new AlertDialog.Builder(this, C6676OooO0o.o00o0O("sodk_dialog_style"));
        int o00Ooo = C6676OooO0o.o00Ooo("sodk_editor_rename");
        final SOEditText sOEditText2 = sOEditText;
        final AppFile appFile2 = appFile;
        final boolean z3 = z2;
        builder.setTitle(getString(o00Ooo)).setMessage(format).setView(sOEditText).setPositiveButton(o00Ooo, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                String obj = sOEditText2.getText().toString();
                if (!Utilities.isValidFilename(obj)) {
                    Utilities.showMessageAndWait(this, "", ExplorerActivity.this.getString(C6676OooO0o.o00Ooo("sodk_editor_invalid_file_name")), new Runnable() {
                        public void run() {
                            AnonymousClass25 r0 = AnonymousClass25.this;
                            ExplorerActivity.this.a(appFile2, z3);
                        }
                    });
                    return;
                }
                String str = g2;
                if (str != null && !str.isEmpty()) {
                    StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(obj, ".");
                    OooOO0o.append(g2);
                    obj = OooOO0o.toString();
                }
                Utilities.hideKeyboard(this, sOEditText2);
                ExplorerActivity.this.a(appFile2, obj, (a) new a() {
                    public void a(AppFile appFile) {
                        ExplorerActivity.this.s();
                        AnonymousClass25 r0 = AnonymousClass25.this;
                        if (z3 && appFile != null) {
                            ExplorerActivity.this.c(appFile);
                        }
                    }
                });
            }
        }).setNegativeButton(getString(C6676OooO0o.o00Ooo("sodk_editor_cancel")), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                Utilities.hideKeyboard(this, sOEditText);
            }
        }).show();
    }

    /* access modifiers changed from: private */
    public void a(SODocSession sODocSession, int i2, AppFile appFile) {
        Utilities.hideKeyboard(this);
        Intent intent = new Intent(this, AppNUIActivity.class);
        intent.putExtra("SESSION", true);
        NUIActivity.setSession(sODocSession);
        intent.putExtra("STARTED_FROM_EXPLORER", true);
        intent.putExtra("START_PAGE", i2);
        intent.putExtra("FOREIGN_DATA", appFile.toString());
        d dVar = this.J;
        if (dVar != null) {
            dVar.b();
        }
        startActivityForResult(intent, 1);
    }

    private void a(SOFileState sOFileState, int i2) {
        if (sOFileState.isTemplate() || com.artifex.solib.a.b(sOFileState.getUserPath())) {
            Utilities.hideKeyboard(this);
            Intent intent = new Intent(this, AppNUIActivity.class);
            intent.setAction("android.intent.action.VIEW");
            intent.putExtra("STARTED_FROM_EXPLORER", true);
            intent.putExtra("START_PAGE", i2);
            intent.putExtra(InMobiNetworkKeys.STATE, SOFileState.toString(sOFileState));
            d dVar = this.J;
            if (dVar != null) {
                dVar.b();
            }
            startActivityForResult(intent, 1);
        }
    }

    private void a(ToolbarButton toolbarButton) {
        String charSequence = toolbarButton.getText().toString();
        String str = new String();
        boolean z2 = false;
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            char charAt = charSequence.charAt(i2);
            if (Character.isWhitespace(charAt)) {
                if (!z2) {
                    str = C2371HISPj7KHQ7.OyIbF7L6XB(str, "\n");
                }
                z2 = true;
            } else {
                str = str + charAt;
                z2 = false;
            }
        }
        toolbarButton.setText(str);
    }

    /* access modifiers changed from: private */
    public void a(k kVar) {
        String b2 = com.artifex.solib.a.b(getBaseContext(), kVar.a);
        if (b2 != null) {
            a(b2, 1);
            return;
        }
        Utilities.showMessage(this, "", getString(C6676OooO0o.o00Ooo("sodk_editor_error_opening")) + kVar.a);
    }

    private void a(String str, int i2) {
        Utilities.hideKeyboard(this);
        Uri fromFile = Uri.fromFile(new File(str));
        Intent intent = new Intent(this, AppNUIActivity.class);
        intent.setAction("android.intent.action.VIEW");
        intent.setData(fromFile);
        intent.putExtra("STARTED_FROM_EXPLORER", true);
        intent.putExtra("START_PAGE", i2);
        d dVar = this.J;
        if (dVar != null) {
            dVar.b();
        }
        startActivityForResult(intent, 1);
    }
}
