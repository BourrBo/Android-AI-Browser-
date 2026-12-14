package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z13 implements e23 {
    public int a;
    public String b;
    public String m;
    public n23 n;
    public final ArrayList s;
    public final ArrayList c = new ArrayList(0);
    public final ArrayList d = new ArrayList(1);
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList(0);
    public final ArrayList h = new ArrayList(1);
    public final ArrayList i = new ArrayList(0);
    public final ArrayList j = new ArrayList(0);
    public final ArrayList k = new ArrayList(0);
    public final ArrayList l = new ArrayList(0);
    public final ArrayList o = new ArrayList(0);
    public final ArrayList p = new ArrayList(0);
    public final ArrayList q = new ArrayList(0);
    public final LinkedHashMap r = new LinkedHashMap(0);

    public z13() {
        qo3.a.getClass();
        List listA = po3.a();
        ArrayList arrayList = new ArrayList(js0.p0(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((vw2) ((qo3) it.next())).getClass();
            arrayList.add(new gw2());
        }
        this.s = arrayList;
    }

    @Override // com.aibrowser.runtime.e23
    public final ArrayList a() {
        return this.f;
    }

    @Override // com.aibrowser.runtime.e23
    public final ArrayList b() {
        return this.e;
    }

    @Override // com.aibrowser.runtime.e23
    public final ArrayList c() {
        return this.g;
    }
}
