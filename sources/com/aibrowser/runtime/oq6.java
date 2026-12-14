package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oq6 implements jq6 {
    public final byte k;

    /* JADX WARN: Multi-variable type inference failed */
    public oq6(int i) {
        this.k = i;
    }

    @Override // com.aibrowser.runtime.hq6
    public final tm c(long j, tm tmVar, tm tmVar2, tm tmVar3) {
        return j < ((long) this.k) * 1000000 ? tmVar : tmVar2;
    }

    @Override // com.aibrowser.runtime.jq6
    public final int g() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.jq6
    public final int h() {
        return 0;
    }

    @Override // com.aibrowser.runtime.hq6
    public final tm f(long j, tm tmVar, tm tmVar2, tm tmVar3) {
        return tmVar3;
    }
}
