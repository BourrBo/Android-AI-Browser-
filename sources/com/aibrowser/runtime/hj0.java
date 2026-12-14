package com.aibrowser.runtime;

import android.os.Build;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hj0 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hj0(int i, g11 g11Var, byte b) {
        super(i, g11Var);
        this.k = b;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        switch (this.k) {
            case 0:
                hj0 hj0Var = new hj0(2, g11Var, (byte) 0);
                hj0Var.l = obj;
                return hj0Var;
            case 1:
                hj0 hj0Var2 = new hj0(2, g11Var, (byte) 1);
                hj0Var2.l = obj;
                return hj0Var2;
            case 2:
                hj0 hj0Var3 = new hj0(2, g11Var, (byte) 2);
                hj0Var3.l = obj;
                return hj0Var3;
            case 3:
                hj0 hj0Var4 = new hj0(2, g11Var, (byte) 3);
                hj0Var4.l = obj;
                return hj0Var4;
            case 4:
                hj0 hj0Var5 = new hj0(2, g11Var, (byte) 4);
                hj0Var5.l = obj;
                return hj0Var5;
            default:
                hj0 hj0Var6 = new hj0(2, g11Var, (byte) 5);
                hj0Var6.l = obj;
                return hj0Var6;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((hj0) create((jk2) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((hj0) create((kj5) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 2:
                return ((hj0) create((kj5) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 3:
                return ((hj0) create((kj5) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 4:
                return ((hj0) create((kj5) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                ((hj0) create((ef4) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        boolean z = false;
        switch (this.k) {
            case 0:
                et2.M(obj);
                return Boolean.valueOf(((jk2) this.l) != null);
            case 1:
                kj5 kj5Var = (kj5) this.l;
                et2.M(obj);
                return Boolean.valueOf(kj5Var.c);
            case 2:
                kj5 kj5Var2 = (kj5) this.l;
                et2.M(obj);
                return Boolean.valueOf(kj5Var2.c);
            case 3:
                kj5 kj5Var3 = (kj5) this.l;
                et2.M(obj);
                return Boolean.valueOf(kj5Var3.c);
            case 4:
                kj5 kj5Var4 = (kj5) this.l;
                et2.M(obj);
                return Boolean.valueOf(kj5Var4.c);
            default:
                et2.M(obj);
                ef4 ef4Var = (ef4) this.l;
                if (Build.ID != null && Log.isLoggable("Paging", 2)) {
                    z = true;
                }
                if (z) {
                    Log.v("Paging", "Sent " + ef4Var, null);
                }
                return nm6.a;
        }
    }
}
