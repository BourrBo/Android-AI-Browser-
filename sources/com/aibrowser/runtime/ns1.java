package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ns1 {
    public final uk a;
    public final wc0 b;
    public final cp c;
    public final r46 d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final k82 i;
    public final k82 j;
    public final rk1 k;
    public final k82 l;
    public final k82 m;

    public ns1(uk ukVar, wc0 wc0Var, cp cpVar, r46 r46Var, String str, String str2, String str3, String str4, k82 k82Var, k82 k82Var2, rk1 rk1Var, k82 k82Var3, k82 k82Var4) {
        ukVar.getClass();
        wc0Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        k82Var.getClass();
        k82Var2.getClass();
        k82Var4.getClass();
        this.a = ukVar;
        this.b = wc0Var;
        this.c = cpVar;
        this.d = r46Var;
        this.e = str;
        this.f = str2;
        this.g = str3;
        this.h = str4;
        this.i = k82Var;
        this.j = k82Var2;
        this.k = rk1Var;
        this.l = k82Var3;
        this.m = k82Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ns1) {
            ns1 ns1Var = (ns1) obj;
            if (qp2.o(this.a, ns1Var.a) && qp2.o(this.b, ns1Var.b) && this.c == ns1Var.c && this.d == ns1Var.d && qp2.o(this.e, ns1Var.e) && qp2.o(this.f, ns1Var.f) && qp2.o(this.g, ns1Var.g) && qp2.o(this.h, ns1Var.h) && qp2.o(this.i, ns1Var.i) && qp2.o(this.j, ns1Var.j) && this.k == ns1Var.k && this.l.equals(ns1Var.l) && qp2.o(this.m, ns1Var.m)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.m.hashCode() + l8.c((this.k.hashCode() + l8.c(l8.c(ps4.c(ps4.c(ps4.c(ps4.c((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31, this.e, 31), this.f, 31), this.g, 31), this.h, 31), 31, this.i), 31, this.j)) * 31, 31, this.l);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EngineEventEnvironment(engine=");
        sb.append(this.a);
        sb.append(", activeTab=");
        sb.append(this.b);
        sb.append(", enginePool=");
        sb.append(this.c);
        sb.append(", viewModel=");
        sb.append(this.d);
        sb.append(", unsafeNavigationMessage=");
        l8.o(sb, this.e, ", rendererRestartedMessage=", this.f, ", downloadStartedMessage=");
        l8.o(sb, this.g, ", downloadFailedMessage=", this.h, ", onExternalNavigation=");
        sb.append(this.i);
        sb.append(", onContextMenu=");
        sb.append(this.j);
        sb.append(", onFileChooser=");
        sb.append(this.k);
        sb.append(", onOpenPdf=");
        sb.append(this.l);
        sb.append(", onShowFullscreen=");
        sb.append(this.m);
        sb.append(")");
        return sb.toString();
    }
}
