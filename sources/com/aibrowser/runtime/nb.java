package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nb implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ xb l;
    public final /* synthetic */ j15 m;

    public /* synthetic */ nb(xb xbVar, j15 j15Var, byte b) {
        this.k = b;
        this.l = xbVar;
        this.m = j15Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        j15 j15Var = this.m;
        xb xbVar = this.l;
        float fFloatValue = ((Float) obj).floatValue();
        float fFloatValue2 = ((Float) obj2).floatValue();
        switch (b) {
            case 0:
                ac acVar = xbVar.a;
                acVar.i.h(fFloatValue);
                acVar.j.h(fFloatValue2);
                j15Var.k = fFloatValue;
                break;
            default:
                ac acVar2 = xbVar.a;
                acVar2.i.h(fFloatValue);
                acVar2.j.h(fFloatValue2);
                j15Var.k = fFloatValue;
                break;
        }
        return nm6Var;
    }
}
