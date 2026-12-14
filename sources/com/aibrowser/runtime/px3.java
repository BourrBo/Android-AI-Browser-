package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class px3 {
    public tv3 a;
    public boolean b;

    public abstract bw3 a();

    public final tv3 b() {
        tv3 tv3Var = this.a;
        if (tv3Var != null) {
            return tv3Var;
        }
        lw.r("You cannot access the Navigator's state until the Navigator is attached");
        return null;
    }

    public void d(List list, yw3 yw3Var) {
        Iterator it = new fz1(new eg6(new os0(list, (byte) 0), new rm1(this, yw3Var, (byte) 16)), false, new uc5((byte) 28)).iterator();
        while (true) {
            ez1 ez1Var = (ez1) it;
            if (!ez1Var.hasNext()) {
                return;
            }
            b().f((pv3) ez1Var.next());
        }
    }

    public void e(pv3 pv3Var, boolean z) {
        List list = (List) b().e.k.getValue();
        if (!list.contains(pv3Var)) {
            zu3.p("popBackStack was called with ", pv3Var, " which does not exist in back stack ", list);
            return;
        }
        ListIterator listIterator = list.listIterator(list.size());
        pv3 pv3Var2 = null;
        while (f()) {
            pv3Var2 = (pv3) listIterator.previous();
            if (qp2.o(pv3Var2, pv3Var)) {
                break;
            }
        }
        if (pv3Var2 != null) {
            b().d(pv3Var2, z);
        }
    }

    public boolean f() {
        return true;
    }

    public bw3 c(bw3 bw3Var) {
        return bw3Var;
    }
}
