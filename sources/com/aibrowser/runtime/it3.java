package com.aibrowser.runtime;

import android.os.Looper;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class it3 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final jb5 b = new jb5();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final mc j;

    public it3() {
        Object obj = k;
        this.f = obj;
        this.j = new mc((Object) this, (byte) 7);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        iw.G().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        lw.r(ps4.l("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(hg3 hg3Var) {
        if (hg3Var.l) {
            if (!hg3Var.e()) {
                hg3Var.a(false);
                return;
            }
            int i = hg3Var.m;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            hg3Var.m = i2;
            hg3Var.k.O(this.e);
        }
    }

    public final void c(hg3 hg3Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (hg3Var != null) {
                b(hg3Var);
                hg3Var = null;
            } else {
                hb5 hb5VarA = this.b.a();
                while (hb5VarA.hasNext()) {
                    b((hg3) ((Map.Entry) hb5VarA.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(l62 l62Var, c24 c24Var) {
        a("observe");
        if (l62Var.m().i == cd3.k) {
            return;
        }
        gg3 gg3Var = new gg3(this, l62Var, c24Var);
        hg3 hg3Var = (hg3) this.b.b(c24Var, gg3Var);
        if (hg3Var != null && !hg3Var.d(l62Var)) {
            lw.n("Cannot add the same observer with different lifecycles");
        } else {
            if (hg3Var != null) {
                return;
            }
            l62Var.m().a(gg3Var);
        }
    }

    public final void e(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        c(null);
    }
}
