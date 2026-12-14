package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jr6 extends b46 {
    public int[] f;
    public short[] g;
    public short[] h;
    public int i;

    @Override // com.aibrowser.runtime.b46
    public final void a(ci6 ci6Var, y36 y36Var) throws IOException {
        int i;
        ir6 ir6Var = (ir6) ci6Var.D("vhea");
        if (ir6Var == null) {
            lw.u("Could not get vhea table");
            return;
        }
        this.i = ir6Var.f;
        int iX = ci6Var.x();
        int i2 = this.i;
        this.f = new int[i2];
        this.g = new short[i2];
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = this.i;
            if (i3 >= i) {
                break;
            }
            this.f[i3] = y36Var.J();
            this.g[i3] = y36Var.x();
            i4 += 4;
            i3++;
        }
        if (i4 < this.c) {
            int i5 = iX - i;
            if (i5 >= 0) {
                iX = i5;
            }
            this.h = new short[iX];
            for (int i6 = 0; i6 < iX; i6++) {
                if (i4 < this.c) {
                    this.h[i6] = y36Var.x();
                    i4 += 2;
                }
            }
        }
        this.d = true;
    }
}
