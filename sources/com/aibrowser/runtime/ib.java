package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ib implements xz3 {
    public final dy0 a;
    public final ArrayList b;

    public ib(dy0 dy0Var, ArrayList arrayList) {
        this.a = dy0Var;
        this.b = arrayList;
    }

    @Override // com.aibrowser.runtime.u52
    public final ey0 a() {
        return this.a.a();
    }

    @Override // com.aibrowser.runtime.u52
    public final qi4 b() {
        df3 df3VarF = qp2.F();
        df3VarF.add(this.a.b());
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            df3VarF.add(((u52) it.next()).b());
        }
        return new qi4(lq1.k, qp2.t(df3VarF));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ib)) {
            return false;
        }
        ib ibVar = (ib) obj;
        return this.a.equals(ibVar.a) && this.b.equals(ibVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AlternativesParsing(" + this.b + ')';
    }
}
