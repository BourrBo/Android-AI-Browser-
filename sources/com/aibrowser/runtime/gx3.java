package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gx3 {
    public final int a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;

    public gx3(int i, float f, float f2, float f3, long j) {
        this.a = i;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && gx3.class == obj.getClass()) {
            gx3 gx3Var = (gx3) obj;
            return this.c == gx3Var.c && this.d == gx3Var.d && this.b == gx3Var.b && this.a == gx3Var.a && this.e == gx3Var.e;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + ps4.b(this.a, l8.b(this.b, l8.b(this.d, Float.hashCode(this.c) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "NavigationEvent(touchX=" + this.c + ", touchY=" + this.d + ", progress=" + this.b + ", swipeEdge=" + this.a + ", frameTimeMillis=" + this.e + ')';
    }
}
