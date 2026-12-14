package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class d23 {
    public int a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList(0);
    public final LinkedHashMap d = new LinkedHashMap(0);
    public final ArrayList e = new ArrayList(0);
    public final ArrayList f;

    public d23(int i) {
        this.a = i;
        qo3.a.getClass();
        List listA = po3.a();
        ArrayList arrayList = new ArrayList(js0.p0(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((vw2) ((qo3) it.next())).getClass();
            arrayList.add(new jw2());
        }
        this.f = arrayList;
    }
}
