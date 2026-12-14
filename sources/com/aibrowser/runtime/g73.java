package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g73 implements s93 {
    public final d83 a;

    public g73(d83 d83Var) {
        this.a = d83Var;
    }

    @Override // com.aibrowser.runtime.s93
    public final int a() {
        return this.a.g().q;
    }

    @Override // com.aibrowser.runtime.s93
    public final int b() {
        return ((v73) is0.N0(this.a.g().n)).a;
    }

    @Override // com.aibrowser.runtime.s93
    public final int c() {
        int i;
        d83 d83Var = this.a;
        int i2 = 0;
        if (d83Var.g().n.isEmpty()) {
            return 0;
        }
        u73 u73VarG = d83Var.g();
        c74 c74Var = u73VarG.r;
        c74 c74Var2 = c74.k;
        int i3 = (int) (c74Var == c74Var2 ? u73VarG.i() & 4294967295L : u73VarG.i() >> 32);
        u73 u73VarG2 = d83Var.g();
        c74 c74Var3 = u73VarG2.r;
        List list = u73VarG2.n;
        boolean z = c74Var3 == c74Var2;
        if (!list.isEmpty()) {
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (i4 < list.size()) {
                v73 v73Var = (v73) list.get(i4);
                int i7 = z ? v73Var.s : v73Var.t;
                if (i7 == -1) {
                    i4++;
                } else {
                    int iMax = 0;
                    while (i4 < list.size()) {
                        v73 v73Var2 = (v73) list.get(i4);
                        if ((z ? v73Var2.s : v73Var2.t) != i7) {
                            break;
                        }
                        iMax = Math.max(iMax, (int) (z ? ((v73) list.get(i4)).q & 4294967295L : ((v73) list.get(i4)).q >> 32));
                        i4++;
                    }
                    i5 += iMax;
                    i6++;
                }
            }
            i2 = (i5 / i6) + u73VarG2.t;
        }
        if (i2 != 0 && (i = i3 / i2) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // com.aibrowser.runtime.s93
    public final boolean d() {
        return !this.a.g().n.isEmpty();
    }

    @Override // com.aibrowser.runtime.s93
    public final int e() {
        return ((ei4) this.a.d.b).g();
    }
}
