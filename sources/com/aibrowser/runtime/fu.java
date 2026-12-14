package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fu implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ wt l;

    public /* synthetic */ fu(wt wtVar, byte b) {
        this.k = b;
        this.l = wtVar;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        wt wtVar = this.l;
        switch (b) {
            case 0:
                ((ej1) obj).getClass();
                return new ze(wtVar, (byte) 2);
            default:
                String str = (String) obj;
                str.getClass();
                wtVar.a.setValue(str);
                return nm6.a;
        }
    }
}
