package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class n23 {
    public int a;
    public po8 b;
    public final ArrayList c = new ArrayList(0);
    public n23 d;
    public n23 e;
    public i23 f;
    public final ArrayList g;

    public n23(int i) {
        this.a = i;
        qo3.a.getClass();
        List listA = po3.a();
        ArrayList arrayList = new ArrayList(js0.p0(listA, 10));
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            ((vw2) ((qo3) it.next())).getClass();
            arrayList.add(new ay2());
        }
        this.g = arrayList;
    }

    public final po8 a() {
        po8 po8Var = this.b;
        if (po8Var != null) {
            return po8Var;
        }
        qp2.m0("classifier");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!n23.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        n23 n23Var = (n23) obj;
        return this.a == n23Var.a && a().equals(n23Var.a()) && qp2.o(this.c, n23Var.c) && qp2.o(this.e, n23Var.e) && qp2.o(this.d, n23Var.d) && qp2.o(this.f, n23Var.f) && qp2.o(this.g, n23Var.g);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((a().hashCode() + (this.a * 31)) * 31);
    }
}
