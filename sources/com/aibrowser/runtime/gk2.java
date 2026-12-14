package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gk2 extends b46 {
    public long[] f;

    @Override // com.aibrowser.runtime.b46
    public final void a(ci6 ci6Var, y36 y36Var) throws IOException {
        ee2 ee2VarB = ci6Var.b();
        if (ee2VarB == null) {
            lw.u("Could not get head table");
            return;
        }
        int iX = ci6Var.x() + 1;
        this.f = new long[iX];
        for (int i = 0; i < iX; i++) {
            short s = ee2VarB.l;
            if (s == 0) {
                this.f[i] = y36Var.J() * 2;
            } else {
                if (s != 1) {
                    lw.u("Error:TTF.loca unknown offset format.");
                    return;
                }
                this.f[i] = y36Var.H();
            }
        }
        this.d = true;
    }
}
