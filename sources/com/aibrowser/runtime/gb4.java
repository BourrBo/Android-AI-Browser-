package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gb4 extends eb4 {
    public final rh0 q;
    public final rh0 r;
    public final float s;

    public gb4(vh0 vh0Var) {
        super(vh0Var);
        rh0 rh0VarH0 = G().h0(ci0.h0);
        if (rh0VarH0 != null) {
            this.q = rh0VarH0;
        } else {
            rh0VarH0 = new rh0();
            this.q = rh0VarH0;
        }
        if (rh0VarH0.k.size() == 0) {
            rh0VarH0.f0(new yh0(0.0f));
        }
        rh0 rh0VarH1 = G().h0(ci0.i0);
        if (rh0VarH1 != null) {
            this.r = rh0VarH1;
        } else {
            rh0VarH1 = new rh0();
            this.r = rh0VarH1;
        }
        if (rh0VarH1.k.size() == 0) {
            rh0VarH1.f0(new yh0(1.0f));
        }
        this.s = G().q0(ci0.n3, -1.0f);
    }

    @Override // com.aibrowser.runtime.eb4
    public final float[] f(float[] fArr) {
        float fPow = (float) Math.pow(fArr[0], this.s);
        rh0 rh0Var = this.q;
        int size = rh0Var.k.size();
        rh0 rh0Var2 = this.r;
        int iMin = Math.min(size, rh0Var2.k.size());
        float[] fArr2 = new float[iMin];
        for (int i = 0; i < iMin; i++) {
            float fF0 = ((ei0) rh0Var.g0(i)).f0();
            fArr2[i] = ((((ei0) rh0Var2.g0(i)).f0() - fF0) * fPow) + fF0;
        }
        return d(fArr2);
    }

    @Override // com.aibrowser.runtime.eb4
    public final int h() {
        return 2;
    }

    @Override // com.aibrowser.runtime.eb4
    public final String toString() {
        return "FunctionType2{C0: " + this.q + " C1: " + this.r + " N: " + this.s + "}";
    }
}
