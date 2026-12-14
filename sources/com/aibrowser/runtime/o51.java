package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class o51 {
    public static final gs4 b = new gs4("authenticated_app_lock_payload");
    public final Context a;

    public o51(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(h11 h11Var) {
        l51 l51Var;
        if (h11Var instanceof l51) {
            l51Var = (l51) h11Var;
            int i = l51Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                l51Var.m = i - Integer.MIN_VALUE;
            } else {
                l51Var = new l51(this, h11Var);
            }
        } else {
            l51Var = new l51(this, h11Var);
        }
        Object objS = l51Var.k;
        int i2 = l51Var.m;
        if (i2 == 0) {
            et2.M(objS);
            e12 data = ((k51) mr1.b.a(mr1.a[0], this.a)).getData();
            l51Var.m = 1;
            objS = b91.s(data, l51Var);
            e31 e31Var = e31.k;
            if (objS == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(objS);
        }
        return ((yt3) objS).c(b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, h11 h11Var) {
        m51 m51Var;
        if (h11Var instanceof m51) {
            m51Var = (m51) h11Var;
            int i = m51Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                m51Var.m = i - Integer.MIN_VALUE;
            } else {
                m51Var = new m51(this, h11Var);
            }
        } else {
            m51Var = new m51(this, h11Var);
        }
        Object obj = m51Var.k;
        int i2 = m51Var.m;
        g11 g11Var = null;
        if (i2 == 0) {
            et2.M(obj);
            k51 k51Var = (k51) mr1.b.a(mr1.a[0], this.a);
            n51 n51Var = new n51(str, g11Var, (byte) 0);
            m51Var.m = 1;
            Object objG = hw2.g(k51Var, n51Var, m51Var);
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
