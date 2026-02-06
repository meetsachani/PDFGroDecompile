package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.OooOooo.C0541OoooO0;

public class DropDownPreference extends ListPreference {
    private final ArrayAdapter mAdapter;
    private final Context mContext;
    private final AdapterView.OnItemSelectedListener mItemSelectedListener = new C0541OoooO0(this, 2);
    private Spinner mSpinner;

    public DropDownPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.dropdownPreferenceStyle);
        this.mContext = context;
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, 17367049);
        this.mAdapter = arrayAdapter;
        arrayAdapter.clear();
        if (OooO0oo() != null) {
            for (CharSequence charSequence : OooO0oo()) {
                this.mAdapter.add(charSequence.toString());
            }
        }
    }

    public final void OooO0O0() {
        this.mSpinner.performClick();
    }

    public final void OyIbF7L6XB() {
        ArrayAdapter arrayAdapter = this.mAdapter;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }
}
