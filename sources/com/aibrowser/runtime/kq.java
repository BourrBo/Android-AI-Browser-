package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kq extends y52 {
    public final /* synthetic */ qq t;
    public final /* synthetic */ tq u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq(tq tqVar, tq tqVar2, qq qqVar) {
        super(tqVar2);
        this.u = tqVar;
        this.t = qqVar;
    }

    @Override // com.aibrowser.runtime.y52
    public final ir5 b() {
        return this.t;
    }

    @Override // com.aibrowser.runtime.y52
    public final boolean c() {
        tq tqVar = this.u;
        if (tqVar.getInternalPopup().b()) {
            return true;
        }
        tqVar.p.n(tqVar.getTextDirection(), tqVar.getTextAlignment());
        return true;
    }
}
