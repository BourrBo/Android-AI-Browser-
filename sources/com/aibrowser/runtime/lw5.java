package com.aibrowser.runtime;

import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lw5 extends ed0 {
    public final long a;

    public lw5(long j) {
        this.a = j;
    }

    @Override // com.aibrowser.runtime.ed0
    public final void a(float f, long j, zg zgVar) {
        zgVar.e(1.0f);
        long jB = this.a;
        if (f != 1.0f) {
            jB = ps0.b(ps0.c(jB) * f, jB);
        }
        zgVar.g(jB);
        if (((Shader) zgVar.d) != null) {
            zgVar.j(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lw5)) {
            return false;
        }
        long j = ((lw5) obj).a;
        int i = ps0.h;
        return pl6.a(this.a, j);
    }

    public final int hashCode() {
        int i = ps0.h;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return ps4.l("SolidColor(value=", ps0.h(this.a), ")");
    }
}
