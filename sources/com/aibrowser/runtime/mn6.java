package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/mn6;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/nn6;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class mn6 extends sq3 {
    public final float k;
    public final float l;

    public mn6(float f, float f2) {
        this.k = f;
        this.l = f2;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        nn6 nn6Var = new nn6();
        nn6Var.y = this.k;
        nn6Var.z = this.l;
        return nn6Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        nn6 nn6Var = (nn6) kq3Var;
        nn6Var.y = this.k;
        nn6Var.z = this.l;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mn6)) {
            return false;
        }
        mn6 mn6Var = (mn6) obj;
        return vk1.b(this.k, mn6Var.k) && vk1.b(this.l, mn6Var.l);
    }

    public final int hashCode() {
        return Float.hashCode(this.l) + (Float.hashCode(this.k) * 31);
    }
}
