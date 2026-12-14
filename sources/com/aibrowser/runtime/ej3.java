package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ej3 implements wc1 {
    public boolean k;
    public long l = 9223372034707292159L;
    public long m = 0;
    public final /* synthetic */ gj3 n;

    public ej3(gj3 gj3Var) {
        this.n = gj3Var;
    }

    @Override // com.aibrowser.runtime.wc1
    public final float a() {
        return this.n.a();
    }

    public final void b(kg2 kg2Var, float f) {
        gj3 gj3Var = this.n;
        ew3 ew3Var = gj3Var.A;
        if (ew3Var == null) {
            ew3Var = new ew3();
            gj3Var.A = ew3Var;
        }
        int iP0 = ix.P0(kg2Var, (kg2[]) ew3Var.b);
        if (iP0 >= 0) {
            float[] fArr = (float[]) ew3Var.c;
            if (fArr[iP0] != f) {
                fArr[iP0] = f;
                ((byte[]) ew3Var.d)[iP0] = 1;
                return;
            } else {
                byte[] bArr = (byte[]) ew3Var.d;
                if (bArr[iP0] == 2) {
                    bArr[iP0] = 0;
                    return;
                }
                return;
            }
        }
        int i = ew3Var.a;
        kg2[] kg2VarArr = (kg2[]) ew3Var.b;
        if (i == kg2VarArr.length) {
            int i2 = i * 2;
            ew3Var.b = (kg2[]) Arrays.copyOf(kg2VarArr, i2);
            ew3Var.c = Arrays.copyOf((float[]) ew3Var.c, i2);
            ew3Var.d = Arrays.copyOf((byte[]) ew3Var.d, i2);
        }
        ((kg2[]) ew3Var.b)[i] = kg2Var;
        ((byte[]) ew3Var.d)[i] = 3;
        ((float[]) ew3Var.c)[i] = f;
        ew3Var.a++;
    }

    @Override // com.aibrowser.runtime.wc1
    public final float e0() {
        return this.n.e0();
    }
}
