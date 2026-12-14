package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cz3 extends r00 {
    public ai a;

    public cz3(ai aiVar) {
        this.a = aiVar;
    }

    @Override // com.aibrowser.runtime.r00
    public final void a() {
        this.a = null;
    }

    public final void c() {
        ai aiVar = this.a;
        if (aiVar != null) {
            aiVar.a();
        }
    }
}
