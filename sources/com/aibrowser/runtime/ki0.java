package com.aibrowser.runtime;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ki0 extends vh0 implements Closeable {
    public td5 l;
    public final sd5 m;
    public boolean n;

    public ki0(sd5 sd5Var) {
        y0(ci0.M2, 0);
        this.m = sd5Var == null ? sd5.d() : sd5Var;
    }

    public final void E0() throws IOException {
        td5 td5Var = this.l;
        if (td5Var == null || td5Var.l != null) {
            return;
        }
        lw.u("COSStream has been closed and cannot be read. Perhaps its enclosing PDDocument has been closed?");
    }

    public final ai0 F0(o91 o91Var) throws IOException {
        ki0 ki0Var;
        o91 o91Var2;
        InputStream byteArrayInputStream;
        E0();
        if (this.n) {
            lw.r("Cannot read while there is an open stream writer");
            return null;
        }
        td5 td5Var = this.l;
        sd5 sd5Var = this.m;
        if (td5Var == null) {
            sd5Var.getClass();
            this.l = new td5(sd5Var);
        }
        ry4 ry4Var = new ry4(this.l);
        ArrayList arrayListJ0 = J0();
        int i = ai0.l;
        if (arrayListJ0.isEmpty()) {
            return new ai0(ry4Var, Collections.EMPTY_LIST);
        }
        ArrayList arrayList = new ArrayList(arrayListJ0.size());
        if (arrayListJ0.size() > 1 && new HashSet(arrayListJ0).size() != arrayListJ0.size()) {
            lw.u("Duplicate");
            return null;
        }
        InputStream inputStream = ry4Var;
        int i2 = 0;
        while (i2 < arrayListJ0.size()) {
            if (sd5Var != null) {
                td5 td5Var2 = new td5(sd5Var);
                ki0Var = this;
                o91Var2 = o91Var;
                arrayList.add(((bz1) arrayListJ0.get(i2)).b(inputStream, new sy4(td5Var2), ki0Var, i2, o91Var2));
                byteArrayInputStream = new zh0(td5Var2, td5Var2);
            } else {
                ki0Var = this;
                o91Var2 = o91Var;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                arrayList.add(((bz1) arrayListJ0.get(i2)).b(inputStream, byteArrayOutputStream, ki0Var, i2, o91Var2));
                byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
            }
            inputStream = byteArrayInputStream;
            i2++;
            this = ki0Var;
            o91Var = o91Var2;
        }
        return new ai0(inputStream, arrayList);
    }

    public final ji0 G0(th0 th0Var) throws IOException {
        E0();
        if (this.n) {
            lw.r("Cannot have more than one open stream writer.");
            return null;
        }
        if (th0Var != null) {
            z0(ci0.F1, th0Var);
        }
        wk8.b(this.l);
        sd5 sd5Var = this.m;
        sd5Var.getClass();
        this.l = new td5(sd5Var);
        ii0 ii0Var = new ii0(J0(), this, new sy4(this.l), sd5Var);
        this.n = true;
        return new ji0(this, ii0Var, (byte) 0);
    }

    public final ry4 H0() {
        E0();
        if (this.n) {
            lw.r("Cannot read while there is an open stream writer");
            return null;
        }
        if (this.l == null) {
            sd5 sd5Var = this.m;
            sd5Var.getClass();
            this.l = new td5(sd5Var);
        }
        return new ry4(this.l);
    }

    public final ji0 I0() throws IOException {
        E0();
        if (this.n) {
            lw.r("Cannot have more than one open stream writer.");
            return null;
        }
        wk8.b(this.l);
        sd5 sd5Var = this.m;
        sd5Var.getClass();
        this.l = new td5(sd5Var);
        this.n = true;
        return new ji0(this, new sy4(this.l), (byte) 1);
    }

    public final ArrayList J0() throws IOException {
        th0 th0VarL0 = l0(ci0.F1);
        if (th0VarL0 instanceof ci0) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(cz1.b.a((ci0) th0VarL0));
            return arrayList;
        }
        if (!(th0VarL0 instanceof rh0)) {
            return new ArrayList();
        }
        rh0 rh0Var = (rh0) th0VarL0;
        ArrayList arrayList2 = rh0Var.k;
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        for (int i = 0; i < arrayList2.size(); i++) {
            th0 th0VarG0 = rh0Var.g0(i);
            if (!(th0VarG0 instanceof ci0)) {
                throw new IOException("Forbidden type in filter array: ".concat(th0VarG0 == null ? "null" : th0VarG0.getClass().getName()));
            }
            arrayList3.add(cz1.b.a((ci0) th0VarG0));
        }
        return arrayList3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        td5 td5Var = this.l;
        if (td5Var != null) {
            td5Var.close();
        }
    }
}
