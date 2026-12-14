package com.aibrowser.runtime;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u07 {
    public static final eh0 i = new eh0("ClientTelemetry.API", new oz6(2), new qe0(17));
    public static final eh0 j = new eh0("ModuleInstall.API", new oz6(3), new qe0(17));
    public final Context a;
    public final String b;
    public final eh0 c;
    public final eo d;
    public final to e;
    public final int f;
    public final pc2 g;
    public final nc2 h;

    public u07(Context context, eh0 eh0Var, eo eoVar, ic2 ic2Var) {
        ip2.j("Null context is not permitted.", context);
        ip2.j("Api must not be null.", eh0Var);
        ip2.j("Settings must not be null; use Settings.DEFAULT_SETTINGS instead.", ic2Var);
        Context applicationContext = context.getApplicationContext();
        ip2.j("The provided context did not have an application context.", applicationContext);
        this.a = applicationContext;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : null;
        this.b = attributionTag;
        this.c = eh0Var;
        this.d = eoVar;
        this.e = new to(eh0Var, eoVar, attributionTag);
        nc2 nc2VarE = nc2.e(applicationContext);
        this.h = nc2VarE;
        this.f = nc2VarE.h.getAndIncrement();
        this.g = ic2Var.a;
        z07 z07Var = nc2VarE.m;
        z07Var.sendMessage(z07Var.obtainMessage(7, this));
    }

    public final oz5 a() {
        oz5 oz5Var = new oz5((byte) 9, false);
        Set set = Collections.EMPTY_SET;
        gx gxVar = (gx) oz5Var.l;
        if (gxVar == null) {
            gxVar = new gx(0);
            oz5Var.l = gxVar;
        }
        gxVar.addAll(set);
        Context context = this.a;
        oz5Var.n = context.getClass().getName();
        oz5Var.m = context.getPackageName();
        return oz5Var;
    }

    public pt8 b(t56 t56Var) {
        k56 k56Var = new k56();
        k56Var.c = (short) 0;
        k56Var.a = new tx1[]{bv7.a};
        k56Var.b = false;
        k56Var.d = new ln3((Object) t56Var, (byte) 23);
        return c(2, k56Var.a());
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    public final pt8 c(int i2, k56 k56Var) {
        c07 c07Var;
        l56 l56Var = new l56();
        pc2 pc2Var = this.g;
        nc2 nc2Var = this.h;
        nc2Var.getClass();
        short s = k56Var.c;
        if (s != 0) {
            to toVar = this.e;
            if (nc2Var.a()) {
                v95 v95Var = (v95) u95.T().l;
                boolean z = true;
                if (v95Var != null) {
                    if (v95Var.l) {
                        boolean z2 = v95Var.m;
                        uz6 uz6Var = (uz6) nc2Var.j.get(toVar);
                        if (uz6Var != null) {
                            fo foVar = uz6Var.d;
                            if (foVar instanceof com.google.android.gms.common.internal.a) {
                                com.google.android.gms.common.internal.a aVar = (com.google.android.gms.common.internal.a) foVar;
                                if (aVar.u == null || aVar.d()) {
                                    z = z2;
                                } else {
                                    yy0 yy0VarB = c07.b(uz6Var, aVar, s);
                                    if (yy0VarB != null) {
                                        uz6Var.n++;
                                        z = yy0VarB.m;
                                    }
                                }
                            }
                        } else {
                            z = z2;
                        }
                    }
                    c07Var = null;
                }
                c07Var = new c07(nc2Var, s, toVar, z ? System.currentTimeMillis() : 0L, z ? SystemClock.elapsedRealtime() : 0L);
            } else {
                c07Var = null;
            }
            if (c07Var != null) {
                pt8 pt8Var = l56Var.a;
                z07 z07Var = nc2Var.m;
                z07Var.getClass();
                rg rgVar = new rg(z07Var, (byte) 4);
                pt8Var.getClass();
                pt8Var.b.a(new y28(rgVar, c07Var));
                pt8Var.k();
            }
        }
        e07 e07Var = new e07(new p07(i2, k56Var, l56Var, pc2Var), nc2Var.i.get(), this);
        z07 z07Var2 = nc2Var.m;
        z07Var2.sendMessage(z07Var2.obtainMessage(4, e07Var));
        return l56Var.a;
    }
}
