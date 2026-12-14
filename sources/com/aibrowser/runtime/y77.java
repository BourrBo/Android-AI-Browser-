package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y77 {
    public final int a;
    public final int b;

    public y77(int i, int i2) {
        if (i >= 32767 || i < 0) {
            zu3.m();
            throw null;
        }
        if (i2 >= 32767 || i2 < 0) {
            zu3.m();
            throw null;
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y77) {
            y77 y77Var = (y77) obj;
            if (this.a == y77Var.a && this.b == y77Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b | (this.a << 16);
    }

    public final String toString() {
        return this.a + "x" + this.b;
    }
}
