package oOOO0O0O.o0oooo00;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.OooOO0O;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.widget.ViewPager2;
import com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00o00O0.C2702SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oooo00.OooO00o  reason: case insensitive filesystem */
public final class C7110OooO00o extends C2702SJowARcXwM {
    @NotNull
    private final Map<Integer, MasterDocsFragment> fragmentCache = new LinkedHashMap();
    @NotNull
    private final OooOO0O fragmentManager;
    @NotNull
    private final Lifecycle lifecycle;
    @NotNull
    private Context mContext;
    @Nullable
    private final List<String> mDataList;
    @NotNull
    private final ViewPager2 parentViewPager2;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7110OooO00o(FragmentActivity fragmentActivity, OooOO0O oooOO0O, Lifecycle lifecycle2, ViewPager2 viewPager2, List list) {
        super(oooOO0O, lifecycle2);
        C8255OooO0o0.OooOOO0(lifecycle2, "lifecycle");
        this.mContext = fragmentActivity;
        this.fragmentManager = oooOO0O;
        this.lifecycle = lifecycle2;
        this.parentViewPager2 = viewPager2;
        this.mDataList = list;
    }

    public final MasterDocsFragment OooO00o(int i) {
        return this.fragmentCache.get(Integer.valueOf(i));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r2 = r0.get(r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String OooO0O0(int r2) {
        /*
            r1 = this;
            java.util.List<java.lang.String> r0 = r1.mDataList
            if (r0 == 0) goto L_0x000c
            java.lang.Object r2 = r0.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L_0x000e
        L_0x000c:
            java.lang.String r2 = ""
        L_0x000e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oooo00.C7110OooO00o.OooO0O0(int):java.lang.String");
    }

    public final Fragment eyd3OXAZgV(int i) {
        String str;
        MasterDocsFragment masterDocsFragment = new MasterDocsFragment();
        Bundle bundle = new Bundle();
        List<String> list = this.mDataList;
        if (list == null || (str = list.get(i)) == null) {
            str = "";
        }
        bundle.putString("category", str);
        bundle.putString("tag", C8900eyd3OXAZgV.eyd3OXAZgV(this.parentViewPager2.getId(), i, "android:switcher:", ":"));
        masterDocsFragment.setArguments(bundle);
        this.fragmentCache.put(Integer.valueOf(i), masterDocsFragment);
        return masterDocsFragment;
    }

    public final int getItemCount() {
        List<String> list = this.mDataList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }
}
