package com.aibrowser.runtime;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qg6 {
    public final dx1 a;
    public final zt5 b;
    public final bn0 c;
    public final ed5 d;
    public final boolean e;
    public final Map f;

    public /* synthetic */ qg6(dx1 dx1Var, zt5 zt5Var, bn0 bn0Var, ed5 ed5Var, LinkedHashMap linkedHashMap, int i) {
        this((i & 1) != 0 ? null : dx1Var, (i & 2) != 0 ? null : zt5Var, (i & 4) != 0 ? null : bn0Var, (i & 8) != 0 ? null : ed5Var, (i & 32) == 0, (i & 64) != 0 ? mq1.k : linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qg6)) {
            return false;
        }
        qg6 qg6Var = (qg6) obj;
        return qp2.o(this.a, qg6Var.a) && qp2.o(this.b, qg6Var.b) && qp2.o(this.c, qg6Var.c) && qp2.o(this.d, qg6Var.d) && this.e == qg6Var.e && qp2.o(this.f, qg6Var.f);
    }

    public final int hashCode() {
        dx1 dx1Var = this.a;
        int iHashCode = (dx1Var == null ? 0 : dx1Var.hashCode()) * 31;
        zt5 zt5Var = this.b;
        int iHashCode2 = (iHashCode + (zt5Var == null ? 0 : zt5Var.hashCode())) * 31;
        bn0 bn0Var = this.c;
        int iHashCode3 = (iHashCode2 + (bn0Var == null ? 0 : bn0Var.hashCode())) * 31;
        ed5 ed5Var = this.d;
        return this.f.hashCode() + gt2.f((iHashCode3 + (ed5Var != null ? ed5Var.hashCode() : 0)) * 961, 31, this.e);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.a + ", slide=" + this.b + ", changeSize=" + this.c + ", scale=" + this.d + ", veil=null, hold=" + this.e + ", effectsMap=" + this.f + ")";
    }

    public qg6(dx1 dx1Var, zt5 zt5Var, bn0 bn0Var, ed5 ed5Var, boolean z, Map map) {
        this.a = dx1Var;
        this.b = zt5Var;
        this.c = bn0Var;
        this.d = ed5Var;
        this.e = z;
        this.f = map;
    }
}
