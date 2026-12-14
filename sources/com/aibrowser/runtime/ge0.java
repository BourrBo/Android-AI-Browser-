package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ge0 implements vp0 {
    public final ci3 a;
    public final xq3 b;

    public ge0(ci3 ci3Var, yq3 yq3Var) {
        yq3Var.getClass();
        this.a = ci3Var;
        this.b = yq3Var;
    }

    @Override // com.aibrowser.runtime.vp0
    public final boolean a(c62 c62Var, cv3 cv3Var) {
        c62Var.getClass();
        cv3Var.getClass();
        String strB = cv3Var.b();
        strB.getClass();
        return (q06.c0(strB, "Function", false) || q06.c0(strB, "KFunction", false) || q06.c0(strB, "SuspendFunction", false) || q06.c0(strB, "KSuspendFunction", false)) && q92.b.a(c62Var, strB) != null;
    }

    @Override // com.aibrowser.runtime.vp0
    public final Collection b(c62 c62Var) {
        c62Var.getClass();
        return sq1.k;
    }

    @Override // com.aibrowser.runtime.vp0
    public final uq3 c(aq0 aq0Var) {
        c62 c62Var;
        p92 p92VarA;
        aq0Var.getClass();
        if (!aq0Var.c && !aq0Var.g()) {
            String str = aq0Var.b.a.a;
            if (j06.f0(str, "Function", false) && (p92VarA = q92.b.a((c62Var = aq0Var.a), str)) != null) {
                o92 o92Var = p92VarA.a;
                int i = p92VarA.b;
                List list = (List) c48.a(this.b.N(c62Var).o, rb3.r[0]);
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof oe0) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                if (is0.F0(arrayList2) == null) {
                    return new a92(this.a, (oe0) is0.D0(arrayList), o92Var, i);
                }
                zu3.c();
            }
        }
        return null;
    }
}
