package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class be4 extends n94 {
    public static final String m = "UserProperties";

    public be4() {
        n(m);
    }

    public void p(ce4 ce4Var) {
        ((rh0) G().l0(ci0.K3)).k.add(ce4Var.G());
        k();
    }

    public List<ce4> q() {
        rh0 rh0Var = (rh0) G().l0(ci0.K3);
        ArrayList arrayList = new ArrayList(rh0Var.k.size());
        for (int i = 0; i < rh0Var.k.size(); i++) {
            arrayList.add(new ce4((vh0) rh0Var.j0(i), this));
        }
        return arrayList;
    }

    public void r(ce4 ce4Var) {
        if (ce4Var == null) {
            return;
        }
        ((rh0) G().l0(ci0.K3)).l0(ce4Var.G());
        k();
    }

    public void s(List<ce4> list) {
        rh0 rh0Var = new rh0();
        Iterator<ce4> it = list.iterator();
        while (it.hasNext()) {
            rh0Var.k.add(it.next().G());
        }
        G().z0(ci0.K3, rh0Var);
    }

    @Override // com.aibrowser.runtime.n94
    public String toString() {
        return super.toString() + ", userProperties=" + q();
    }

    public be4(vh0 vh0Var) {
        super(vh0Var);
    }

    public void u(ce4 ce4Var) {
    }
}
