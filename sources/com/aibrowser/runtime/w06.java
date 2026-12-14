package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/w06;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/x06;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class w06 extends sq3 {
    public final zk1 k;

    public w06(zk1 zk1Var) {
        this.k = zk1Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new x06(ds3.p, this.k);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        x06 x06Var = (x06) kq3Var;
        mh mhVar = ds3.p;
        if (!qp2.o(x06Var.z, mhVar)) {
            x06Var.z = mhVar;
            if (x06Var.A) {
                x06Var.g1();
            }
        }
        x06Var.y = this.k;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w06)) {
            return false;
        }
        w06 w06Var = (w06) obj;
        mh mhVar = ds3.p;
        return mhVar.equals(mhVar) && qp2.o(this.k, w06Var.k);
    }

    public final int hashCode() {
        int iF = gt2.f(1022 * 31, 31, false);
        zk1 zk1Var = this.k;
        return iF + (zk1Var != null ? zk1Var.hashCode() : 0);
    }

    public final String toString() {
        return "StylusHoverIconModifierElement(icon=" + ds3.p + ", overrideDescendants=false, touchBoundsExpansion=" + this.k + ")";
    }
}
