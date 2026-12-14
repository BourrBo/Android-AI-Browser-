package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xw3 {
    public boolean a;
    public boolean b;
    public boolean d;
    public boolean e;
    public int c = -1;
    public int f = -1;
    public int g = -1;

    public static void d(xw3 xw3Var, int i) {
        xw3Var.c = i;
        xw3Var.d = true;
        xw3Var.e = false;
    }

    public final yw3 a() {
        return new yw3(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
    }

    public final void b() {
        this.f = 0;
    }

    public final void c() {
        this.g = 0;
    }
}
