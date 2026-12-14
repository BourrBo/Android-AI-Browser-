package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/qe4;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/re4;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class qe4 extends sq3 {
    public final float k;
    public final float l;
    public final float m;
    public final float n;

    public qe4(float f, float f2, float f3, float f4) {
        this.k = f;
        this.l = f2;
        this.m = f3;
        this.n = f4;
        boolean z = true;
        boolean z2 = (f >= 0.0f || Float.isNaN(f)) & (f2 >= 0.0f || Float.isNaN(f2)) & (f3 >= 0.0f || Float.isNaN(f3));
        if (f4 < 0.0f && !Float.isNaN(f4)) {
            z = false;
        }
        if (!z2 || !z) {
            pl2.a("Padding must be non-negative");
        }
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        re4 re4Var = new re4();
        re4Var.y = this.k;
        re4Var.z = this.l;
        re4Var.A = this.m;
        re4Var.B = this.n;
        re4Var.C = true;
        return re4Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        re4 re4Var = (re4) kq3Var;
        re4Var.y = this.k;
        re4Var.z = this.l;
        re4Var.A = this.m;
        re4Var.B = this.n;
        re4Var.C = true;
    }

    public final boolean equals(Object obj) {
        qe4 qe4Var = obj instanceof qe4 ? (qe4) obj : null;
        return qe4Var != null && vk1.b(this.k, qe4Var.k) && vk1.b(this.l, qe4Var.l) && vk1.b(this.m, qe4Var.m) && vk1.b(this.n, qe4Var.n);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + l8.b(this.n, l8.b(this.m, l8.b(this.l, Float.hashCode(this.k) * 31, 31), 31), 31);
    }
}
