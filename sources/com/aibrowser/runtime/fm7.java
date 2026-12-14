package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fm7 {
    public static final kg1 a = new kg1();

    public static final Object a(na2 na2Var, pa2 pa2Var) {
        na2Var.getClass();
        if (na2Var.l(pa2Var)) {
            return na2Var.k(pa2Var);
        }
        return null;
    }

    public static final Object b(na2 na2Var, pa2 pa2Var, int i) {
        na2Var.getClass();
        na2Var.o(pa2Var);
        fy1 fy1Var = na2Var.k;
        oa2 oa2Var = pa2Var.d;
        fy1Var.getClass();
        iu5 iu5Var = fy1Var.a;
        if (!oa2Var.m) {
            lw.n("getRepeatedField() can only be called on repeated fields.");
            return null;
        }
        Object obj = iu5Var.get(oa2Var);
        if (i < (obj == null ? 0 : ((List) obj).size())) {
            na2Var.o(pa2Var);
            if (oa2Var.m) {
                Object obj2 = iu5Var.get(oa2Var);
                if (obj2 != null) {
                    return pa2Var.a(((List) obj2).get(i));
                }
                throw new IndexOutOfBoundsException();
            }
            lw.n("getRepeatedField() can only be called on repeated fields.");
        }
        return null;
    }
}
