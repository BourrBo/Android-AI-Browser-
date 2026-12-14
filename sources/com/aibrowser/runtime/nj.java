package com.aibrowser.runtime;

import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nj extends x26 implements o82 {
    public final /* synthetic */ byte k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj() {
        super(2, null);
        this.k = (byte) 0;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        switch (this.k) {
            case 0:
                return new nj(2, g11Var, (byte) 0);
            default:
                return new nj(2, g11Var, (byte) 1);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((nj) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                ((nj) create((f12) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        switch (this.k) {
            case 0:
                et2.M(obj);
                return Choreographer.getInstance();
            default:
                et2.M(obj);
                return nm6.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nj(int i, g11 g11Var, byte b) {
        super(i, g11Var);
        this.k = b;
    }
}
