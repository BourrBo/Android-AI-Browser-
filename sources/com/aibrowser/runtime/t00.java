package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class t00 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;
    public final long e;

    public t00(gx3 gx3Var) {
        gx3Var.getClass();
        float f = gx3Var.c;
        float f2 = gx3Var.d;
        float f3 = gx3Var.b;
        int i = gx3Var.a;
        long j = gx3Var.e;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = i;
        this.e = j;
    }

    public final String toString() {
        return "BackEventCompat(touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + ", frameTimeMillis=" + this.e + ')';
    }
}
