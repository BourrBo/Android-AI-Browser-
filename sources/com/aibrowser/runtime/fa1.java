package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fa1 implements f12 {
    public final /* synthetic */ k15 k;
    public final /* synthetic */ k15 l;
    public final /* synthetic */ k15 m;
    public final /* synthetic */ ga1 n;

    public fa1(k15 k15Var, k15 k15Var2, k15 k15Var3, ga1 ga1Var) {
        this.k = k15Var;
        this.l = k15Var2;
        this.m = k15Var3;
        this.n = ga1Var;
    }

    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        mo2 mo2Var = (mo2) obj;
        boolean z = mo2Var instanceof at4;
        k15 k15Var = this.m;
        k15 k15Var2 = this.l;
        k15 k15Var3 = this.k;
        boolean z2 = true;
        if (z) {
            k15Var3.k++;
        } else if ((mo2Var instanceof bt4) || (mo2Var instanceof zs4)) {
            k15Var3.k--;
        } else if (mo2Var instanceof rg2) {
            k15Var2.k++;
        } else if (mo2Var instanceof sg2) {
            k15Var2.k--;
        } else if (mo2Var instanceof c32) {
            k15Var.k++;
        } else if (mo2Var instanceof d32) {
            k15Var.k--;
        }
        boolean z3 = false;
        boolean z4 = k15Var3.k > 0;
        boolean z5 = k15Var2.k > 0;
        boolean z6 = k15Var.k > 0;
        ga1 ga1Var = this.n;
        if (ga1Var.z != z4) {
            ga1Var.z = z4;
            z3 = true;
        }
        if (ga1Var.A != z5) {
            ga1Var.A = z5;
            z3 = true;
        }
        if (ga1Var.B != z6) {
            ga1Var.B = z6;
        } else {
            z2 = z3;
        }
        if (z2) {
            t60.D(ga1Var);
        }
        return nm6.a;
    }
}
