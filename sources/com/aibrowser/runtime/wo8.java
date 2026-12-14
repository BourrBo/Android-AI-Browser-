package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wo8 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final df3 a(o33 o33Var, List list, n23 n23Var, List list2, xj6 xj6Var, boolean z) {
        list.getClass();
        list2.getClass();
        xj6Var.getClass();
        df3 df3VarF = qp2.F();
        if (z) {
            Object objD = o33Var.D();
            if (objD instanceof oy2) {
                if (t25.f(o33Var)) {
                    if (((oy2) objD).o()) {
                        Class<?> declaringClass = hw2.m((gy2) objD).getDeclaringClass();
                        declaringClass.getClass();
                        df3VarF.add(new dn2(o33Var, f35.a.b(declaringClass)));
                    }
                } else if (!(o33Var instanceof m43) || !cn7.c((w25) o33Var)) {
                    StringBuilder sb = new StringBuilder("Only top-level callables are supported for now: ");
                    sb.append(objD);
                    String name = o33Var.getName();
                    sb.append('/');
                    sb.append(name);
                    throw new IllegalArgumentException(sb.toString().toString());
                }
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                df3VarF.add(new a43(o33Var, (r23) it.next(), df3VarF.a(), qz2.l, xj6Var));
            }
            if (n23Var != null) {
                String strB = kx5.d.b();
                strB.getClass();
                r23 r23Var = new r23(0, strB);
                r23Var.c = n23Var;
                df3VarF.add(new a43(o33Var, r23Var, df3VarF.a(), qz2.m, xj6Var));
            }
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            df3VarF.add(new a43(o33Var, (r23) it2.next(), df3VarF.a(), qz2.n, xj6Var));
        }
        return qp2.t(df3VarF);
    }
}
