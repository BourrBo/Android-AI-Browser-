package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ws3 extends w45 {
    public static final im3 f;
    public static final im3 g;
    public static final byte[] h;
    public static final byte[] i;
    public static final byte[] j;
    public final xf0 b;
    public final List c;
    public final im3 d;
    public long e;

    static {
        m35 m35Var = im3.d;
        f = oq8.a("multipart/mixed");
        oq8.a("multipart/alternative");
        oq8.a("multipart/digest");
        oq8.a("multipart/parallel");
        g = oq8.a("multipart/form-data");
        h = new byte[]{58, 32};
        i = new byte[]{13, 10};
        j = new byte[]{45, 45};
    }

    public ws3(xf0 xf0Var, im3 im3Var, List list) {
        im3Var.getClass();
        this.b = xf0Var;
        this.c = list;
        m35 m35Var = im3.d;
        this.d = oq8.a(im3Var + "; boundary=" + xf0Var.s());
        this.e = -1L;
    }

    @Override // com.aibrowser.runtime.w45
    public final long a() throws Throwable {
        long j2 = this.e;
        if (j2 != -1) {
            return j2;
        }
        long jE = e(null, true);
        this.e = jE;
        return jE;
    }

    @Override // com.aibrowser.runtime.w45
    public final im3 b() {
        return this.d;
    }

    @Override // com.aibrowser.runtime.w45
    public final boolean c() {
        List list = this.c;
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((vs3) it.next()).b.c()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.w45
    public final void d(nz4 nz4Var) throws Throwable {
        e(nz4Var, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long e(nz4 nz4Var, boolean z) throws Throwable {
        id0 id0Var;
        vd0 id0Var2;
        if (z) {
            id0Var2 = new id0();
            id0Var = id0Var2;
        } else {
            id0Var = 0;
            id0Var2 = nz4Var;
        }
        List list = this.c;
        int size = list.size();
        long j2 = 0;
        int i2 = 0;
        while (true) {
            xf0 xf0Var = this.b;
            byte[] bArr = j;
            byte[] bArr2 = i;
            if (i2 >= size) {
                id0Var2.getClass();
                id0Var2.write(bArr);
                id0Var2.a0(xf0Var);
                id0Var2.write(bArr);
                id0Var2.write(bArr2);
                if (!z) {
                    return j2;
                }
                id0Var.getClass();
                long j3 = j2 + id0Var.l;
                id0Var.a();
                return j3;
            }
            vs3 vs3Var = (vs3) list.get(i2);
            he2 he2Var = vs3Var.a;
            w45 w45Var = vs3Var.b;
            id0Var2.getClass();
            id0Var2.write(bArr);
            id0Var2.a0(xf0Var);
            id0Var2.write(bArr2);
            int size2 = he2Var.size();
            for (int i3 = 0; i3 < size2; i3++) {
                id0Var2.A(ki6.c(he2Var, i3)).write(h).A(ki6.e(he2Var, i3)).write(bArr2);
            }
            im3 im3VarB = w45Var.b();
            if (im3VarB != null) {
                id0Var2.A("Content-Type: ").A(im3VarB.a).write(bArr2);
            }
            long jA = w45Var.a();
            if (jA == -1 && z) {
                id0Var.getClass();
                id0Var.a();
                return -1L;
            }
            id0Var2.write(bArr2);
            if (z) {
                j2 += jA;
            } else {
                nz4 nz4Var2 = new nz4(new us3(id0Var2));
                try {
                    w45Var.d(nz4Var2);
                    nz4Var2.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        t60.r(nz4Var2, th);
                        throw th2;
                    }
                }
            }
            id0Var2.write(bArr2);
            i2++;
        }
    }
}
