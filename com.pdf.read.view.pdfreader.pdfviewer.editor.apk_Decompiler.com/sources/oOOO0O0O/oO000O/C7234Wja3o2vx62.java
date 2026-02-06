package oOOO0O0O.oO000o;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.OooOO0O;
import androidx.recyclerview.widget.OooO0OO;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.grow.pdfpro.photopick.internal.entity.Album;
import com.itextpdf.text.pdf.PdfObject;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.eventbus.EventBusCommand;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.permission.PermissionManager$PermissionsType;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00o00O0.C2697DxDJysLV5r;
import oOOO0O0O.o0o000OO.C4762BsUTWEAMAI;
import oOOO0O0O.o0o0Oo0o.C6299BsUTWEAMAI;
import oOOO0O0O.o0oOO0Oo.C5587OooO;
import oOOO0O0O.o0oooo.C7098Wja3o2vx62;
import oOOO0O0O.o0oooo00.C7110OooO00o;
import oOOO0O0O.oO0000oO.cWbN6pumKk;
import oOOO0O0O.oO000Ooo.C7227OooOoO;
import oOOO0O0O.oO000Ooo.OooOOOO;
import oOOO0O0O.oO000oOo.C7241BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO.C9210OooO0o0;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO000o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7234Wja3o2vx62 extends C7235eyd3OXAZgV implements C7241BsUTWEAMAI {
    private final long REFRESH_COOLDOWN = 500;
    @Nullable
    private OooOOOO binding;
    @Nullable
    private Fragment currentMultiSelectFragment;
    /* access modifiers changed from: private */
    public int currentPosition;
    /* access modifiers changed from: private */
    public int currentTabPosition;
    private boolean isInMultiSelectMode;
    /* access modifiers changed from: private */
    public boolean isPageScrolling;
    @NotNull
    private Map<Integer, Long> lastRefreshTime = new LinkedHashMap();
    @Nullable
    private cWbN6pumKk permissionManager;
    /* access modifiers changed from: private */
    @Nullable
    public View previousTabView;
    @NotNull
    private Integer[] statusBarColors = new Integer[0];
    @Nullable
    private C5587OooO tabLayoutMediator;
    /* access modifiers changed from: private */
    public final long tabScrollDuration = 300;

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r0.HISPj7KHQ7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void BsUTWEAMAI(oOOO0O0O.oO000o.C7234Wja3o2vx62 r5, int r6) {
        /*
            oOOO0O0O.oO000Ooo.OooOOOO r0 = r5.binding
            r1 = 0
            if (r0 == 0) goto L_0x000c
            oOOO0O0O.oO000Ooo.OooOoO r0 = r0.HISPj7KHQ7
            if (r0 == 0) goto L_0x000c
            com.google.android.material.tabs.TabLayout r0 = r0.HISPj7KHQ7
            goto L_0x000d
        L_0x000c:
            r0 = r1
        L_0x000d:
            r2 = 0
            if (r0 == 0) goto L_0x0014
            android.view.View r1 = r0.getChildAt(r2)
        L_0x0014:
            java.lang.String r3 = "null cannot be cast to non-null type android.view.ViewGroup"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r1, r3)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            int r3 = r1.getChildCount()
            if (r6 >= r3) goto L_0x0065
            android.view.View r6 = r1.getChildAt(r6)
            int r3 = r0.getWidth()
            int r4 = r6.getLeft()
            int r6 = r6.getWidth()
            int r6 = r6 / 2
            int r6 = r6 + r4
            int r4 = r3 / 2
            int r6 = r6 - r4
            int r1 = r1.getWidth()
            int r1 = r1 - r3
            int r6 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooO00(r6, r2, r1)
            int r1 = r0.getScrollX()
            int[] r6 = new int[]{r1, r6}
            android.animation.ValueAnimator r6 = android.animation.ValueAnimator.ofInt(r6)
            long r1 = r5.tabScrollDuration
            r6.setDuration(r1)
            oOOO0O0O.o000oooO.Wja3o2vx62 r5 = new oOOO0O0O.o000oooO.Wja3o2vx62
            r5.<init>()
            r6.setInterpolator(r5)
            oOOO0O0O.o00oOoo0.OooOO0 r5 = new oOOO0O0O.o00oOoo0.OooOO0
            r1 = 6
            r5.<init>(r0, r1)
            r6.addUpdateListener(r5)
            r6.start()
        L_0x0065:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO000o.C7234Wja3o2vx62.BsUTWEAMAI(oOOO0O0O.oO000o.Wja3o2vx62, int):void");
    }

    public static final void OooO00o(C7234Wja3o2vx62 wja3o2vx62, int i, float f) {
        C7227OooOoO oooOoO;
        TabLayout tabLayout;
        if (i >= 0) {
            Integer[] numArr = wja3o2vx62.statusBarColors;
            if (i < numArr.length && i < numArr.length - 1) {
                int intValue = numArr[i].intValue();
                int intValue2 = wja3o2vx62.statusBarColors[i + 1].intValue();
                int alpha = Color.alpha(intValue);
                int red = Color.red(intValue);
                int green = Color.green(intValue);
                int blue = Color.blue(intValue);
                int argb = Color.argb((int) ((((float) (Color.alpha(intValue2) - alpha)) * f) + ((float) alpha)), (int) ((((float) (Color.red(intValue2) - red)) * f) + ((float) red)), (int) ((((float) (Color.green(intValue2) - green)) * f) + ((float) green)), (int) ((((float) (Color.blue(intValue2) - blue)) * f) + ((float) blue)));
                eyd3OXAZgV.OyIbF7L6XB(argb);
                OooOOOO oooOOOO = wja3o2vx62.binding;
                if (!(oooOOOO == null || (oooOoO = oooOOOO.HISPj7KHQ7) == null || (tabLayout = oooOoO.HISPj7KHQ7) == null)) {
                    tabLayout.setBackgroundColor(argb);
                }
                FragmentActivity activity = wja3o2vx62.getActivity();
                HomeActivity homeActivity = activity instanceof HomeActivity ? (HomeActivity) activity : null;
                if (homeActivity != null) {
                    homeActivity.Oooo0oO(argb, i);
                }
                wja3o2vx62.requireActivity().getWindow().setStatusBarColor(argb);
                View decorView = wja3o2vx62.requireActivity().getWindow().getDecorView();
                C8255OooO0o0.OooOO0o(decorView, "getDecorView(...)");
                int systemUiVisibility = decorView.getSystemUiVisibility();
                if (OooOO0(argb)) {
                    decorView.setSystemUiVisibility(systemUiVisibility | 8192);
                } else {
                    decorView.setSystemUiVisibility(systemUiVisibility & -8193);
                }
            }
        } else {
            wja3o2vx62.getClass();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r0.HISPj7KHQ7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void OooO0oO(oOOO0O0O.oO000o.C7234Wja3o2vx62 r9, int r10, float r11) {
        /*
            oOOO0O0O.oO000Ooo.OooOOOO r0 = r9.binding
            r1 = 0
            if (r0 == 0) goto L_0x000c
            oOOO0O0O.oO000Ooo.OooOoO r0 = r0.HISPj7KHQ7
            if (r0 == 0) goto L_0x000c
            com.google.android.material.tabs.TabLayout r0 = r0.HISPj7KHQ7
            goto L_0x000d
        L_0x000c:
            r0 = r1
        L_0x000d:
            r2 = 0
            if (r0 == 0) goto L_0x0015
            android.view.View r3 = r0.getChildAt(r2)
            goto L_0x0016
        L_0x0015:
            r3 = r1
        L_0x0016:
            java.lang.String r4 = "null cannot be cast to non-null type android.view.ViewGroup"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r3, r4)
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            int r4 = r3.getChildCount()
            if (r10 >= r4) goto L_0x00ad
            android.view.View r4 = r3.getChildAt(r10)
            int r10 = r10 + 1
            int r5 = r3.getChildCount()
            if (r10 >= r5) goto L_0x0034
            android.view.View r10 = r3.getChildAt(r10)
            goto L_0x0035
        L_0x0034:
            r10 = r1
        L_0x0035:
            if (r4 == 0) goto L_0x00ad
            oOOO0O0O.oO000Ooo.OooOOOO r3 = r9.binding
            if (r3 == 0) goto L_0x0042
            oOOO0O0O.oO000Ooo.OooOoO r3 = r3.HISPj7KHQ7
            if (r3 == 0) goto L_0x0042
            com.google.android.material.tabs.TabLayout r3 = r3.HISPj7KHQ7
            goto L_0x0043
        L_0x0042:
            r3 = r1
        L_0x0043:
            if (r3 == 0) goto L_0x004d
            int r1 = r3.getWidth()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L_0x004d:
            int r5 = r4.getLeft()
            int r4 = r4.getRight()
            int r4 = r4 - r5
            if (r10 == 0) goto L_0x005d
            int r6 = r10.getWidth()
            goto L_0x005e
        L_0x005d:
            r6 = r4
        L_0x005e:
            r7 = 2
            if (r10 == 0) goto L_0x007d
            float r8 = (float) r5
            int r10 = r10.getLeft()
            int r10 = r10 - r5
            float r10 = (float) r10
            float r10 = r10 * r11
            float r10 = r10 + r8
            int r4 = r4 + r6
            float r4 = (float) r4
            float r4 = r4 * r11
            float r11 = (float) r7
            float r4 = r4 / r11
            float r4 = r4 + r10
            if (r1 == 0) goto L_0x0078
            int r10 = r1.intValue()
            int r10 = r10 / r7
            goto L_0x0079
        L_0x0078:
            r10 = r2
        L_0x0079:
            float r10 = (float) r10
            float r4 = r4 - r10
            int r10 = (int) r4
            goto L_0x008a
        L_0x007d:
            int r4 = r4 / r7
            int r4 = r4 + r5
            if (r1 == 0) goto L_0x0087
            int r10 = r1.intValue()
            int r10 = r10 / r7
            goto L_0x0088
        L_0x0087:
            r10 = r2
        L_0x0088:
            int r10 = r4 - r10
        L_0x008a:
            if (r3 == 0) goto L_0x00a0
            android.view.View r11 = r3.getChildAt(r2)
            if (r11 == 0) goto L_0x00a0
            int r11 = r11.getWidth()
            if (r1 == 0) goto L_0x009d
            int r1 = r1.intValue()
            goto L_0x009e
        L_0x009d:
            r1 = r2
        L_0x009e:
            int r11 = r11 - r1
            goto L_0x00a1
        L_0x00a0:
            r11 = r2
        L_0x00a1:
            int r10 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooO00(r10, r2, r11)
            oOOO0O0O.oO000o.HISPj7KHQ7 r11 = new oOOO0O0O.oO000o.HISPj7KHQ7
            r11.<init>(r0, r10, r9)
            r0.addOnLayoutChangeListener(r11)
        L_0x00ad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO000o.C7234Wja3o2vx62.OooO0oO(oOOO0O0O.oO000o.Wja3o2vx62, int, float):void");
    }

    public static boolean OooOO0(int i) {
        return ((double) 1) - (((((double) Color.blue(i)) * 0.114d) + ((((double) Color.green(i)) * 0.587d) + (((double) Color.red(i)) * 0.299d))) / ((double) 255)) < 0.5d;
    }

    public static void OooOOO(C7234Wja3o2vx62 wja3o2vx62) {
        C7227OooOoO oooOoO;
        TabLayout tabLayout;
        C7227OooOoO oooOoO2;
        ViewPager2 viewPager2;
        wja3o2vx62.isInMultiSelectMode = false;
        wja3o2vx62.currentMultiSelectFragment = null;
        OooOOOO oooOOOO = wja3o2vx62.binding;
        if (!(oooOOOO == null || (oooOoO2 = oooOOOO.HISPj7KHQ7) == null || (viewPager2 = oooOoO2.Wja3o2vx62) == null)) {
            viewPager2.setUserInputEnabled(true);
        }
        OooOOOO oooOOOO2 = wja3o2vx62.binding;
        if (oooOOOO2 != null && (oooOoO = oooOOOO2.HISPj7KHQ7) != null && (tabLayout = oooOoO.HISPj7KHQ7) != null) {
            HISPj7KHQ7.DxDJysLV5r(tabLayout);
        }
    }

    public static final void OyIbF7L6XB(C7234Wja3o2vx62 wja3o2vx62, int i) {
        if (wja3o2vx62.currentPosition != i) {
            wja3o2vx62.currentPosition = i;
            wja3o2vx62.OooOOO0(i);
            wja3o2vx62.OooOOOO(i);
            wja3o2vx62.OooOOOo(i);
            wja3o2vx62.OooOO0o(i);
        }
    }

    @C9210OooO0o0(sticky = true, threadMode = ThreadMode.MAIN)
    private static final void onViewCreated$handleEvents(C7234Wja3o2vx62 wja3o2vx62, EventBusCommand eventBusCommand) {
        Boolean bool;
        C7227OooOoO oooOoO;
        ViewPager2 viewPager2;
        if (wja3o2vx62.permissionManager != null) {
            Context requireContext = wja3o2vx62.requireContext();
            C8255OooO0o0.OooOO0o(requireContext, "requireContext(...)");
            bool = Boolean.valueOf(cWbN6pumKk.OooO00o(requireContext, PermissionManager$PermissionsType.PERMISSION_FOR_DOCUMENTS));
        } else {
            bool = null;
        }
        OooOOOO oooOOOO = wja3o2vx62.binding;
        if (oooOOOO != null && (oooOoO = oooOOOO.HISPj7KHQ7) != null && (viewPager2 = oooOoO.Wja3o2vx62) != null) {
            viewPager2.setVisibility(C8255OooO0o0.OooO0o(bool, Boolean.TRUE) ? 0 : 8);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r0.HISPj7KHQ7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View OooO(int r4) {
        /*
            r3 = this;
            oOOO0O0O.oO000Ooo.OooOOOO r0 = r3.binding
            r1 = 0
            if (r0 == 0) goto L_0x000c
            oOOO0O0O.oO000Ooo.OooOoO r0 = r0.HISPj7KHQ7
            if (r0 == 0) goto L_0x000c
            com.google.android.material.tabs.TabLayout r0 = r0.HISPj7KHQ7
            goto L_0x000d
        L_0x000c:
            r0 = r1
        L_0x000d:
            if (r0 == 0) goto L_0x0015
            r2 = 0
            android.view.View r0 = r0.getChildAt(r2)
            goto L_0x0016
        L_0x0015:
            r0 = r1
        L_0x0016:
            boolean r2 = r0 instanceof android.view.ViewGroup
            if (r2 == 0) goto L_0x001d
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L_0x001e
        L_0x001d:
            r0 = r1
        L_0x001e:
            if (r0 == 0) goto L_0x0024
            android.view.View r1 = r0.getChildAt(r4)
        L_0x0024:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO000o.C7234Wja3o2vx62.OooO(int):android.view.View");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0009, code lost:
        r0 = (r0 = r0.HISPj7KHQ7).Wja3o2vx62;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0oooo00.C7110OooO00o OooO0oo() {
        /*
            r3 = this;
            oOOO0O0O.oO000Ooo.OooOOOO r0 = r3.binding
            r1 = 0
            if (r0 == 0) goto L_0x0012
            oOOO0O0O.oO000Ooo.OooOoO r0 = r0.HISPj7KHQ7
            if (r0 == 0) goto L_0x0012
            androidx.viewpager2.widget.ViewPager2 r0 = r0.Wja3o2vx62
            if (r0 == 0) goto L_0x0012
            androidx.recyclerview.widget.OooO0OO r0 = r0.getAdapter()
            goto L_0x0013
        L_0x0012:
            r0 = r1
        L_0x0013:
            boolean r2 = r0 instanceof oOOO0O0O.o0oooo00.C7110OooO00o
            if (r2 == 0) goto L_0x001a
            r1 = r0
            oOOO0O0O.o0oooo00.OooO00o r1 = (oOOO0O0O.o0oooo00.C7110OooO00o) r1
        L_0x001a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO000o.C7234Wja3o2vx62.OooO0oo():oOOO0O0O.o0oooo00.OooO00o");
    }

    public final void OooOO0O() {
        if (this.binding != null && isAdded()) {
            OooOO0o(this.currentPosition);
        }
    }

    public final void OooOO0o(int i) {
        C7227OooOoO oooOoO;
        ViewPager2 viewPager2;
        long currentTimeMillis = System.currentTimeMillis();
        Long l = this.lastRefreshTime.get(Integer.valueOf(i));
        if (currentTimeMillis - (l != null ? l.longValue() : 0) > this.REFRESH_COOLDOWN) {
            OooOO0O childFragmentManager = getChildFragmentManager();
            OooOOOO oooOOOO = this.binding;
            Integer valueOf = (oooOOOO == null || (oooOoO = oooOOOO.HISPj7KHQ7) == null || (viewPager2 = oooOoO.Wja3o2vx62) == null) ? null : Integer.valueOf(viewPager2.getId());
            childFragmentManager.Oooo00O("android:switcher:" + valueOf + ":" + i);
        }
    }

    public final void OooOOO0(int i) {
        MasterDocsFragment OooO00o;
        boolean z;
        C7110OooO00o OooO0oo = OooO0oo();
        if (OooO0oo != null && (OooO00o = OooO0oo.OooO00o(i)) != null && OooO00o.isAdded() && OooO00o.getActivity() != null) {
            OooO00o.OooOO0o();
            if (OooO00o.getActivity() != null) {
                FragmentActivity requireActivity = OooO00o.requireActivity();
                C8255OooO0o0.OooOO0o(requireActivity, "requireActivity(...)");
                if (DeviceExtKt.BsUTWEAMAI()) {
                    z = Environment.isExternalStorageManager();
                } else {
                    z = (Wja3o2vx62.checkSelfPermission(requireActivity, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) && (Wja3o2vx62.checkSelfPermission(requireActivity, "android.permission.READ_EXTERNAL_STORAGE") == 0);
                }
                OooO00o.OooO0oo(z);
            }
        }
    }

    public final void OooOOOO(int i) {
        C7227OooOoO oooOoO;
        TabLayout tabLayout;
        if (i >= 0) {
            Integer[] numArr = this.statusBarColors;
            if (i < numArr.length) {
                int intValue = numArr[i].intValue();
                eyd3OXAZgV.OyIbF7L6XB(this.statusBarColors[i].intValue());
                OooOOOO oooOOOO = this.binding;
                if (!(oooOOOO == null || (oooOoO = oooOOOO.HISPj7KHQ7) == null || (tabLayout = oooOoO.HISPj7KHQ7) == null)) {
                    tabLayout.setBackgroundColor(intValue);
                }
                FragmentActivity activity = getActivity();
                HomeActivity homeActivity = activity instanceof HomeActivity ? (HomeActivity) activity : null;
                if (homeActivity != null) {
                    homeActivity.Oooo0oO(intValue, i);
                }
                Window window = requireActivity().getWindow();
                window.setStatusBarColor(intValue);
                window.getDecorView().setSystemUiVisibility(OooOO0(intValue) ? window.getDecorView().getSystemUiVisibility() | 8192 : window.getDecorView().getSystemUiVisibility() & -8193);
            }
        }
    }

    public final void OooOOOo(int i) {
        OooOOOO oooOOOO;
        C7227OooOoO oooOoO;
        TabLayout tabLayout;
        if (i >= 0 && i < this.statusBarColors.length && (oooOOOO = this.binding) != null && (oooOoO = oooOOOO.HISPj7KHQ7) != null && (tabLayout = oooOoO.HISPj7KHQ7) != null) {
            tabLayout.setTabTextColors(TabLayout.OooO0OO(Wja3o2vx62.getColor(requireActivity(), i == 0 ? R.color.home_tab_all_color : R.color.white), this.statusBarColors[i == 0 ? i + 1 : i].intValue()));
            tabLayout.setSelectedTabIndicatorColor(this.statusBarColors[i].intValue());
            eyd3OXAZgV.OyIbF7L6XB(this.statusBarColors[i].intValue());
        }
    }

    public final void eyd3OXAZgV() {
        C7227OooOoO oooOoO;
        ViewPager2 viewPager2;
        OooOOOO oooOOOO = this.binding;
        if (oooOOOO != null && (oooOoO = oooOOOO.HISPj7KHQ7) != null && (viewPager2 = oooOoO.Wja3o2vx62) != null) {
            viewPager2.getCurrentItem();
            OooOOO0(this.currentPosition);
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C8255OooO0o0.OooOOO0(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_all_file, viewGroup, false);
        View OooOO0o = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.ll_navigation, inflate);
        if (OooOO0o != null) {
            int i = R.id.tabLayout;
            TabLayout tabLayout = (TabLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tabLayout, OooOO0o);
            if (tabLayout != null) {
                i = R.id.view_pager;
                ViewPager2 viewPager2 = (ViewPager2) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.view_pager, OooOO0o);
                if (viewPager2 != null) {
                    OooOOOO oooOOOO = new OooOOOO((ConstraintLayout) inflate, new C7227OooOoO((ConstraintLayout) OooOO0o, tabLayout, viewPager2));
                    this.binding = oooOOOO;
                    return oooOOOO.HISPj7KHQ7();
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(OooOO0o.getResources().getResourceName(i)));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(R.id.ll_navigation)));
    }

    public final void onDestroyView() {
        C7227OooOoO oooOoO;
        ViewPager2 viewPager2;
        C5587OooO oooO = this.tabLayoutMediator;
        if (oooO != null) {
            oooO.Wja3o2vx62();
        }
        this.tabLayoutMediator = null;
        OooOOOO oooOOOO = this.binding;
        if (!(oooOOOO == null || (oooOoO = oooOOOO.HISPj7KHQ7) == null || (viewPager2 = oooOoO.Wja3o2vx62) == null)) {
            viewPager2.setAdapter((OooO0OO) null);
        }
        this.previousTabView = null;
        this.lastRefreshTime.clear();
        this.binding = null;
        super.onDestroyView();
    }

    public final void onPause() {
        super.onPause();
        this.lastRefreshTime.clear();
    }

    public final void onSaveInstanceState(Bundle bundle) {
        C8255OooO0o0.OooOOO0(bundle, "outState");
        super.onSaveInstanceState(bundle);
        bundle.putInt("currentPosition", this.currentPosition);
    }

    /* JADX WARNING: type inference failed for: r2v3, types: [oOOO0O0O.oO0000oO.cWbN6pumKk, java.lang.Object] */
    public final void onViewCreated(View view, Bundle bundle) {
        OooOOOO oooOOOO;
        C7227OooOoO oooOoO;
        TabLayout tabLayout;
        C7227OooOoO oooOoO2;
        TabLayout tabLayout2;
        C7227OooOoO oooOoO3;
        ViewPager2 viewPager2;
        Bundle bundle2 = bundle;
        C8255OooO0o0.OooOOO0(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        HomeActivity homeActivity = activity instanceof HomeActivity ? (HomeActivity) activity : null;
        if (homeActivity != null) {
            homeActivity.Oooo0O0(this);
        }
        ? obj = new Object();
        this.permissionManager = obj;
        obj.SJowARcXwM(this);
        this.currentPosition = bundle2 != null ? bundle2.getInt("currentPosition", 0) : 0;
        FragmentActivity requireActivity = requireActivity();
        C8255OooO0o0.OooOO0o(requireActivity, "requireActivity(...)");
        eyd3OXAZgV.DxDJysLV5r(requireActivity, new C7098Wja3o2vx62(16));
        FragmentActivity requireActivity2 = requireActivity();
        this.statusBarColors = new Integer[]{Integer.valueOf(Wja3o2vx62.getColor(requireActivity2, R.color.allfragment_color)), Integer.valueOf(Wja3o2vx62.getColor(requireActivity2, R.color.app_color)), Integer.valueOf(Wja3o2vx62.getColor(requireActivity2, R.color.blue_color)), Integer.valueOf(Wja3o2vx62.getColor(requireActivity2, R.color.green_color)), Integer.valueOf(Wja3o2vx62.getColor(requireActivity2, R.color.orange_color)), Integer.valueOf(Wja3o2vx62.getColor(requireActivity2, R.color.gray_color)), Integer.valueOf(Wja3o2vx62.getColor(requireActivity2, R.color.purpule_color))};
        int i = this.currentPosition;
        if (i < 0 || i >= 7) {
            this.currentPosition = 0;
        }
        OooOOOO oooOOOO2 = this.binding;
        if (!(oooOOOO2 == null || (oooOoO3 = oooOOOO2.HISPj7KHQ7) == null || (viewPager2 = oooOoO3.Wja3o2vx62) == null)) {
            FragmentActivity requireActivity3 = requireActivity();
            C8255OooO0o0.OooOO0o(requireActivity3, "requireActivity(...)");
            OooOO0O childFragmentManager = getChildFragmentManager();
            C8255OooO0o0.OooOO0o(childFragmentManager, "getChildFragmentManager(...)");
            viewPager2.setAdapter(new C7110OooO00o(requireActivity3, childFragmentManager, getViewLifecycleOwner().getLifecycle(), viewPager2, oOOO0O0O.oO0oO0.OooOO0O.o00Ooo(Album.ALBUM_NAME_ALL, PdfObject.TEXT_PDFDOCENCODING, "Word", "Excel", "PPT", "Text", "Others")));
            viewPager2.setOffscreenPageLimit(2);
            viewPager2.BsUTWEAMAI(this.currentPosition, false);
            viewPager2.eyd3OXAZgV(new C2697DxDJysLV5r(this, 2));
        }
        OooOOOO oooOOOO3 = this.binding;
        if (!(oooOOOO3 == null || (oooOoO2 = oooOOOO3.HISPj7KHQ7) == null || (tabLayout2 = oooOoO2.HISPj7KHQ7) == null)) {
            ViewPager2 viewPager22 = oooOoO2.Wja3o2vx62;
            C8255OooO0o0.OooOO0(viewPager22);
            C5587OooO oooO = new C5587OooO(tabLayout2, viewPager22, new C4762BsUTWEAMAI(this, 22));
            oooO.HISPj7KHQ7();
            this.tabLayoutMediator = oooO;
            tabLayout2.setTabMode(0);
            tabLayout2.setTabGravity(0);
            tabLayout2.setTabIndicatorFullWidth(true);
            tabLayout2.cWbN6pumKk(new C6299BsUTWEAMAI(this, 1));
        }
        OooOOO0(this.currentPosition);
        OooOOOO(this.currentPosition);
        OooOOOo(this.currentPosition);
        Integer[] numArr = this.statusBarColors;
        int length = numArr.length;
        int i2 = this.currentPosition;
        if (i2 >= 0 && i2 < length && (oooOOOO = this.binding) != null && (oooOoO = oooOOOO.HISPj7KHQ7) != null && (tabLayout = oooOoO.HISPj7KHQ7) != null) {
            tabLayout.setSelectedTabIndicatorColor(numArr[i2].intValue());
            tabLayout.setBackgroundColor(this.statusBarColors[this.currentPosition].intValue());
            eyd3OXAZgV.OyIbF7L6XB(this.statusBarColors[this.currentPosition].intValue());
            View OooO = OooO(this.currentPosition);
            if (OooO != null) {
                OooO.setBackground(Wja3o2vx62.getDrawable(requireActivity(), R.drawable.select_second));
            }
            this.previousTabView = OooO;
        }
    }
}
