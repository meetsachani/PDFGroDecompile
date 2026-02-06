package oOOO0O0O.o0o0Ooo0;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.NestedScrollView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0o0OoOO.C6317R7N8DF4OVS;
import oOOO0O0O.o0oooo0O.C7136eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0o0Ooo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C6322DxDJysLV5r extends C7136eyd3OXAZgV {
    private C6317R7N8DF4OVS binding;

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C8255OooO0o0.OooOOO0(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_other_recovery_option, viewGroup, false);
        int i = R.id.clCompressPdf;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) HISPj7KHQ7.OooOO0o(R.id.clCompressPdf, inflate);
        if (linearLayoutCompat != null) {
            i = R.id.clLockPdf;
            LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) HISPj7KHQ7.OooOO0o(R.id.clLockPdf, inflate);
            if (linearLayoutCompat2 != null) {
                i = R.id.clUnlockPdf;
                LinearLayoutCompat linearLayoutCompat3 = (LinearLayoutCompat) HISPj7KHQ7.OooOO0o(R.id.clUnlockPdf, inflate);
                if (linearLayoutCompat3 != null) {
                    i = R.id.expandedMenuLayout;
                    if (((LinearLayoutCompat) HISPj7KHQ7.OooOO0o(R.id.expandedMenuLayout, inflate)) != null) {
                        i = R.id.icCompress;
                        if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.icCompress, inflate)) != null) {
                            i = R.id.icContact;
                            if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.icContact, inflate)) != null) {
                                i = R.id.ivFile;
                                if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivFile, inflate)) != null) {
                                    i = R.id.tvContactRecover;
                                    if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvContactRecover, inflate)) != null) {
                                        i = R.id.tvJunkRemover;
                                        if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvJunkRemover, inflate)) != null) {
                                            i = R.id.tvRecoverFile;
                                            if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvRecoverFile, inflate)) != null) {
                                                C6317R7N8DF4OVS r7n8df4ovs = new C6317R7N8DF4OVS((NestedScrollView) inflate, linearLayoutCompat, linearLayoutCompat2, linearLayoutCompat3);
                                                this.binding = r7n8df4ovs;
                                                NestedScrollView HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7();
                                                C8255OooO0o0.OooOO0o(HISPj7KHQ7, "getRoot(...)");
                                                return HISPj7KHQ7;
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

    public final void onViewCreated(View view, Bundle bundle) {
        C8255OooO0o0.OooOOO0(view, "view");
        super.onViewCreated(view, bundle);
        C6317R7N8DF4OVS r7n8df4ovs = this.binding;
        if (r7n8df4ovs != null) {
            LinearLayoutCompat linearLayoutCompat = r7n8df4ovs.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(linearLayoutCompat, "clCompressPdf");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(linearLayoutCompat, new C6325eyd3OXAZgV(this, 0));
            C6317R7N8DF4OVS r7n8df4ovs2 = this.binding;
            if (r7n8df4ovs2 != null) {
                LinearLayoutCompat linearLayoutCompat2 = r7n8df4ovs2.Wja3o2vx62;
                C8255OooO0o0.OooOO0o(linearLayoutCompat2, "clLockPdf");
                com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(linearLayoutCompat2, new C6325eyd3OXAZgV(this, 1));
                C6317R7N8DF4OVS r7n8df4ovs3 = this.binding;
                if (r7n8df4ovs3 != null) {
                    LinearLayoutCompat linearLayoutCompat3 = r7n8df4ovs3.eyd3OXAZgV;
                    C8255OooO0o0.OooOO0o(linearLayoutCompat3, "clUnlockPdf");
                    com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(linearLayoutCompat3, new C6325eyd3OXAZgV(this, 2));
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
}
