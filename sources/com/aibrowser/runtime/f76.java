package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class f76 {
    public final an a;
    public final jc6 b;
    public final boolean c;
    public final wc1 d;
    public final g42 e;
    public final List f;
    public s00 g;
    public p53 h;

    public f76(an anVar, wc1 wc1Var, g42 g42Var, jc6 jc6Var, List list, boolean z) {
        this.a = anVar;
        this.b = jc6Var;
        this.c = z;
        this.d = wc1Var;
        this.e = g42Var;
        this.f = list;
    }

    public final void a(p53 p53Var) {
        s00 s00Var = this.g;
        if (s00Var == null || p53Var != this.h || s00Var.a()) {
            this.h = p53Var;
            s00Var = new s00(this.a, this.d, this.e, ip2.H(this.b, p53Var), this.f, this.c);
        }
        this.g = s00Var;
    }
}
