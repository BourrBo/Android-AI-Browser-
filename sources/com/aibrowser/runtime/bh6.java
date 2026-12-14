package com.aibrowser.runtime;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bh6 {
    public static volatile c51 e;
    public final jr0 a;
    public final jr0 b;
    public final ab1 c;
    public final zz d;

    public bh6(jr0 jr0Var, jr0 jr0Var2, ab1 ab1Var, zz zzVar, o oVar) {
        this.a = jr0Var;
        this.b = jr0Var2;
        this.c = ab1Var;
        this.d = zzVar;
        ((Executor) oVar.l).execute(new mc(oVar, (byte) 12));
    }

    public static bh6 a() {
        c51 c51Var = e;
        if (c51Var != null) {
            return (bh6) c51Var.o.get();
        }
        lw.r("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (bh6.class) {
                try {
                    if (e == null) {
                        u95 u95Var = new u95((byte) 16, false);
                        context.getClass();
                        u95Var.l = context;
                        e = u95Var.R();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final os5 c(cg0 cg0Var) {
        Set setUnmodifiableSet = cg0Var instanceof cg0 ? Collections.unmodifiableSet(cg0.d) : Collections.singleton(new cr1("proto"));
        cg0Var.getClass();
        String str = cg0Var.a;
        String str2 = cg0Var.b;
        if (str2 == null) {
            str2 = "";
        }
        return new os5(setUnmodifiableSet, new h00("cct", ("1$" + str + "\\" + str2).getBytes(Charset.forName("UTF-8")), ot4.k), this);
    }
}
