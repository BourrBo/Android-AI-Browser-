package com.aibrowser.runtime;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ii0 extends FilterOutputStream {
    public final ArrayList k;
    public final ki0 l;
    public final sd5 m;
    public td5 n;

    public ii0(ArrayList arrayList, ki0 ki0Var, sy4 sy4Var, sd5 sd5Var) {
        super(sy4Var);
        this.k = arrayList;
        this.l = ki0Var;
        this.m = sd5Var;
        if (arrayList.isEmpty()) {
            this.n = null;
        } else {
            sd5Var.getClass();
            this.n = new td5(sd5Var);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ArrayList arrayList = this.k;
        try {
            if (this.n != null) {
                try {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ry4 ry4Var = new ry4(this.n);
                        ki0 ki0Var = this.l;
                        if (size == 0) {
                            try {
                                bz1 bz1Var = (bz1) arrayList.get(size);
                                OutputStream outputStream = ((FilterOutputStream) this).out;
                                bz1Var.getClass();
                                tm6 tm6Var = new tm6();
                                tm6Var.k = Collections.unmodifiableMap(ki0Var.k);
                                bz1Var.c(ry4Var, outputStream, tm6Var);
                            } catch (Throwable th) {
                                ry4Var.close();
                                throw th;
                            }
                        } else {
                            sd5 sd5Var = this.m;
                            sd5Var.getClass();
                            td5 td5Var = new td5(sd5Var);
                            try {
                                sy4 sy4Var = new sy4(td5Var);
                                try {
                                    bz1 bz1Var2 = (bz1) arrayList.get(size);
                                    bz1Var2.getClass();
                                    tm6 tm6Var2 = new tm6();
                                    tm6Var2.k = Collections.unmodifiableMap(ki0Var.k);
                                    bz1Var2.c(ry4Var, sy4Var, tm6Var2);
                                    sy4Var.close();
                                    td5 td5Var2 = this.n;
                                    try {
                                        this.n = td5Var;
                                        td5Var2.close();
                                    } catch (Throwable th2) {
                                        th = th2;
                                        td5Var = td5Var2;
                                        td5Var.close();
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    sy4Var.close();
                                    throw th3;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                        ry4Var.close();
                    }
                    this.n.close();
                    this.n = null;
                } catch (Throwable th5) {
                    this.n.close();
                    this.n = null;
                    throw th5;
                }
            }
            super.close();
        } catch (Throwable th6) {
            super.close();
            throw th6;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        if (this.n == null) {
            super.flush();
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        td5 td5Var = this.n;
        if (td5Var != null) {
            td5Var.write(bArr);
        } else {
            super.write(bArr);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        td5 td5Var = this.n;
        if (td5Var != null) {
            td5Var.write(bArr, i, i2);
        } else {
            super.write(bArr, i, i2);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        td5 td5Var = this.n;
        if (td5Var != null) {
            td5Var.write(i);
        } else {
            super.write(i);
        }
    }
}
