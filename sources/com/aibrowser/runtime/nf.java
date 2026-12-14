package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class nf {
    public final Context a;
    public final wc1 b;
    public final long c;
    public final ue4 d;

    public nf(Context context, wc1 wc1Var, long j, ue4 ue4Var) {
        this.a = context;
        this.b = wc1Var;
        this.c = j;
        this.d = ue4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!nf.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        nf nfVar = (nf) obj;
        if (!qp2.o(this.a, nfVar.a) || !qp2.o(this.b, nfVar.b)) {
            return false;
        }
        long j = nfVar.c;
        int i = ps0.h;
        return pl6.a(this.c, j) && this.d.equals(nfVar.d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        int i = ps0.h;
        return this.d.hashCode() + gt2.g(this.c, iHashCode, 31);
    }
}
