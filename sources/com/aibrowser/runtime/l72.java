package com.aibrowser.runtime;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l72 implements yd2, jc5, ns6 {
    public final l62 k;
    public final ms6 l;
    public final f62 m;
    public ks6 n;
    public rd3 o = null;
    public gm2 p = null;

    public l72(l62 l62Var, ms6 ms6Var, f62 f62Var) {
        this.k = l62Var;
        this.l = ms6Var;
        this.m = f62Var;
    }

    public final void b() {
        if (this.o == null) {
            this.o = new rd3(this, true);
            ic5 ic5Var = new ic5(this, new ai(this, (byte) 29));
            this.p = new gm2(ic5Var);
            ic5Var.a();
            this.m.run();
        }
    }

    public final void c() {
        this.o.g(cd3.m);
    }

    @Override // com.aibrowser.runtime.yd2
    public final ks6 d() {
        Application application;
        l62 l62Var = this.k;
        ks6 ks6VarD = l62Var.d();
        if (ks6VarD != l62Var.b0) {
            this.n = ks6VarD;
            return ks6VarD;
        }
        ks6 ks6Var = this.n;
        if (ks6Var != null) {
            return ks6Var;
        }
        for (Context applicationContext = l62Var.a0().getApplicationContext(); applicationContext instanceof ContextWrapper; applicationContext = ((ContextWrapper) applicationContext).getBaseContext()) {
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                lc5 lc5Var = new lc5(application, l62Var, l62Var.p);
                this.n = lc5Var;
                return lc5Var;
            }
        }
        application = null;
        lc5 lc5Var2 = new lc5(application, l62Var, l62Var.p);
        this.n = lc5Var2;
        return lc5Var2;
    }

    @Override // com.aibrowser.runtime.yd2
    public final bt3 e() {
        Application application;
        l62 l62Var = this.k;
        Context applicationContext = l62Var.a0().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        bt3 bt3Var = new bt3(0);
        LinkedHashMap linkedHashMap = bt3Var.a;
        if (application != null) {
            linkedHashMap.put(js6.d, application);
        }
        linkedHashMap.put(y75.J, l62Var);
        linkedHashMap.put(y75.K, this);
        Bundle bundle = l62Var.p;
        if (bundle != null) {
            linkedHashMap.put(y75.L, bundle);
        }
        return bt3Var;
    }

    @Override // com.aibrowser.runtime.ns6
    public final ms6 f() {
        b();
        return this.l;
    }

    @Override // com.aibrowser.runtime.jc5
    public final gm2 j() {
        b();
        return (gm2) this.p.l;
    }

    @Override // com.aibrowser.runtime.od3
    public final rd3 m() {
        b();
        return this.o;
    }
}
