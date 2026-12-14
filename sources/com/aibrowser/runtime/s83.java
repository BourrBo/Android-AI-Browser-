package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s83 extends je4 {
    public static final /* synthetic */ yz2[] w = {new xu4(s83.class, "binaryClasses", "getBinaryClasses$org_jetbrains_kotlin_descriptors_jvm()Ljava/util/Map;", 0), new xu4(s83.class, "partToFacade", "getPartToFacade()Ljava/util/HashMap;", 0)};
    public final k25 q;
    public final o r;
    public final ai3 s;
    public final bx2 t;
    public final vh3 u;
    public final wn v;

    /* JADX WARN: Illegal instructions before constructor call */
    public s83(o oVar, k25 k25Var) {
        is2 is2Var = (is2) oVar.l;
        super(is2Var.h, k25Var.a);
        this.q = k25Var;
        o oVarA = sd8.a(oVar, this, null, 6);
        this.r = oVarA;
        is2Var.d.c().c.getClass();
        uo3 uo3Var = uo3.g;
        is2 is2Var2 = (is2) oVarA.l;
        ci3 ci3Var = is2Var2.a;
        this.s = new ai3(ci3Var, new r83(this, (byte) 0));
        this.t = new bx2(oVarA, k25Var, this);
        this.u = new vh3(ci3Var, new r83(this, (byte) 1));
        this.v = is2Var2.m.l ? pm8.m : kp8.a(oVarA, k25Var);
        ci3Var.a(new r83(this, (byte) 2));
    }

    @Override // com.aibrowser.runtime.ie4
    public final um3 J() {
        return this.t;
    }

    @Override // com.aibrowser.runtime.je4, com.aibrowser.runtime.i91, com.aibrowser.runtime.h91
    public final qw5 d() {
        return new fr2(this, (byte) 4);
    }

    @Override // com.aibrowser.runtime.l1, com.aibrowser.runtime.vm
    public final wn getAnnotations() {
        return this.v;
    }

    @Override // com.aibrowser.runtime.je4, com.aibrowser.runtime.g91
    public final String toString() {
        return "Lazy Java package fragment: " + this.o + " of module " + ((is2) this.r.l).h;
    }
}
