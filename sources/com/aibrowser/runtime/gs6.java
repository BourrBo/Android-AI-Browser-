package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gs6 {
    public final hs6 a = new hs6();

    public final void a(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        hs6 hs6Var = this.a;
        if (hs6Var.d) {
            hs6.a(autoCloseable);
            return;
        }
        synchronized (hs6Var.a) {
            autoCloseable2 = (AutoCloseable) hs6Var.b.put(str, autoCloseable);
        }
        hs6.a(autoCloseable2);
    }

    public final void b() {
        hs6 hs6Var = this.a;
        if (!hs6Var.d) {
            hs6Var.d = true;
            synchronized (hs6Var.a) {
                try {
                    Iterator it = hs6Var.b.values().iterator();
                    while (it.hasNext()) {
                        hs6.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = hs6Var.c.iterator();
                    while (it2.hasNext()) {
                        hs6.a((AutoCloseable) it2.next());
                    }
                    hs6Var.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d();
    }

    public final AutoCloseable c(String str) {
        AutoCloseable autoCloseable;
        hs6 hs6Var = this.a;
        synchronized (hs6Var.a) {
            autoCloseable = (AutoCloseable) hs6Var.b.get(str);
        }
        return autoCloseable;
    }

    public void d() {
    }
}
