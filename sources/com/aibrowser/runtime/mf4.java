package com.aibrowser.runtime;

import android.os.Build;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mf4 {
    public final jg4 a;
    public final kg4 b;
    public final eh0 c = new eh0((byte) 26);
    public final eh0 d = new eh0((byte) 26);
    public final e12 e = yu7.e(new r12(7, null, this));

    public mf4(jg4 jg4Var, kg4 kg4Var) {
        this.a = jg4Var;
        this.b = kg4Var;
    }

    public static void b(mf4 mf4Var) {
        mf4Var.c.l0(new gf4(true, hf4.e));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(bh4 bh4Var, h11 h11Var) throws Exception {
        kf4 kf4Var;
        if (h11Var instanceof kf4) {
            kf4Var = (kf4) h11Var;
            int i = kf4Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                kf4Var.n = i - Integer.MIN_VALUE;
            } else {
                kf4Var = new kf4(this, h11Var);
            }
        } else {
            kf4Var = new kf4(this, h11Var);
        }
        Object objA = kf4Var.l;
        e31 e31Var = e31.k;
        int i2 = kf4Var.n;
        if (i2 == 0) {
            et2.M(objA);
            jg4 jg4Var = this.a;
            kf4Var.k = bh4Var;
            kf4Var.n = 1;
            objA = jg4Var.A(kf4Var);
            if (objA == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bh4Var = kf4Var.k;
            et2.M(objA);
        }
        bh4 bh4Var2 = (bh4) objA;
        if (bh4Var2 == bh4Var) {
            lw.r("An instance of PagingSource was re-used when Pager expected to create a new\ninstance. Ensure that the pagingSourceFactory passed to Pager always returns a\nnew instance of PagingSource.");
            return null;
        }
        Class<mf4> cls = mf4.class;
        bh4Var2.d(new n8(0, this, cls, "invalidate", "invalidate()V", 0, (byte) 29));
        if (bh4Var != null) {
            lf4 lf4Var = new lf4(0, this, cls, "invalidate", "invalidate()V", 0, (byte) 0);
            ld1 ld1Var = bh4Var.a;
            synchronized (((ce5) ld1Var.e)) {
                ((ArrayList) ld1Var.c).remove(lf4Var);
            }
        }
        if (bh4Var != null) {
            bh4Var.b();
        }
        if (Build.ID != null && Log.isLoggable("Paging", 3)) {
            Log.d("Paging", "Generated new PagingSource " + bh4Var2, null);
        }
        return bh4Var2;
    }
}
