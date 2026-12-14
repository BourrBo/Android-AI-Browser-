package com.aibrowser.runtime;

import android.content.Context;
import android.os.Build;
import com.aibrowser.app.MainActivity;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nc {
    public final eh0 a;
    public final kv b;
    public final xy5 c;
    public final mz4 d;
    public WeakReference e;
    public lc f;
    public final kc g;

    public nc(eh0 eh0Var, kv kvVar) {
        kvVar.getClass();
        this.a = eh0Var;
        this.b = kvVar;
        xy5 xy5VarM = rl3.m(Boolean.FALSE);
        this.c = xy5VarM;
        this.d = qp2.q(xy5VarM);
        this.e = new WeakReference(null);
        this.g = new kc(this, (byte) 0);
    }

    public final void a(MainActivity mainActivity) {
        rd3 rd3Var;
        if (this.e.get() == mainActivity) {
            return;
        }
        o62 o62Var = (o62) this.e.get();
        kc kcVar = this.g;
        if (o62Var != null && (rd3Var = o62Var.k) != null) {
            rd3Var.f(kcVar);
        }
        lc lcVar = this.f;
        if (lcVar != null) {
            lcVar.o(ln4.a);
        }
        this.e = new WeakReference(mainActivity);
        mainActivity.k.a(kcVar);
        e();
    }

    public final void b(o62 o62Var) {
        if (this.e.get() != o62Var) {
            return;
        }
        o62Var.k.f(this.g);
        this.e.clear();
        lc lcVar = this.f;
        if (lcVar != null) {
            lcVar.o(ln4.a);
        }
    }

    public final mz4 c() {
        return this.d;
    }

    public final void d(MainActivity mainActivity) {
        lc lcVar;
        kn4 kn4Var;
        if (!f(mainActivity) || (lcVar = this.f) == null || (kn4Var = (kn4) lcVar.o) == null) {
            return;
        }
        lcVar.o(kn4Var);
    }

    public final void e() {
        boolean z = false;
        try {
            if (new kr(new cw((Context) this.a.l, (byte) 1)).c((Build.VERSION.SDK_INT >= 30 ? 32768 : 0) | 15) == 0) {
                z = true;
            }
        } catch (Exception unused) {
        }
        this.c.j(null, Boolean.valueOf(z));
    }

    public final boolean f(o62 o62Var) {
        return this.e.get() == o62Var && !o62Var.isFinishing() && !o62Var.isDestroyed() && o62Var.k.i.compareTo(cd3.n) >= 0;
    }
}
