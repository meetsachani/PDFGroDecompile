package oOOO0O0O.oOOOo00;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.OooOooo.C0548OoooOoO;
import oOOO0O0O.OooOooo.C0570ooOO;
import oOOO0O0O.o0O0oOo.C3938Wja3o2vx62;
import oOOO0O0O.oOO0OO0O.Wja3o2vx62;

/* renamed from: oOOO0O0O.oOOOo00.OooO0OO  reason: case insensitive filesystem */
public final class C5667OooO0OO extends C0548OoooOoO {
    private final C5681OooOOo0 itemClickListener;
    private final C3938Wja3o2vx62 picasso;
    private final List<C5668OooO0Oo> requestListItems = new ArrayList(0);

    public C5667OooO0OO(Wja3o2vx62 wja3o2vx62, C3938Wja3o2vx62 wja3o2vx622) {
        this.itemClickListener = wja3o2vx62;
        this.picasso = wja3o2vx622;
        setHasStableIds(true);
    }

    public final long getItemId(int i) {
        return this.requestListItems.get(i).eyd3OXAZgV();
    }

    public final void onBindViewHolder(C0570ooOO oooo, int i) {
        ((C5680OooOOo) oooo).HISPj7KHQ7(this.requestListItems.get(i));
        throw null;
    }

    public final C0570ooOO onCreateViewHolder(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        return new C5680OooOOo(LayoutInflater.from(context).inflate(2131493048, viewGroup, false), this.itemClickListener, this.picasso);
    }
}
