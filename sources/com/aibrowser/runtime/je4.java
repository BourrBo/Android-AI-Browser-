package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class je4 extends i91 implements ie4 {
    public final c62 o;
    public final String p;

    /* JADX WARN: Illegal instructions before constructor call */
    public je4(xq3 xq3Var, c62 c62Var) {
        xq3Var.getClass();
        c62Var.getClass();
        vn vnVar = pm8.m;
        d62 d62Var = c62Var.a;
        super(xq3Var, vnVar, d62Var.c() ? d62.e : d62Var.g(), qw5.h);
        this.o = c62Var;
        this.p = "package " + c62Var + " of " + xq3Var;
    }

    @Override // com.aibrowser.runtime.i91, com.aibrowser.runtime.h91
    public qw5 d() {
        return qw5.h;
    }

    @Override // com.aibrowser.runtime.i91, com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public final xq3 q() {
        f91 f91VarQ = super.q();
        f91VarQ.getClass();
        return (xq3) f91VarQ;
    }

    @Override // com.aibrowser.runtime.g91
    public String toString() {
        return this.p;
    }

    @Override // com.aibrowser.runtime.f91
    public final Object w(j91 j91Var, Object obj) {
        return j91Var.a(this, obj);
    }
}
