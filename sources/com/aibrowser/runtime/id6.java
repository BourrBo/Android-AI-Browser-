package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class id6 {
    public final et3 a;
    public hd6 b;
    public long c;
    public long d;
    public long e;
    public long f;
    public float[] g;

    public id6() {
        et3 et3Var = un2.a;
        this.a = new et3();
        this.c = -1L;
        this.d = 0L;
        this.e = 0L;
    }

    public final void a(hd6 hd6Var, long j, long j2, float[] fArr, long j3) {
        long j4 = hd6Var.g;
        if (j3 - j4 > 0 || j4 == Long.MIN_VALUE) {
            hd6Var.g = j3;
            hd6Var.a(hd6Var.e, hd6Var.f, j, j2, fArr);
        }
    }

    public final boolean b(long j, long j2, float[] fArr, int i, int i2) {
        boolean z;
        if (vn2.a(j2, this.d)) {
            z = false;
        } else {
            this.d = j2;
            z = true;
        }
        if (!vn2.a(j, this.e)) {
            this.e = j;
            z = true;
        }
        if (fArr != null) {
            this.g = fArr;
            z = true;
        }
        long j3 = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (j3 == this.f) {
            return z;
        }
        this.f = j3;
        return true;
    }
}
