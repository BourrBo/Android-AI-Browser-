package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hj2 {
    public static int k;
    public static final qe0 l = new qe0(24);
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final cq6 f;
    public final long g;
    public final int h;
    public final boolean i;
    public final int j;

    public hj2(String str, float f, float f2, float f3, float f4, cq6 cq6Var, long j, int i, boolean z) {
        int i2;
        synchronized (l) {
            i2 = k;
            k = i2 + 1;
        }
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = cq6Var;
        this.g = j;
        this.h = i;
        this.i = z;
        this.j = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hj2)) {
            return false;
        }
        hj2 hj2Var = (hj2) obj;
        if (!qp2.o(this.a, hj2Var.a) || !vk1.b(this.b, hj2Var.b) || !vk1.b(this.c, hj2Var.c) || this.d != hj2Var.d || this.e != hj2Var.e || !this.f.equals(hj2Var.f)) {
            return false;
        }
        long j = hj2Var.g;
        int i = ps0.h;
        return pl6.a(this.g, j) && this.h == hj2Var.h && this.i == hj2Var.i;
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + l8.b(this.e, l8.b(this.d, l8.b(this.c, l8.b(this.b, this.a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i = ps0.h;
        return Boolean.hashCode(this.i) + ps4.b(this.h, gt2.g(this.g, iHashCode, 31), 31);
    }
}
