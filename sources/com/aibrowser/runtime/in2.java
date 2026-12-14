package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class in2 implements jn2 {
    public final long a;
    public final int b;

    public in2(long j, int i) {
        this.a = j;
        this.b = i;
    }

    @Override // com.aibrowser.runtime.jn2
    public final en2 toInstant() {
        en2 en2Var = en2.m;
        long j = en2.m.k;
        long j2 = this.a;
        if (j2 >= j && j2 <= en2.n.k) {
            return vj8.p(j2, this.b);
        }
        throw new h81("The parsed date is outside the range representable by Instant (Unix epoch second " + j2 + ')');
    }
}
