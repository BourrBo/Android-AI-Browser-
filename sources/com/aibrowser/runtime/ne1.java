package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ne1 extends je1 implements ez2 {
    public static final /* synthetic */ yz2[] t = {new xu4(ne1.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;", 0)};
    public final a35 r = en7.a(null, new me1(this, 0));
    public final b73 s = hw2.t(fc3.k, new me1(this, 1));

    @Override // com.aibrowser.runtime.r25
    public final r25 M(yy2 yy2Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        throw new IllegalStateException("Property accessors can only be copied by copying the corresponding property");
    }

    @Override // com.aibrowser.runtime.ud1
    public final cf1 V() {
        yz2 yz2Var = t[0];
        Object objA = this.r.a();
        objA.getClass();
        return new cf1(tf1.e((zu4) objA).x(), ke0.n, false);
    }

    @Override // com.aibrowser.runtime.ud1
    public final ck0 W() {
        yz2 yz2Var = t[0];
        Object objA = this.r.a();
        objA.getClass();
        return (zu4) objA;
    }

    @Override // com.aibrowser.runtime.je1
    public final qu4 X() {
        yz2 yz2Var = t[0];
        Object objA = this.r.a();
        objA.getClass();
        return (zu4) objA;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ne1) && qp2.o(Y(), ((ne1) obj).Y());
    }

    @Override // com.aibrowser.runtime.ey2
    public final String getName() {
        return l8.j(new StringBuilder("<set-"), Y().s, '>');
    }

    public final int hashCode() {
        return Y().hashCode();
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 s() {
        return (jk0) this.s.getValue();
    }

    public final String toString() {
        return "setter of " + Y();
    }
}
