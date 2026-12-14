package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class do8 {
    /* JADX WARN: Code duplicated, block: B:11:0x0014  */
    public static h03 a(a03 a03Var) {
        boolean z;
        v0 v0Var = a03Var instanceof v0 ? (v0) a03Var : null;
        if (v0Var != null) {
            z = v0Var.F();
        }
        if (z) {
            a03Var = eo8.a(a03Var, a03Var);
        }
        pm8 pm8Var = pm8.u;
        aj6 aj6VarU = pm8Var.u((v0) a03Var);
        int iJ0 = pm8Var.j0(aj6VarU);
        ArrayList arrayList = new ArrayList(iJ0);
        for (int i = 0; i < iJ0; i++) {
            arrayList.add((c03) pm8Var.T(aj6VarU, i));
        }
        if (arrayList.size() == a03Var.I().size()) {
            return arrayList.isEmpty() ? h03.c.a(z) : new h03(il3.X(is0.p1(arrayList, a03Var.I())), z);
        }
        throw new IllegalStateException(("Params vs args count mismatch (" + arrayList.size() + " != " + a03Var.I().size() + ") for type '" + a03Var + '\'').toString());
    }
}
