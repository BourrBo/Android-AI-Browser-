package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class au0 {
    public static final LinkedHashSet a;

    static {
        Set<mt4> set = mt4.o;
        cv3 cv3Var = ey5.a;
        ArrayList arrayList = new ArrayList(js0.p0(set, 10));
        for (mt4 mt4Var : set) {
            mt4Var.getClass();
            arrayList.add(ey5.k.a(mt4Var.k));
        }
        ArrayList<c62> arrayListU0 = is0.U0(is0.U0(is0.U0(arrayList, dy5.f.i()), dy5.h.i()), dy5.j.i());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (c62 c62Var : arrayListU0) {
            c62Var.getClass();
            linkedHashSet.add(new aq0(c62Var.b(), c62Var.a.g()));
        }
        a = linkedHashSet;
    }
}
