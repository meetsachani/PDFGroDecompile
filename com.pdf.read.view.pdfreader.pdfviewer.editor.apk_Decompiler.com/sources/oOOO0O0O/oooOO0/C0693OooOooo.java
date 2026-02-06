package oOOO0O0O.OoooO0;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.appcompat.widget.eyd3OXAZgV;
import oOOO0O0O.Oooo0o0.C0648SJowARcXwM;
import oOOO0O0O.Oooo0o0.C0650cWbN6pumKk;

/* renamed from: oOOO0O0O.OoooO0.OooOooo  reason: case insensitive filesystem */
public final class C0693OooOooo implements C0696Oooo00o, DialogInterface.OnClickListener {
    private ListAdapter mListAdapter;
    private CharSequence mPrompt;
    public final /* synthetic */ eyd3OXAZgV o0000OO;
    public C0648SJowARcXwM o0000OO0;

    public C0693OooOooo(eyd3OXAZgV eyd3oxazgv) {
        this.o0000OO = eyd3oxazgv;
    }

    public final CharSequence DxDJysLV5r() {
        return this.mPrompt;
    }

    public final boolean HISPj7KHQ7() {
        C0648SJowARcXwM sJowARcXwM = this.o0000OO0;
        if (sJowARcXwM != null) {
            return sJowARcXwM.isShowing();
        }
        return false;
    }

    public final void OooO0O0(int i, int i2) {
        if (this.mListAdapter != null) {
            eyd3OXAZgV eyd3oxazgv = this.o0000OO;
            C0650cWbN6pumKk cwbn6pumkk = new C0650cWbN6pumKk(eyd3oxazgv.getPopupContext());
            CharSequence charSequence = this.mPrompt;
            if (charSequence != null) {
                cwbn6pumkk.setTitle(charSequence);
            }
            cwbn6pumkk.BsUTWEAMAI(this.mListAdapter, eyd3oxazgv.getSelectedItemPosition(), this);
            C0648SJowARcXwM create = cwbn6pumkk.create();
            this.o0000OO0 = create;
            AlertController$RecycleListView alertController$RecycleListView = create.o0000OO0.Wja3o2vx62;
            alertController$RecycleListView.setTextDirection(i);
            alertController$RecycleListView.setTextAlignment(i2);
            this.o0000OO0.show();
        }
    }

    public final int OooO0OO() {
        return 0;
    }

    public final void OooO0o(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    public final void OooO0o0(ListAdapter listAdapter) {
        this.mListAdapter = listAdapter;
    }

    public final void OyIbF7L6XB(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    public final Drawable R7N8DF4OVS() {
        return null;
    }

    public final void SJowARcXwM(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    public final int Wja3o2vx62() {
        return 0;
    }

    public final void cWbN6pumKk(CharSequence charSequence) {
        this.mPrompt = charSequence;
    }

    public final void dismiss() {
        C0648SJowARcXwM sJowARcXwM = this.o0000OO0;
        if (sJowARcXwM != null) {
            sJowARcXwM.dismiss();
            this.o0000OO0 = null;
        }
    }

    public final void eyd3OXAZgV(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    public final void onClick(DialogInterface dialogInterface, int i) {
        eyd3OXAZgV eyd3oxazgv = this.o0000OO;
        eyd3oxazgv.setSelection(i);
        if (eyd3oxazgv.getOnItemClickListener() != null) {
            eyd3oxazgv.performItemClick((View) null, i, this.mListAdapter.getItemId(i));
        }
        dismiss();
    }
}
