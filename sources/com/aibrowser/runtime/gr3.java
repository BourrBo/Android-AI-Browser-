package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gr3 extends jv3 {
    public final ir3 d;

    public gr3(ir3 ir3Var) {
        super(uy6.b, ir3Var.a, "monthName");
        this.d = ir3Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof gr3) && this.d.a.equals(((gr3) obj).d.a);
    }

    public final int hashCode() {
        return this.d.a.hashCode();
    }
}
