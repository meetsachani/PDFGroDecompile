package oOOO0O0O.o0oooooo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oooooo.OooOo0O  reason: case insensitive filesystem */
public final class C7173OooOo0O implements C2695HISPj7KHQ7 {
    public final View BsUTWEAMAI;
    public final View DxDJysLV5r;
    public final FrameLayout HISPj7KHQ7;
    public final View R7N8DF4OVS;
    public final View Wja3o2vx62;
    public final View eyd3OXAZgV;
    @NonNull
    private final CardView rootView;

    public C7173OooOo0O(CardView cardView, FrameLayout frameLayout, View view, View view2, View view3, View view4, View view5) {
        this.rootView = cardView;
        this.HISPj7KHQ7 = frameLayout;
        this.Wja3o2vx62 = view;
        this.eyd3OXAZgV = view2;
        this.DxDJysLV5r = view3;
        this.BsUTWEAMAI = view4;
        this.R7N8DF4OVS = view5;
    }

    public static C7173OooOo0O HISPj7KHQ7(LayoutInflater layoutInflater) {
        View inflate = layoutInflater.inflate(R.layout.gnt_medium_size_btn, (ViewGroup) null, false);
        int i = R.id.ad_icon;
        if (((TextView) HISPj7KHQ7.OooOO0o(R.id.ad_icon, inflate)) != null) {
            i = R.id.adLib_gnt_id_fl_media;
            FrameLayout frameLayout = (FrameLayout) HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_fl_media, inflate);
            if (frameLayout != null) {
                i = R.id.adLib_gnt_id_img_blur_media;
                if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_img_blur_media, inflate)) != null) {
                    CardView cardView = (CardView) inflate;
                    i = R.id.adLib_gnt_id_txt_cta;
                    if (((TextView) HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_txt_cta, inflate)) != null) {
                        i = R.id.adLib_gnt_id_txt_description;
                        if (((TextView) HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_txt_description, inflate)) != null) {
                            i = R.id.adLib_gnt_id_txt_primary;
                            if (((TextView) HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_txt_primary, inflate)) != null) {
                                i = R.id.adLib_gnt_id_vg_adView_main;
                                if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_vg_adView_main, inflate)) != null) {
                                    i = R.id.adLib_gnt_id_vg_shimmer_main;
                                    if (((ShimmerFrameLayout) HISPj7KHQ7.OooOO0o(R.id.adLib_gnt_id_vg_shimmer_main, inflate)) != null) {
                                        i = R.id.cl_all_ad_data;
                                        if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.cl_all_ad_data, inflate)) != null) {
                                            i = R.id.cl_media;
                                            if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.cl_media, inflate)) != null) {
                                                i = R.id.guildeLine;
                                                if (((Guideline) HISPj7KHQ7.OooOO0o(R.id.guildeLine, inflate)) != null) {
                                                    i = R.id.guildeLine2;
                                                    if (((Guideline) HISPj7KHQ7.OooOO0o(R.id.guildeLine2, inflate)) != null) {
                                                        i = R.id.shimmer_ad_icon;
                                                        View OooOO0o = HISPj7KHQ7.OooOO0o(R.id.shimmer_ad_icon, inflate);
                                                        if (OooOO0o != null) {
                                                            i = R.id.shimmer_all_ad_data;
                                                            if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.shimmer_all_ad_data, inflate)) != null) {
                                                                i = R.id.shimmer_body;
                                                                View OooOO0o2 = HISPj7KHQ7.OooOO0o(R.id.shimmer_body, inflate);
                                                                if (OooOO0o2 != null) {
                                                                    i = R.id.shimmer_cta;
                                                                    View OooOO0o3 = HISPj7KHQ7.OooOO0o(R.id.shimmer_cta, inflate);
                                                                    if (OooOO0o3 != null) {
                                                                        i = R.id.shimmer_media;
                                                                        View OooOO0o4 = HISPj7KHQ7.OooOO0o(R.id.shimmer_media, inflate);
                                                                        if (OooOO0o4 != null) {
                                                                            i = R.id.shimmer_primary;
                                                                            View OooOO0o5 = HISPj7KHQ7.OooOO0o(R.id.shimmer_primary, inflate);
                                                                            if (OooOO0o5 != null) {
                                                                                return new C7173OooOo0O(cardView, frameLayout, OooOO0o, OooOO0o2, OooOO0o3, OooOO0o4, OooOO0o5);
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

    public final View Wja3o2vx62() {
        return this.rootView;
    }
}
