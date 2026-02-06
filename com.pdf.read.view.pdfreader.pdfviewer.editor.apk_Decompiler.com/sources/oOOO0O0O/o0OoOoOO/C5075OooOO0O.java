package oOOO0O0O.o0OoOOoO;

import android.content.res.Resources;
import android.icu.text.DisplayContext;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: oOOO0O0O.o0OoOOoO.OooOO0O  reason: case insensitive filesystem */
public abstract class C5075OooOO0O {
    public static final AtomicReference HISPj7KHQ7 = new AtomicReference();

    public static String BsUTWEAMAI(Resources resources, SimpleDateFormat simpleDateFormat) {
        String pattern = simpleDateFormat.toPattern();
        String string = resources.getString(R.string.mtrl_picker_text_input_year_abbr);
        String string2 = resources.getString(R.string.mtrl_picker_text_input_month_abbr);
        String string3 = resources.getString(R.string.mtrl_picker_text_input_day_abbr);
        if (Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage())) {
            pattern = pattern.replaceAll("d+", "d").replaceAll("M+", "M").replaceAll("y+", "y");
        }
        return pattern.replace("d", string3).replace("M", string2).replace("y", string);
    }

    public static SimpleDateFormat DxDJysLV5r() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(((SimpleDateFormat) DateFormat.getDateInstance(3, Locale.getDefault())).toPattern().replaceAll("[^dMy/\\-.]", "").replaceAll("d{1,2}", "dd").replaceAll("M{1,2}", "MM").replaceAll("y{1,4}", "yyyy").replaceAll("\\.$", "").replaceAll("My", "M/y"), Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        simpleDateFormat.setLenient(false);
        return simpleDateFormat;
    }

    public static long HISPj7KHQ7(long j) {
        Calendar cWbN6pumKk = cWbN6pumKk((Calendar) null);
        cWbN6pumKk.setTimeInMillis(j);
        return eyd3OXAZgV(cWbN6pumKk).getTimeInMillis();
    }

    public static Calendar R7N8DF4OVS() {
        C5074OooOO0 oooOO0 = (C5074OooOO0) HISPj7KHQ7.get();
        if (oooOO0 == null) {
            oooOO0 = C5074OooOO0.Wja3o2vx62();
        }
        Calendar HISPj7KHQ72 = oooOO0.HISPj7KHQ7();
        HISPj7KHQ72.set(11, 0);
        HISPj7KHQ72.set(12, 0);
        HISPj7KHQ72.set(13, 0);
        HISPj7KHQ72.set(14, 0);
        HISPj7KHQ72.setTimeZone(TimeZone.getTimeZone("UTC"));
        return HISPj7KHQ72;
    }

    public static android.icu.text.DateFormat Wja3o2vx62(String str, Locale locale) {
        android.icu.text.DateFormat instanceForSkeleton = android.icu.text.DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(android.icu.util.TimeZone.getTimeZone("UTC"));
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        return instanceForSkeleton;
    }

    public static Calendar cWbN6pumKk(Calendar calendar) {
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        if (calendar == null) {
            instance.clear();
        } else {
            instance.setTimeInMillis(calendar.getTimeInMillis());
        }
        return instance;
    }

    public static Calendar eyd3OXAZgV(Calendar calendar) {
        Calendar cWbN6pumKk = cWbN6pumKk(calendar);
        Calendar cWbN6pumKk2 = cWbN6pumKk((Calendar) null);
        cWbN6pumKk2.set(cWbN6pumKk.get(1), cWbN6pumKk.get(2), cWbN6pumKk.get(5));
        return cWbN6pumKk2;
    }
}
