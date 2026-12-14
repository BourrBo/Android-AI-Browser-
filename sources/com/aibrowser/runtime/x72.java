package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class x72 {
    public final Executor a;
    public final pu0 b;
    public final Object c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final j0 h;

    public x72(Executor executor, pu0 pu0Var) {
        executor.getClass();
        this.a = executor;
        this.b = pu0Var;
        this.c = new Object();
        this.g = new ArrayList();
        this.h = new j0(this, (byte) 6);
    }

    public final void a() {
        synchronized (this.c) {
            try {
                this.f = true;
                Iterator it = this.g.iterator();
                while (it.hasNext()) {
                    ((z72) it.next()).a();
                }
                this.g.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
