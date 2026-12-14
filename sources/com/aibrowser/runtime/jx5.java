package com.aibrowser.runtime;

import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jx5 {
    public static final LinkedHashSet a;
    public static final aq0 b;

    static {
        List<c62> listW = qp2.W(sv2.a, sv2.h, sv2.i, sv2.c, sv2.d, sv2.f);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (c62 c62Var : listW) {
            c62Var.getClass();
            linkedHashSet.add(new aq0(c62Var.b(), c62Var.a.g()));
        }
        a = linkedHashSet;
        c62 c62Var2 = sv2.g;
        c62Var2.getClass();
        b = new aq0(c62Var2.b(), c62Var2.a.g());
    }
}
