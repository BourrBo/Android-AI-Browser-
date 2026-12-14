package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/kc3;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/lc3;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class kc3 extends sq3 {
    public final og k;
    public final uc3 l;
    public final y96 m;

    public kc3(og ogVar, uc3 uc3Var, y96 y96Var) {
        this.k = ogVar;
        this.l = uc3Var;
        this.m = y96Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new lc3(this.k, this.l, this.m);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) throws Throwable {
        lc3 lc3Var = (lc3) kq3Var;
        if (lc3Var.x) {
            lc3Var.y.f();
            lc3Var.y.k(lc3Var);
        }
        og ogVar = this.k;
        lc3Var.y = ogVar;
        if (lc3Var.x) {
            if (ogVar.a != null) {
                ul2.c("Expected textInputModifierNode to be null");
            }
            ogVar.a = lc3Var;
        }
        lc3Var.z = this.l;
        lc3Var.A = this.m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof kc3) {
            kc3 kc3Var = (kc3) obj;
            return qp2.o(this.k, kc3Var.k) && this.l == kc3Var.l && this.m == kc3Var.m;
        }
        return false;
    }

    public final int hashCode() {
        return this.m.hashCode() + ((this.l.hashCode() + (this.k.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.k + ", legacyTextFieldState=" + this.l + ", textFieldSelectionManager=" + this.m + ")";
    }
}
