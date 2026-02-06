package com.pdf.read.view.pdfreader.pdfviewer.editor.fragment;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.grow.pdfpro.photopick.MimeType;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.MergeChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6384eyd3OXAZgV;
import oOOO0O0O.o0oOooO.C6425HISPj7KHQ7;
import oOOO0O0O.o0oOooO.C6426Wja3o2vx62;
import oOOO0O0O.o0oOooO.C6427eyd3OXAZgV;
import oOOO0O0O.o0oooo.C7098Wja3o2vx62;
import oOOO0O0O.oO000o.C7231BsUTWEAMAI;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final /* synthetic */ class HISPj7KHQ7 implements Function0 {
    public final /* synthetic */ Integer o0000OO;
    public final /* synthetic */ C7231BsUTWEAMAI o0000OO0;

    public /* synthetic */ HISPj7KHQ7(C7231BsUTWEAMAI bsUTWEAMAI, Integer num) {
        this.o0000OO0 = bsUTWEAMAI;
        this.o0000OO = num;
    }

    public final Object invoke() {
        C7231BsUTWEAMAI bsUTWEAMAI = this.o0000OO0;
        FragmentActivity activity = bsUTWEAMAI.getActivity();
        if (activity != null) {
            eyd3OXAZgV eyd3oxazgv = eyd3OXAZgV.HISPj7KHQ7;
            String string = activity.getResources().getString(R.string.frag_tools);
            C8255OooO0o0.OooOO0o(string, "getString(...)");
            eyd3oxazgv.SJowARcXwM(activity, string, "gen", true, new C7098Wja3o2vx62(17));
        }
        int OooO0oo = C6378HISPj7KHQ7.OooO0oo();
        Integer num = this.o0000OO;
        if (num == null || num.intValue() != OooO0oo) {
            int OooO = C6378HISPj7KHQ7.OooO();
            if (num == null || num.intValue() != OooO) {
                int OooO0o0 = C6378HISPj7KHQ7.OooO0o0();
                if (num == null || num.intValue() != OooO0o0) {
                    int OooO0o = C6378HISPj7KHQ7.OooO0o();
                    if (num == null || num.intValue() != OooO0o) {
                        int OooOOOO = C6378HISPj7KHQ7.OooOOOO();
                        if (num == null || num.intValue() != OooOOOO) {
                            int OooOO0O = C6378HISPj7KHQ7.OooOO0O();
                            if (num == null || num.intValue() != OooOO0O) {
                                int OooOOOo = C6378HISPj7KHQ7.OooOOOo();
                                if (num == null || num.intValue() != OooOOOo) {
                                    int OooOO0 = C6378HISPj7KHQ7.OooOO0();
                                    if (num != null && num.intValue() == OooOO0) {
                                        C6425HISPj7KHQ7 hISPj7KHQ7 = new C6425HISPj7KHQ7(bsUTWEAMAI.getActivity(), bsUTWEAMAI);
                                        MimeType.Companion.getClass();
                                        C6427eyd3OXAZgV eyd3oxazgv2 = new C6427eyd3OXAZgV(hISPj7KHQ7, OooOO0.o000O000(C6426Wja3o2vx62.HISPj7KHQ7()));
                                        eyd3oxazgv2.HISPj7KHQ7();
                                        eyd3oxazgv2.BsUTWEAMAI();
                                        eyd3oxazgv2.SJowARcXwM();
                                        eyd3oxazgv2.eyd3OXAZgV(bsUTWEAMAI.getResources().getDimensionPixelSize(R.dimen.grid_expected_size));
                                        eyd3oxazgv2.R7N8DF4OVS();
                                        eyd3oxazgv2.OyIbF7L6XB();
                                        eyd3oxazgv2.DxDJysLV5r(new C4456OooO0O0(25));
                                        eyd3oxazgv2.cWbN6pumKk();
                                        eyd3oxazgv2.Wja3o2vx62();
                                        return Unit.INSTANCE;
                                    }
                                    int OooOOO0 = C6378HISPj7KHQ7.OooOOO0();
                                    if (num != null && num.intValue() == OooOOO0) {
                                        int OooOOO02 = C6378HISPj7KHQ7.OooOOO0();
                                        LifecycleOwner viewLifecycleOwner = bsUTWEAMAI.getViewLifecycleOwner();
                                        C8255OooO0o0.OooOO0o(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                                        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (C9869SJowARcXwM) null, (CoroutineStart) null, new ToolsFragment$startChooseFileActivity$1(bsUTWEAMAI, OooOOO02, (C9872eyd3OXAZgV<? super ToolsFragment$startChooseFileActivity$1>) null), 3);
                                        C6384eyd3OXAZgV instance = C6384eyd3OXAZgV.getInstance();
                                        if (instance != null) {
                                            instance.clearArrayListSplit();
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    int OooO0oO = C6378HISPj7KHQ7.OooO0oO();
                                    if (num != null && num.intValue() == OooO0oO) {
                                        int i = MergeChooseFileActivity.o0000OOO;
                                        FragmentActivity requireActivity = bsUTWEAMAI.requireActivity();
                                        C8255OooO0o0.OooOO0o(requireActivity, "requireActivity(...)");
                                        Intent intent = new Intent(requireActivity, MergeChooseFileActivity.class);
                                        Unit unit = Unit.INSTANCE;
                                        requireActivity.startActivity(intent);
                                        C6384eyd3OXAZgV instance2 = C6384eyd3OXAZgV.getInstance();
                                        if (instance2 != null) {
                                            instance2.clearArrayListMerge();
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    int OooO0Oo = C6378HISPj7KHQ7.OooO0Oo();
                                    if (num != null && num.intValue() == OooO0Oo) {
                                        FragmentActivity requireActivity2 = bsUTWEAMAI.requireActivity();
                                        Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
                                        intent2.addCategory("android.intent.category.OPENABLE");
                                        intent2.setType("*/*");
                                        intent2.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/pdf"});
                                        intent2.setFlags(603979776);
                                        requireActivity2.startActivityForResult(intent2, 1321);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                        }
                    }
                }
            }
        }
        int intValue = num.intValue();
        LifecycleOwner viewLifecycleOwner2 = bsUTWEAMAI.getViewLifecycleOwner();
        C8255OooO0o0.OooOO0o(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), (C9869SJowARcXwM) null, (CoroutineStart) null, new ToolsFragment$startChooseFileActivity$1(bsUTWEAMAI, intValue, (C9872eyd3OXAZgV<? super ToolsFragment$startChooseFileActivity$1>) null), 3);
        return Unit.INSTANCE;
    }
}
