package com.aibrowser.runtime;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pv2 implements Closeable, Flushable {
    public static final Pattern u = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    public static final String[] v = new String[128];
    public final Writer k;
    public int[] l;
    public int m;
    public final v52 n;
    public final String o;
    public final String p;
    public final boolean q;
    public int r;
    public String s;
    public final boolean t;

    static {
        for (int i = 0; i <= 31; i++) {
            v[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = v;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public pv2(Writer writer) {
        int[] iArrCopyOf = new int[32];
        this.l = iArrCopyOf;
        boolean z = false;
        this.m = 0;
        if (iArrCopyOf.length == 0) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, 0);
            this.l = iArrCopyOf;
        }
        int i = this.m;
        this.m = i + 1;
        iArrCopyOf[i] = 6;
        this.r = 2;
        this.t = true;
        this.k = writer;
        v52 v52Var = v52.d;
        Objects.requireNonNull(v52Var);
        this.n = v52Var;
        this.p = ",";
        if (v52Var.c) {
            this.o = ": ";
            if (v52Var.a.isEmpty()) {
                this.p = ", ";
            }
        } else {
            this.o = ":";
        }
        if (this.n.a.isEmpty() && this.n.b.isEmpty()) {
            z = true;
        }
        this.q = z;
    }

    public final void a() throws IOException {
        int iPeek = peek();
        if (iPeek == 1) {
            this.l[this.m - 1] = 2;
            d();
            return;
        }
        Writer writer = this.k;
        if (iPeek == 2) {
            writer.append((CharSequence) this.p);
            d();
            return;
        }
        if (iPeek == 4) {
            writer.append((CharSequence) this.o);
            this.l[this.m - 1] = 5;
            return;
        }
        if (iPeek != 6) {
            if (iPeek != 7) {
                lw.r("Nesting problem.");
                return;
            } else if (this.r != 1) {
                lw.r("JSON must have only one top-level value.");
                return;
            }
        }
        this.l[this.m - 1] = 7;
    }

    public final void b(int i, int i2, char c) throws IOException {
        int iPeek = peek();
        if (iPeek != i2 && iPeek != i) {
            lw.r("Nesting problem.");
            return;
        }
        if (this.s != null) {
            lw.s("Dangling name: ", this.s);
            return;
        }
        this.m--;
        if (iPeek == i2) {
            d();
        }
        this.k.write(c);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.k.close();
        int i = this.m;
        if (i > 1 || (i == 1 && this.l[i - 1] != 7)) {
            lw.u("Incomplete document");
        } else {
            this.m = 0;
        }
    }

    public final void d() throws IOException {
        if (this.q) {
            return;
        }
        v52 v52Var = this.n;
        String str = v52Var.a;
        Writer writer = this.k;
        writer.write(str);
        int i = this.m;
        for (int i2 = 1; i2 < i; i2++) {
            writer.write(v52Var.b);
        }
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        if (this.m != 0) {
            this.k.flush();
        } else {
            lw.r("JsonWriter is closed.");
        }
    }

    public final void j() throws IOException {
        if (this.s != null) {
            if (!this.t) {
                this.s = null;
                return;
            }
            t();
        }
        a();
        this.k.write("null");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    public final void m(String str) throws IOException {
        String str2;
        Writer writer = this.k;
        writer.write(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = v[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        writer.write(str, i, i2 - i);
                    }
                    writer.write(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    writer.write(str, i, i2 - i);
                }
                writer.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            writer.write(str, i, length - i);
        }
        writer.write(34);
    }

    public final int peek() {
        int i = this.m;
        if (i != 0) {
            return this.l[i - 1];
        }
        lw.r("JsonWriter is closed.");
        return 0;
    }

    public final void t() throws IOException {
        if (this.s != null) {
            int iPeek = peek();
            if (iPeek == 5) {
                this.k.write(this.p);
            } else if (iPeek != 3) {
                lw.r("Nesting problem.");
                return;
            }
            d();
            this.l[this.m - 1] = 4;
            m(this.s);
            this.s = null;
        }
    }
}
