package com.aibrowser.runtime;

import android.app.Application;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class s4 implements ha2 {
    public volatile u41 k;
    public final Object l = new Object();
    public final o62 m;
    public final p5 n;
    public ex0 o;

    public s4(o62 o62Var) {
        this.m = o62Var;
        this.n = new p5(o62Var);
    }

    public final u41 a() {
        String str;
        o62 o62Var = this.m;
        if (o62Var.getApplication() instanceof ha2) {
            w41 w41Var = (w41) ((r4) pj6.b0(this.n, r4.class));
            return new u41(w41Var.a, w41Var.b);
        }
        if (Application.class.equals(o62Var.getApplication().getClass())) {
            str = "Did you forget to specify your Application's class name in your manifest's <application />'s android:name attribute?";
        } else {
            str = "Found: " + o62Var.getApplication().getClass();
        }
        throw new IllegalStateException("Hilt Activity must be attached to an @HiltAndroidApp Application. ".concat(str));
    }

    public final void b() {
        p5 p5Var = this.n;
        o62 o62Var = p5Var.k;
        l5 l5Var = new l5(p5Var.l, (byte) 0);
        ms6 ms6VarF = o62Var.f();
        o31 o31VarY = hq2.y(o62Var);
        o31VarY.getClass();
        u51 u51Var = new u51(ms6VarF, l5Var, o31VarY);
        gy2 gy2VarB = f35.a.b(n5.class);
        String strQ = gy2VarB.q();
        if (strQ == null) {
            lw.n("Local and anonymous classes can not be ViewModels");
            return;
        }
        ex0 ex0Var = ((n5) u51Var.t(gy2VarB, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strQ))).c;
        this.o = ex0Var;
        if (((bt3) ex0Var.b) == null) {
            bt3 bt3VarE = this.m.e();
            if (ex0Var.a) {
                ex0Var.b = bt3VarE;
            } else {
                lw.r("setExtras should only be called for an Activity that extends ComponentActivity");
            }
        }
    }

    @Override // com.aibrowser.runtime.ha2
    public final Object c() {
        if (this.k == null) {
            synchronized (this.l) {
                try {
                    if (this.k == null) {
                        this.k = a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.k;
    }
}
