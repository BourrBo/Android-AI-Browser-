package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class za4 implements hi0 {
    public final vh0 k;
    public float l = Float.NEGATIVE_INFINITY;
    public int m = -1;

    public za4() {
        vh0 vh0Var = new vh0();
        this.k = vh0Var;
        vh0Var.z0(ci0.Z4, ci0.O1);
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        return this.k;
    }

    public final float c() {
        float f = this.l;
        if (f != Float.NEGATIVE_INFINITY) {
            return f;
        }
        float fAbs = Math.abs(this.k.q0(ci0.o0, 0.0f));
        this.l = fAbs;
        return fAbs;
    }

    public final vc4 d() {
        rh0 rh0VarH0 = this.k.h0(ci0.N1);
        if (rh0VarH0 != null) {
            return new vc4(rh0VarH0);
        }
        return null;
    }

    public final id4 e() {
        th0 th0VarL0 = this.k.l0(ci0.S1);
        if (th0VarL0 instanceof ki0) {
            return new id4((ki0) th0VarL0);
        }
        return null;
    }

    public final String f() {
        th0 th0VarL0 = this.k.l0(ci0.U1);
        if (th0VarL0 instanceof ci0) {
            return ((ci0) th0VarL0).k;
        }
        return null;
    }

    public final ln3 g() {
        vh0 vh0Var = (vh0) this.k.l0(ci0.K4);
        if (vh0Var == null) {
            return null;
        }
        byte[] bArr = ((li0) vh0Var.l0(ci0.O3)).k;
        if (bArr.length >= 12) {
            return new ln3(bArr, (byte) 4);
        }
        return null;
    }

    public final boolean h(int i) {
        int iR0 = this.m;
        if (iR0 == -1) {
            iR0 = this.k.r0(ci0.J1, null, 0);
            this.m = iR0;
        }
        return (iR0 & i) != 0;
    }

    public final void i(int i, boolean z) {
        int iR0 = this.m;
        vh0 vh0Var = this.k;
        if (iR0 == -1) {
            iR0 = vh0Var.r0(ci0.J1, null, 0);
            this.m = iR0;
        }
        int i2 = z ? i | iR0 : (~i) & iR0;
        vh0Var.y0(ci0.J1, i2);
        this.m = i2;
    }

    public za4(vh0 vh0Var) {
        this.k = vh0Var;
    }
}
