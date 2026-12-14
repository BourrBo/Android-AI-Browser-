package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w80 {
    public final z72 a;
    public final z72 b;
    public final z72 c;
    public final z72 d;
    public final z72 e;
    public final z72 f;
    public final z72 g;
    public final z72 h;
    public final k82 i;
    public final z72 j;
    public final z72 k;
    public final z72 l;
    public final z72 m;
    public final z72 n;
    public final k82 o;

    public w80(z72 z72Var, z72 z72Var2, z72 z72Var3, z72 z72Var4, z72 z72Var5, z72 z72Var6, z72 z72Var7, z72 z72Var8, k82 k82Var, z72 z72Var9, z72 z72Var10, z72 z72Var11, z72 z72Var12, z72 z72Var13, k82 k82Var2) {
        this.a = z72Var;
        this.b = z72Var2;
        this.c = z72Var3;
        this.d = z72Var4;
        this.e = z72Var5;
        this.f = z72Var6;
        this.g = z72Var7;
        this.h = z72Var8;
        this.i = k82Var;
        this.j = z72Var9;
        this.k = z72Var10;
        this.l = z72Var11;
        this.m = z72Var12;
        this.n = z72Var13;
        this.o = k82Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w80)) {
            return false;
        }
        w80 w80Var = (w80) obj;
        return this.a.equals(w80Var.a) && this.b.equals(w80Var.b) && this.c.equals(w80Var.c) && this.d.equals(w80Var.d) && this.e.equals(w80Var.e) && this.f.equals(w80Var.f) && this.g.equals(w80Var.g) && this.h.equals(w80Var.h) && this.i.equals(w80Var.i) && this.j.equals(w80Var.j) && this.k.equals(w80Var.k) && this.l.equals(w80Var.l) && this.m.equals(w80Var.m) && this.n.equals(w80Var.n) && this.o.equals(w80Var.o);
    }

    public final int hashCode() {
        return this.o.hashCode() + l8.d(this.n, l8.d(this.m, l8.d(this.l, l8.d(this.k, l8.d(this.j, l8.c(l8.d(this.h, l8.d(this.g, l8.d(this.f, l8.d(this.e, l8.d(this.d, l8.d(this.c, l8.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31, this.i), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "BrowserDestinationActions(onHome=" + this.a + ", onHistory=" + this.b + ", onBookmarks=" + this.c + ", onDownloads=" + this.d + ", onOfflinePages=" + this.e + ", onWebApps=" + this.f + ", onPasswords=" + this.g + ", onSearch=" + this.h + ", onNativeSearch=" + this.i + ", onSettings=" + this.j + ", onAiChat=" + this.k + ", onAiSummary=" + this.l + ", onTranslate=" + this.m + ", onOcr=" + this.n + ", onOpenPdf=" + this.o + ")";
    }
}
