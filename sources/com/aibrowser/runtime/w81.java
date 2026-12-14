package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w81 extends jv3 {
    public final y81 d;

    public w81(y81 y81Var) {
        super(s71.b, y81Var.a, "dayOfWeekName");
        this.d = y81Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof w81) && this.d.a.equals(((w81) obj).d.a);
    }

    public final int hashCode() {
        return this.d.a.hashCode();
    }
}
