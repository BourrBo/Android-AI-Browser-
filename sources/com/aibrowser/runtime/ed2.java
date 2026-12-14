package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ed2 extends gp6 {
    public float[] b;
    public final ArrayList c = new ArrayList();
    public boolean d = true;
    public long e = ps0.g;
    public List f;
    public boolean g;
    public gh h;
    public k82 i;
    public final rm1 j;
    public String k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public boolean s;

    public ed2() {
        int i = dq6.a;
        this.f = lq1.k;
        this.g = true;
        this.j = new rm1(this, (byte) 2);
        this.k = "";
        this.o = 1.0f;
        this.p = 1.0f;
        this.s = true;
    }

    @Override // com.aibrowser.runtime.gp6
    public final void a(zm1 zm1Var) {
        if (this.s) {
            float[] fArrA = this.b;
            if (fArrA == null) {
                fArrA = tl3.a();
                this.b = fArrA;
            } else {
                tl3.d(fArrA);
            }
            tl3.f(fArrA, this.q + this.m, this.r + this.n);
            float f = this.l;
            if (fArrA.length >= 16) {
                double d = ((double) f) * 0.017453292519943295d;
                float fSin = (float) Math.sin(d);
                float fCos = (float) Math.cos(d);
                float f2 = fArrA[0];
                float f3 = fArrA[4];
                float f4 = (fSin * f3) + (fCos * f2);
                float f5 = -fSin;
                float f6 = (f3 * fCos) + (f2 * f5);
                float f7 = fArrA[1];
                float f8 = fArrA[5];
                float f9 = (fSin * f8) + (fCos * f7);
                float f10 = (f8 * fCos) + (f7 * f5);
                float f11 = fArrA[2];
                float f12 = fArrA[6];
                float f13 = (fSin * f12) + (fCos * f11);
                float f14 = (f12 * fCos) + (f11 * f5);
                float f15 = fArrA[3];
                float f16 = fArrA[7];
                float f17 = (fSin * f16) + (fCos * f15);
                fArrA[0] = f4;
                fArrA[1] = f9;
                fArrA[2] = f13;
                fArrA[3] = f17;
                fArrA[4] = f6;
                fArrA[5] = f10;
                fArrA[6] = f14;
                fArrA[7] = (fCos * f16) + (f5 * f15);
            }
            float f18 = this.o;
            float f19 = this.p;
            if (fArrA.length >= 16) {
                fArrA[0] = fArrA[0] * f18;
                fArrA[1] = fArrA[1] * f18;
                fArrA[2] = fArrA[2] * f18;
                fArrA[3] = fArrA[3] * f18;
                fArrA[4] = fArrA[4] * f19;
                fArrA[5] = fArrA[5] * f19;
                fArrA[6] = fArrA[6] * f19;
                fArrA[7] = fArrA[7] * f19;
                fArrA[8] = fArrA[8] * 1.0f;
                fArrA[9] = fArrA[9] * 1.0f;
                fArrA[10] = fArrA[10] * 1.0f;
                fArrA[11] = fArrA[11] * 1.0f;
            }
            tl3.f(fArrA, -this.m, -this.n);
            this.s = false;
        }
        if (this.g) {
            if (!this.f.isEmpty()) {
                gh ghVarA = this.h;
                if (ghVarA == null) {
                    ghVarA = ih.a();
                    this.h = ghVarA;
                }
                al7.b(this.f, ghVarA);
            }
            this.g = false;
        }
        kr krVarR0 = zm1Var.r0();
        long jZ = krVarR0.z();
        krVarR0.v().e();
        try {
            kr krVar = (kr) ((d45) krVarR0.l).l;
            float[] fArr = this.b;
            if (fArr != null) {
                krVar.v().j(fArr);
            }
            gh ghVar = this.h;
            if (!this.f.isEmpty() && ghVar != null) {
                krVar.v().f(ghVar);
            }
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((gp6) arrayList.get(i)).a(zm1Var);
            }
        } finally {
            ps4.u(krVarR0, jZ);
        }
    }

    @Override // com.aibrowser.runtime.gp6
    public final k82 b() {
        return this.i;
    }

    @Override // com.aibrowser.runtime.gp6
    public final void d(rm1 rm1Var) {
        this.i = rm1Var;
    }

    public final void e(int i, gp6 gp6Var) {
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            arrayList.set(i, gp6Var);
        } else {
            arrayList.add(gp6Var);
        }
        g(gp6Var);
        gp6Var.d(this.j);
        c();
    }

    public final void f(long j) {
        if (this.d && j != 16) {
            long j2 = this.e;
            if (j2 == 16) {
                this.e = j;
                return;
            }
            int i = dq6.a;
            if (ps0.g(j2) == ps0.g(j) && ps0.f(j2) == ps0.f(j) && ps0.d(j2) == ps0.d(j)) {
                return;
            }
            this.d = false;
            this.e = ps0.g;
        }
    }

    public final void g(gp6 gp6Var) {
        if (!(gp6Var instanceof rj4)) {
            if (gp6Var instanceof ed2) {
                ed2 ed2Var = (ed2) gp6Var;
                if (ed2Var.d && this.d) {
                    f(ed2Var.e);
                    return;
                } else {
                    this.d = false;
                    this.e = ps0.g;
                    return;
                }
            }
            return;
        }
        rj4 rj4Var = (rj4) gp6Var;
        ed0 ed0Var = rj4Var.b;
        if (this.d && ed0Var != null) {
            if (ed0Var instanceof lw5) {
                f(((lw5) ed0Var).a);
            } else {
                this.d = false;
                this.e = ps0.g;
            }
        }
        ed0 ed0Var2 = rj4Var.g;
        if (this.d && ed0Var2 != null) {
            if (ed0Var2 instanceof lw5) {
                f(((lw5) ed0Var2).a);
            } else {
                this.d = false;
                this.e = ps0.g;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.k);
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            gp6 gp6Var = (gp6) arrayList.get(i);
            sb.append("\t");
            sb.append(gp6Var.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
