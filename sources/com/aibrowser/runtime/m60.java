package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/m60;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/l60;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class m60 extends sq3 {
    public final float k;
    public final lw5 l;
    public final bq5 m;

    public m60(float f, lw5 lw5Var, bq5 bq5Var) {
        this.k = f;
        this.l = lw5Var;
        this.m = bq5Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new l60(this.k, this.l, this.m);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        l60 l60Var = (l60) kq3Var;
        float f = l60Var.B;
        wi0 wi0Var = l60Var.E;
        float f2 = this.k;
        if (!vk1.b(f, f2)) {
            l60Var.B = f2;
            wi0Var.e1();
        }
        lw5 lw5Var = l60Var.C;
        lw5 lw5Var2 = this.l;
        if (!qp2.o(lw5Var, lw5Var2)) {
            l60Var.C = lw5Var2;
            wi0Var.e1();
        }
        bq5 bq5Var = l60Var.D;
        bq5 bq5Var2 = this.m;
        if (qp2.o(bq5Var, bq5Var2)) {
            return;
        }
        l60Var.D = bq5Var2;
        wi0Var.e1();
        hw2.q(l60Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m60)) {
            return false;
        }
        m60 m60Var = (m60) obj;
        return vk1.b(this.k, m60Var.k) && this.l.equals(m60Var.l) && qp2.o(this.m, m60Var.m);
    }

    public final int hashCode() {
        return this.m.hashCode() + ((this.l.hashCode() + (Float.hashCode(this.k) * 31)) * 31);
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + vk1.c(this.k) + ", brush=" + this.l + ", shape=" + this.m + ")";
    }
}
