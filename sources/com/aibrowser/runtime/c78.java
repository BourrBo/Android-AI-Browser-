package com.aibrowser.runtime;

import android.graphics.Matrix;
import android.graphics.Shader;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c78 {
    public static final void a(hs3 hs3Var, pl0 pl0Var, ed0 ed0Var, float f, yp5 yp5Var, d76 d76Var, an1 an1Var) {
        pl0Var.e();
        ArrayList arrayList = hs3Var.h;
        if (arrayList.size() <= 1 || (ed0Var instanceof lw5)) {
            b(hs3Var, pl0Var, ed0Var, f, yp5Var, d76Var, an1Var);
        } else {
            if (!(ed0Var instanceof wp5)) {
                bv1.p();
                return;
            }
            int size = arrayList.size();
            float fMax = 0.0f;
            float f2 = 0.0f;
            for (int i = 0; i < size; i++) {
                bh bhVar = ((ih4) arrayList.get(i)).a;
                f2 += bhVar.f;
                fMax = Math.max(fMax, bhVar.c());
            }
            Shader shaderB = ((wp5) ed0Var).b((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
            Matrix matrix = new Matrix();
            shaderB.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                bh bhVar2 = ((ih4) arrayList.get(i2)).a;
                bhVar2.f(pl0Var, new fd0(shaderB), f, yp5Var, d76Var, an1Var);
                pl0Var.n(0.0f, bhVar2.f);
                matrix.setTranslate(0.0f, -bhVar2.f);
                shaderB.setLocalMatrix(matrix);
            }
        }
        pl0Var.p();
    }

    public static final void b(hs3 hs3Var, pl0 pl0Var, ed0 ed0Var, float f, yp5 yp5Var, d76 d76Var, an1 an1Var) {
        ArrayList arrayList = hs3Var.h;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ih4 ih4Var = (ih4) arrayList.get(i);
            ih4Var.a.f(pl0Var, ed0Var, f, yp5Var, d76Var, an1Var);
            pl0Var.n(0.0f, ih4Var.a.f);
        }
    }

    public static final boolean c(int i, int i2) {
        return i == i2;
    }
}
