package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public interface jq6 extends kq6 {
    @Override // com.aibrowser.runtime.hq6
    default long b(tm tmVar, tm tmVar2, tm tmVar3) {
        return ((long) (h() + g())) * 1000000;
    }

    int g();

    int h();
}
