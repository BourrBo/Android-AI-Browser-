package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rp0 {
    public final ev3 a;
    public final jv4 b;
    public final y30 c;
    public final qw5 d;

    public rp0(ev3 ev3Var, jv4 jv4Var, y30 y30Var, qw5 qw5Var) {
        ev3Var.getClass();
        jv4Var.getClass();
        qw5Var.getClass();
        this.a = ev3Var;
        this.b = jv4Var;
        this.c = y30Var;
        this.d = qw5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rp0)) {
            return false;
        }
        rp0 rp0Var = (rp0) obj;
        return qp2.o(this.a, rp0Var.a) && qp2.o(this.b, rp0Var.b) && this.c.equals(rp0Var.c) && qp2.o(this.d, rp0Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ClassData(nameResolver=" + this.a + ", classProto=" + this.b + ", metadataVersion=" + this.c + ", sourceElement=" + this.d + ')';
    }
}
