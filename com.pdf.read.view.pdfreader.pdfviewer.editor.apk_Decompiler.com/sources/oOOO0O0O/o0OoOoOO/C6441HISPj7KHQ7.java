package oOOO0O0O.o0oOoooo;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bumptech.glide.Priority;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.grow.pdfpro.photopick.internal.entity.Item;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import it.sephiroth.android.library.imagezoom.ImageViewTouch;
import it.sephiroth.android.library.imagezoom.ImageViewTouchBase$DisplayType;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3599OooO0OO;
import oOOO0O0O.o0O00o0o.C3729OooO0oo;
import oOOO0O0O.o0O0O0oO.C3763HISPj7KHQ7;
import oOOO0O0O.o0O0O0oO.C3764R7N8DF4OVS;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0oOooo0.C6435eyd3OXAZgV;
import oOOO0O0O.o0oo00O.C6451eyd3OXAZgV;
import oOOO0O0O.o0oo00OO.C6456HISPj7KHQ7;
import oOOO0O0O.o0oooo0O.C7136eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oOoooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6441HISPj7KHQ7 extends C7136eyd3OXAZgV {
    @NotNull
    private static final String ARGS_ITEM = "args_item";
    /* access modifiers changed from: private */
    @Nullable
    public C6456HISPj7KHQ7 mListener;

    public final void onAttach(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        super.onAttach(context);
        if (context instanceof C6456HISPj7KHQ7) {
            this.mListener = (C6456HISPj7KHQ7) context;
            return;
        }
        throw new RuntimeException(context + " must implement OnFragmentInteractionListener");
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C8255OooO0o0.OooOOO0(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_preview_item, viewGroup, false);
    }

    public final void onDetach() {
        super.onDetach();
        this.mListener = null;
    }

    /* JADX WARNING: type inference failed for: r3v2, types: [oOOO0O0O.o0O00o0o.R7N8DF4OVS, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v3, types: [oOOO0O0O.o0O00o0o.R7N8DF4OVS, java.lang.Object] */
    public final void onViewCreated(View view, Bundle bundle) {
        C8255OooO0o0.OooOOO0(view, "view");
        super.onViewCreated(view, bundle);
        Item item = (Item) requireArguments().getParcelable(ARGS_ITEM);
        if (item != null) {
            View findViewById = view.findViewById(R.id.video_play_button);
            if (item.isVideo()) {
                findViewById.setVisibility(0);
                HISPj7KHQ7.eyd3OXAZgV(findViewById, new C2516DxDJysLV5r(13, item, this));
            } else {
                findViewById.setVisibility(8);
            }
            View findViewById2 = view.findViewById(R.id.image_view);
            C8255OooO0o0.OooOO0O(findViewById2, "null cannot be cast to non-null type it.sephiroth.android.library.imagezoom.ImageViewTouch");
            ImageViewTouch imageViewTouch = (ImageViewTouch) findViewById2;
            imageViewTouch.setDisplayType(ImageViewTouchBase$DisplayType.FIT_TO_SCREEN);
            imageViewTouch.setSingleTapListener(new SJowARcXwM(this, 26));
            Point HISPj7KHQ7 = C6451eyd3OXAZgV.HISPj7KHQ7(item.getContentUri(), getActivity());
            if (item.isGif()) {
                C4456OooO0O0 oooO0O0 = C6435eyd3OXAZgV.INSTANCE.DxDJysLV5r;
                Context requireContext = requireContext();
                C8255OooO0o0.OooOO0o(requireContext, "requireContext(...)");
                int i = HISPj7KHQ7.x;
                int i2 = HISPj7KHQ7.y;
                Uri contentUri = item.getContentUri();
                C8255OooO0o0.OooOO0o(contentUri, "getContentUri(...)");
                oooO0O0.getClass();
                C3599OooO0OO Ooooo0o = com.bumptech.glide.HISPj7KHQ7.OooO0OO(requireContext).DxDJysLV5r().Ooooo0o(contentUri);
                C3764R7N8DF4OVS r7n8df4ovs = (C3764R7N8DF4OVS) ((C3764R7N8DF4OVS) new C3763HISPj7KHQ7().OooOoo(i, i2)).Oooo00o(Priority.HIGH);
                r7n8df4ovs.getClass();
                Ooooo0o.HISPj7KHQ7(r7n8df4ovs.Oooo0O0(C3729OooO0oo.HISPj7KHQ7, new Object(), true)).OoooOoo(imageViewTouch);
                return;
            }
            C4456OooO0O0 oooO0O02 = C6435eyd3OXAZgV.INSTANCE.DxDJysLV5r;
            Context requireContext2 = requireContext();
            C8255OooO0o0.OooOO0o(requireContext2, "requireContext(...)");
            int i3 = HISPj7KHQ7.x;
            int i4 = HISPj7KHQ7.y;
            Uri contentUri2 = item.getContentUri();
            C8255OooO0o0.OooOO0o(contentUri2, "getContentUri(...)");
            oooO0O02.getClass();
            C3599OooO0OO Ooooo0o2 = com.bumptech.glide.HISPj7KHQ7.OooO0OO(requireContext2).Wja3o2vx62(Drawable.class).Ooooo0o(contentUri2);
            C3764R7N8DF4OVS r7n8df4ovs2 = (C3764R7N8DF4OVS) ((C3764R7N8DF4OVS) new C3763HISPj7KHQ7().OooOoo(i3, i4)).Oooo00o(Priority.HIGH);
            r7n8df4ovs2.getClass();
            Ooooo0o2.HISPj7KHQ7(r7n8df4ovs2.Oooo0O0(C3729OooO0oo.HISPj7KHQ7, new Object(), true)).OoooOoo(imageViewTouch);
        }
    }
}
