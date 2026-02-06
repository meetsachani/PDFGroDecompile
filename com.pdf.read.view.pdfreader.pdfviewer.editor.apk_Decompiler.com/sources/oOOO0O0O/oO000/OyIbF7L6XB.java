package oOOO0O0O.oO000;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.fuzzproductions.ratingbar.RatingBar;
import com.google.android.material.imageview.ShapeableImageView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.oo0o0Oo;
import oOOO0O0O.o00ooOO.C3380OooO0OO;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0o000OO.C4762BsUTWEAMAI;
import oOOO0O0O.o0o00OOO.C4784OyIbF7L6XB;
import oOOO0O0O.o0oooooo.C7158OooO0oO;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OyIbF7L6XB extends Dialog {
    public static final /* synthetic */ int o0000OO0 = 0;
    @NotNull
    private final AppCompatActivity activity;
    @NotNull
    private final String appPackageName;
    private C7158OooO0oO binding;
    @NotNull
    private final Function0<Unit> dialogDismissCallback;
    @NotNull
    private final Function0<Unit> dialogRatingDone;
    @Nullable
    private final DxDJysLV5r launcher;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OyIbF7L6XB(AppCompatActivity appCompatActivity, String str, Function0 function0, Function0 function02, DxDJysLV5r dxDJysLV5r) {
        super(appCompatActivity, R.style.BottomSheetDialog);
        C8255OooO0o0.OooOOO0(appCompatActivity, "activity");
        this.activity = appCompatActivity;
        this.appPackageName = str;
        this.dialogDismissCallback = function0;
        this.dialogRatingDone = function02;
        this.launcher = dxDJysLV5r;
    }

    public static Unit BsUTWEAMAI(OyIbF7L6XB oyIbF7L6XB, View view) {
        NetworkCapabilities networkCapabilities;
        C8255OooO0o0.OooOOO0(view, "it");
        Context context = oyIbF7L6XB.getContext();
        C8255OooO0o0.OooOO0o(context, "getContext(...)");
        Object systemService = context.getSystemService("connectivity");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (!(activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || (!networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(0) && !networkCapabilities.hasTransport(3)))) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + oyIbF7L6XB.appPackageName));
                DxDJysLV5r dxDJysLV5r = oyIbF7L6XB.launcher;
                if (dxDJysLV5r != null) {
                    dxDJysLV5r.Wja3o2vx62(intent);
                } else {
                    oyIbF7L6XB.activity.startActivity(intent);
                    oyIbF7L6XB.dismiss();
                    oyIbF7L6XB.dialogRatingDone.invoke();
                }
            } catch (Exception e) {
                e.printStackTrace();
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + oyIbF7L6XB.appPackageName));
                DxDJysLV5r dxDJysLV5r2 = oyIbF7L6XB.launcher;
                if (dxDJysLV5r2 != null) {
                    dxDJysLV5r2.Wja3o2vx62(intent2);
                } else {
                    oyIbF7L6XB.activity.startActivity(intent2);
                    oyIbF7L6XB.dismiss();
                    oyIbF7L6XB.dialogRatingDone.invoke();
                }
            }
            PreferenceHolder.INSTANCE.setIsRated(oyIbF7L6XB.activity, true);
            oyIbF7L6XB.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static void DxDJysLV5r(OyIbF7L6XB oyIbF7L6XB) {
        oyIbF7L6XB.dialogDismissCallback.invoke();
    }

    public static void HISPj7KHQ7(OyIbF7L6XB oyIbF7L6XB, View view, oo0o0Oo oo0o0oo) {
        C8255OooO0o0.OooOOO0(view, "<unused var>");
        int i = oo0o0oo.R7N8DF4OVS(8).DxDJysLV5r;
        int i2 = oo0o0oo.R7N8DF4OVS(2).DxDJysLV5r;
        C7158OooO0oO oooO0oO = oyIbF7L6XB.binding;
        if (oooO0oO != null) {
            oooO0oO.HISPj7KHQ7().setPadding(0, 0, 0, i - i2);
        } else {
            C8255OooO0o0.Ooooo00("binding");
            throw null;
        }
    }

    public static Unit Wja3o2vx62(OyIbF7L6XB oyIbF7L6XB, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        oyIbF7L6XB.dismiss();
        HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_rateus_dialog_close, oyIbF7L6XB.activity));
        return Unit.INSTANCE;
    }

    public static void eyd3OXAZgV(OyIbF7L6XB oyIbF7L6XB, RatingBar ratingBar, float f) {
        if (f == 1.0f) {
            C7158OooO0oO oooO0oO = oyIbF7L6XB.binding;
            if (oooO0oO != null) {
                oooO0oO.BsUTWEAMAI.setBackground(Wja3o2vx62.getDrawable(ratingBar.getContext(), R.drawable.ic_rate_star_2));
                C7158OooO0oO oooO0oO2 = oyIbF7L6XB.binding;
                if (oooO0oO2 != null) {
                    oooO0oO2.R7N8DF4OVS.setText(ratingBar.getContext().getString(R.string.thanks_for_your_support_1));
                    return;
                }
                C8255OooO0o0.Ooooo00("binding");
                throw null;
            }
            C8255OooO0o0.Ooooo00("binding");
            throw null;
        } else if (f == 2.0f) {
            C7158OooO0oO oooO0oO3 = oyIbF7L6XB.binding;
            if (oooO0oO3 != null) {
                oooO0oO3.BsUTWEAMAI.setBackground(Wja3o2vx62.getDrawable(ratingBar.getContext(), R.drawable.ic_rate_star_3));
                C7158OooO0oO oooO0oO4 = oyIbF7L6XB.binding;
                if (oooO0oO4 != null) {
                    oooO0oO4.R7N8DF4OVS.setText(ratingBar.getContext().getString(R.string.thanks_for_your_support_1));
                    return;
                }
                C8255OooO0o0.Ooooo00("binding");
                throw null;
            }
            C8255OooO0o0.Ooooo00("binding");
            throw null;
        } else if (f == 3.0f) {
            C7158OooO0oO oooO0oO5 = oyIbF7L6XB.binding;
            if (oooO0oO5 != null) {
                oooO0oO5.BsUTWEAMAI.setBackground(Wja3o2vx62.getDrawable(ratingBar.getContext(), R.drawable.ic_rate_star_4));
                C7158OooO0oO oooO0oO6 = oyIbF7L6XB.binding;
                if (oooO0oO6 != null) {
                    oooO0oO6.R7N8DF4OVS.setText(ratingBar.getContext().getString(R.string.thanks_for_your_support));
                    return;
                }
                C8255OooO0o0.Ooooo00("binding");
                throw null;
            }
            C8255OooO0o0.Ooooo00("binding");
            throw null;
        } else if (f == 4.0f) {
            C7158OooO0oO oooO0oO7 = oyIbF7L6XB.binding;
            if (oooO0oO7 != null) {
                oooO0oO7.BsUTWEAMAI.setBackground(Wja3o2vx62.getDrawable(ratingBar.getContext(), R.drawable.ic_rate_star_5));
                C7158OooO0oO oooO0oO8 = oyIbF7L6XB.binding;
                if (oooO0oO8 != null) {
                    oooO0oO8.R7N8DF4OVS.setText(ratingBar.getContext().getString(R.string.thanks_for_your_support));
                    return;
                }
                C8255OooO0o0.Ooooo00("binding");
                throw null;
            }
            C8255OooO0o0.Ooooo00("binding");
            throw null;
        } else if (f == 5.0f) {
            C7158OooO0oO oooO0oO9 = oyIbF7L6XB.binding;
            if (oooO0oO9 != null) {
                oooO0oO9.BsUTWEAMAI.setBackground(Wja3o2vx62.getDrawable(ratingBar.getContext(), R.drawable.ic_rate_star_6));
                C7158OooO0oO oooO0oO10 = oyIbF7L6XB.binding;
                if (oooO0oO10 != null) {
                    oooO0oO10.R7N8DF4OVS.setText(ratingBar.getContext().getString(R.string.thanks_for_your_support));
                    return;
                }
                C8255OooO0o0.Ooooo00("binding");
                throw null;
            }
            C8255OooO0o0.Ooooo00("binding");
            throw null;
        }
    }

    /* JADX WARNING: type inference failed for: r15v12, types: [java.lang.Object, android.content.DialogInterface$OnShowListener] */
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        if (getWindow() != null) {
            Window window = getWindow();
            C8255OooO0o0.OooOO0(window);
            window.setBackgroundDrawableResource(R.color.transparent);
            Window window2 = getWindow();
            C8255OooO0o0.OooOO0(window2);
            window2.setGravity(80);
            Window window3 = getWindow();
            C8255OooO0o0.OooOO0(window3);
            window3.setLayout(-1, -2);
            Window window4 = getWindow();
            C8255OooO0o0.OooOO0(window4);
            window4.setSoftInputMode(32);
            if (Build.VERSION.SDK_INT >= 30) {
                Window window5 = getWindow();
                View decorView = window5 != null ? window5.getDecorView() : null;
                C8255OooO0o0.OooOO0(decorView);
                C4762BsUTWEAMAI bsUTWEAMAI = new C4762BsUTWEAMAI(this, 20);
                int i = C1550OoooOo0.HISPj7KHQ7;
                C1545OoooO00.OooO0Oo(decorView, bsUTWEAMAI);
            } else {
                Window window6 = getWindow();
                if (window6 != null) {
                    window6.setSoftInputMode(16);
                }
            }
            setCanceledOnTouchOutside(true);
            setCancelable(true);
            View inflate = LayoutInflater.from(getContext()).inflate(R.layout.dialog_rate_us, (ViewGroup) null, false);
            int i2 = R.id.btn_rating_submit;
            TextView textView = (TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btn_rating_submit, inflate);
            if (textView != null) {
                i2 = R.id.cl_rating_submit;
                if (((LinearLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.cl_rating_submit, inflate)) != null) {
                    i2 = R.id.cl_rating_view;
                    if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.cl_rating_view, inflate)) != null) {
                        i2 = R.id.main_bg;
                        if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.main_bg, inflate)) != null) {
                            i2 = R.id.rateclose;
                            ImageView imageView = (ImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.rateclose, inflate);
                            if (imageView != null) {
                                i2 = R.id.ratingBar;
                                RatingBar ratingBar = (RatingBar) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.ratingBar, inflate);
                                if (ratingBar != null) {
                                    NestedScrollView nestedScrollView = (NestedScrollView) inflate;
                                    i2 = R.id.star_arrow;
                                    ShapeableImageView shapeableImageView = (ShapeableImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.star_arrow, inflate);
                                    if (shapeableImageView != null) {
                                        i2 = R.id.star_bg;
                                        if (((ShapeableImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.star_bg, inflate)) != null) {
                                            i2 = R.id.star_view;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.star_view, inflate);
                                            if (constraintLayout != null) {
                                                i2 = R.id.textViewOpinion;
                                                AppCompatTextView appCompatTextView = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.textViewOpinion, inflate);
                                                if (appCompatTextView != null) {
                                                    i2 = R.id.tvDesc;
                                                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvDesc, inflate);
                                                    if (appCompatTextView2 != null) {
                                                        i2 = R.id.tvOpinionSub;
                                                        if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvOpinionSub, inflate)) != null) {
                                                            C7158OooO0oO oooO0oO = new C7158OooO0oO(nestedScrollView, textView, imageView, ratingBar, shapeableImageView, constraintLayout, appCompatTextView, appCompatTextView2);
                                                            this.binding = oooO0oO;
                                                            setContentView(oooO0oO.HISPj7KHQ7());
                                                            if (getContext().getResources().getConfiguration().getLayoutDirection() == 1) {
                                                                C7158OooO0oO oooO0oO2 = this.binding;
                                                                if (oooO0oO2 != null) {
                                                                    oooO0oO2.DxDJysLV5r.setScaleX(-1.0f);
                                                                } else {
                                                                    C8255OooO0o0.Ooooo00("binding");
                                                                    throw null;
                                                                }
                                                            }
                                                            C7158OooO0oO oooO0oO3 = this.binding;
                                                            if (oooO0oO3 != null) {
                                                                TextView textView2 = oooO0oO3.HISPj7KHQ7;
                                                                C8255OooO0o0.OooOO0o(textView2, "btnRatingSubmit");
                                                                com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(textView2, new cWbN6pumKk(this, 0));
                                                                C7158OooO0oO oooO0oO4 = this.binding;
                                                                if (oooO0oO4 != null) {
                                                                    ImageView imageView2 = oooO0oO4.Wja3o2vx62;
                                                                    C8255OooO0o0.OooOO0o(imageView2, "rateclose");
                                                                    com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(imageView2, new cWbN6pumKk(this, 1));
                                                                    C7158OooO0oO oooO0oO5 = this.binding;
                                                                    if (oooO0oO5 != null) {
                                                                        C8064SJowARcXwM.eyd3OXAZgV(oooO0oO5.DxDJysLV5r, this.activity);
                                                                        C7158OooO0oO oooO0oO6 = this.binding;
                                                                        if (oooO0oO6 != null) {
                                                                            C8064SJowARcXwM.eyd3OXAZgV(oooO0oO6.cWbN6pumKk, this.activity);
                                                                            C7158OooO0oO oooO0oO7 = this.binding;
                                                                            if (oooO0oO7 != null) {
                                                                                AppCompatActivity appCompatActivity = this.activity;
                                                                                RatingBar ratingBar2 = oooO0oO7.eyd3OXAZgV;
                                                                                C8064SJowARcXwM.eyd3OXAZgV(ratingBar2, appCompatActivity);
                                                                                ratingBar2.setOnRatingBarChangeListener(new C4784OyIbF7L6XB(14, this, ratingBar2));
                                                                                setOnDismissListener(new C3380OooO0OO(this, 2));
                                                                                setOnShowListener(new Object());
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
            throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i2)));
        }
    }
}
