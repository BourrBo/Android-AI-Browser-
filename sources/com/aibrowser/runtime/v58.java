package com.aibrowser.runtime;

import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import android.view.textclassifier.TextClassification;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v58 {
    public static fc a() {
        dc dcVar = jn4.a;
        if (Build.VERSION.SDK_INT >= 37) {
            return new fc();
        }
        return null;
    }

    public static boolean b(TextClassification textClassification) {
        if (textClassification.getIcon() == null && TextUtils.isEmpty(textClassification.getLabel())) {
            return false;
        }
        return (textClassification.getIntent() == null && textClassification.getOnClickListener() == null) ? false : true;
    }

    public static LocaleList c(qh3 qh3Var) {
        ArrayList arrayList = new ArrayList(js0.p0(qh3Var, 10));
        Iterator it = qh3Var.k.iterator();
        while (it.hasNext()) {
            arrayList.add(((ph3) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }
}
