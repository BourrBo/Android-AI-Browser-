package com.aibrowser.runtime;

import android.graphics.Path;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rj4 extends gp6 {
    public ed0 b;
    public float c = 1.0f;
    public List d;
    public float e;
    public float f;
    public ed0 g;
    public int h;
    public int i;
    public float j;
    public float k;
    public float l;
    public float m;
    public boolean n;
    public boolean o;
    public boolean p;
    public r06 q;
    public final gh r;
    public gh s;
    public gh t;
    public final b73 u;

    public rj4() {
        int i = dq6.a;
        this.d = lq1.k;
        this.e = 1.0f;
        this.h = 0;
        this.i = 0;
        this.j = 4.0f;
        this.l = 1.0f;
        this.n = true;
        this.o = true;
        gh ghVarA = ih.a();
        this.r = ghVarA;
        this.s = ghVarA;
        this.u = hw2.t(fc3.l, new si2((byte) 28));
    }

    @Override // com.aibrowser.runtime.gp6
    public final void a(zm1 zm1Var) {
        zm1 zm1Var2;
        r06 r06Var;
        if (this.n) {
            al7.b(this.d, this.r);
            e();
        } else if (this.p) {
            e();
        }
        this.n = false;
        this.p = false;
        ed0 ed0Var = this.b;
        if (ed0Var != null) {
            zm1Var2 = zm1Var;
            zm1.B(zm1Var2, this.s, ed0Var, this.c, null, 56);
        } else {
            zm1Var2 = zm1Var;
        }
        ed0 ed0Var2 = this.g;
        if (ed0Var2 != null) {
            r06 r06Var2 = this.q;
            if (this.o || r06Var2 == null) {
                r06 r06Var3 = new r06(this.f, this.j, this.h, this.i, 16);
                this.q = r06Var3;
                this.o = false;
                r06Var = r06Var3;
            } else {
                r06Var = r06Var2;
            }
            zm1.B(zm1Var2, this.s, ed0Var2, this.e, r06Var, 48);
        }
    }

    public final void e() {
        float f = this.k;
        gh ghVar = this.r;
        if (f == 0.0f && this.l == 1.0f) {
            this.s = ghVar;
            return;
        }
        gh ghVar2 = this.s;
        if (ghVar2 != ghVar) {
            Path.FillType fillType = ghVar2.a.getFillType();
            Path.FillType fillType2 = Path.FillType.EVEN_ODD;
            boolean z = fillType == fillType2;
            this.s.h();
            Path path = this.s.a;
            if (!z) {
                fillType2 = Path.FillType.WINDING;
            }
            path.setFillType(fillType2);
        } else {
            this.s = ih.a();
        }
        b73 b73Var = this.u;
        ((hh) b73Var.getValue()).a.setPath(ghVar.a, false);
        float length = ((hh) b73Var.getValue()).a.getLength();
        float f2 = this.k;
        float f3 = this.m;
        float f4 = ((f2 + f3) % 1.0f) * length;
        float f5 = ((this.l + f3) % 1.0f) * length;
        if (f4 <= f5) {
            ((hh) b73Var.getValue()).a(f4, f5, this.s);
            return;
        }
        gh ghVarA = this.t;
        if (ghVarA == null) {
            ghVarA = ih.a();
            this.t = ghVarA;
        }
        ghVarA.g();
        ((hh) b73Var.getValue()).a(f4, length, ghVarA);
        gh.a(this.s, ghVarA);
        ghVarA.g();
        ((hh) b73Var.getValue()).a(0.0f, f5, ghVarA);
        gh.a(this.s, ghVarA);
    }

    public final String toString() {
        return this.r.toString();
    }
}
