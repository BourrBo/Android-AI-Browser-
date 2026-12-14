package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j86 {
    public static final j86 f = new j86(false, 9205357640488583168L, 0.0f, i55.k, false);
    public final boolean a;
    public final long b;
    public final float c;
    public final i55 d;
    public final boolean e;

    public j86(boolean z, long j, float f2, i55 i55Var, boolean z2) {
        this.a = z;
        this.b = j;
        this.c = f2;
        this.d = i55Var;
        this.e = z2;
    }

    public final i55 a() {
        return this.d;
    }

    public final boolean b() {
        return this.e;
    }

    public final float c() {
        return this.c;
    }

    public final boolean d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j86)) {
            return false;
        }
        j86 j86Var = (j86) obj;
        return this.a == j86Var.a && c34.b(this.b, j86Var.b) && Float.compare(this.c, j86Var.c) == 0 && this.d == j86Var.d && this.e == j86Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + l8.b(this.c, gt2.g(this.b, Boolean.hashCode(this.a) * 31, 31), 31)) * 31);
    }

    public final String toString() {
        return "TextFieldHandleState(visible=" + this.a + ", position=" + c34.h(this.b) + ", lineHeight=" + this.c + ", direction=" + this.d + ", handlesCrossed=" + this.e + ")";
    }
}
