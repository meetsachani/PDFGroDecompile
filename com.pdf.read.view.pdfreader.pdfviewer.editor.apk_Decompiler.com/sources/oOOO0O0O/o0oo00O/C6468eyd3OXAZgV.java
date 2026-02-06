package oOOO0O0O.o0oo00o;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.grow.pdfpro.views.EmptyRecyclerView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0oOoOoO.C6394HISPj7KHQ7;
import oOOO0O0O.o0oOoOoO.C6400OooO0o0;
import oOOO0O0O.o0oooooo.C7164OooOOO0;
import oOOO0O0O.oO000Ooo.C7225OooOo0O;
import oOOO0O0O.oO000Ooo.SJowARcXwM;
import oOOO0O0O.oO000Ooo.cWbN6pumKk;
import oOOO0O0O.oO000Ooo.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oo00o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C6468eyd3OXAZgV implements Function0 {
    public final /* synthetic */ Activity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6468eyd3OXAZgV(Activity activity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = activity;
    }

    public final Object invoke() {
        switch (this.o0000OO0) {
            case 0:
                LayoutInflater layoutInflater = this.o0000OO.getLayoutInflater();
                C8255OooO0o0.OooOO0o(layoutInflater, "getLayoutInflater(...)");
                View inflate = layoutInflater.inflate(R.layout.activity_executing_success, (ViewGroup) null, false);
                int i = R.id.conDetails;
                if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.conDetails, inflate)) != null) {
                    i = R.id.conHeader;
                    if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.conHeader, inflate)) != null) {
                        i = R.id.conMore;
                        ConstraintLayout constraintLayout = (ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.conMore, inflate);
                        if (constraintLayout != null) {
                            i = R.id.conNewCreate;
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.conNewCreate, inflate);
                            if (constraintLayout2 != null) {
                                i = R.id.conPdf;
                                if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.conPdf, inflate)) != null) {
                                    i = R.id.conPdfBottomOption;
                                    if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.conPdfBottomOption, inflate)) != null) {
                                        i = R.id.conPdfDetails;
                                        if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.conPdfDetails, inflate)) != null) {
                                            i = R.id.conRename;
                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.conRename, inflate);
                                            if (constraintLayout3 != null) {
                                                i = R.id.conSaveOrCancel;
                                                if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.conSaveOrCancel, inflate)) != null) {
                                                    i = R.id.conSuccessAnimation;
                                                    if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.conSuccessAnimation, inflate)) != null) {
                                                        i = R.id.conWhatsapp;
                                                        ConstraintLayout constraintLayout4 = (ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.conWhatsapp, inflate);
                                                        if (constraintLayout4 != null) {
                                                            i = R.id.flNative;
                                                            FrameLayout frameLayout = (FrameLayout) HISPj7KHQ7.OooOO0o(R.id.flNative, inflate);
                                                            if (frameLayout != null) {
                                                                i = R.id.frameToolbar;
                                                                if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.frameToolbar, inflate)) != null) {
                                                                    i = R.id.item_pdf_card;
                                                                    CardView cardView = (CardView) HISPj7KHQ7.OooOO0o(R.id.item_pdf_card, inflate);
                                                                    if (cardView != null) {
                                                                        i = R.id.ivMore;
                                                                        if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivMore, inflate)) != null) {
                                                                            i = R.id.ivNewCreate;
                                                                            if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivNewCreate, inflate)) != null) {
                                                                                i = R.id.ivPdf;
                                                                                AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivPdf, inflate);
                                                                                if (appCompatImageView != null) {
                                                                                    i = R.id.ivRename;
                                                                                    if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivRename, inflate)) != null) {
                                                                                        i = R.id.ivWhatsapp;
                                                                                        if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivWhatsapp, inflate)) != null) {
                                                                                            i = R.id.koffitlotti;
                                                                                            LottieAnimationView lottieAnimationView = (LottieAnimationView) HISPj7KHQ7.OooOO0o(R.id.koffitlotti, inflate);
                                                                                            if (lottieAnimationView != null) {
                                                                                                i = R.id.loadingViewFile;
                                                                                                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) HISPj7KHQ7.OooOO0o(R.id.loadingViewFile, inflate);
                                                                                                if (lottieAnimationView2 != null) {
                                                                                                    i = R.id.toolbar_container;
                                                                                                    View OooOO0o = HISPj7KHQ7.OooOO0o(R.id.toolbar_container, inflate);
                                                                                                    if (OooOO0o != null) {
                                                                                                        int i2 = R.id.btnBack;
                                                                                                        ImageView imageView = (ImageView) HISPj7KHQ7.OooOO0o(R.id.btnBack, OooOO0o);
                                                                                                        if (imageView != null) {
                                                                                                            i2 = R.id.btnHome;
                                                                                                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.btnHome, OooOO0o);
                                                                                                            if (appCompatImageView2 != null) {
                                                                                                                i2 = R.id.llMenus;
                                                                                                                if (((LinearLayout) HISPj7KHQ7.OooOO0o(R.id.llMenus, OooOO0o)) != null) {
                                                                                                                    ConstraintLayout constraintLayout5 = (ConstraintLayout) OooOO0o;
                                                                                                                    if (((TextView) HISPj7KHQ7.OooOO0o(R.id.tvTitle, OooOO0o)) != null) {
                                                                                                                        C6400OooO0o0 oooO0o0 = new C6400OooO0o0(constraintLayout5, imageView, appCompatImageView2);
                                                                                                                        i = R.id.tvLabelFileName;
                                                                                                                        AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvLabelFileName, inflate);
                                                                                                                        if (appCompatTextView != null) {
                                                                                                                            i = R.id.tvMore;
                                                                                                                            if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvMore, inflate)) != null) {
                                                                                                                                i = R.id.tvNewCreate;
                                                                                                                                if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvNewCreate, inflate)) != null) {
                                                                                                                                    i = R.id.tvOpen;
                                                                                                                                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvOpen, inflate);
                                                                                                                                    if (appCompatTextView2 != null) {
                                                                                                                                        i = R.id.tvPdfTitle;
                                                                                                                                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvPdfTitle, inflate);
                                                                                                                                        if (appCompatTextView3 != null) {
                                                                                                                                            i = R.id.tvRename;
                                                                                                                                            if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvRename, inflate)) != null) {
                                                                                                                                                i = R.id.tvShare;
                                                                                                                                                AppCompatTextView appCompatTextView4 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvShare, inflate);
                                                                                                                                                if (appCompatTextView4 != null) {
                                                                                                                                                    i = R.id.tvTime;
                                                                                                                                                    AppCompatTextView appCompatTextView5 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvTime, inflate);
                                                                                                                                                    if (appCompatTextView5 != null) {
                                                                                                                                                        if (((TextView) HISPj7KHQ7.OooOO0o(R.id.tvTitle, inflate)) != null) {
                                                                                                                                                            i = R.id.tvWhatsapp;
                                                                                                                                                            if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvWhatsapp, inflate)) != null) {
                                                                                                                                                                return new C6394HISPj7KHQ7((ConstraintLayout) inflate, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, frameLayout, cardView, appCompatImageView, lottieAnimationView, lottieAnimationView2, oooO0o0, appCompatTextView, appCompatTextView2, appCompatTextView3, appCompatTextView4, appCompatTextView5);
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            i = R.id.tvTitle;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        i2 = R.id.tvTitle;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        throw new NullPointerException("Missing required view with ID: ".concat(OooOO0o.getResources().getResourceName(i2)));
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
            case 1:
                LayoutInflater layoutInflater2 = this.o0000OO.getLayoutInflater();
                C8255OooO0o0.OooOO0o(layoutInflater2, "getLayoutInflater(...)");
                return eyd3OXAZgV.eyd3OXAZgV(layoutInflater2);
            case 2:
                LayoutInflater layoutInflater3 = this.o0000OO.getLayoutInflater();
                C8255OooO0o0.OooOO0o(layoutInflater3, "getLayoutInflater(...)");
                View inflate2 = layoutInflater3.inflate(R.layout.activity_merge_choose_file, (ViewGroup) null, false);
                int i3 = R.id.chooser_recycler_view;
                EmptyRecyclerView emptyRecyclerView = (EmptyRecyclerView) HISPj7KHQ7.OooOO0o(R.id.chooser_recycler_view, inflate2);
                if (emptyRecyclerView != null) {
                    i3 = R.id.continue_fl;
                    FrameLayout frameLayout2 = (FrameLayout) HISPj7KHQ7.OooOO0o(R.id.continue_fl, inflate2);
                    if (frameLayout2 != null) {
                        i3 = R.id.flNative;
                        FrameLayout frameLayout3 = (FrameLayout) HISPj7KHQ7.OooOO0o(R.id.flNative, inflate2);
                        if (frameLayout3 != null) {
                            i3 = R.id.frameToolbar;
                            if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.frameToolbar, inflate2)) != null) {
                                i3 = R.id.includeLayoutNoFile;
                                View OooOO0o2 = HISPj7KHQ7.OooOO0o(R.id.includeLayoutNoFile, inflate2);
                                if (OooOO0o2 != null) {
                                    C7225OooOo0O HISPj7KHQ7 = C7225OooOo0O.HISPj7KHQ7(OooOO0o2);
                                    i3 = R.id.loadingViewFile;
                                    if (((LottieAnimationView) HISPj7KHQ7.OooOO0o(R.id.loadingViewFile, inflate2)) != null) {
                                        i3 = R.id.progress_bar;
                                        ProgressBar progressBar = (ProgressBar) HISPj7KHQ7.OooOO0o(R.id.progress_bar, inflate2);
                                        if (progressBar != null) {
                                            i3 = R.id.toolbar_container;
                                            View OooOO0o3 = HISPj7KHQ7.OooOO0o(R.id.toolbar_container, inflate2);
                                            if (OooOO0o3 != null) {
                                                C7164OooOOO0 HISPj7KHQ72 = C7164OooOOO0.HISPj7KHQ7(OooOO0o3);
                                                i3 = R.id.tv_continue;
                                                AppCompatTextView appCompatTextView6 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tv_continue, inflate2);
                                                if (appCompatTextView6 != null) {
                                                    return new cWbN6pumKk((ConstraintLayout) inflate2, emptyRecyclerView, frameLayout2, frameLayout3, HISPj7KHQ7, progressBar, HISPj7KHQ72, appCompatTextView6);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                throw new NullPointerException("Missing required view with ID: ".concat(inflate2.getResources().getResourceName(i3)));
            case 3:
                LayoutInflater layoutInflater4 = this.o0000OO.getLayoutInflater();
                C8255OooO0o0.OooOO0o(layoutInflater4, "getLayoutInflater(...)");
                View inflate3 = layoutInflater4.inflate(R.layout.activity_merge_reorder, (ViewGroup) null, false);
                int i4 = R.id.continue_fl;
                FrameLayout frameLayout4 = (FrameLayout) HISPj7KHQ7.OooOO0o(R.id.continue_fl, inflate3);
                if (frameLayout4 != null) {
                    i4 = R.id.flNative;
                    FrameLayout frameLayout5 = (FrameLayout) HISPj7KHQ7.OooOO0o(R.id.flNative, inflate3);
                    if (frameLayout5 != null) {
                        i4 = R.id.merge_recycler_view;
                        RecyclerView recyclerView = (RecyclerView) HISPj7KHQ7.OooOO0o(R.id.merge_recycler_view, inflate3);
                        if (recyclerView != null) {
                            i4 = R.id.tipsCloseIv;
                            AppCompatImageView appCompatImageView3 = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.tipsCloseIv, inflate3);
                            if (appCompatImageView3 != null) {
                                i4 = R.id.tipsLl;
                                LinearLayout linearLayout = (LinearLayout) HISPj7KHQ7.OooOO0o(R.id.tipsLl, inflate3);
                                if (linearLayout != null) {
                                    i4 = R.id.toolbar_container;
                                    View OooOO0o4 = HISPj7KHQ7.OooOO0o(R.id.toolbar_container, inflate3);
                                    if (OooOO0o4 != null) {
                                        C7164OooOOO0 HISPj7KHQ73 = C7164OooOOO0.HISPj7KHQ7(OooOO0o4);
                                        i4 = R.id.tv_continue;
                                        AppCompatTextView appCompatTextView7 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tv_continue, inflate3);
                                        if (appCompatTextView7 != null) {
                                            return new SJowARcXwM((ConstraintLayout) inflate3, frameLayout4, frameLayout5, recyclerView, appCompatImageView3, linearLayout, HISPj7KHQ73, appCompatTextView7);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                throw new NullPointerException("Missing required view with ID: ".concat(inflate3.getResources().getResourceName(i4)));
            default:
                LayoutInflater layoutInflater5 = this.o0000OO.getLayoutInflater();
                C8255OooO0o0.OooOO0o(layoutInflater5, "getLayoutInflater(...)");
                return eyd3OXAZgV.eyd3OXAZgV(layoutInflater5);
        }
    }
}
