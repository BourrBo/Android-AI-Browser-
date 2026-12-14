package com.aibrowser.runtime;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class az0 implements va5, yu3 {
    public final va5 k;
    public final yu3 l;
    public u21 m;
    public Throwable n;
    public final zy0 o;

    public az0(va5 va5Var) {
        bv3 bv3Var = new bv3();
        va5Var.getClass();
        this.k = va5Var;
        this.l = bv3Var;
        this.o = new zy0(this);
    }

    @Override // com.aibrowser.runtime.va5
    public final boolean M() {
        return this.k.M();
    }

    @Override // com.aibrowser.runtime.yu3
    public final Object a(g11 g11Var) {
        return this.l.a(g11Var);
    }

    @Override // com.aibrowser.runtime.yu3
    public final void b(Object obj) {
        this.l.b(null);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        zy0 zy0Var = this.o;
        if (zy0Var != null) {
            zy0Var.e(-1);
        }
        this.k.close();
    }

    public final void d(StringBuilder sb) {
        int i;
        if (this.m == null && this.n == null) {
            sb.append("\t\tStatus: Free connection");
            sb.append('\n');
        } else {
            sb.append("\t\tStatus: Acquired connection");
            sb.append('\n');
            u21 u21Var = this.m;
            if (u21Var != null) {
                sb.append("\t\tCoroutine: " + u21Var);
                sb.append('\n');
            }
            Throwable th = this.n;
            if (th != null) {
                sb.append("\t\tAcquired:");
                sb.append('\n');
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter(stringWriter);
                th.printStackTrace(printWriter);
                printWriter.flush();
                String string = stringWriter.toString();
                string.getClass();
                Iterator it = is0.A0(1, j06.t0(string)).iterator();
                while (it.hasNext()) {
                    sb.append("\t\t" + ((String) it.next()));
                    sb.append('\n');
                }
            }
        }
        if (this.o != null) {
            StringBuilder sb2 = new StringBuilder("\t\tPrepared Statement Cache Size: ");
            zy0 zy0Var = this.o;
            synchronized (zy0Var.c) {
                i = zy0Var.d;
            }
            sb2.append(i);
            sb.append(sb2.toString());
            sb.append('\n');
        }
    }

    @Override // com.aibrowser.runtime.va5
    public final ab5 d0(String str) {
        str.getClass();
        zy0 zy0Var = this.o;
        if (zy0Var == null) {
            return this.k.d0(str);
        }
        Object objC = zy0Var.c(str);
        objC.getClass();
        return new z30((ab5) objC, (byte) 1);
    }

    public final String toString() {
        return this.k.toString();
    }
}
