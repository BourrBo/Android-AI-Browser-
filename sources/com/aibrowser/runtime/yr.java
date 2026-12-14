package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yr extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ qs l;
    public final /* synthetic */ List m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yr(qs qsVar, List list, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.l = qsVar;
        this.m = list;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        switch (this.k) {
            case 0:
                return new yr(this.l, this.m, g11Var, (byte) 0);
            case 1:
                return new yr(this.l, this.m, g11Var, (byte) 1);
            default:
                return new yr(this.l, this.m, g11Var, (byte) 2);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        d31 d31Var = (d31) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((yr) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        List list = this.m;
        qs qsVar = this.l;
        switch (b) {
            case 0:
                et2.M(obj);
                return qsVar.e.a((char[]) list.get(1));
            case 1:
                et2.M(obj);
                return qsVar.e.a((char[]) list.get(0));
            default:
                et2.M(obj);
                return qsVar.e.a((char[]) list.get(0));
        }
    }
}
