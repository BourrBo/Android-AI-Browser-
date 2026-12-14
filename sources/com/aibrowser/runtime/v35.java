package com.aibrowser.runtime;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class v35 {
    public Set a;
    public rx0 b;
    public final nu3 c;
    public eu3 d;
    public nu3 e;
    public final nu3 f;
    public final nu3 g;
    public eu3 h;
    public du3 i;
    public ArrayList j;
    public eu3 k;

    public v35() {
        nu3 nu3Var = new nu3(0, new ea2[16]);
        this.c = nu3Var;
        eu3 eu3Var = hd5.a;
        this.d = new eu3();
        this.e = nu3Var;
        this.f = new nu3(0, new Object[16]);
        this.g = new nu3(0, new z72[16]);
    }

    public static final boolean f(ea2 ea2Var, nu3 nu3Var) {
        Object[] objArr = nu3Var.k;
        int i = nu3Var.m;
        for (int i2 = 0; i2 < i; i2++) {
            w35 w35Var = ((ea2) objArr[i2]).a;
            if (w35Var instanceof ok4) {
                nu3 nu3VarA = ((ok4) w35Var).a();
                if (nu3VarA.j(ea2Var) || f(ea2Var, nu3VarA)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void a() {
        this.a = null;
        this.b = null;
        nu3 nu3Var = this.c;
        nu3Var.g();
        this.d.b();
        this.e = nu3Var;
        this.f.g();
        this.g.g();
        this.h = null;
        this.i = null;
        this.j = null;
    }

    public final void b() {
        Set set = this.a;
        if (set == null || set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                w35 w35Var = (w35) it.next();
                it.remove();
                w35Var.c();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0062 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            r7 = this;
            java.util.Set r0 = r7.a
            if (r0 != 0) goto L6
            goto La4
        L6:
            r1 = 0
            r7.k = r1
            com.aibrowser.runtime.nu3 r1 = r7.f
            int r2 = r1.m
            r3 = 20
            if (r2 == 0) goto L67
            java.lang.String r2 = "Compose:onForgotten"
            android.os.Trace.beginSection(r2)
            com.aibrowser.runtime.eu3 r2 = r7.h     // Catch: java.lang.Throwable -> L62
            int r4 = r1.m     // Catch: java.lang.Throwable -> L62
            int r4 = r4 + (-1)
        L1c:
            r5 = -1
            if (r5 >= r4) goto L5e
            java.lang.Object[] r5 = r1.k     // Catch: java.lang.Throwable -> L62
            r5 = r5[r4]     // Catch: java.lang.Throwable -> L62
            boolean r6 = r5 instanceof com.aibrowser.runtime.ea2     // Catch: java.lang.Throwable -> L33
            if (r6 == 0) goto L35
            r6 = r5
            com.aibrowser.runtime.ea2 r6 = (com.aibrowser.runtime.ea2) r6     // Catch: java.lang.Throwable -> L33
            com.aibrowser.runtime.w35 r6 = r6.a     // Catch: java.lang.Throwable -> L33
            r0.remove(r6)     // Catch: java.lang.Throwable -> L33
            r6.e()     // Catch: java.lang.Throwable -> L33
            goto L35
        L33:
            r0 = move-exception
            goto L51
        L35:
            boolean r6 = r5 instanceof com.aibrowser.runtime.mw0     // Catch: java.lang.Throwable -> L33
            if (r6 == 0) goto L4e
            if (r2 == 0) goto L48
            boolean r6 = r2.c(r5)     // Catch: java.lang.Throwable -> L33
            if (r6 == 0) goto L48
            r6 = r5
            com.aibrowser.runtime.mw0 r6 = (com.aibrowser.runtime.mw0) r6     // Catch: java.lang.Throwable -> L33
            r6.c()     // Catch: java.lang.Throwable -> L33
            goto L4e
        L48:
            r6 = r5
            com.aibrowser.runtime.mw0 r6 = (com.aibrowser.runtime.mw0) r6     // Catch: java.lang.Throwable -> L33
            r6.d()     // Catch: java.lang.Throwable -> L33
        L4e:
            int r4 = r4 + (-1)
            goto L1c
        L51:
            com.aibrowser.runtime.rx0 r7 = r7.b     // Catch: java.lang.Throwable -> L62
            if (r7 == 0) goto L5d
            com.aibrowser.runtime.f8 r1 = new com.aibrowser.runtime.f8     // Catch: java.lang.Throwable -> L62
            r1.<init>(r7, r5, r3)     // Catch: java.lang.Throwable -> L62
            com.aibrowser.runtime.jd8.b(r0, r1)     // Catch: java.lang.Throwable -> L62
        L5d:
            throw r0     // Catch: java.lang.Throwable -> L62
        L5e:
            android.os.Trace.endSection()
            goto L67
        L62:
            r7 = move-exception
            android.os.Trace.endSection()
            throw r7
        L67:
            com.aibrowser.runtime.nu3 r0 = r7.c
            int r1 = r0.m
            if (r1 == 0) goto La4
            java.lang.String r1 = "Compose:onRemembered"
            android.os.Trace.beginSection(r1)
            java.util.Set r1 = r7.a     // Catch: java.lang.Throwable -> L9f
            if (r1 != 0) goto L77
            goto L9b
        L77:
            java.lang.Object[] r2 = r0.k     // Catch: java.lang.Throwable -> L9f
            int r0 = r0.m     // Catch: java.lang.Throwable -> L9f
            r4 = 0
        L7c:
            if (r4 >= r0) goto L9b
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L9f
            com.aibrowser.runtime.ea2 r5 = (com.aibrowser.runtime.ea2) r5     // Catch: java.lang.Throwable -> L9f
            com.aibrowser.runtime.w35 r6 = r5.a     // Catch: java.lang.Throwable -> L9f
            r1.remove(r6)     // Catch: java.lang.Throwable -> L9f
            r6.f()     // Catch: java.lang.Throwable -> L8d
            int r4 = r4 + 1
            goto L7c
        L8d:
            r0 = move-exception
            com.aibrowser.runtime.rx0 r7 = r7.b     // Catch: java.lang.Throwable -> L9f
            if (r7 == 0) goto L9a
            com.aibrowser.runtime.f8 r1 = new com.aibrowser.runtime.f8     // Catch: java.lang.Throwable -> L9f
            r1.<init>(r7, r5, r3)     // Catch: java.lang.Throwable -> L9f
            com.aibrowser.runtime.jd8.b(r0, r1)     // Catch: java.lang.Throwable -> L9f
        L9a:
            throw r0     // Catch: java.lang.Throwable -> L9f
        L9b:
            android.os.Trace.endSection()
            return
        L9f:
            r7 = move-exception
            android.os.Trace.endSection()
            throw r7
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.v35.c():void");
    }

    public final void d() {
        nu3 nu3Var = this.g;
        if (nu3Var.m != 0) {
            Trace.beginSection("Compose:sideeffects");
            try {
                Object[] objArr = nu3Var.k;
                int i = nu3Var.m;
                for (int i2 = 0; i2 < i; i2++) {
                    ((z72) objArr[i2]).a();
                }
                nu3Var.g();
            } finally {
                Trace.endSection();
            }
        }
    }

    public final void e(ea2 ea2Var) {
        if (!this.d.c(ea2Var)) {
            eu3 eu3Var = this.k;
            if (eu3Var == null || !eu3Var.c(ea2Var)) {
                this.f.b(ea2Var);
                return;
            }
            return;
        }
        this.d.l(ea2Var);
        if (!this.e.j(ea2Var)) {
            nu3 nu3Var = this.c;
            if (!nu3Var.j(ea2Var)) {
                f(ea2Var, nu3Var);
            }
        }
        Set set = this.a;
        if (set == null) {
            return;
        }
        set.add(ea2Var.a);
    }

    public final void g(Set set, rx0 rx0Var) {
        a();
        this.a = set;
        this.b = rx0Var;
    }
}
