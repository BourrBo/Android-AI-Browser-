package com.aibrowser.runtime;

import android.view.View;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/wj3;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/yj3;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class wj3 extends sq3 {
    public final k82 k;
    public final k82 l;
    public final qe0 m;

    public wj3(k82 k82Var, k82 k82Var2, qe0 qe0Var) {
        this.k = k82Var;
        this.l = k82Var2;
        this.m = qe0Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new yj3(this.k, this.l, this.m);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        yj3 yj3Var = (yj3) kq3Var;
        float f = yj3Var.A;
        long j = yj3Var.C;
        float f2 = yj3Var.D;
        boolean z = yj3Var.B;
        float f3 = yj3Var.E;
        boolean z2 = yj3Var.F;
        qe0 qe0Var = yj3Var.G;
        View view = yj3Var.H;
        wc1 wc1Var = yj3Var.I;
        yj3Var.y = this.k;
        yj3Var.A = Float.NaN;
        yj3Var.B = true;
        yj3Var.C = 9205357640488583168L;
        yj3Var.D = Float.NaN;
        yj3Var.E = Float.NaN;
        yj3Var.F = true;
        yj3Var.z = this.l;
        qe0 qe0Var2 = this.m;
        yj3Var.G = qe0Var2;
        View viewA = hf8.a(yj3Var);
        wc1 wc1Var2 = t60.Q(yj3Var).I;
        if (yj3Var.J != null) {
            tm5 tm5Var = zj3.a;
            if (!Float.isNaN(Float.NaN) || !Float.isNaN(f)) {
                int i = (Float.NaN > f ? 1 : (Float.NaN == f ? 0 : -1));
            }
            if (9205357640488583168L != j || !vk1.b(Float.NaN, f2) || !vk1.b(Float.NaN, f3) || true != z || true != z2 || !qe0Var2.equals(qe0Var) || !viewA.equals(view) || !qp2.o(wc1Var2, wc1Var)) {
                yj3Var.f1();
            }
        }
        yj3Var.g1();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return this.m.hashCode() + l8.c(gt2.f(l8.b(Float.NaN, l8.b(Float.NaN, gt2.g(9205357640488583168L, gt2.f(l8.b(Float.NaN, this.k.hashCode() * 961, 31), 31, true), 31), 31), 31), 31, true), 31, this.l);
    }
}
