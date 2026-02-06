package oOOO0O0O.oO000o;

import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RcDocumentFunctionManager;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00OoO.C2446o00000Oo;
import oOOO0O0O.o0O00000.HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oo00oO.OooO0O0;
import oOOO0O0O.o0ooooO0.C7139DxDJysLV5r;
import oOOO0O0O.oO0000oO.cWbN6pumKk;
import oOOO0O0O.oO000O0O.OooOO0;
import oOOO0O0O.oO000Ooo.C7222OooOOo0;
import oOOO0O0O.oO0Ooooo.C8065Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO000o.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C7231BsUTWEAMAI extends C7235eyd3OXAZgV {
    @Nullable
    private C7222OooOOo0 binding;
    @Nullable
    private cWbN6pumKk permissionManager;

    public static void SJowARcXwM(C7231BsUTWEAMAI bsUTWEAMAI, boolean z, boolean z2, int i, int i2) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        FragmentActivity requireActivity = bsUTWEAMAI.requireActivity();
        C8255OooO0o0.OooOO0o(requireActivity, "requireActivity(...)");
        C2446o00000Oo o00000oo = new C2446o00000Oo((Object) bsUTWEAMAI, i);
        if (z) {
            cWbN6pumKk cwbn6pumkk = bsUTWEAMAI.permissionManager;
            if (cwbn6pumkk != null) {
                cwbn6pumkk.OooO0OO(requireActivity, o00000oo, true);
            }
        } else if (z2) {
            cWbN6pumKk cwbn6pumkk2 = bsUTWEAMAI.permissionManager;
            if (cwbn6pumkk2 != null) {
                cwbn6pumkk2.OooO0Oo(requireActivity, o00000oo);
            }
        } else {
            bsUTWEAMAI.cWbN6pumKk(Integer.valueOf(i));
        }
    }

    public final void BsUTWEAMAI(View view) {
        FragmentActivity requireActivity = requireActivity();
        C8255OooO0o0.OooOO0o(requireActivity, "requireActivity(...)");
        if (C8255OooO0o0.OooO0oO(requireActivity)) {
            FragmentActivity requireActivity2 = requireActivity();
            C8255OooO0o0.OooOO0o(requireActivity2, "requireActivity(...)");
            OooOO0 oooOO0 = new OooOO0(requireActivity2, this.permissionManager, false, new HISPj7KHQ7(6, this, view), 4);
            oooOO0.show();
            FragmentActivity requireActivity3 = requireActivity();
            HomeActivity homeActivity = requireActivity3 instanceof HomeActivity ? (HomeActivity) requireActivity3 : null;
            if (homeActivity != null) {
                homeActivity.Oooo0o(oooOO0);
                return;
            }
            return;
        }
        R7N8DF4OVS(view);
    }

    public final void R7N8DF4OVS(View view) {
        C8065Wja3o2vx62.HISPj7KHQ7(view);
        int id = view.getId();
        if (id == R.id.layoutEditPdf) {
            SJowARcXwM(this, true, false, C6378HISPj7KHQ7.OooO0oo(), 2);
        } else if (id == R.id.layoutImageToPdf) {
            SJowARcXwM(this, false, true, C6378HISPj7KHQ7.OooOO0(), 1);
        } else if (id == R.id.layoutPdfToImage) {
            SJowARcXwM(this, true, false, C6378HISPj7KHQ7.OooO(), 2);
        } else if (id == R.id.layoutSplitPdf) {
            SJowARcXwM(this, true, false, C6378HISPj7KHQ7.OooOOO0(), 2);
        } else if (id == R.id.layoutMergePdf) {
            SJowARcXwM(this, true, false, C6378HISPj7KHQ7.OooO0oO(), 2);
        } else if (id == R.id.layoutCompressPdf) {
            SJowARcXwM(this, true, false, C6378HISPj7KHQ7.OooO0o0(), 2);
        } else if (id == R.id.layoutLockPdf) {
            SJowARcXwM(this, true, false, C6378HISPj7KHQ7.OooO0o(), 2);
        } else if (id == R.id.layoutUnlockPdf) {
            SJowARcXwM(this, true, false, C6378HISPj7KHQ7.OooOOOO(), 2);
        } else if (id == R.id.layoutPrinter) {
            cWbN6pumKk(Integer.valueOf(C6378HISPj7KHQ7.OooOO0O()));
        }
    }

    public final void cWbN6pumKk(Integer num) {
        FragmentActivity requireActivity = requireActivity();
        if (Build.VERSION.SDK_INT >= 30 ? Environment.isExternalStorageManager() : Wja3o2vx62.checkSelfPermission(requireActivity, "android.permission.READ_EXTERNAL_STORAGE") == 0 || Wja3o2vx62.checkSelfPermission(requireActivity, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.HISPj7KHQ7 hISPj7KHQ7 = new com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.HISPj7KHQ7(this, num);
            int i = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.HISPj7KHQ7;
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.OooO0oO(getActivity(), R.string.frag_tools, false, hISPj7KHQ7);
            return;
        }
        FragmentActivity requireActivity2 = requireActivity();
        if (requireActivity2 != null && !requireActivity2.isFinishing()) {
            new Handler(Looper.getMainLooper()).post(new C4299cWbN6pumKk(new OooO0O0(requireActivity2), 15));
        }
    }

    public final void eyd3OXAZgV() {
        AdsControlModel HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.screen_tools, activity);
            String bigType = HISPj7KHQ7.getType().getBigType();
            boolean nativeBannerEnabled = HISPj7KHQ7.getControl().getToolsScreen().getNativeBannerEnabled();
            ViewGroup Wja3o2vx62 = AdsLocalExtKt.Wja3o2vx62(activity, HISPj7KHQ7.getType().getBigType(), EventKeys.tools, 4);
            C7222OooOOo0 oooOOo0 = this.binding;
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO(activity, OooOo0o, bigType, nativeBannerEnabled, Wja3o2vx62, oooOOo0 != null ? oooOOo0.HISPj7KHQ7 : null, false, new C7139DxDJysLV5r(9), new C7139DxDJysLV5r(10), 1808);
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C8255OooO0o0.OooOOO0(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_tools, viewGroup, false);
        int i = R.id.flNative;
        FrameLayout frameLayout = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.flNative, inflate);
        if (frameLayout != null) {
            i = R.id.imgCompressPdf;
            if (((ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgCompressPdf, inflate)) != null) {
                i = R.id.imgEditPdf;
                if (((ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgEditPdf, inflate)) != null) {
                    i = R.id.imgImageToPdf;
                    if (((ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgImageToPdf, inflate)) != null) {
                        i = R.id.imgLockPdf;
                        if (((ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgLockPdf, inflate)) != null) {
                            i = R.id.imgMergePdf;
                            if (((ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgMergePdf, inflate)) != null) {
                                i = R.id.imgPdfToImage;
                                if (((ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgPdfToImage, inflate)) != null) {
                                    i = R.id.imgPrinter;
                                    if (((ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgPrinter, inflate)) != null) {
                                        i = R.id.imgSplitPdf;
                                        if (((ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgSplitPdf, inflate)) != null) {
                                            i = R.id.imgUnlockPdf;
                                            if (((ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgUnlockPdf, inflate)) != null) {
                                                i = R.id.innerLayout;
                                                if (((LinearLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.innerLayout, inflate)) != null) {
                                                    i = R.id.layoutCompressPdf;
                                                    ConstraintLayout constraintLayout = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutCompressPdf, inflate);
                                                    if (constraintLayout != null) {
                                                        i = R.id.layoutEditPdf;
                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutEditPdf, inflate);
                                                        if (constraintLayout2 != null) {
                                                            i = R.id.layoutImageToPdf;
                                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutImageToPdf, inflate);
                                                            if (constraintLayout3 != null) {
                                                                i = R.id.layoutLockPdf;
                                                                ConstraintLayout constraintLayout4 = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutLockPdf, inflate);
                                                                if (constraintLayout4 != null) {
                                                                    i = R.id.layoutMergePdf;
                                                                    ConstraintLayout constraintLayout5 = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutMergePdf, inflate);
                                                                    if (constraintLayout5 != null) {
                                                                        i = R.id.layoutPdfToImage;
                                                                        ConstraintLayout constraintLayout6 = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutPdfToImage, inflate);
                                                                        if (constraintLayout6 != null) {
                                                                            i = R.id.layoutPrinter;
                                                                            ConstraintLayout constraintLayout7 = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutPrinter, inflate);
                                                                            if (constraintLayout7 != null) {
                                                                                i = R.id.layoutSplitPdf;
                                                                                ConstraintLayout constraintLayout8 = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutSplitPdf, inflate);
                                                                                if (constraintLayout8 != null) {
                                                                                    i = R.id.layoutUnlockPdf;
                                                                                    ConstraintLayout constraintLayout9 = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutUnlockPdf, inflate);
                                                                                    if (constraintLayout9 != null) {
                                                                                        i = R.id.scrollView;
                                                                                        if (((ScrollView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.scrollView, inflate)) != null) {
                                                                                            i = R.id.txtCompressPdf;
                                                                                            if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtCompressPdf, inflate)) != null) {
                                                                                                i = R.id.txtEditPdf;
                                                                                                if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtEditPdf, inflate)) != null) {
                                                                                                    i = R.id.txtImageToPdf;
                                                                                                    if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtImageToPdf, inflate)) != null) {
                                                                                                        i = R.id.txtLockPdf;
                                                                                                        if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtLockPdf, inflate)) != null) {
                                                                                                            i = R.id.txtMergePdf;
                                                                                                            if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtMergePdf, inflate)) != null) {
                                                                                                                i = R.id.txtPdfToImage;
                                                                                                                if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtPdfToImage, inflate)) != null) {
                                                                                                                    i = R.id.txtPrinter;
                                                                                                                    if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtPrinter, inflate)) != null) {
                                                                                                                        i = R.id.txtSplitPdf;
                                                                                                                        if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtSplitPdf, inflate)) != null) {
                                                                                                                            i = R.id.txtUnlockPdf;
                                                                                                                            if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.txtUnlockPdf, inflate)) != null) {
                                                                                                                                C7222OooOOo0 oooOOo0 = new C7222OooOOo0((ConstraintLayout) inflate, frameLayout, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, constraintLayout5, constraintLayout6, constraintLayout7, constraintLayout8, constraintLayout9);
                                                                                                                                this.binding = oooOOo0;
                                                                                                                                return oooOOo0.HISPj7KHQ7();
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

    public final void onDestroyView() {
        super.onDestroyView();
        this.permissionManager = null;
        this.binding = null;
    }

    public final void onResume() {
        C7222OooOOo0 oooOOo0;
        FrameLayout frameLayout;
        C7222OooOOo0 oooOOo02;
        FrameLayout frameLayout2;
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null && PreferenceHolder.INSTANCE.isSubscribed(activity) && (oooOOo0 = this.binding) != null && (frameLayout = oooOOo0.HISPj7KHQ7) != null && frameLayout.getVisibility() == 0 && (oooOOo02 = this.binding) != null && (frameLayout2 = oooOOo02.HISPj7KHQ7) != null && frameLayout2.getVisibility() != 8) {
            frameLayout2.setVisibility(8);
        }
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [oOOO0O0O.oO0000oO.cWbN6pumKk, java.lang.Object] */
    public final void onViewCreated(View view, Bundle bundle) {
        C8255OooO0o0.OooOOO0(view, "view");
        super.onViewCreated(view, bundle);
        ? obj = new Object();
        obj.SJowARcXwM(this);
        this.permissionManager = obj;
        C7222OooOOo0 oooOOo0 = this.binding;
        if (oooOOo0 != null) {
            ConstraintLayout constraintLayout = oooOOo0.eyd3OXAZgV;
            C8255OooO0o0.OooOO0o(constraintLayout, "layoutEditPdf");
            RcDocumentFunctionManager OyIbF7L6XB = eyd3OXAZgV.BsUTWEAMAI().OyIbF7L6XB();
            constraintLayout.setVisibility((OyIbF7L6XB == null || OyIbF7L6XB.getEnableEditForPdfDocuments()) ? 0 : 4);
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout, new C7232DxDJysLV5r(this, 1));
            ConstraintLayout constraintLayout2 = oooOOo0.DxDJysLV5r;
            C8255OooO0o0.OooOO0o(constraintLayout2, "layoutImageToPdf");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout2, new C7232DxDJysLV5r(this, 2));
            ConstraintLayout constraintLayout3 = oooOOo0.cWbN6pumKk;
            C8255OooO0o0.OooOO0o(constraintLayout3, "layoutPdfToImage");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout3, new C7232DxDJysLV5r(this, 3));
            ConstraintLayout constraintLayout4 = oooOOo0.OyIbF7L6XB;
            C8255OooO0o0.OooOO0o(constraintLayout4, "layoutSplitPdf");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout4, new C7232DxDJysLV5r(this, 4));
            ConstraintLayout constraintLayout5 = oooOOo0.R7N8DF4OVS;
            C8255OooO0o0.OooOO0o(constraintLayout5, "layoutMergePdf");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout5, new C7232DxDJysLV5r(this, 5));
            ConstraintLayout constraintLayout6 = oooOOo0.Wja3o2vx62;
            C8255OooO0o0.OooOO0o(constraintLayout6, "layoutCompressPdf");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout6, new C7232DxDJysLV5r(this, 6));
            ConstraintLayout constraintLayout7 = oooOOo0.BsUTWEAMAI;
            C8255OooO0o0.OooOO0o(constraintLayout7, "layoutLockPdf");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout7, new C7232DxDJysLV5r(this, 7));
            ConstraintLayout constraintLayout8 = oooOOo0.OooO00o;
            C8255OooO0o0.OooOO0o(constraintLayout8, "layoutUnlockPdf");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout8, new C7232DxDJysLV5r(this, 8));
            ConstraintLayout constraintLayout9 = oooOOo0.SJowARcXwM;
            C8255OooO0o0.OooOO0o(constraintLayout9, "layoutPrinter");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout9, new C7232DxDJysLV5r(this, 0));
        }
    }
}
