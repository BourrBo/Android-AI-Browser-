package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class f84 implements AutoCloseable {
    public final n8 k;
    public boolean m;
    public boolean o;
    public final LinkedHashSet l = new LinkedHashSet();
    public boolean n = true;

    public f84(n8 n8Var) {
        this.k = n8Var;
    }

    public final void a(k82 k82Var) throws Throwable {
        Object a65Var;
        Iterator it = is0.j1(this.l).iterator();
        Throwable th = null;
        while (it.hasNext()) {
            try {
                k82Var.A((j84) it.next());
                a65Var = nm6.a;
            } catch (Throwable th2) {
                a65Var = new a65(th2);
            }
            Throwable thA = b65.a(a65Var);
            if (thA != null) {
                if (th == null) {
                    th = thA;
                } else {
                    oh8.a(th, thA);
                }
            }
        }
        if (th != null) {
            throw th;
        }
    }

    public final void b() {
        if (this.o) {
            this.o = false;
            a(new ov3((byte) 11));
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Object a65Var;
        LinkedHashSet linkedHashSet = this.l;
        this.m = true;
        this.o = false;
        try {
            Throwable th = null;
            for (j84 j84Var : is0.j1(linkedHashSet)) {
                try {
                    j84Var.getClass();
                    j84Var.close();
                    a65Var = nm6.a;
                } catch (Throwable th2) {
                    a65Var = new a65(th2);
                }
                Throwable thA = b65.a(a65Var);
                if (thA != null) {
                    if (th == null) {
                        th = thA;
                    } else {
                        oh8.a(th, thA);
                    }
                }
            }
            if (th != null) {
                throw th;
            }
            linkedHashSet.clear();
        } catch (Throwable th3) {
            linkedHashSet.clear();
            throw th3;
        }
    }

    public final void d() throws Throwable {
        if (this.m) {
            return;
        }
        this.o = true;
        a(new ov3((byte) 12));
    }

    public final void j(final boolean z) {
        if (this.m || this.n == z) {
            return;
        }
        this.n = z;
        a(new k82() { // from class: com.aibrowser.runtime.e84
            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                j84 j84Var = (j84) obj;
                j84Var.getClass();
                i84 i84Var = j84Var.l;
                if (i84Var != null) {
                    if (!i84Var.b) {
                        i84Var = null;
                    }
                    if (i84Var != null) {
                        if (!z) {
                            i84Var.h = true;
                        } else if (i84Var.h) {
                            j84Var.a(i84Var, new si2((byte) 24));
                        }
                    }
                }
                return nm6.a;
            }
        });
    }
}
