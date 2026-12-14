package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"Lcom/aibrowser/runtime/qd;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/ld;", "Lcom/aibrowser/runtime/sd;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class qd extends sq3 {
    public final /* synthetic */ sd k;

    public qd(sd sdVar) {
        this.k = sdVar;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new ld(this.k);
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }
}
