package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class eo8 {
    public static final a03 a(a03 a03Var, a03 a03Var2) {
        a03 a03Var3 = (a03) hn5.N(hn5.L(a03Var, lf1.I));
        List listI = a03Var3.I();
        if (listI.isEmpty()) {
            return a03Var3;
        }
        pm8 pm8Var = pm8.u;
        aj6 aj6VarU = pm8Var.u((v0) a03Var3);
        int iJ0 = pm8Var.j0(aj6VarU);
        ArrayList<c03> arrayList = new ArrayList(iJ0);
        for (int i = 0; i < iJ0; i++) {
            arrayList.add((c03) pm8Var.T(aj6VarU, i));
        }
        if (arrayList.size() != listI.size()) {
            StringBuilder sb = new StringBuilder("Error inside type '");
            sb.append(a03Var2);
            sb.append("'. '");
            sb.append(a03Var3);
            int size = arrayList.size();
            int size2 = listI.size();
            sb.append("' params (");
            sb.append(size);
            sb.append(") vs args (");
            sb.append(size2);
            sb.append(") mismatch.");
            throw new IllegalStateException(sb.toString().toString());
        }
        ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
        for (c03 c03Var : arrayList) {
            a03 a03Var4 = (a03) is0.F0(c03Var.getUpperBounds());
            if (a03Var4 == null) {
                lw.l("Error inside type '", a03Var2, "'. Parameter '", c03Var, "' has no upper bounds. There must always be at least the default 'Any?' upper bound");
                return null;
            }
            a03 a03VarA = a(a03Var4, a03Var2);
            f03 f03Var = f03.c;
            arrayList2.add(co8.a(a03VarA));
        }
        vy2 vy2VarJ = a03Var3.J();
        if (vy2VarJ == null) {
            lw.l("Error inside type '", a03Var2, "'. The current type '", a03Var3, "' is not denotable");
            return null;
        }
        v0 v0VarC = ao8.c(vy2VarJ, arrayList2, a03Var3.z(), 4);
        int size3 = arrayList.size();
        ArrayList arrayList3 = new ArrayList(size3);
        for (int i2 = 0; i2 < size3; i2++) {
            arrayList3.add(f03.c);
        }
        return l98.a(v0VarC, ao8.c(vy2VarJ, arrayList3, a03Var3.z(), 4), true);
    }
}
