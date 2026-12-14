package com.aibrowser.runtime;

import android.os.LocaleList;
import android.text.style.LocaleSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zp8 {
    public static LocaleSpan a(qh3 qh3Var) {
        ArrayList arrayList = new ArrayList(js0.p0(qh3Var, 10));
        Iterator it = qh3Var.k.iterator();
        while (it.hasNext()) {
            arrayList.add(((ph3) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }
}
