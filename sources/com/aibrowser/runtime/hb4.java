package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hb4 extends eb4 {
    public rh0 q;
    public rh0 r;
    public rh0 s;
    public eb4[] t;
    public float[] u;

    @Override // com.aibrowser.runtime.eb4
    public final float[] f(float[] fArr) throws IOException {
        eb4 eb4Var;
        float f = fArr[0];
        rh0 rh0Var = this.m;
        if (rh0Var == null) {
            rh0Var = (rh0) G().l0(ci0.n1);
            this.m = rh0Var;
        }
        uc4 uc4Var = new uc4(rh0Var, 0);
        float fC = eb4.c(f, uc4Var.d(), uc4Var.c());
        if (this.t == null) {
            rh0 rh0Var2 = this.q;
            if (rh0Var2 == null) {
                rh0Var2 = (rh0) G().l0(ci0.b2);
                this.q = rh0Var2;
            }
            this.t = new eb4[rh0Var2.k.size()];
            for (int i = 0; i < rh0Var2.k.size(); i++) {
                this.t[i] = eb4.e(rh0Var2.j0(i));
            }
        }
        eb4[] eb4VarArr = this.t;
        if (eb4VarArr.length != 1) {
            float[] fArrN0 = this.u;
            if (fArrN0 == null) {
                rh0 rh0Var3 = this.s;
                if (rh0Var3 == null) {
                    rh0Var3 = (rh0) G().l0(ci0.c0);
                    this.s = rh0Var3;
                }
                fArrN0 = rh0Var3.n0();
                this.u = fArrN0;
            }
            int length = fArrN0.length;
            float[] fArr2 = new float[length + 2];
            fArr2[0] = uc4Var.d();
            int i2 = length + 1;
            fArr2[i2] = uc4Var.c();
            System.arraycopy(this.u, 0, fArr2, 1, length);
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    eb4Var = null;
                    break;
                }
                if (fC >= fArr2[i3]) {
                    int i4 = i3 + 1;
                    float f2 = fArr2[i4];
                    if (fC < f2 || (i3 == length && fC == f2)) {
                        eb4Var = this.t[i3];
                        rh0 rh0Var4 = this.r;
                        if (rh0Var4 == null) {
                            rh0Var4 = (rh0) G().l0(ci0.v1);
                            this.r = rh0Var4;
                        }
                        fC = eb4.l(fC, fArr2[i3], fArr2[i4], ((ei0) rh0Var4.j0(i3 * 2)).f0(), ((ei0) rh0Var4.j0((i3 * 2) + 1)).f0());
                        break;
                    }
                }
                i3++;
            }
        } else {
            eb4Var = eb4VarArr[0];
            rh0 rh0Var5 = this.r;
            if (rh0Var5 == null) {
                rh0Var5 = (rh0) G().l0(ci0.v1);
                this.r = rh0Var5;
            }
            fC = eb4.l(fC, uc4Var.d(), uc4Var.c(), ((ei0) rh0Var5.j0(0 * 2)).f0(), ((ei0) rh0Var5.j0((0 * 2) + 1)).f0());
        }
        if (eb4Var != null) {
            return d(eb4Var.f(new float[]{fC}));
        }
        lw.u("partition not found in type 3 function");
        return null;
    }

    @Override // com.aibrowser.runtime.eb4
    public final int h() {
        return 3;
    }
}
