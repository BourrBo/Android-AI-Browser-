package com.aibrowser.runtime;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vw6 {
    public final z60 a;
    public final float b;

    public vw6(Rect rect, float f) {
        this.a = new z60(rect);
        this.b = f;
    }

    public final Rect a() {
        z60 z60Var = this.a;
        z60Var.getClass();
        return new Rect(z60Var.a, z60Var.b, z60Var.c, z60Var.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!vw6.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        vw6 vw6Var = (vw6) obj;
        return qp2.o(this.a, vw6Var.a) && this.b == vw6Var.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics(_bounds=" + this.a + ", density=" + this.b + ')';
    }

    public vw6(z60 z60Var, float f) {
        this.a = z60Var;
        this.b = f;
    }
}
