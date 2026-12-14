package com.aibrowser.runtime;

import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class uy1 {
    public final String a;
    public final int b;
    public final yf c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final fr2 i;
    public final File j;
    public final ba1 k;

    public uy1(File file, int i, String str, yf yfVar, int i2, int i3, int i4, int i5, int i6, byte[] bArr, ba1 ba1Var) {
        this.j = file;
        this.b = i;
        this.a = str;
        this.c = yfVar;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = (bArr == null || bArr.length < 10) ? null : new fr2((Object) bArr, (byte) 11);
        this.k = ba1Var;
    }

    public static d54 b(String str, File file) {
        ci6 ci6VarA;
        try {
            int i = 0;
            if (!file.getName().toLowerCase().endsWith(".ttc")) {
                return new q14(false, true).g(file);
            }
            bi6 bi6Var = new bi6(file);
            while (true) {
                try {
                    if (i >= bi6Var.l) {
                        ci6VarA = null;
                        break;
                    }
                    ci6VarA = bi6Var.a(i);
                    if (ci6VarA.getName().equals(str)) {
                        break;
                    }
                    i++;
                } catch (IOException e) {
                    Log.e("PdfBox-Android", e.getMessage(), e);
                    bi6Var.close();
                    return null;
                }
            }
            if (ci6VarA != null) {
                return (d54) ci6VarA;
            }
            bi6Var.close();
            throw new IOException("Font " + str + " not found in " + file);
        } catch (IOException e2) {
            Log.w("PdfBox-Android", "Could not load font file: " + file, e2);
            return null;
        }
    }

    public static ci6 c(String str, File file) throws IOException {
        ci6 ci6VarA;
        int i = 0;
        if (!file.getName().toLowerCase().endsWith(".ttc")) {
            return new a46(false, true).c(file);
        }
        bi6 bi6Var = new bi6(file);
        while (true) {
            try {
                if (i >= bi6Var.l) {
                    ci6VarA = null;
                    break;
                }
                ci6VarA = bi6Var.a(i);
                if (ci6VarA.getName().equals(str)) {
                    break;
                }
                i++;
            } catch (IOException e) {
                bi6Var.close();
                throw e;
            }
        }
        if (ci6VarA != null) {
            return ci6VarA;
        }
        bi6Var.close();
        bv1.v("Font ", str, " not found in ", file);
        return null;
    }

    public final synchronized e42 a() {
        FileInputStream fileInputStream;
        try {
            SoftReference softReference = (SoftReference) ((ConcurrentHashMap) ((sj3) this.k.m).l).get(this);
            FileInputStream fileInputStream2 = null;
            e42VarC = null;
            e42 e42VarC = null;
            e42 e42Var = softReference != null ? (e42) softReference.get() : null;
            if (e42Var != null) {
                return e42Var;
            }
            int iX = ps4.x(this.b);
            if (iX == 0) {
                String str = this.a;
                File file = this.j;
                try {
                    e42VarC = c(str, file);
                } catch (IOException e) {
                    Log.w("PdfBox-Android", "Could not load font file: " + file, e);
                }
            } else if (iX == 1) {
                e42VarC = b(this.a, this.j);
            } else {
                if (iX != 2) {
                    throw new RuntimeException("can't happen");
                }
                File file2 = this.j;
                try {
                    fileInputStream = new FileInputStream(file2);
                    try {
                        try {
                            e42VarC = ni6.b(fileInputStream);
                        } catch (IOException e2) {
                            e = e2;
                            Log.w("PdfBox-Android", "Could not load font file: " + file2, e);
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream2 = fileInputStream;
                        wk8.b(fileInputStream2);
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    fileInputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    wk8.b(fileInputStream2);
                    throw th;
                }
                wk8.b(fileInputStream);
            }
            if (e42VarC != null) {
                ((ConcurrentHashMap) ((sj3) this.k.m).l).put(this, new SoftReference(e42VarC));
            }
            return e42VarC;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final String d() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append(" (");
        int i = this.b;
        if (i == 1) {
            str = "TTF";
        } else if (i != 2) {
            str = i != 3 ? "null" : "PFB";
        } else {
            str = "OTF";
        }
        sb.append(str);
        sb.append(", mac: 0x");
        sb.append(Integer.toHexString(this.h));
        sb.append(", os/2: 0x");
        sb.append(Integer.toHexString(this.e));
        sb.append(", cid: ");
        sb.append(this.c);
        sb.append(")");
        return sb.toString();
    }

    public final String toString() {
        return d() + " " + this.j;
    }
}
