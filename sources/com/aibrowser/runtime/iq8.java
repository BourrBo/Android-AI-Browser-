package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class iq8 {
    public static final ky5 a(uq3 uq3Var, uq3 uq3Var2) {
        uq3Var.getClass();
        uq3Var2.getClass();
        uq3Var.l0().size();
        uq3Var2.l0().size();
        List listL0 = uq3Var.l0();
        listL0.getClass();
        ArrayList arrayList = new ArrayList(js0.p0(listL0, 10));
        Iterator it = listL0.iterator();
        while (it.hasNext()) {
            arrayList.add(((tj6) it.next()).m());
        }
        List listL1 = uq3Var2.l0();
        listL1.getClass();
        ArrayList arrayList2 = new ArrayList(js0.p0(listL1, 10));
        Iterator it2 = listL1.iterator();
        while (it2.hasNext()) {
            zr5 zr5VarZ = ((tj6) it2.next()).Z();
            zr5VarZ.getClass();
            arrayList2.add(new jy5(zr5VarZ));
        }
        return new ky5(il3.X(is0.p1(arrayList, arrayList2)), (byte) 1);
    }
}
