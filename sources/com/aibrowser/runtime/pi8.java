package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pi8 {
    public static List a(int i, th0 th0Var) {
        if (i < 0 || i > 1) {
            lw.n("Only 0 and 1 are allowed as an index into two-element arrays");
            return null;
        }
        if (th0Var instanceof li0) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(((li0) th0Var).f0());
            return arrayList;
        }
        if (!(th0Var instanceof rh0)) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList2 = new ArrayList();
        for (th0 th0Var2 : ((rh0) th0Var).k) {
            if (th0Var2 instanceof li0) {
                arrayList2.add(((li0) th0Var2).f0());
            } else if (th0Var2 instanceof rh0) {
                rh0 rh0Var = (rh0) th0Var2;
                if (rh0Var.k.size() >= i + 1 && (rh0Var.g0(i) instanceof li0)) {
                    arrayList2.add(((li0) rh0Var.g0(i)).f0());
                }
            }
        }
        return arrayList2;
    }
}
