package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class n16 implements iq5 {
    public final lq5 k;
    public final b0 l;

    public n16(lq5 lq5Var, b0 b0Var) {
        this.k = lq5Var;
        this.l = b0Var;
    }

    @Override // com.aibrowser.runtime.iq5
    public final List e() {
        return this.k.e();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.aibrowser.runtime.e12
    public final Object f0(f12 f12Var, g11 g11Var) {
        m16 m16Var;
        if (g11Var instanceof m16) {
            m16Var = (m16) g11Var;
            int i = m16Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                m16Var.m = i - Integer.MIN_VALUE;
            } else {
                m16Var = new m16(this, g11Var);
            }
        } else {
            m16Var = new m16(this, g11Var);
        }
        Object obj = m16Var.k;
        int i2 = m16Var.m;
        if (i2 == 0) {
            et2.M(obj);
            l16 l16Var = new l16(f12Var, this.l);
            m16Var.m = 1;
            this.k.f0(l16Var, m16Var);
            return e31.k;
        }
        if (i2 != 1) {
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        et2.M(obj);
        bv1.t();
        return null;
    }
}
