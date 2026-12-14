package com.aibrowser.runtime;

import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class q40 extends gs6 {
    public Executor b;
    public k40 c;
    public m40 d;
    public o e;
    public eh0 f;
    public sj3 g;
    public p40 h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public it3 n;
    public it3 o;
    public it3 p;
    public it3 q;
    public it3 r;
    public it3 s;
    public int t = 0;
    public it3 u;
    public it3 v;

    public static void g(it3 it3Var, Object obj) {
        boolean z;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            it3Var.e(obj);
            return;
        }
        synchronized (it3Var.a) {
            z = it3Var.f == it3.k;
            it3Var.f = obj;
        }
        if (z) {
            iw iwVarG = iw.G();
            mc mcVar = it3Var.j;
            ob1 ob1Var = iwVarG.c;
            if (ob1Var.e == null) {
                synchronized (ob1Var.c) {
                    try {
                        if (ob1Var.e == null) {
                            ob1Var.e = ff8.a(Looper.getMainLooper());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            ob1Var.e.post(mcVar);
        }
    }

    public final void e(int i) {
        it3 it3Var = this.u;
        if (it3Var == null) {
            it3Var = new it3();
            this.u = it3Var;
        }
        g(it3Var, Integer.valueOf(i));
    }

    public final void f(boolean z) {
        it3 it3Var = this.r;
        if (it3Var == null) {
            it3Var = new it3();
            this.r = it3Var;
        }
        g(it3Var, Boolean.valueOf(z));
    }
}
