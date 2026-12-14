package com.aibrowser.runtime;

import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sd5 implements Closeable {
    public File l;
    public RandomAccessFile m;
    public final BitSet o;
    public volatile byte[][] p;
    public final int q;
    public final int r;
    public final boolean s;
    public final boolean t;
    public volatile boolean u;
    public final Object k = new Object();
    public volatile int n = 0;

    public sd5(cn3 cn3Var) {
        BitSet bitSet = new BitSet();
        this.o = bitSet;
        this.u = false;
        boolean z = !cn3Var.a || cn3Var.c >= 0;
        this.t = z;
        this.s = z && cn3Var.b;
        long j = cn3Var.d;
        int iMin = Integer.MAX_VALUE;
        this.r = j > 0 ? (int) Math.min(2147483647L, j / 4096) : Integer.MAX_VALUE;
        if (cn3Var.a) {
            long j2 = cn3Var.c;
            if (j2 >= 0) {
                iMin = (int) Math.min(2147483647L, j2 / 4096);
            }
        } else {
            iMin = 0;
        }
        this.q = iMin;
        this.p = new byte[z ? iMin : 100000][];
        bitSet.set(0, this.p.length);
    }

    public static sd5 d() {
        try {
            return new sd5(new cn3(true, false, -1L));
        } catch (IOException e) {
            Log.e("PdfBox-Android", "Unexpected exception occurred creating main memory scratch file instance: " + e.getMessage());
            return null;
        }
    }

    public final void a() throws IOException {
        if (this.u) {
            lw.u("Scratch file already closed");
        }
    }

    public final void b() {
        synchronized (this.k) {
            try {
                a();
                if (this.n >= this.r) {
                    return;
                }
                if (this.s) {
                    RandomAccessFile randomAccessFile = this.m;
                    if (randomAccessFile == null) {
                        this.l = File.createTempFile("PDFBox", ".tmp", null);
                        try {
                            randomAccessFile = new RandomAccessFile(this.l, "rw");
                            this.m = randomAccessFile;
                        } catch (IOException e) {
                            if (!this.l.delete()) {
                                Log.w("PdfBox-Android", "Error deleting scratch file: " + this.l.getAbsolutePath());
                            }
                            throw e;
                        }
                    }
                    long length = randomAccessFile.length();
                    long j = (((long) this.n) - ((long) this.q)) * 4096;
                    if (j != length) {
                        throw new IOException("Expected scratch file size of " + j + " but found " + length + " in file " + this.l);
                    }
                    if (this.n + 16 > this.n) {
                        long j2 = 65536 + length;
                        this.m.setLength(j2);
                        if (j2 != this.m.length()) {
                            long filePointer = this.m.getFilePointer();
                            this.m.seek(length + 65535);
                            this.m.write(0);
                            this.m.seek(filePointer);
                            Log.d("PdfBox-Android", "fileLen after2:  " + j2 + ", raf length: " + this.m.length() + ", file length: " + this.l.length());
                        }
                        this.o.set(this.n, this.n + 16);
                    }
                } else if (!this.t) {
                    int length2 = this.p.length;
                    int iMin = (int) Math.min(((long) length2) * 2, 2147483647L);
                    if (iMin > length2) {
                        byte[][] bArr = new byte[iMin][];
                        System.arraycopy(this.p, 0, bArr, 0, length2);
                        this.p = bArr;
                        this.o.set(length2, iMin);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        synchronized (this.k) {
            try {
                if (this.u) {
                    return;
                }
                this.u = true;
                RandomAccessFile randomAccessFile = this.m;
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException e) {
                        e = e;
                    }
                }
                e = null;
                File file = this.l;
                if (file != null && !file.delete() && this.l.exists() && e == null) {
                    e = new IOException("Error deleting scratch file: " + this.l.getAbsolutePath());
                }
                synchronized (this.o) {
                    this.o.clear();
                    this.n = 0;
                }
                if (e != null) {
                    throw e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final byte[] j(int i) throws IOException {
        byte[] bArr;
        if (i < 0 || i >= this.n) {
            a();
            StringBuilder sbP = ps4.p("Page index out of range: ", i, ". Max value: ");
            sbP.append(this.n - 1);
            throw new IOException(sbP.toString());
        }
        if (i < this.q) {
            byte[] bArr2 = this.p[i];
            if (bArr2 != null) {
                return bArr2;
            }
            a();
            lw.u(ps4.i("Requested page with index ", i, " was not written before."));
            return null;
        }
        synchronized (this.k) {
            try {
                RandomAccessFile randomAccessFile = this.m;
                if (randomAccessFile == null) {
                    a();
                    throw new IOException("Missing scratch file to read page with index " + i + " from.");
                }
                bArr = new byte[4096];
                randomAccessFile.seek((((long) i) - ((long) this.q)) * 4096);
                this.m.readFully(bArr);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArr;
    }

    public final void m(int i, byte[] bArr) throws IOException {
        if (i < 0 || i >= this.n) {
            a();
            StringBuilder sbP = ps4.p("Page index out of range: ", i, ". Max value: ");
            sbP.append(this.n - 1);
            throw new IOException(sbP.toString());
        }
        if (bArr.length != 4096) {
            lw.u(gt2.k(new StringBuilder("Wrong page size to write: "), bArr.length, ". Expected: 4096"));
            return;
        }
        if (i >= this.q) {
            synchronized (this.k) {
                a();
                this.m.seek((((long) i) - ((long) this.q)) * 4096);
                this.m.write(bArr);
            }
            return;
        }
        if (this.t) {
            this.p[i] = bArr;
        } else {
            synchronized (this.k) {
                this.p[i] = bArr;
            }
        }
        a();
    }
}
