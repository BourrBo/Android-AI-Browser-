package com.aibrowser.runtime;

import android.graphics.BlendModeColorFilter;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g50 {
    public final BlendModeColorFilter a;
    public final long b;
    public final int c;

    public g50(long j, int i) {
        this.a = new BlendModeColorFilter(rl3.X(j), f68.b(i));
        this.b = j;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g50)) {
            return false;
        }
        g50 g50Var = (g50) obj;
        long j = g50Var.b;
        int i = ps0.h;
        return pl6.a(this.b, j) && this.c == g50Var.c;
    }

    public final int hashCode() {
        int i = ps0.h;
        return Integer.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        return ps4.m("BlendModeColorFilter(color=", ps0.h(this.b), ", blendMode=", ds3.k0(this.c), ")");
    }
}
