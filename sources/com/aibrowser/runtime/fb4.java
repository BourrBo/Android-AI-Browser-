package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fb4 extends eb4 {
    public rh0 q;
    public rh0 r;
    public rh0 s;
    public int[][] t;

    /* JADX WARN: Code duplicated, block: B:15:0x0095  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.eb4
    public final float[] f(float[] fArr) throws IOException {
        uc4 uc4Var;
        uc4 uc4Var2;
        float[] fArrN0 = n().n0();
        float[] fArr2 = null;
        int i = -1;
        float fPow = (float) (Math.pow(2.0d, G().r0(ci0.Y, null, -1)) - 1.0d);
        int length = fArr.length;
        int i2 = i();
        int[] iArr = new int[length];
        int[] iArr2 = new int[length];
        float[] fArr3 = (float[]) fArr.clone();
        int i3 = 0;
        while (i3 < length) {
            rh0 rh0Var = this.m;
            if (rh0Var == null) {
                rh0Var = (rh0) G().l0(ci0.n1);
                this.m = rh0Var;
            }
            if (this.q == null) {
                rh0 rh0Var2 = (rh0) G().l0(ci0.v1);
                this.q = rh0Var2;
                if (rh0Var2 == null) {
                    this.q = new rh0();
                    rh0 rh0VarN = n();
                    int size = rh0VarN.k.size();
                    int i4 = 0;
                    while (i4 < size) {
                        this.q.f0(bi0.n);
                        this.q.f0(bi0.j0(((long) rh0VarN.h0(i4, i)) - 1));
                        i4++;
                        length = length;
                        i = -1;
                    }
                }
            }
            int i5 = length;
            rh0 rh0Var3 = this.q;
            uc4 uc4Var3 = (rh0Var3 == null || rh0Var3.k.size() < (i3 * 2) + 1) ? fArr2 : new uc4(rh0Var3, i3);
            float fC = eb4.c(fArr3[i3], ((ei0) rh0Var.j0(i3 * 2)).f0(), ((ei0) rh0Var.j0((i3 * 2) + 1)).f0());
            fArr3[i3] = fC;
            float fL = eb4.l(fC, ((ei0) rh0Var.j0(i3 * 2)).f0(), ((ei0) rh0Var.j0((i3 * 2) + 1)).f0(), uc4Var3.d(), uc4Var3.c());
            fArr3[i3] = fL;
            float fC2 = eb4.c(fL, 0.0f, fArrN0[i3] - 1.0f);
            fArr3[i3] = fC2;
            iArr[i3] = (int) Math.floor(fC2);
            iArr2[i3] = (int) Math.ceil(fArr3[i3]);
            i3++;
            fArr2 = fArr2;
            length = i5;
            i = -1;
        }
        float[] fArr4 = fArr2;
        s73 s73Var = new s73(this, fArr3, iArr, iArr2);
        float[] fArrE = s73Var.e(new int[s73Var.a], 0);
        for (int i6 = 0; i6 < i2; i6++) {
            rh0 rh0VarK = k();
            rh0 rh0VarK2 = this.r;
            if (rh0VarK2 == null) {
                rh0VarK2 = (rh0) G().l0(ci0.X0);
                this.r = rh0VarK2;
                if (rh0VarK2 == null) {
                    rh0VarK2 = k();
                    this.r = rh0VarK2;
                }
            }
            if (rh0VarK2 == null || rh0VarK2.k.size() < (i6 * 2) + 1) {
                uc4Var = fArr4;
            } else {
                uc4Var2 = new uc4(rh0VarK2, i6);
            }
            if (uc4Var == 0) {
                uc4Var = uc4Var2;
                lw.u("Range missing in function /Decode entry");
                return fArr4;
            }
            uc4Var = uc4Var2;
            float fL2 = eb4.l(fArrE[i6], 0.0f, fPow, uc4Var.d(), uc4Var.c());
            fArrE[i6] = fL2;
            fArrE[i6] = eb4.c(fL2, ((ei0) rh0VarK.j0(i6 * 2)).f0(), ((ei0) rh0VarK.j0((i6 * 2) + 1)).f0());
        }
        return fArrE;
    }

    public final rh0 n() {
        rh0 rh0Var = this.s;
        if (rh0Var != null) {
            return rh0Var;
        }
        rh0 rh0Var2 = (rh0) G().l0(ci0.B4);
        this.s = rh0Var2;
        return rh0Var2;
    }
}
