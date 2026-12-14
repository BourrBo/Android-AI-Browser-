package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fx3 {
    public final m8 a;
    public final f8 b;
    public final yb0 c;
    public final yb0 d;
    public final yb0 e;
    public final yb0 f;
    public final n8 g;
    public final yb0 h;
    public final yb0 i;
    public final z72 j;
    public final z72 k;
    public final yb0 l;
    public final z72 m;
    public final z72 n;
    public final n8 o;
    public final n8 p;
    public final n8 q;
    public final n8 r;
    public final z72 s;
    public final z72 t;
    public final yb0 u;
    public final z72 v;
    public final yb0 w;
    public final f0 x;

    public fx3(m8 m8Var, f8 f8Var, yb0 yb0Var, yb0 yb0Var2, yb0 yb0Var3, yb0 yb0Var4, n8 n8Var, yb0 yb0Var5, yb0 yb0Var6, z72 z72Var, z72 z72Var2, yb0 yb0Var7, z72 z72Var3, z72 z72Var4, n8 n8Var2, n8 n8Var3, n8 n8Var4, n8 n8Var5, z72 z72Var5, z72 z72Var6, yb0 yb0Var8, z72 z72Var7, yb0 yb0Var9, f0 f0Var) {
        z72Var.getClass();
        z72Var2.getClass();
        z72Var3.getClass();
        z72Var4.getClass();
        z72Var5.getClass();
        z72Var6.getClass();
        z72Var7.getClass();
        this.a = m8Var;
        this.b = f8Var;
        this.c = yb0Var;
        this.d = yb0Var2;
        this.e = yb0Var3;
        this.f = yb0Var4;
        this.g = n8Var;
        this.h = yb0Var5;
        this.i = yb0Var6;
        this.j = z72Var;
        this.k = z72Var2;
        this.l = yb0Var7;
        this.m = z72Var3;
        this.n = z72Var4;
        this.o = n8Var2;
        this.p = n8Var3;
        this.q = n8Var4;
        this.r = n8Var5;
        this.s = z72Var5;
        this.t = z72Var6;
        this.u = yb0Var8;
        this.v = z72Var7;
        this.w = yb0Var9;
        this.x = f0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fx3) {
            fx3 fx3Var = (fx3) obj;
            return this.a.equals(fx3Var.a) && this.b == fx3Var.b && this.c == fx3Var.c && this.d == fx3Var.d && this.e == fx3Var.e && this.f == fx3Var.f && this.g.equals(fx3Var.g) && this.h == fx3Var.h && this.i == fx3Var.i && qp2.o(this.j, fx3Var.j) && qp2.o(this.k, fx3Var.k) && this.l == fx3Var.l && qp2.o(this.m, fx3Var.m) && qp2.o(this.n, fx3Var.n) && this.o.equals(fx3Var.o) && this.p.equals(fx3Var.p) && this.q.equals(fx3Var.q) && this.r.equals(fx3Var.r) && qp2.o(this.s, fx3Var.s) && qp2.o(this.t, fx3Var.t) && this.u == fx3Var.u && qp2.o(this.v, fx3Var.v) && this.w == fx3Var.w && this.x == fx3Var.x;
        }
        return false;
    }

    public final int hashCode() {
        return this.x.hashCode() + ((this.w.hashCode() + l8.d(this.v, (this.u.hashCode() + l8.d(this.t, l8.d(this.s, (this.r.hashCode() + ((this.q.hashCode() + ((this.p.hashCode() + ((this.o.hashCode() + l8.d(this.n, l8.d(this.m, (this.l.hashCode() + l8.d(this.k, l8.d(this.j, (this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31), 31)) * 31, 31), 31)) * 31)) * 31)) * 31)) * 31, 31), 31)) * 31, 31)) * 31);
    }

    public final String toString() {
        return "NavigationActions(onAddressChange=" + this.a + ", onSubmit=" + this.b + ", onBack=" + this.c + ", onForward=" + this.d + ", onReload=" + this.e + ", onStop=" + this.f + ", onToggleBookmark=" + this.g + ", onToggleDesktop=" + this.h + ", onReader=" + this.i + ", onResearchTabs=" + this.j + ", onInstallWebApp=" + this.k + ", onTranslate=" + this.l + ", onReadAloud=" + this.m + ", onStopReading=" + this.n + ", onShare=" + this.o + ", onOpenExternal=" + this.p + ", onPrint=" + this.q + ", onSaveOffline=" + this.r + ", onVoiceSearch=" + this.s + ", onScanQr=" + this.t + ", onImageSearch=" + this.u + ", onShowQr=" + this.v + ", onRetry=" + this.w + ", onSearchFallback=" + this.x + ")";
    }
}
