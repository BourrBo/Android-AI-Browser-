package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d04 {
    public final hf5 a;
    public final o82 b;
    public wc1 c;
    public boolean d;
    public final ba1 e = new ba1();

    public d04(hf5 hf5Var, o82 o82Var, wc1 wc1Var) {
        this.a = hf5Var;
        this.b = o82Var;
        this.c = wc1Var;
    }

    public static void a(to4 to4Var) {
        List list = to4Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((ap4) list.get(i)).a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(o82 o82Var, h11 h11Var) {
        c04 c04Var;
        if (h11Var instanceof c04) {
            c04Var = (c04) h11Var;
            int i = c04Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                c04Var.m = i - Integer.MIN_VALUE;
            } else {
                c04Var = new c04(this, h11Var);
            }
        } else {
            c04Var = new c04(this, h11Var);
        }
        Object obj = c04Var.k;
        int i2 = c04Var.m;
        g11 g11Var = null;
        if (i2 == 0) {
            et2.M(obj);
            this.d = true;
            r12 r12Var = new r12(this, o82Var, g11Var, (byte) 4);
            c04Var.m = 1;
            x16 x16Var = new x16(c04Var, c04Var.getContext());
            Object objL = hq2.L(x16Var, true, x16Var, r12Var);
            e31 e31Var = e31.k;
            if (objL == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        this.d = false;
        return nm6.a;
    }
}
