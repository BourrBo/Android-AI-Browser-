package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hs0 extends dx3 {
    public Object g() {
        return lq1.k;
    }

    public List h(Object obj) {
        List list = (List) obj;
        if (list == null) {
            return lq1.k;
        }
        ArrayList arrayList = new ArrayList(js0.p0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Enum) it.next()).toString());
        }
        return arrayList;
    }
}
