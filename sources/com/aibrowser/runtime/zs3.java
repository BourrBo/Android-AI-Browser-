package com.aibrowser.runtime;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zs3 implements gy2, d03, aj6 {
    public final gy2 k;
    public final String l;
    public final List m;
    public final List n;

    public zs3(gy2 gy2Var, String str, k82 k82Var, k82 k82Var2) {
        gy2Var.getClass();
        str.getClass();
        this.k = gy2Var;
        this.l = str;
        this.m = (List) k82Var.A(this);
        this.n = (List) k82Var2.A(this);
    }

    @Override // com.aibrowser.runtime.gy2
    public final boolean B() {
        return this.k.B();
    }

    @Override // com.aibrowser.runtime.gy2
    public final String C() {
        return j06.F0(this.l);
    }

    @Override // com.aibrowser.runtime.gy2
    public final boolean L(Object obj) {
        return this.k.L(obj);
    }

    @Override // com.aibrowser.runtime.gy2
    public final Collection N() {
        return this.k.N();
    }

    @Override // com.aibrowser.runtime.gy2
    public final List d() {
        return this.n;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zs3) {
            return qp2.o(this.k, ((zs3) obj).k);
        }
        return false;
    }

    @Override // com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        return this.k.getAnnotations();
    }

    @Override // com.aibrowser.runtime.gy2
    public final List getTypeParameters() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.gy2
    public final int hashCode() {
        return this.k.hashCode();
    }

    @Override // com.aibrowser.runtime.gy2
    public final boolean o() {
        return this.k.o();
    }

    @Override // com.aibrowser.runtime.gy2
    public final String q() {
        return this.l;
    }

    public final String toString() {
        return "MutableCollectionKClass(" + this.k + ')';
    }

    @Override // com.aibrowser.runtime.gy2
    public final Collection v() {
        return this.k.v();
    }
}
