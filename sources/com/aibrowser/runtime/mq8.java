package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mq8 {
    public static final ArrayList a(jp2 jp2Var) {
        jp2Var.getClass();
        i63 i63VarZ0 = ((gj3) jp2Var).z0();
        boolean zB = b(i63VarZ0);
        mu3 mu3Var = (mu3) i63VarZ0.o();
        nu3 nu3Var = mu3Var.k;
        ArrayList arrayList = new ArrayList(nu3Var.m);
        int i = nu3Var.m;
        for (int i2 = 0; i2 < i; i2++) {
            i63 i63Var = (i63) mu3Var.get(i2);
            arrayList.add(zB ? i63Var.l() : i63Var.m());
        }
        return arrayList;
    }

    public static final boolean b(i63 i63Var) {
        int iOrdinal = i63Var.Q.d.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        if (iOrdinal != 4) {
                            bv1.p();
                            return false;
                        }
                        i63 i63VarU = i63Var.u();
                        if (i63VarU != null) {
                            return b(i63VarU);
                        }
                        lw.n("no parent for idle node");
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }
}
