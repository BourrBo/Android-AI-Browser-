package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pc6 {
    public final int a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final long f;
    public final boolean g;
    public final j76 h;

    public pc6(int i, String str, String str2, long j, long j2, long j3, boolean z, int i2) {
        j3 = (i2 & 32) != 0 ? System.currentTimeMillis() : j3;
        z = (i2 & 64) != 0 ? true : z;
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = z;
        if (str.length() == 0 && str2.length() == 0) {
            lw.n("Either pre or post text must not be empty");
            throw null;
        }
        this.h = (str.length() != 0 || str2.length() <= 0) ? (str.length() <= 0 || str2.length() != 0) ? j76.m : j76.l : j76.k;
    }

    public final g76 a() {
        j76 j76Var = this.h;
        j76 j76Var2 = j76.l;
        g76 g76Var = g76.n;
        if (j76Var != j76Var2) {
            return g76Var;
        }
        long j = this.e;
        if (!zb6.d(j)) {
            return g76Var;
        }
        long j2 = this.d;
        if (zb6.d(j2)) {
            return ((int) (j2 >> 32)) > ((int) (j >> 32)) ? g76.k : g76.l;
        }
        int i = (int) (j2 >> 32);
        return (i == ((int) (j >> 32)) && i == this.a) ? g76.m : g76Var;
    }
}
