package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rr5 implements xz3 {
    public final c20 a;
    public final Set b;

    public rr5(c20 c20Var) {
        this.a = c20Var;
        df3 df3VarF = qp2.F();
        rj8.a(df3VarF, c20Var);
        df3 df3VarT = qp2.t(df3VarF);
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = df3VarT.listIterator(0);
        while (true) {
            ef2 ef2Var = (ef2) listIterator;
            if (!ef2Var.hasNext()) {
                break;
            }
            g34 g34VarD = ((cy1) ef2Var.next()).c().d();
            if (g34VarD != null) {
                arrayList.add(g34VarD);
            }
        }
        Set setN1 = is0.n1(arrayList);
        this.b = setN1;
        if (setN1.isEmpty()) {
            lw.n("Signed format must contain at least one field with a sign");
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.u52
    public final ey0 a() {
        this.a.a.a();
        return new ey0();
    }

    @Override // com.aibrowser.runtime.u52
    public final qi4 b() {
        return xk7.a(qp2.W(new qi4(qp2.V(new mr5(new aq4(this, (byte) 16), "sign for " + this.b)), lq1.k), this.a.a.b()));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rr5) {
            return this.a.equals(((rr5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SignedFormatStructure(" + this.a + ')';
    }
}
