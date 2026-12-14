package com.aibrowser.runtime;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jo2 implements zi6 {
    public final Set k;
    public final o36 l;

    public jo2(Set set) {
        ui6.l.getClass();
        ui6 ui6Var = ui6.m;
        ui6Var.getClass();
        yo8.d(xu1.a(su1.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"), ui6Var, this, lq1.k, false);
        this.l = new o36(new ke0(this));
        this.k = set;
    }

    @Override // com.aibrowser.runtime.zi6
    public final pq0 A() {
        return null;
    }

    @Override // com.aibrowser.runtime.zi6
    public final boolean F() {
        return false;
    }

    @Override // com.aibrowser.runtime.zi6
    public final Collection d() {
        return (List) this.l.getValue();
    }

    @Override // com.aibrowser.runtime.zi6
    public final y23 f() {
        throw null;
    }

    @Override // com.aibrowser.runtime.zi6
    public final List g() {
        return lq1.k;
    }

    public final String toString() {
        return "IntegerLiteralType".concat("[" + is0.L0(this.k, ",", null, null, lf1.u, 30) + ']');
    }
}
