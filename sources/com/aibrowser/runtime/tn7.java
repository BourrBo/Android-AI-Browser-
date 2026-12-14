package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class tn7 {
    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    public static final float a(tm4 tm4Var, boolean z, kg2[] kg2VarArr, float f) {
        float f2 = Float.NaN;
        for (kg2 kg2Var : kg2VarArr) {
            float fB = tm4Var.b(kg2Var);
            if (Float.isNaN(f2)) {
                f2 = fB;
            } else if (z == (fB > f2)) {
                f2 = fB;
            }
        }
        return Float.isNaN(f2) ? f : f2;
    }

    public static final lq3 b(ux3 ux3Var, xx3 xx3Var) {
        return new yx3(ux3Var, xx3Var);
    }
}
