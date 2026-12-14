package com.aibrowser.runtime;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class x34 implements OnBackAnimationCallback {
    public final /* synthetic */ v34 a;

    public x34(v34 v34Var) {
        this.a = v34Var;
    }

    public final void onBackCancelled() {
        v34 v34Var = this.a;
        u51 u51Var = v34Var.a;
        if (u51Var == null) {
            lw.r("This input is not added to any dispatcher.");
            return;
        }
        if (!v34Var.b) {
            u51Var.m(v34Var, null);
        }
        lx3 lx3Var = (lx3) u51Var.l;
        if (v34Var.equals(lx3Var.h) && -1 == lx3Var.g) {
            ix3 ix3VarC = lx3Var.f;
            if (ix3VarC == null) {
                ix3VarC = lx3Var.c(-1);
            }
            lx3Var.f = null;
            lx3Var.g = 0;
            lx3Var.h = null;
            if (ix3VarC != null) {
                ix3VarC.a();
            }
            lx3Var.a.j(null, mx3.b);
        }
        v34Var.b = false;
    }

    public final void onBackInvoked() {
        this.a.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        gx3 gx3VarA = bs8.a(backEvent);
        v34 v34Var = this.a;
        u51 u51Var = v34Var.a;
        if (u51Var == null) {
            lw.r("This input is not added to any dispatcher.");
            return;
        }
        if (v34Var.b) {
            lx3 lx3Var = (lx3) u51Var.l;
            if (v34Var.equals(lx3Var.h) && -1 == lx3Var.g) {
                ix3 ix3VarC = lx3Var.f;
                if (ix3VarC == null) {
                    ix3VarC = lx3Var.c(-1);
                }
                if (ix3VarC != null) {
                    ix3VarC.c(gx3VarA);
                }
                lx3Var.a.j(null, new nx3(gx3VarA));
            }
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        gx3 gx3VarA = bs8.a(backEvent);
        v34 v34Var = this.a;
        u51 u51Var = v34Var.a;
        if (u51Var == null) {
            lw.r("This input is not added to any dispatcher.");
        } else {
            if (v34Var.b) {
                return;
            }
            u51Var.m(v34Var, gx3VarA);
            v34Var.b = true;
        }
    }
}
