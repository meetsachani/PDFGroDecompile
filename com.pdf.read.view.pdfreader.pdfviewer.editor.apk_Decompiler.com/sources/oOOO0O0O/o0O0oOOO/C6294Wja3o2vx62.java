package oOOO0O0O.o0o0OOoO;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.grow.common.utilities.appredirector.view.AppRedirectorCustomTextView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.Oooo0o0.C0621OooO0oO;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o000OoOO.C1456BsUTWEAMAI;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0o0OOo0.C6292HISPj7KHQ7;
import oOOO0O0O.o0o0OOoo.C6295HISPj7KHQ7;
import oOOO0O0O.o0o0Oo0O.C6298HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0o0OOoO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6294Wja3o2vx62 extends Dialog {
    @NotNull
    private final Activity activity;
    @NotNull
    private final String appLanguage;
    @NotNull
    private final String appRedirectPackage;
    private C6292HISPj7KHQ7 binding;
    @NotNull
    private final Function0<Unit> exitApp;
    private final boolean isImmediate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6294Wja3o2vx62(Activity activity2, boolean z, String str, String str2, Function0 function0) {
        super(activity2, R.style.App_Re_Dialog);
        C8255OooO0o0.OooOOO0(activity2, "activity");
        C8255OooO0o0.OooOOO0(str, "appRedirectPackage");
        C8255OooO0o0.OooOOO0(str2, "appLanguage");
        this.activity = activity2;
        this.isImmediate = z;
        this.appRedirectPackage = str;
        this.appLanguage = str2;
        this.exitApp = function0;
    }

    public static void HISPj7KHQ7(C6294Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "this$0");
        wja3o2vx62.activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(wja3o2vx62.appRedirectPackage)).addFlags(268435456));
        wja3o2vx62.exitApp.invoke();
    }

    public static void Wja3o2vx62(C6294Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "this$0");
        wja3o2vx62.activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(wja3o2vx62.appRedirectPackage)).addFlags(268435456));
        wja3o2vx62.dismiss();
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        if (!C8255OooO0o0.OooO0o(this.appLanguage, "en")) {
            C0621OooO0oO.OooOO0O(C1456BsUTWEAMAI.HISPj7KHQ7(this.appLanguage));
        }
        if (getWindow() != null) {
            Window window = getWindow();
            if (window != null) {
                window.setBackgroundDrawableResource(17170445);
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setGravity(17);
            }
            Window window3 = getWindow();
            if (window3 != null) {
                window3.setLayout(-1, -2);
            }
            Window window4 = getWindow();
            if (window4 != null) {
                window4.setSoftInputMode(32);
            }
            setCanceledOnTouchOutside(!this.isImmediate);
            setCancelable(true ^ this.isImmediate);
            View inflate = LayoutInflater.from(getContext()).inflate(R.layout.dialog_app_redirector, (ViewGroup) null, false);
            int i = R.id.btn_cancel_dialog;
            AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.btn_cancel_dialog, inflate);
            if (appCompatTextView != null) {
                i = R.id.btn_flexible;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.btn_flexible, inflate);
                if (appCompatTextView2 != null) {
                    i = R.id.btn_immediate;
                    AppCompatTextView appCompatTextView3 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.btn_immediate, inflate);
                    if (appCompatTextView3 != null) {
                        i = R.id.cl_main_dialog;
                        ConstraintLayout constraintLayout = (ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.cl_main_dialog, inflate);
                        if (constraintLayout != null) {
                            i = R.id.iv_app_icon;
                            AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.iv_app_icon, inflate);
                            if (appCompatImageView != null) {
                                i = R.id.ll_dialog_btn_flexible;
                                LinearLayout linearLayout = (LinearLayout) HISPj7KHQ7.OooOO0o(R.id.ll_dialog_btn_flexible, inflate);
                                if (linearLayout != null) {
                                    i = R.id.ll_dialog_btn_immediate;
                                    LinearLayout linearLayout2 = (LinearLayout) HISPj7KHQ7.OooOO0o(R.id.ll_dialog_btn_immediate, inflate);
                                    if (linearLayout2 != null) {
                                        i = R.id.tv_alert_desc;
                                        AppRedirectorCustomTextView appRedirectorCustomTextView = (AppRedirectorCustomTextView) HISPj7KHQ7.OooOO0o(R.id.tv_alert_desc, inflate);
                                        if (appRedirectorCustomTextView != null) {
                                            i = R.id.tv_alert_title;
                                            AppRedirectorCustomTextView appRedirectorCustomTextView2 = (AppRedirectorCustomTextView) HISPj7KHQ7.OooOO0o(R.id.tv_alert_title, inflate);
                                            if (appRedirectorCustomTextView2 != null) {
                                                C6292HISPj7KHQ7 hISPj7KHQ7 = new C6292HISPj7KHQ7((CardView) inflate, appCompatTextView, appCompatTextView2, appCompatTextView3, constraintLayout, appCompatImageView, linearLayout, linearLayout2, appRedirectorCustomTextView, appRedirectorCustomTextView2);
                                                this.binding = hISPj7KHQ7;
                                                setContentView(hISPj7KHQ7.HISPj7KHQ7());
                                                if (this.isImmediate) {
                                                    C6292HISPj7KHQ7 hISPj7KHQ72 = this.binding;
                                                    if (hISPj7KHQ72 != null) {
                                                        LinearLayout linearLayout3 = hISPj7KHQ72.cWbN6pumKk;
                                                        C8255OooO0o0.OooOO0o(linearLayout3, "binding.llDialogBtnImmediate");
                                                        linearLayout3.setVisibility(0);
                                                        C6292HISPj7KHQ7 hISPj7KHQ73 = this.binding;
                                                        if (hISPj7KHQ73 != null) {
                                                            LinearLayout linearLayout4 = hISPj7KHQ73.R7N8DF4OVS;
                                                            C8255OooO0o0.OooOO0o(linearLayout4, "binding.llDialogBtnFlexible");
                                                            linearLayout4.setVisibility(8);
                                                        } else {
                                                            C8255OooO0o0.Ooooo00("binding");
                                                            throw null;
                                                        }
                                                    } else {
                                                        C8255OooO0o0.Ooooo00("binding");
                                                        throw null;
                                                    }
                                                } else {
                                                    C6292HISPj7KHQ7 hISPj7KHQ74 = this.binding;
                                                    if (hISPj7KHQ74 != null) {
                                                        LinearLayout linearLayout5 = hISPj7KHQ74.R7N8DF4OVS;
                                                        C8255OooO0o0.OooOO0o(linearLayout5, "binding.llDialogBtnFlexible");
                                                        linearLayout5.setVisibility(0);
                                                        C6292HISPj7KHQ7 hISPj7KHQ75 = this.binding;
                                                        if (hISPj7KHQ75 != null) {
                                                            LinearLayout linearLayout6 = hISPj7KHQ75.cWbN6pumKk;
                                                            C8255OooO0o0.OooOO0o(linearLayout6, "binding.llDialogBtnImmediate");
                                                            linearLayout6.setVisibility(8);
                                                        } else {
                                                            C8255OooO0o0.Ooooo00("binding");
                                                            throw null;
                                                        }
                                                    } else {
                                                        C8255OooO0o0.Ooooo00("binding");
                                                        throw null;
                                                    }
                                                }
                                                C6292HISPj7KHQ7 hISPj7KHQ76 = this.binding;
                                                if (hISPj7KHQ76 != null) {
                                                    Drawable background = hISPj7KHQ76.DxDJysLV5r.getBackground();
                                                    C8255OooO0o0.OooOO0o(background, "wrap(binding.clMainDialog.background)");
                                                    C6292HISPj7KHQ7 hISPj7KHQ77 = this.binding;
                                                    if (hISPj7KHQ77 != null) {
                                                        Drawable background2 = hISPj7KHQ77.eyd3OXAZgV.getBackground();
                                                        C8255OooO0o0.OooOO0o(background2, "wrap(binding.btnImmediate.background)");
                                                        C6292HISPj7KHQ7 hISPj7KHQ78 = this.binding;
                                                        if (hISPj7KHQ78 != null) {
                                                            Drawable background3 = hISPj7KHQ78.Wja3o2vx62.getBackground();
                                                            C8255OooO0o0.OooOO0o(background3, "wrap(binding.btnFlexible.background)");
                                                            C6292HISPj7KHQ7 hISPj7KHQ79 = this.binding;
                                                            if (hISPj7KHQ79 != null) {
                                                                Drawable background4 = hISPj7KHQ79.HISPj7KHQ7.getBackground();
                                                                C8255OooO0o0.OooOO0o(background4, "wrap(binding.btnCancelDialog.background)");
                                                                C6292HISPj7KHQ7 hISPj7KHQ710 = this.binding;
                                                                if (hISPj7KHQ710 != null) {
                                                                    Context context = getContext();
                                                                    C8255OooO0o0.OooOO0o(context, "context");
                                                                    Typeface HISPj7KHQ7 = C6298HISPj7KHQ7.HISPj7KHQ7(context);
                                                                    C6292HISPj7KHQ7 hISPj7KHQ711 = this.binding;
                                                                    if (hISPj7KHQ711 != null) {
                                                                        hISPj7KHQ710.eyd3OXAZgV.setTypeface(HISPj7KHQ7, hISPj7KHQ711.eyd3OXAZgV.getTypeface().getStyle());
                                                                        C6292HISPj7KHQ7 hISPj7KHQ712 = this.binding;
                                                                        if (hISPj7KHQ712 != null) {
                                                                            hISPj7KHQ712.BsUTWEAMAI.setBackgroundResource(C6295HISPj7KHQ7.HISPj7KHQ7(this.activity, "appLauncherIcon"));
                                                                            C6292HISPj7KHQ7 hISPj7KHQ713 = this.binding;
                                                                            if (hISPj7KHQ713 != null) {
                                                                                Context context2 = getContext();
                                                                                C8255OooO0o0.OooOO0o(context2, "context");
                                                                                Typeface HISPj7KHQ72 = C6298HISPj7KHQ7.HISPj7KHQ7(context2);
                                                                                C6292HISPj7KHQ7 hISPj7KHQ714 = this.binding;
                                                                                if (hISPj7KHQ714 != null) {
                                                                                    hISPj7KHQ713.Wja3o2vx62.setTypeface(HISPj7KHQ72, hISPj7KHQ714.Wja3o2vx62.getTypeface().getStyle());
                                                                                    C6292HISPj7KHQ7 hISPj7KHQ715 = this.binding;
                                                                                    if (hISPj7KHQ715 != null) {
                                                                                        Context context3 = getContext();
                                                                                        C8255OooO0o0.OooOO0o(context3, "context");
                                                                                        Typeface HISPj7KHQ73 = C6298HISPj7KHQ7.HISPj7KHQ7(context3);
                                                                                        C6292HISPj7KHQ7 hISPj7KHQ716 = this.binding;
                                                                                        if (hISPj7KHQ716 != null) {
                                                                                            hISPj7KHQ715.HISPj7KHQ7.setTypeface(HISPj7KHQ73, hISPj7KHQ716.HISPj7KHQ7.getTypeface().getStyle());
                                                                                            background2.setTint(C6295HISPj7KHQ7.HISPj7KHQ7(getContext(), "appMainColor"));
                                                                                            background4.setTint(C6295HISPj7KHQ7.HISPj7KHQ7(getContext(), "appMainColor"));
                                                                                            background3.setTint(C6295HISPj7KHQ7.HISPj7KHQ7(getContext(), "appMainColor"));
                                                                                            int HISPj7KHQ74 = C6295HISPj7KHQ7.HISPj7KHQ7(getContext(), "appDialogBg");
                                                                                            if (HISPj7KHQ74 != 0) {
                                                                                                background.setTint(HISPj7KHQ74);
                                                                                            }
                                                                                            int HISPj7KHQ75 = C6295HISPj7KHQ7.HISPj7KHQ7(getContext(), "appTitleTextColor");
                                                                                            if (HISPj7KHQ75 != 0) {
                                                                                                C6292HISPj7KHQ7 hISPj7KHQ717 = this.binding;
                                                                                                if (hISPj7KHQ717 != null) {
                                                                                                    hISPj7KHQ717.OyIbF7L6XB.setTextColor(HISPj7KHQ75);
                                                                                                } else {
                                                                                                    C8255OooO0o0.Ooooo00("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                            }
                                                                                            int HISPj7KHQ76 = C6295HISPj7KHQ7.HISPj7KHQ7(getContext(), "appDescriptionTextColor");
                                                                                            if (HISPj7KHQ76 != 0) {
                                                                                                C6292HISPj7KHQ7 hISPj7KHQ718 = this.binding;
                                                                                                if (hISPj7KHQ718 != null) {
                                                                                                    hISPj7KHQ718.SJowARcXwM.setTextColor(HISPj7KHQ76);
                                                                                                } else {
                                                                                                    C8255OooO0o0.Ooooo00("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                            } else {
                                                                                                C6292HISPj7KHQ7 hISPj7KHQ719 = this.binding;
                                                                                                if (hISPj7KHQ719 != null) {
                                                                                                    hISPj7KHQ719.SJowARcXwM.setTextColor(Wja3o2vx62.getColor(getContext(), R.color.app_redirect_lib_black));
                                                                                                } else {
                                                                                                    C8255OooO0o0.Ooooo00("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                            }
                                                                                            int HISPj7KHQ77 = C6295HISPj7KHQ7.HISPj7KHQ7(getContext(), "appNotNowButtonTextColor");
                                                                                            if (HISPj7KHQ77 != 0) {
                                                                                                C6292HISPj7KHQ7 hISPj7KHQ720 = this.binding;
                                                                                                if (hISPj7KHQ720 != null) {
                                                                                                    hISPj7KHQ720.HISPj7KHQ7.setTextColor(HISPj7KHQ77);
                                                                                                } else {
                                                                                                    C8255OooO0o0.Ooooo00("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                            } else {
                                                                                                C6292HISPj7KHQ7 hISPj7KHQ721 = this.binding;
                                                                                                if (hISPj7KHQ721 != null) {
                                                                                                    hISPj7KHQ721.HISPj7KHQ7.setTextColor(C6295HISPj7KHQ7.HISPj7KHQ7(getContext(), "appMainColor"));
                                                                                                } else {
                                                                                                    C8255OooO0o0.Ooooo00("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                            }
                                                                                            int HISPj7KHQ78 = C6295HISPj7KHQ7.HISPj7KHQ7(getContext(), "appButtonTextColor");
                                                                                            if (HISPj7KHQ78 != 0) {
                                                                                                C6292HISPj7KHQ7 hISPj7KHQ722 = this.binding;
                                                                                                if (hISPj7KHQ722 != null) {
                                                                                                    hISPj7KHQ722.Wja3o2vx62.setTextColor(HISPj7KHQ78);
                                                                                                    C6292HISPj7KHQ7 hISPj7KHQ723 = this.binding;
                                                                                                    if (hISPj7KHQ723 != null) {
                                                                                                        hISPj7KHQ723.eyd3OXAZgV.setTextColor(HISPj7KHQ78);
                                                                                                    } else {
                                                                                                        C8255OooO0o0.Ooooo00("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                } else {
                                                                                                    C8255OooO0o0.Ooooo00("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                            }
                                                                                            C6292HISPj7KHQ7 hISPj7KHQ724 = this.binding;
                                                                                            if (hISPj7KHQ724 != null) {
                                                                                                hISPj7KHQ724.Wja3o2vx62.setOnClickListener(new C6293HISPj7KHQ7(this, 0));
                                                                                                C6292HISPj7KHQ7 hISPj7KHQ725 = this.binding;
                                                                                                if (hISPj7KHQ725 != null) {
                                                                                                    hISPj7KHQ725.eyd3OXAZgV.setOnClickListener(new C6293HISPj7KHQ7(this, 1));
                                                                                                    C6292HISPj7KHQ7 hISPj7KHQ726 = this.binding;
                                                                                                    if (hISPj7KHQ726 != null) {
                                                                                                        hISPj7KHQ726.HISPj7KHQ7.setOnClickListener(new C6293HISPj7KHQ7(this, 2));
                                                                                                        return;
                                                                                                    }
                                                                                                    C8255OooO0o0.Ooooo00("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                C8255OooO0o0.Ooooo00("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            C8255OooO0o0.Ooooo00("binding");
                                                                                            throw null;
                                                                                        }
                                                                                        C8255OooO0o0.Ooooo00("binding");
                                                                                        throw null;
                                                                                    }
                                                                                    C8255OooO0o0.Ooooo00("binding");
                                                                                    throw null;
                                                                                }
                                                                                C8255OooO0o0.Ooooo00("binding");
                                                                                throw null;
                                                                            }
                                                                            C8255OooO0o0.Ooooo00("binding");
                                                                            throw null;
                                                                        }
                                                                        C8255OooO0o0.Ooooo00("binding");
                                                                        throw null;
                                                                    }
                                                                    C8255OooO0o0.Ooooo00("binding");
                                                                    throw null;
                                                                }
                                                                C8255OooO0o0.Ooooo00("binding");
                                                                throw null;
                                                            }
                                                            C8255OooO0o0.Ooooo00("binding");
                                                            throw null;
                                                        }
                                                        C8255OooO0o0.Ooooo00("binding");
                                                        throw null;
                                                    }
                                                    C8255OooO0o0.Ooooo00("binding");
                                                    throw null;
                                                }
                                                C8255OooO0o0.Ooooo00("binding");
                                                throw null;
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
    }
}
