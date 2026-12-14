package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class mo5 {
    public final k82 a;
    public final k82 b;
    public final z72 c;
    public final z72 d;
    public final z72 e;
    public final z72 f;
    public final z72 g;
    public final z72 h;
    public final z72 i;
    public final z72 j;
    public final z72 k;
    public final mv0 l;

    public mo5(k82 k82Var, k82 k82Var2, z72 z72Var, z72 z72Var2, z72 z72Var3, z72 z72Var4, z72 z72Var5, z72 z72Var6, z72 z72Var7, z72 z72Var8, z72 z72Var9, mv0 mv0Var) {
        k82Var.getClass();
        k82Var2.getClass();
        z72Var.getClass();
        z72Var2.getClass();
        z72Var3.getClass();
        z72Var4.getClass();
        z72Var5.getClass();
        z72Var6.getClass();
        z72Var7.getClass();
        z72Var8.getClass();
        z72Var9.getClass();
        this.a = k82Var;
        this.b = k82Var2;
        this.c = z72Var;
        this.d = z72Var2;
        this.e = z72Var3;
        this.f = z72Var4;
        this.g = z72Var5;
        this.h = z72Var6;
        this.i = z72Var7;
        this.j = z72Var8;
        this.k = z72Var9;
        this.l = mv0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mo5) {
            mo5 mo5Var = (mo5) obj;
            return qp2.o(this.a, mo5Var.a) && qp2.o(this.b, mo5Var.b) && qp2.o(this.c, mo5Var.c) && qp2.o(this.d, mo5Var.d) && qp2.o(this.e, mo5Var.e) && qp2.o(this.f, mo5Var.f) && qp2.o(this.g, mo5Var.g) && qp2.o(this.h, mo5Var.h) && qp2.o(this.i, mo5Var.i) && qp2.o(this.j, mo5Var.j) && qp2.o(this.k, mo5Var.k) && this.l == mo5Var.l;
        }
        return false;
    }

    public final int hashCode() {
        return this.l.hashCode() + l8.d(this.k, l8.d(this.j, l8.d(this.i, l8.d(this.h, l8.d(this.g, l8.d(this.f, l8.d(this.e, l8.d(this.d, l8.d(this.c, l8.c(this.a.hashCode() * 31, 31, this.b), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "SettingsActions(update=" + this.a + ", clearBrowsingData=" + this.b + ", reset=" + this.c + ", refreshSecurity=" + this.d + ", openNetworkSettings=" + this.e + ", openAppPermissions=" + this.f + ", requestNotifications=" + this.g + ", updatePrivacyFilters=" + this.h + ", exportBackup=" + this.i + ", restoreBackup=" + this.j + ", openExtensions=" + this.k + ", lockContent=" + this.l + ")";
    }
}
