package com.pdf.read.view.pdfreader.pdfviewer.editor.dialog;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.grow.pdfpro.ui.activities.ExecutingSuccessActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o00O00oO.C2013OooO;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oo00oO.SJowARcXwM;
import oOOO0O0O.o0oooo.C7085OooO0O0;
import oOOO0O0O.o0oooo0O.C7134Wja3o2vx62;
import oOOO0O0O.o0ooooO0.C7139DxDJysLV5r;
import oOOO0O0O.oO0000oO.cWbN6pumKk;
import oOOO0O0O.oO000O0O.C7203OooOO0o;
import oOOO0O0O.oO000O0O.OooOO0;
import oOOO0O0O.oO000O0O.R7N8DF4OVS;
import oOOO0O0O.oO000Ooo.C7219OooOO0o;
import oOOO0O0O.oO000o0.C7236HISPj7KHQ7;
import oOOO0O0O.oO000o0.OooO0OO;
import oOOO0O0O.oO0Ooo0O.C8005HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Wja3o2vx62 extends C7134Wja3o2vx62 implements View.OnClickListener {
    public static final /* synthetic */ int o0000OO = 0;
    private final int actName;
    @NotNull
    private final String eventPrefix = "home_d_";
    /* access modifiers changed from: private */
    @NotNull
    public final MasterDocsEntity fileHolder;
    /* access modifiers changed from: private */
    @Nullable
    public final C8005HISPj7KHQ7 listener;
    /* access modifiers changed from: private */
    @NotNull
    public final Activity mContext;
    @NotNull
    private final cWbN6pumKk permissionManager;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Wja3o2vx62(int i, Activity activity, cWbN6pumKk cwbn6pumkk, MasterDocsEntity masterDocsEntity, com.pdf.read.view.pdfreader.pdfviewer.editor.utils.Wja3o2vx62 wja3o2vx62) {
        super(activity);
        C8255OooO0o0.OooOOO0(activity, "mContext");
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "permissionManager");
        this.actName = i;
        this.mContext = activity;
        this.permissionManager = cwbn6pumkk;
        this.fileHolder = masterDocsEntity;
        this.listener = wja3o2vx62;
    }

    public static Unit OooO(Wja3o2vx62 wja3o2vx62, String str) {
        C8255OooO0o0.OooOOO0(str, "password");
        Activity activity = wja3o2vx62.mContext;
        new SJowARcXwM((MasterDocsEntity) null, activity, activity.getString(R.string.loading), C6378HISPj7KHQ7.OooO0o0(), (String) null, (ArrayList) null, new C7236HISPj7KHQ7(wja3o2vx62, 1), new C7139DxDJysLV5r(11), wja3o2vx62.fileHolder.getFilePath(), str, 48).show();
        return Unit.INSTANCE;
    }

    public static Unit OooO0oo(Wja3o2vx62 wja3o2vx62, long j) {
        wja3o2vx62.mContext.runOnUiThread(new C2013OooO(wja3o2vx62, j, 9));
        return Unit.INSTANCE;
    }

    public static Unit OooOO0(Wja3o2vx62 wja3o2vx62, C7236HISPj7KHQ7 hISPj7KHQ7) {
        if (wja3o2vx62.fileHolder.isProtected()) {
            C5505OooOOO0.o0000O0(0, wja3o2vx62.mContext, wja3o2vx62.fileHolder, new C4022HISPj7KHQ7(7, wja3o2vx62, hISPj7KHQ7));
        } else {
            hISPj7KHQ7.invoke("");
        }
        return Unit.INSTANCE;
    }

    public static void OooOO0O(Wja3o2vx62 wja3o2vx62, long j) {
        int i = ExecutingSuccessActivity.o0000OOO;
        Activity activity = wja3o2vx62.mContext;
        int OooO0o0 = C6378HISPj7KHQ7.OooO0o0();
        if (activity != null) {
            Intent intent = new Intent(activity, ExecutingSuccessActivity.class);
            intent.putExtra("DOCUMENT_ID", j);
            intent.putExtra("TOOL_TYPE", OooO0o0);
            activity.startActivity(intent);
        }
    }

    public static final void OooOOOO(Wja3o2vx62 wja3o2vx62, Oooo000 oooo000) {
        AdsControlModel.Control.Common commonScreen;
        wja3o2vx62.getClass();
        AdsControlModel.Control control = eyd3OXAZgV.HISPj7KHQ7().getControl();
        if (control == null || (commonScreen = control.getCommonScreen()) == null || !commonScreen.getShortcutInterstitialEnabled()) {
            oooo000.invoke();
            return;
        }
        int i = HISPj7KHQ7.HISPj7KHQ7;
        HISPj7KHQ7.OooO0oO(wja3o2vx62.mContext, wja3o2vx62.actName, false, oooo000);
    }

    public final C2695HISPj7KHQ7 OooO0o0() {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_home_pdf, (ViewGroup) null, false);
        int i = R.id.btnDelete;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnDelete, inflate);
        if (linearLayoutCompat != null) {
            i = R.id.btnDetail;
            LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnDetail, inflate);
            if (linearLayoutCompat2 != null) {
                i = R.id.btnRename;
                LinearLayoutCompat linearLayoutCompat3 = (LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnRename, inflate);
                if (linearLayoutCompat3 != null) {
                    i = R.id.btnShare;
                    LinearLayoutCompat linearLayoutCompat4 = (LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnShare, inflate);
                    if (linearLayoutCompat4 != null) {
                        i = R.id.btnShortcut;
                        LinearLayoutCompat linearLayoutCompat5 = (LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnShortcut, inflate);
                        if (linearLayoutCompat5 != null) {
                            i = R.id.fileSizeTv;
                            AppCompatTextView appCompatTextView = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.fileSizeTv, inflate);
                            if (appCompatTextView != null) {
                                i = R.id.imgCompressPDF;
                                if (((AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgCompressPDF, inflate)) != null) {
                                    i = R.id.imgDelete;
                                    if (((AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgDelete, inflate)) != null) {
                                        i = R.id.imgDetails;
                                        if (((AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgDetails, inflate)) != null) {
                                            i = R.id.imgDialogLine;
                                            View OooOO0o = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgDialogLine, inflate);
                                            if (OooOO0o != null) {
                                                i = R.id.imgFile;
                                                AppCompatImageView appCompatImageView = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgFile, inflate);
                                                if (appCompatImageView != null) {
                                                    i = R.id.imgRename;
                                                    if (((AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgRename, inflate)) != null) {
                                                        i = R.id.imgShare;
                                                        if (((AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgShare, inflate)) != null) {
                                                            i = R.id.imgShortcut;
                                                            if (((AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgShortcut, inflate)) != null) {
                                                                i = R.id.imgStar;
                                                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgStar, inflate);
                                                                if (appCompatImageView2 != null) {
                                                                    i = R.id.imvType;
                                                                    if (((RelativeLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imvType, inflate)) != null) {
                                                                        i = R.id.layout;
                                                                        if (((LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layout, inflate)) != null) {
                                                                            i = R.id.layout2;
                                                                            if (((LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layout2, inflate)) != null) {
                                                                                i = R.id.layoutCompressPDF;
                                                                                LinearLayoutCompat linearLayoutCompat6 = (LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutCompressPDF, inflate);
                                                                                if (linearLayoutCompat6 != null) {
                                                                                    i = R.id.layoutConstraint;
                                                                                    if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutConstraint, inflate)) != null) {
                                                                                        i = R.id.layoutConstraint2;
                                                                                        if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutConstraint2, inflate)) != null) {
                                                                                            i = R.id.layoutDetailsPDF;
                                                                                            if (((LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutDetailsPDF, inflate)) != null) {
                                                                                                i = R.id.lineDetail1;
                                                                                                View OooOO0o2 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.lineDetail1, inflate);
                                                                                                if (OooOO0o2 != null) {
                                                                                                    i = R.id.lineDetail2;
                                                                                                    View OooOO0o3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.lineDetail2, inflate);
                                                                                                    if (OooOO0o3 != null) {
                                                                                                        i = R.id.tvFileModified;
                                                                                                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvFileModified, inflate);
                                                                                                        if (appCompatTextView2 != null) {
                                                                                                            i = R.id.tvFileType;
                                                                                                            AppCompatTextView appCompatTextView3 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvFileType, inflate);
                                                                                                            if (appCompatTextView3 != null) {
                                                                                                                i = R.id.tv_name;
                                                                                                                AppCompatTextView appCompatTextView4 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tv_name, inflate);
                                                                                                                if (appCompatTextView4 != null) {
                                                                                                                    i = R.id.txtCompressPDF;
                                                                                                                    if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtCompressPDF, inflate)) != null) {
                                                                                                                        i = R.id.txtDelete;
                                                                                                                        if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtDelete, inflate)) != null) {
                                                                                                                            i = R.id.txtDetails;
                                                                                                                            if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtDetails, inflate)) != null) {
                                                                                                                                i = R.id.txtRename;
                                                                                                                                if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtRename, inflate)) != null) {
                                                                                                                                    i = R.id.txtShare;
                                                                                                                                    if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtShare, inflate)) != null) {
                                                                                                                                        i = R.id.txtShortcut;
                                                                                                                                        if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtShortcut, inflate)) != null) {
                                                                                                                                            return new C7219OooOO0o((ConstraintLayout) inflate, linearLayoutCompat, linearLayoutCompat2, linearLayoutCompat3, linearLayoutCompat4, linearLayoutCompat5, appCompatTextView, OooOO0o, appCompatImageView, appCompatImageView2, linearLayoutCompat6, OooOO0o2, OooOO0o3, appCompatTextView2, appCompatTextView3, appCompatTextView4);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void OooOOOo(Function0 function0) {
        if (C8255OooO0o0.OooO0oO(this.mContext)) {
            OooOO0 oooOO0 = new OooOO0(this.mContext, this.permissionManager, false, new C7085OooO0O0(function0, 10), 4);
            oooOO0.show();
            Activity activity = this.mContext;
            HomeActivity homeActivity = activity instanceof HomeActivity ? (HomeActivity) activity : null;
            if (homeActivity != null) {
                homeActivity.Oooo0o(oooOO0);
                return;
            }
            return;
        }
        function0.invoke();
    }

    public final void OooOOo0(String str) {
        if (C3595DxDJysLV5r.OooOOO0(this.eventPrefix)) {
            String str2 = this.eventPrefix;
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, str2 + str);
        }
    }

    public final void onClick(View view) {
        C8255OooO0o0.OooOOO0(view, "v");
        int id = view.getId();
        if (id == R.id.btnShare) {
            OooOOo0("share");
            com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV.OooO0Oo(this.mContext, new File(this.fileHolder.getFilePath()));
            dismiss();
        } else if (id == R.id.btnShortcut) {
            OooOOo0("shortcut");
            new OooO0OO(this.mContext, this.actName, this.fileHolder).show();
            dismiss();
        } else if (id == R.id.btnDelete) {
            OooOOo0("delete");
            R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(this.mContext, new oOOO0O0O.oO000o0.Wja3o2vx62(this));
            Window window = r7n8df4ovs.getWindow();
            if (window != null) {
                Window window2 = r7n8df4ovs.getWindow();
                if (window2 != null) {
                    C3038OoooO.OooOO0o(window2, 0);
                }
                window.setLayout(-1, -2);
                r7n8df4ovs.show();
                dismiss();
                return;
            }
            throw new IllegalStateException("Required value was null.".toString());
        } else if (id == R.id.layoutCompressPDF) {
            OooOOo0("compress");
            OooOOOo(new C7085OooO0O0(new oOOO0O0O.o0O00000.HISPj7KHQ7(7, this, new C7236HISPj7KHQ7(this, 0)), 9));
            dismiss();
        } else if (id == R.id.btnRename) {
            OooOOo0("rename");
            Activity activity = this.mContext;
            String name = this.fileHolder.getName();
            C8255OooO0o0.OooOO0(name);
            String property = System.getProperty("file.separator");
            Objects.requireNonNull(property);
            int o0000 = oOOO0O0O.oO0oOo00.OooOO0.o0000(name, property, 6);
            if (o0000 != -1) {
                name = name.substring(o0000 + 1);
                C8255OooO0o0.OooOO0o(name, "substring(...)");
            }
            int o00002 = oOOO0O0O.oO0oOo00.OooOO0.o0000(name, ".", 6);
            if (o00002 != -1) {
                name = name.substring(0, o00002);
                C8255OooO0o0.OooOO0o(name, "substring(...)");
            }
            C7203OooOO0o oooOO0o = new C7203OooOO0o(activity, name, new oOOO0O0O.oO000o0.Wja3o2vx62(this));
            Window window3 = oooOO0o.getWindow();
            if (window3 != null) {
                Window window4 = oooOO0o.getWindow();
                if (window4 != null) {
                    C3038OoooO.OooOO0o(window4, 0);
                }
                window3.setLayout(-1, -2);
                oooOO0o.show();
                dismiss();
                return;
            }
            throw new IllegalStateException("Required value was null.".toString());
        } else if (id == R.id.btnDetail) {
            OooOOo0("detail");
            oOOO0O0O.oO000o0.cWbN6pumKk cwbn6pumkk = new oOOO0O0O.oO000o0.cWbN6pumKk(this.mContext, this.fileHolder);
            Window window5 = cwbn6pumkk.getWindow();
            if (window5 != null) {
                Window window6 = cwbn6pumkk.getWindow();
                if (window6 != null) {
                    C3038OoooO.OooOO0o(window6, 0);
                }
                window5.setLayout(-1, -2);
                cwbn6pumkk.show();
                dismiss();
                return;
            }
            throw new IllegalStateException("Required value was null.".toString());
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x0258, code lost:
        if (r6.equals("doc") == false) goto L_0x0285;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x025b, code lost:
        r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) OooO0o();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0261, code lost:
        if (r6 == null) goto L_0x026d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0263, code lost:
        r6 = r6.OooO0o0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0265, code lost:
        if (r6 == null) goto L_0x026d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x0267, code lost:
        r6.setText(com.pdf.read.view.pdfreader.pdfviewer.editor.R.string.main_icon_doc);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x026d, code lost:
        r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) OooO0o();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x0273, code lost:
        if (r6 == null) goto L_0x0285;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0275, code lost:
        r6 = r6.SJowARcXwM;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0277, code lost:
        if (r6 == null) goto L_0x0285;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x0279, code lost:
        r6.setImageDrawable(oOOO0O0O.o000OOo0.Wja3o2vx62.getDrawable(r5.mContext, com.pdf.read.view.pdfreader.pdfviewer.editor.R.drawable.img_doc));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00db, code lost:
        if (r6.equals("xlsx") == false) goto L_0x0285;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00e5, code lost:
        if (r6.equals("pptx") == false) goto L_0x0285;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0122, code lost:
        if (r6.equals("docx") == false) goto L_0x0285;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x012c, code lost:
        if (r6.equals("xls") == false) goto L_0x0285;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0130, code lost:
        r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) OooO0o();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0136, code lost:
        if (r6 == null) goto L_0x0142;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0138, code lost:
        r6 = r6.OooO0o0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x013a, code lost:
        if (r6 == null) goto L_0x0142;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x013c, code lost:
        r6.setText(com.pdf.read.view.pdfreader.pdfviewer.editor.R.string.main_icon_xlx);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0142, code lost:
        r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) OooO0o();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0148, code lost:
        if (r6 == null) goto L_0x0285;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x014a, code lost:
        r6 = r6.SJowARcXwM;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x014c, code lost:
        if (r6 == null) goto L_0x0285;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x014e, code lost:
        r6.setImageDrawable(oOOO0O0O.o000OOo0.Wja3o2vx62.getDrawable(r5.mContext, com.pdf.read.view.pdfreader.pdfviewer.editor.R.drawable.img_xls));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01cb, code lost:
        if (r6.equals("ppt") == false) goto L_0x0285;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01cf, code lost:
        r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) OooO0o();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x01d5, code lost:
        if (r6 == null) goto L_0x01e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01d7, code lost:
        r6 = r6.OooO0o0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01d9, code lost:
        if (r6 == null) goto L_0x01e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01db, code lost:
        r6.setText(com.pdf.read.view.pdfreader.pdfviewer.editor.R.string.main_icon_ppt);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x01e1, code lost:
        r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) OooO0o();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x01e7, code lost:
        if (r6 == null) goto L_0x0285;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01e9, code lost:
        r6 = r6.SJowARcXwM;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x01eb, code lost:
        if (r6 == null) goto L_0x0285;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01ed, code lost:
        r6.setImageDrawable(oOOO0O0O.o000OOo0.Wja3o2vx62.getDrawable(r5.mContext, com.pdf.read.view.pdfreader.pdfviewer.editor.R.drawable.img_ppt));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate(android.os.Bundle r6) {
        /*
            r5 = this;
            super.onCreate(r6)
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x0018
            androidx.appcompat.widget.AppCompatTextView r6 = r6.OooO0o
            if (r6 == 0) goto L_0x0018
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r0 = r5.fileHolder
            java.lang.String r0 = r0.getName()
            r6.setText(r0)
        L_0x0018:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            r0 = 0
            if (r6 == 0) goto L_0x0041
            androidx.appcompat.widget.AppCompatTextView r6 = r6.R7N8DF4OVS
            if (r6 == 0) goto L_0x0041
            android.app.Activity r1 = r5.mContext
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r2 = r5.fileHolder
            long r2 = r2.getLength()
            java.lang.String r1 = android.text.format.Formatter.formatShortFileSize(r1, r2)
            java.lang.String r2 = "formatShortFileSize(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            java.lang.String r2 = ","
            java.lang.String r3 = "."
            java.lang.String r1 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r1, r2, r3, r0)
            r6.setText(r1)
        L_0x0041:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r6 = r5.fileHolder
            java.lang.String r6 = r6.getFilePath()
            java.lang.String r1 = "path"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r1)
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r6 = r6.toLowerCase(r1)
            java.lang.String r1 = "toLowerCase(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r1)
            java.lang.String r1 = ".pdf"
            boolean r6 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00O0O(r6, r1, r0)
            if (r6 == 0) goto L_0x006f
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x007e
            androidx.appcompat.widget.LinearLayoutCompat r6 = r6.OooO00o
            if (r6 == 0) goto L_0x007e
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r6)
            goto L_0x007e
        L_0x006f:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x007e
            androidx.appcompat.widget.LinearLayoutCompat r6 = r6.OooO00o
            if (r6 == 0) goto L_0x007e
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(r6)
        L_0x007e:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x00ac
            androidx.appcompat.widget.AppCompatTextView r6 = r6.OooO0Oo
            if (r6 == 0) goto L_0x00ac
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r0 = r5.fileHolder
            long r0 = r0.getLastModified()
            java.text.SimpleDateFormat r2 = new java.text.SimpleDateFormat
            java.lang.String r3 = "dd/MM/yyyy"
            java.util.Locale r4 = java.util.Locale.getDefault()
            r2.<init>(r3, r4)
            java.util.Date r3 = new java.util.Date
            r3.<init>(r0)
            java.lang.String r0 = r2.format(r3)
            if (r0 == 0) goto L_0x00a7
            goto L_0x00a9
        L_0x00a7:
            java.lang.String r0 = "Unknown date"
        L_0x00a9:
            r6.setText(r0)
        L_0x00ac:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r6 = r5.fileHolder
            java.lang.String r6 = r6.getFilePath()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r6)
            java.io.File r0 = new java.io.File
            r0.<init>(r6)
            android.net.Uri r6 = android.net.Uri.fromFile(r0)
            java.lang.String r6 = r6.toString()
            java.lang.String r6 = android.webkit.MimeTypeMap.getFileExtensionFromUrl(r6)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r6)
            int r0 = r6.hashCode()
            r1 = 2131231714(0x7f0803e2, float:1.8079517E38)
            switch(r0) {
                case 99640: goto L_0x0252;
                case 110834: goto L_0x01fb;
                case 111220: goto L_0x01c5;
                case 113252: goto L_0x0192;
                case 115312: goto L_0x015c;
                case 118783: goto L_0x0126;
                case 3088960: goto L_0x011c;
                case 3213227: goto L_0x00e9;
                case 3447940: goto L_0x00df;
                case 3682393: goto L_0x00d5;
                default: goto L_0x00d3;
            }
        L_0x00d3:
            goto L_0x0285
        L_0x00d5:
            java.lang.String r0 = "xlsx"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0130
            goto L_0x0285
        L_0x00df:
            java.lang.String r0 = "pptx"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x01cf
            goto L_0x0285
        L_0x00e9:
            java.lang.String r0 = "html"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x00f3
            goto L_0x0285
        L_0x00f3:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x0105
            androidx.appcompat.widget.AppCompatTextView r6 = r6.OooO0o0
            if (r6 == 0) goto L_0x0105
            r0 = 2131952662(0x7f130416, float:1.9541773E38)
            r6.setText(r0)
        L_0x0105:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x0285
            androidx.appcompat.widget.AppCompatImageView r6 = r6.SJowARcXwM
            if (r6 == 0) goto L_0x0285
            android.app.Activity r0 = r5.mContext
            android.graphics.drawable.Drawable r0 = oOOO0O0O.o000OOo0.Wja3o2vx62.getDrawable(r0, r1)
            r6.setImageDrawable(r0)
            goto L_0x0285
        L_0x011c:
            java.lang.String r0 = "docx"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x025b
            goto L_0x0285
        L_0x0126:
            java.lang.String r0 = "xls"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0130
            goto L_0x0285
        L_0x0130:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x0142
            androidx.appcompat.widget.AppCompatTextView r6 = r6.OooO0o0
            if (r6 == 0) goto L_0x0142
            r0 = 2131952661(0x7f130415, float:1.9541771E38)
            r6.setText(r0)
        L_0x0142:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x0285
            androidx.appcompat.widget.AppCompatImageView r6 = r6.SJowARcXwM
            if (r6 == 0) goto L_0x0285
            android.app.Activity r0 = r5.mContext
            r1 = 2131231725(0x7f0803ed, float:1.807954E38)
            android.graphics.drawable.Drawable r0 = oOOO0O0O.o000OOo0.Wja3o2vx62.getDrawable(r0, r1)
            r6.setImageDrawable(r0)
            goto L_0x0285
        L_0x015c:
            java.lang.String r0 = "txt"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0166
            goto L_0x0285
        L_0x0166:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x017e
            androidx.appcompat.widget.AppCompatImageView r6 = r6.SJowARcXwM
            if (r6 == 0) goto L_0x017e
            android.app.Activity r0 = r5.mContext
            r1 = 2131231723(0x7f0803eb, float:1.8079535E38)
            android.graphics.drawable.Drawable r0 = oOOO0O0O.o000OOo0.Wja3o2vx62.getDrawable(r0, r1)
            r6.setImageDrawable(r0)
        L_0x017e:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x0285
            androidx.appcompat.widget.AppCompatTextView r6 = r6.OooO0o0
            if (r6 == 0) goto L_0x0285
            r0 = 2131952660(0x7f130414, float:1.954177E38)
            r6.setText(r0)
            goto L_0x0285
        L_0x0192:
            java.lang.String r0 = "rtf"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x019c
            goto L_0x0285
        L_0x019c:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x01ae
            androidx.appcompat.widget.AppCompatTextView r6 = r6.OooO0o0
            if (r6 == 0) goto L_0x01ae
            r0 = 2131952659(0x7f130413, float:1.9541767E38)
            r6.setText(r0)
        L_0x01ae:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x0285
            androidx.appcompat.widget.AppCompatImageView r6 = r6.SJowARcXwM
            if (r6 == 0) goto L_0x0285
            android.app.Activity r0 = r5.mContext
            android.graphics.drawable.Drawable r0 = oOOO0O0O.o000OOo0.Wja3o2vx62.getDrawable(r0, r1)
            r6.setImageDrawable(r0)
            goto L_0x0285
        L_0x01c5:
            java.lang.String r0 = "ppt"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x01cf
            goto L_0x0285
        L_0x01cf:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x01e1
            androidx.appcompat.widget.AppCompatTextView r6 = r6.OooO0o0
            if (r6 == 0) goto L_0x01e1
            r0 = 2131952658(0x7f130412, float:1.9541765E38)
            r6.setText(r0)
        L_0x01e1:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x0285
            androidx.appcompat.widget.AppCompatImageView r6 = r6.SJowARcXwM
            if (r6 == 0) goto L_0x0285
            android.app.Activity r0 = r5.mContext
            r1 = 2131231717(0x7f0803e5, float:1.8079523E38)
            android.graphics.drawable.Drawable r0 = oOOO0O0O.o000OOo0.Wja3o2vx62.getDrawable(r0, r1)
            r6.setImageDrawable(r0)
            goto L_0x0285
        L_0x01fb:
            java.lang.String r0 = "pdf"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0205
            goto L_0x0285
        L_0x0205:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x0217
            androidx.appcompat.widget.AppCompatTextView r6 = r6.OooO0o0
            if (r6 == 0) goto L_0x0217
            r0 = 2131952657(0x7f130411, float:1.9541763E38)
            r6.setText(r0)
        L_0x0217:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x0285
            androidx.appcompat.widget.AppCompatImageView r6 = r6.SJowARcXwM
            if (r6 == 0) goto L_0x0285
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r0 = r5.fileHolder
            java.lang.String r0 = r0.getFilePath()
            if (r0 == 0) goto L_0x0245
            android.app.Activity r0 = r5.mContext
            int r1 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.HISPj7KHQ7
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r1 = r5.fileHolder
            java.lang.String r1 = r1.getFilePath()
            java.lang.String r1 = r1.toString()
            boolean r1 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.OooOOoo(r0, r1)
            android.graphics.drawable.Drawable r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.Oooo000(r0, r1)
            r6.setImageDrawable(r0)
            goto L_0x0285
        L_0x0245:
            android.app.Activity r0 = r5.mContext
            r1 = 2131231472(0x7f0802f0, float:1.8079026E38)
            android.graphics.drawable.Drawable r0 = oOOO0O0O.o000OOo0.Wja3o2vx62.getDrawable(r0, r1)
            r6.setImageDrawable(r0)
            goto L_0x0285
        L_0x0252:
            java.lang.String r0 = "doc"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x025b
            goto L_0x0285
        L_0x025b:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x026d
            androidx.appcompat.widget.AppCompatTextView r6 = r6.OooO0o0
            if (r6 == 0) goto L_0x026d
            r0 = 2131952656(0x7f130410, float:1.954176E38)
            r6.setText(r0)
        L_0x026d:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x0285
            androidx.appcompat.widget.AppCompatImageView r6 = r6.SJowARcXwM
            if (r6 == 0) goto L_0x0285
            android.app.Activity r0 = r5.mContext
            r1 = 2131231706(0x7f0803da, float:1.80795E38)
            android.graphics.drawable.Drawable r0 = oOOO0O0O.o000OOo0.Wja3o2vx62.getDrawable(r0, r1)
            r6.setImageDrawable(r0)
        L_0x0285:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x0294
            androidx.appcompat.widget.LinearLayoutCompat r6 = r6.HISPj7KHQ7
            if (r6 == 0) goto L_0x0294
            r6.setOnClickListener(r5)
        L_0x0294:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x02a3
            androidx.appcompat.widget.LinearLayoutCompat r6 = r6.eyd3OXAZgV
            if (r6 == 0) goto L_0x02a3
            r6.setOnClickListener(r5)
        L_0x02a3:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x02b2
            androidx.appcompat.widget.LinearLayoutCompat r6 = r6.Wja3o2vx62
            if (r6 == 0) goto L_0x02b2
            r6.setOnClickListener(r5)
        L_0x02b2:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x02c1
            androidx.appcompat.widget.LinearLayoutCompat r6 = r6.OooO00o
            if (r6 == 0) goto L_0x02c1
            r6.setOnClickListener(r5)
        L_0x02c1:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x02d0
            androidx.appcompat.widget.LinearLayoutCompat r6 = r6.DxDJysLV5r
            if (r6 == 0) goto L_0x02d0
            r6.setOnClickListener(r5)
        L_0x02d0:
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x02df
            androidx.appcompat.widget.LinearLayoutCompat r6 = r6.BsUTWEAMAI
            if (r6 == 0) goto L_0x02df
            r6.setOnClickListener(r5)
        L_0x02df:
            oOOO0O0O.oO0oOoO0.OooOo0 r6 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.Wja3o2vx62.Wja3o2vx62()
            com.pdf.read.view.pdfreader.pdfviewer.editor.dialog.BottomDialogFragment$onCreate$1 r0 = new com.pdf.read.view.pdfreader.pdfviewer.editor.dialog.BottomDialogFragment$onCreate$1
            r1 = 0
            r0.<init>(r5, r1)
            r2 = 3
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r6, r1, r1, r0, r2)
            oOOO0O0O.o00o000o.HISPj7KHQ7 r6 = r5.OooO0o()
            oOOO0O0O.oO000Ooo.OooOO0o r6 = (oOOO0O0O.oO000Ooo.C7219OooOO0o) r6
            if (r6 == 0) goto L_0x0301
            androidx.appcompat.widget.AppCompatImageView r6 = r6.OyIbF7L6XB
            if (r6 == 0) goto L_0x0301
            com.pdf.read.view.pdfreader.pdfviewer.editor.dialog.HISPj7KHQ7 r0 = new com.pdf.read.view.pdfreader.pdfviewer.editor.dialog.HISPj7KHQ7
            r0.<init>(r5)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r6, r0)
        L_0x0301:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.dialog.Wja3o2vx62.onCreate(android.os.Bundle):void");
    }
}
