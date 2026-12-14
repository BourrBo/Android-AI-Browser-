package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tu4 {
    public f91 a;
    public fq3 b;
    public uf1 c;
    public int e;
    public final e73 h;
    public final cv3 i;
    public final s43 j;
    public final /* synthetic */ uu4 k;
    public su4 d = null;
    public ek6 f = ek6.a;
    public boolean g = true;

    public tu4(uu4 uu4Var) {
        this.k = uu4Var;
        this.a = uu4Var.q();
        this.b = uu4Var.n();
        this.c = uu4Var.e();
        this.e = uu4Var.h();
        this.h = uu4Var.D;
        this.i = uu4Var.getName();
        this.j = uu4Var.getType();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [com.aibrowser.runtime.e92, com.aibrowser.runtime.qu4, com.aibrowser.runtime.zu4] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [com.aibrowser.runtime.vu4] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4, types: [com.aibrowser.runtime.zu4] */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v20, types: [com.aibrowser.runtime.qu4, com.aibrowser.runtime.vu4] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r4v10, types: [com.aibrowser.runtime.by1] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [com.aibrowser.runtime.s43] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r6v12, types: [com.aibrowser.runtime.by1] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.aibrowser.runtime.ak0, com.aibrowser.runtime.f91, com.aibrowser.runtime.su4, com.aibrowser.runtime.uu4] */
    public final uu4 a() {
        e73 e73Var;
        e73 e73Var2;
        ?? vu4Var;
        ?? zu4Var;
        gk6 gk6Var;
        z72 z72Var;
        e73 e73Var3;
        e73 e73Var4;
        s43 s43VarH;
        f91 f91Var = this.a;
        fq3 fq3Var = this.b;
        uf1 uf1Var = this.c;
        su4 su4Var = this.d;
        int i = this.e;
        cv3 cv3Var = this.i;
        uu4 uu4Var = this.k;
        ?? V0 = uu4Var.v0(f91Var, fq3Var, uf1Var, su4Var, i, cv3Var);
        List typeParameters = uu4Var.getTypeParameters();
        ArrayList arrayList = new ArrayList(((ArrayList) typeParameters).size());
        gk6 gk6VarB = qf8.b(typeParameters, this.f, V0, arrayList);
        s43 s43Var = this.j;
        yp6 yp6Var = yp6.o;
        s43 s43VarH2 = gk6VarB.h(s43Var, yp6Var);
        e73 e73Var5 = null;
        if (s43VarH2 != null) {
            yp6 yp6Var2 = yp6.n;
            s43 s43VarH3 = gk6VarB.h(s43Var, yp6Var2);
            if (s43VarH3 != null) {
                V0.z0(s43VarH3);
            }
            e73 e73Var6 = this.h;
            if (e73Var6 != null) {
                e73 e73VarG = e73Var6.g(gk6VarB);
                if (e73VarG != null) {
                    e73Var = e73VarG;
                }
            } else {
                e73Var = null;
            }
            e73 e73Var7 = uu4Var.E;
            if (e73Var7 == null || (s43VarH = gk6VarB.h(e73Var7.getType(), yp6Var2)) == null) {
                e73Var2 = null;
            } else {
                e73Var7.t0();
                e73Var2 = new e73(V0, new kw1(V0, s43VarH), e73Var7.getAnnotations());
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = uu4Var.C.iterator();
            while (it.hasNext()) {
                e73 e73Var8 = (e73) it.next();
                s43 s43VarH4 = gk6VarB.h(e73Var8.getType(), yp6Var2);
                if (s43VarH4 == null) {
                    e73Var3 = e73Var5;
                    e73Var4 = e73Var3;
                } else {
                    e73Var4 = e73Var5;
                    cv3 cv3VarR0 = ((x01) e73Var8.t0()).r0();
                    e73Var8.t0();
                    e73Var3 = new e73(V0, new x01((ak0) V0, s43VarH4, cv3VarR0), e73Var8.getAnnotations());
                }
                if (e73Var3 != null) {
                    arrayList2.add(e73Var3);
                }
                it = it;
                e73Var5 = e73Var4;
            }
            ?? r19 = e73Var5;
            V0.A0(s43VarH2, arrayList, e73Var, e73Var2, arrayList2);
            vu4 vu4Var2 = uu4Var.G;
            pw5 pw5Var = qw5.h;
            if (vu4Var2 == null) {
                vu4Var = r19;
            } else {
                wn annotations = vu4Var2.getAnnotations();
                fq3 fq3Var2 = this.b;
                uf1 uf1VarE = uu4Var.G.e();
                if (this.e == 2 && vf1.e(vf1.g(uf1VarE.a.l()))) {
                    uf1VarE = vf1.h;
                }
                uf1 uf1Var2 = uf1VarE;
                vu4 vu4Var3 = uu4Var.G;
                boolean z = vu4Var3.o;
                boolean z2 = vu4Var3.p;
                boolean z3 = vu4Var3.s;
                int i2 = this.e;
                su4 su4Var2 = this.d;
                vu4Var = new vu4(V0, annotations, fq3Var2, uf1Var2, z, z2, z3, i2, su4Var2 == null ? r19 : su4Var2.b(), pw5Var);
            }
            if (vu4Var != 0) {
                vu4 vu4Var4 = uu4Var.G;
                s43 s43Var2 = vu4Var4.w;
                vu4Var.v = uu4.w0(gk6VarB, vu4Var4);
                vu4Var.v0(s43Var2 != null ? gk6VarB.h(s43Var2, yp6Var) : r19);
            }
            zu4 zu4Var2 = uu4Var.H;
            if (zu4Var2 == null) {
                zu4Var = r19;
            } else {
                wn annotations2 = zu4Var2.getAnnotations();
                fq3 fq3Var3 = this.b;
                uf1 uf1VarE2 = uu4Var.H.e();
                if (this.e == 2 && vf1.e(vf1.g(uf1VarE2.a.l()))) {
                    uf1VarE2 = vf1.h;
                }
                uf1 uf1Var3 = uf1VarE2;
                zu4 zu4Var3 = uu4Var.H;
                boolean z4 = zu4Var3.o;
                boolean z5 = zu4Var3.p;
                boolean z6 = zu4Var3.s;
                int i3 = this.e;
                su4 su4Var3 = this.d;
                zu4Var = new zu4(V0, annotations2, fq3Var3, uf1Var3, z4, z5, z6, i3, su4Var3 == null ? r19 : su4Var3.c(), pw5Var);
            }
            if (zu4Var != 0) {
                gk6Var = gk6VarB;
                List listW0 = g92.w0(zu4Var, uu4Var.H.K(), gk6Var, false, false, null);
                if (listW0 == null) {
                    listW0 = Collections.singletonList(zu4.u0(zu4Var, tf1.e(this.a).o(), ((up6) uu4Var.H.K().get(0)).getAnnotations()));
                }
                if (listW0.size() != 1) {
                    throw new IllegalStateException();
                }
                zu4Var.v = uu4.w0(gk6Var, uu4Var.H);
                up6 up6Var = (up6) listW0.get(0);
                if (up6Var == null) {
                    zu4.B(6);
                    throw r19;
                }
                zu4Var.w = up6Var;
            } else {
                gk6Var = gk6VarB;
            }
            by1 by1Var = uu4Var.I;
            ?? by1Var2 = by1Var == null ? r19 : new by1(by1Var.getAnnotations(), V0);
            by1 by1Var3 = uu4Var.J;
            V0.x0(vu4Var, zu4Var, by1Var2, by1Var3 == null ? r19 : new by1(by1Var3.getAnnotations(), V0));
            if (this.g) {
                ru5 ru5Var = new ru5();
                Iterator it2 = uu4Var.r().iterator();
                while (it2.hasNext()) {
                    ru5Var.add(((su4) it2.next()).g(gk6Var));
                }
                V0.u = ru5Var;
            }
            if (uu4Var.x() && (z72Var = uu4Var.r) != null) {
                V0.y0(uu4Var.q, z72Var);
            }
            return V0;
        }
        return null;
    }
}
