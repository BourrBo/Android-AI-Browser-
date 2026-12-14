package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j16 extends vm3 {
    public final xq3 b;
    public final c62 c;

    public j16(xq3 xq3Var, c62 c62Var) {
        xq3Var.getClass();
        c62Var.getClass();
        this.b = xq3Var;
        this.c = c62Var;
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Collection c(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        if (hf1Var.a(hf1.h)) {
            c62 c62Var = this.c;
            if (!c62Var.a.c() || !hf1Var.a.contains(ef1.a)) {
                xq3 xq3Var = this.b;
                Collection collectionS = xq3Var.s(c62Var, k82Var);
                ArrayList arrayList = new ArrayList(collectionS.size());
                Iterator it = collectionS.iterator();
                while (it.hasNext()) {
                    cv3 cv3VarG = ((c62) it.next()).a.g();
                    if (((Boolean) k82Var.A(cv3VarG)).booleanValue()) {
                        rb3 rb3Var = null;
                        if (!cv3VarG.l) {
                            rb3 rb3VarN = xq3Var.N(c62Var.a(cv3VarG));
                            if (!((Boolean) c48.a(rb3VarN.p, rb3.r[1])).booleanValue()) {
                                rb3Var = rb3VarN;
                            }
                        }
                        if (rb3Var != null) {
                            arrayList.add(rb3Var);
                        }
                    }
                }
                return arrayList;
            }
        }
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.vm3, com.aibrowser.runtime.um3
    public final Set d() {
        return sq1.k;
    }

    public final String toString() {
        return "subpackages of " + this.c + " from " + this.b;
    }
}
