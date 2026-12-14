package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l71 {
    public final Context a;
    public final u95 b;

    public l71(Context context) {
        this.a = context;
        this.b = new u95((Object) ((k51) is1.b.a(is1.a[0], context)).getData(), (byte) 17);
    }

    public final e12 a() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, h11 h11Var) {
        k71 k71Var;
        if (h11Var instanceof k71) {
            k71Var = (k71) h11Var;
            int i = k71Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                k71Var.m = i - Integer.MIN_VALUE;
            } else {
                k71Var = new k71(this, h11Var);
            }
        } else {
            k71Var = new k71(this, h11Var);
        }
        Object obj = k71Var.k;
        int i2 = k71Var.m;
        g11 g11Var = null;
        byte b = 1;
        if (i2 == 0) {
            et2.M(obj);
            k51 k51Var = (k51) is1.b.a(is1.a[0], this.a);
            n51 n51Var = new n51(str, g11Var, b);
            k71Var.m = 1;
            Object objG = hw2.g(k51Var, n51Var, k71Var);
            e31 e31Var = e31.k;
            if (objG == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        return nm6.a;
    }
}
