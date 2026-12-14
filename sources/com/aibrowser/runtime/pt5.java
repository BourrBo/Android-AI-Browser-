package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/pt5;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/rt5;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class pt5 extends sq3 {
    public final float k;
    public final float l;
    public final float m;
    public final float n;
    public final boolean o;

    public pt5(float f, float f2, float f3, float f4, int i) {
        this((i & 1) != 0 ? Float.NaN : f, (i & 2) != 0 ? Float.NaN : f2, (i & 4) != 0 ? Float.NaN : f3, (i & 8) != 0 ? Float.NaN : f4, true);
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        rt5 rt5Var = new rt5();
        rt5Var.y = this.k;
        rt5Var.z = this.l;
        rt5Var.A = this.m;
        rt5Var.B = this.n;
        rt5Var.C = this.o;
        return rt5Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        rt5 rt5Var = (rt5) kq3Var;
        rt5Var.y = this.k;
        rt5Var.z = this.l;
        rt5Var.A = this.m;
        rt5Var.B = this.n;
        rt5Var.C = this.o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pt5)) {
            return false;
        }
        pt5 pt5Var = (pt5) obj;
        return vk1.b(this.k, pt5Var.k) && vk1.b(this.l, pt5Var.l) && vk1.b(this.m, pt5Var.m) && vk1.b(this.n, pt5Var.n) && this.o == pt5Var.o;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.o) + l8.b(this.n, l8.b(this.m, l8.b(this.l, Float.hashCode(this.k) * 31, 31), 31), 31);
    }

    public pt5(float f, float f2, float f3, float f4, boolean z) {
        this.k = f;
        this.l = f2;
        this.m = f3;
        this.n = f4;
        this.o = z;
    }
}
