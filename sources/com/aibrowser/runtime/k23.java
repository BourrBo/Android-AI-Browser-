package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k23 implements e23 {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList(0);
    public final ArrayList d;

    public k23() {
        qo3.a.getClass();
        List listA = po3.a();
        ArrayList arrayList = new ArrayList(js0.p0(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((vw2) ((qo3) it.next())).getClass();
            arrayList.add(new zw2());
        }
        this.d = arrayList;
    }

    @Override // com.aibrowser.runtime.e23
    public final ArrayList a() {
        return this.b;
    }

    @Override // com.aibrowser.runtime.e23
    public final ArrayList b() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.e23
    public final ArrayList c() {
        return this.c;
    }
}
