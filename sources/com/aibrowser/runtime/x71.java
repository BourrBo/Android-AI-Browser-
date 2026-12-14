package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class x71 implements o71, rd6, fo6, s11 {
    public final zj2 a;
    public final ak2 b;
    public final ck2 c;
    public String d;

    public x71(zj2 zj2Var, ak2 ak2Var, ck2 ck2Var, String str) {
        this.a = zj2Var;
        this.b = ak2Var;
        this.c = ck2Var;
        this.d = str;
    }

    @Override // com.aibrowser.runtime.o71
    public final void A(Integer num) {
        this.a.c = num;
    }

    @Override // com.aibrowser.runtime.rd6
    public final void B(Integer num) {
        this.b.a = num;
    }

    @Override // com.aibrowser.runtime.rd6
    public final Integer C() {
        return this.b.a;
    }

    @Override // com.aibrowser.runtime.rd6
    public final Integer D() {
        return this.b.e;
    }

    @Override // com.aibrowser.runtime.fo6
    public final Boolean E() {
        return this.c.a;
    }

    @Override // com.aibrowser.runtime.rd6
    public final void F(Integer num) {
        this.b.e = num;
    }

    @Override // com.aibrowser.runtime.o71
    public final void G(Integer num) {
        this.a.d = num;
    }

    @Override // com.aibrowser.runtime.s11
    public final Object a() {
        zj2 zj2VarA = this.a.a();
        ak2 ak2Var = this.b;
        ak2 ak2Var2 = new ak2(ak2Var.a, ak2Var.b, ak2Var.c, ak2Var.d, ak2Var.e, ak2Var.f);
        ck2 ck2Var = this.c;
        return new x71(zj2VarA, ak2Var2, new ck2(ck2Var.a, ck2Var.b, ck2Var.c, ck2Var.d), this.d);
    }

    @Override // com.aibrowser.runtime.rd6
    public final jb b() {
        return this.b.c;
    }

    @Override // com.aibrowser.runtime.rd6
    public final void c(jb jbVar) {
        this.b.c = jbVar;
    }

    @Override // com.aibrowser.runtime.fo6
    public final Integer d() {
        return this.c.d;
    }

    @Override // com.aibrowser.runtime.fo6
    public final void e(Integer num) {
        this.c.d = num;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x71)) {
            return false;
        }
        x71 x71Var = (x71) obj;
        return x71Var.a.equals(this.a) && x71Var.b.equals(this.b) && x71Var.c.equals(this.c) && qp2.o(x71Var.d, this.d);
    }

    @Override // com.aibrowser.runtime.rd6
    public final void f(Integer num) {
        this.b.b = num;
    }

    @Override // com.aibrowser.runtime.rd6
    public final void g(Integer num) {
        this.b.f = num;
    }

    @Override // com.aibrowser.runtime.ry6
    public final void h(Integer num) {
        this.a.a.b = num;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ this.b.hashCode()) ^ this.c.hashCode();
        String str = this.d;
        return (str != null ? str.hashCode() : 0) ^ iHashCode;
    }

    @Override // com.aibrowser.runtime.rd6
    public final Integer i() {
        return this.b.d;
    }

    @Override // com.aibrowser.runtime.fo6
    public final void j(Integer num) {
        this.c.c = num;
    }

    @Override // com.aibrowser.runtime.fo6
    public final void k(Integer num) {
        this.c.b = num;
    }

    @Override // com.aibrowser.runtime.rd6
    public final void l(Integer num) {
        this.b.d = num;
    }

    @Override // com.aibrowser.runtime.ry6
    public final Integer m() {
        return this.a.a.a;
    }

    @Override // com.aibrowser.runtime.o71
    public final Integer n() {
        return this.a.c;
    }

    @Override // com.aibrowser.runtime.rd6
    public final e91 o() {
        return this.b.o();
    }

    @Override // com.aibrowser.runtime.rd6
    public final Integer p() {
        return this.b.f;
    }

    @Override // com.aibrowser.runtime.fo6
    public final void q(Boolean bool) {
        this.c.a = bool;
    }

    @Override // com.aibrowser.runtime.rd6
    public final void r(e91 e91Var) {
        this.b.r(e91Var);
    }

    @Override // com.aibrowser.runtime.rd6
    public final Integer s() {
        return this.b.b;
    }

    @Override // com.aibrowser.runtime.o71
    public final Integer t() {
        return this.a.b;
    }

    @Override // com.aibrowser.runtime.o71
    public final void u(Integer num) {
        this.a.b = num;
    }

    @Override // com.aibrowser.runtime.o71
    public final Integer v() {
        return this.a.d;
    }

    @Override // com.aibrowser.runtime.ry6
    public final void w(Integer num) {
        this.a.a.a = num;
    }

    @Override // com.aibrowser.runtime.fo6
    public final Integer x() {
        return this.c.b;
    }

    @Override // com.aibrowser.runtime.fo6
    public final Integer y() {
        return this.c.c;
    }

    @Override // com.aibrowser.runtime.ry6
    public final Integer z() {
        return this.a.a.b;
    }
}
