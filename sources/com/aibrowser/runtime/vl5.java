package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/vl5;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/xl5;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class vl5 extends sq3 {
    public final bm5 k;
    public final long l;
    public final al5 m;

    public vl5(bm5 bm5Var, long j, al5 al5Var) {
        this.k = bm5Var;
        this.l = j;
        this.m = al5Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        xl5 xl5Var = new xl5();
        xl5Var.A = this.k;
        xl5Var.B = this.l;
        xl5Var.C = this.m;
        tc0 tc0Var = new tc0(xl5Var, (byte) 3);
        to4 to4Var = z26.a;
        f36 f36Var = new f36(null, null, tc0Var);
        xl5Var.e1(f36Var);
        xl5Var.D = f36Var;
        bm5 bm5Var = xl5Var.A;
        xl5Var.E = new yl5(new wl5(xl5Var, (byte) 2), new wl5(xl5Var, (byte) 3), bm5Var);
        xl5Var.F = new zl5(new wl5(xl5Var, (byte) 0), bm5Var, new wl5(xl5Var, (byte) 1));
        return xl5Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        xl5 xl5Var = (xl5) kq3Var;
        bm5 bm5Var = xl5Var.A;
        bm5 bm5Var2 = this.k;
        boolean zEquals = bm5Var2.equals(bm5Var);
        xl5Var.A = bm5Var2;
        xl5Var.B = this.l;
        xl5Var.C = this.m;
        if (!zEquals) {
            xl5Var.E = new yl5(new wl5(xl5Var, (byte) 2), new wl5(xl5Var, (byte) 3), bm5Var2);
            xl5Var.F = new zl5(new wl5(xl5Var, (byte) 0), bm5Var2, new wl5(xl5Var, (byte) 1));
        }
        xl5Var.D.g1();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vl5)) {
            return false;
        }
        vl5 vl5Var = (vl5) obj;
        return this.k.equals(vl5Var.k) && this.l == vl5Var.l && this.m == vl5Var.m;
    }

    public final int hashCode() {
        return this.m.hashCode() + ((this.k.hashCode() + (Long.hashCode(this.l) * 31)) * 31);
    }
}
