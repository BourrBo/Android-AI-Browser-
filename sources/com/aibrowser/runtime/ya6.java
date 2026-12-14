package com.aibrowser.runtime;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ya6 extends ic1 implements z53, ib2, ux0 {
    public rb6 A;
    public boolean B;
    public final u70 C;
    public Map D;

    public ya6(rb6 rb6Var, bg6 bg6Var, jc6 jc6Var, boolean z, x03 x03Var) {
        this.A = rb6Var;
        this.B = z;
        u70 u70Var = new u70(rb6Var.g);
        e1(u70Var);
        this.C = u70Var;
        rb6 rb6Var2 = this.A;
        rb6Var2.getClass();
        boolean z2 = this.B;
        rb6Var2.a.k.setValue(new a96(bg6Var, jc6Var, z2, !z2, x03Var.c == 4));
    }

    @Override // com.aibrowser.runtime.ib2
    public final void d(qz3 qz3Var) {
        this.A.c.setValue(qz3Var);
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        rb6 rb6Var = this.A;
        p53 layoutDirection = cm3Var.getLayoutDirection();
        g42 g42Var = (g42) t60.s(this, ay0.k);
        b96 b96Var = rb6Var.a;
        z86 z86Var = new z86(cm3Var, layoutDirection, g42Var, j);
        b96Var.l.setValue(z86Var);
        a96 a96Var = (a96) b96Var.k.getValue();
        if (a96Var == null) {
            ul2.d("Called layoutWithNewMeasureInputs before updateNonMeasureInputs");
            bv1.t();
            return null;
        }
        pb6 pb6VarD = b96Var.d(a96Var, z86Var);
        long j2 = pb6VarD.c;
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        um4 um4VarF = vl3Var.F(rl3.G(i, i, i2, i2));
        this.A.f.setValue(new vk1(this.B ? cm3Var.S(fo2.i(pb6VarD.b.b(0))) : 0.0f));
        Map linkedHashMap = this.D;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap(2);
        }
        linkedHashMap.put(fb.a, Integer.valueOf(Math.round(pb6VarD.d)));
        linkedHashMap.put(fb.b, Integer.valueOf(Math.round(pb6VarD.e)));
        this.D = linkedHashMap;
        return cm3Var.Z(i, i2, linkedHashMap, new l0(um4VarF, (byte) 7));
    }
}
