package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ke4 implements le4 {
    public final ArrayList a;

    public ke4(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // com.aibrowser.runtime.le4
    public final boolean a(c62 c62Var) {
        c62Var.getClass();
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (qp2.o(((je4) ((ie4) it.next())).o, c62Var)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.aibrowser.runtime.le4
    public final void b(c62 c62Var, ArrayList arrayList) {
        c62Var.getClass();
        for (Object obj : this.a) {
            if (qp2.o(((je4) ((ie4) obj)).o, c62Var)) {
                arrayList.add(obj);
            }
        }
    }

    @Override // com.aibrowser.runtime.le4
    public final Collection s(c62 c62Var, k82 k82Var) {
        c62Var.getClass();
        return hn5.Q(new fz1(new eg6(new os0(this.a, (byte) 0), hb3.r), true, new jx0(c62Var, (byte) 1)));
    }
}
