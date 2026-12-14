package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pa0 {
    public final Context a;
    public final m46 b;
    public final q90 c;
    public final uk d;
    public final r46 e;
    public final String f;
    public final String g;
    public final zc0 h;
    public final k24 i;
    public final g84 j;
    public final j84 k;
    public final z72 l;
    public final z72 m;

    public pa0(Context context, m46 m46Var, q90 q90Var, uk ukVar, r46 r46Var, String str, String str2, zc0 zc0Var, k24 k24Var, g84 g84Var, j84 j84Var, z72 z72Var, z72 z72Var2) {
        context.getClass();
        m46Var.getClass();
        q90Var.getClass();
        str.getClass();
        str2.getClass();
        g84Var.getClass();
        j84Var.getClass();
        z72Var.getClass();
        z72Var2.getClass();
        this.a = context;
        this.b = m46Var;
        this.c = q90Var;
        this.d = ukVar;
        this.e = r46Var;
        this.f = str;
        this.g = str2;
        this.h = zc0Var;
        this.i = k24Var;
        this.j = g84Var;
        this.k = j84Var;
        this.l = z72Var;
        this.m = z72Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pa0) {
            pa0 pa0Var = (pa0) obj;
            if (qp2.o(this.a, pa0Var.a) && qp2.o(this.b, pa0Var.b) && qp2.o(this.c, pa0Var.c) && qp2.o(this.d, pa0Var.d) && this.e == pa0Var.e && qp2.o(this.f, pa0Var.f) && qp2.o(this.g, pa0Var.g) && this.h.equals(pa0Var.h) && this.i.equals(pa0Var.i) && qp2.o(this.j, pa0Var.j) && qp2.o(this.k, pa0Var.k) && qp2.o(this.l, pa0Var.l) && qp2.o(this.m, pa0Var.m)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        uk ukVar = this.d;
        return this.m.hashCode() + l8.d(this.l, (this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ps4.c(ps4.c((this.e.hashCode() + ((iHashCode + (ukVar == null ? 0 : ukVar.hashCode())) * 31)) * 31, this.f, 31), this.g, 31)) * 31)) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "BrowserScreenEnvironment(context=" + this.a + ", state=" + this.b + ", engineState=" + this.c + ", engine=" + this.d + ", viewModel=" + this.e + ", pageActionFailed=" + this.f + ", protectionUpdateFailed=" + this.g + ", tools=" + this.h + ", offlineMessages=" + this.i + ", externalLauncher=" + this.j + ", printOperation=" + this.k + ", installWebApp=" + this.l + ", researchTabs=" + this.m + ")";
    }
}
