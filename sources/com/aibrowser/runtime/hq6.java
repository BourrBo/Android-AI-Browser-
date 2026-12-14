package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public interface hq6 {
    boolean a();

    long b(tm tmVar, tm tmVar2, tm tmVar3);

    tm c(long j, tm tmVar, tm tmVar2, tm tmVar3);

    default tm d(tm tmVar, tm tmVar2, tm tmVar3) {
        return f(b(tmVar, tmVar2, tmVar3), tmVar, tmVar2, tmVar3);
    }

    tm f(long j, tm tmVar, tm tmVar2, tm tmVar3);
}
