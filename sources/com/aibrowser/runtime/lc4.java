package com.aibrowser.runtime;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lc4 implements Closeable {
    public final ga4 k;
    public ByteArrayOutputStream l;
    public final wc4 m;
    public boolean n = false;
    public final Stack o = new Stack();
    public final Stack p = new Stack();
    public final Stack q = new Stack();
    public final NumberFormat r;
    public final byte[] s;

    public lc4(ga4 ga4Var, l94 l94Var, ByteArrayOutputStream byteArrayOutputStream) {
        NumberFormat numberInstance = NumberFormat.getNumberInstance(Locale.US);
        this.r = numberInstance;
        this.s = new byte[32];
        this.k = ga4Var;
        this.l = byteArrayOutputStream;
        this.m = l94Var.f();
        numberInstance.setMaximumFractionDigits(4);
        numberInstance.setGroupingUsed(false);
    }

    public static boolean b(double d) {
        return d < 0.0d || d > 1.0d;
    }

    public final void D(String str) throws IOException {
        this.l.write(str.getBytes(go0.a));
        this.l.write(10);
    }

    public final void a(float f, float f2, float f3, float f4) throws IOException {
        if (this.n) {
            lw.r("Error: addRect is not allowed within a text block.");
            return;
        }
        x(f);
        x(f2);
        x(f3);
        x(f4);
        D("re");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.n) {
            Log.w("PdfBox-Android", "You did not call endText(), some viewers won't display your text");
        }
        ByteArrayOutputStream byteArrayOutputStream = this.l;
        if (byteArrayOutputStream != null) {
            byteArrayOutputStream.close();
            this.l = null;
        }
    }

    public final void d(float f, float f2) throws IOException {
        if (!this.n) {
            lw.r("Error: must call beginText() before newLineAtOffset()");
            return;
        }
        x(f);
        x(f2);
        D("Td");
    }

    public final void j(w94 w94Var) throws IOException {
        ci0 ci0VarF0;
        Stack stack = this.p;
        if (stack.isEmpty() || stack.peek() != w94Var.c) {
            x94 x94Var = w94Var.c;
            if ((x94Var instanceof da4) || (x94Var instanceof ea4)) {
                ci0VarF0 = ci0.f0(x94Var.f());
            } else {
                wc4 wc4Var = this.m;
                wc4Var.getClass();
                ci0VarF0 = wc4Var.c(ci0.H0, "cs", x94Var);
            }
            ci0VarF0.g0(this.l);
            this.l.write(32);
            D("cs");
            t(w94Var.c);
        }
        for (float f : w94Var.a()) {
            x(f);
        }
        D("sc");
    }

    public final void m() throws IOException {
        if (b(0.0d)) {
            lw.n("Parameter must be within 0..1, but is 0.0");
            return;
        }
        x(0.0f);
        D("g");
        t(da4.l);
    }

    public final void t(x94 x94Var) {
        Stack stack = this.p;
        if (stack.isEmpty()) {
            stack.add(x94Var);
        } else {
            stack.setElementAt(x94Var, stack.size() - 1);
        }
    }

    public final void w(String str) throws IOException {
        if (!this.n) {
            lw.r("Must call beginText() before showText()");
            return;
        }
        Stack stack = this.o;
        if (stack.isEmpty()) {
            lw.r("Must call setFont() before showText()");
            return;
        }
        ya4 ya4Var = (ya4) stack.peek();
        if (ya4Var.F()) {
            int iCharCount = 0;
            while (iCharCount < str.length()) {
                int iCodePointAt = str.codePointAt(iCharCount);
                ya4Var.i(iCodePointAt);
                iCharCount += Character.charCount(iCodePointAt);
            }
        }
        mi0.a(this.l, ya4Var.l(str));
        this.l.write(" ".getBytes(go0.a));
        D("Tj");
    }

    public final void x(float f) throws IOException {
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            throw new IllegalArgumentException(f + " is not a finite number");
        }
        NumberFormat numberFormat = this.r;
        int maximumFractionDigits = numberFormat.getMaximumFractionDigits();
        byte[] bArr = this.s;
        int iA = l14.a(f, maximumFractionDigits, bArr);
        if (iA == -1) {
            this.l.write(numberFormat.format(f).getBytes(go0.a));
        } else {
            this.l.write(bArr, 0, iA);
        }
        this.l.write(32);
    }
}
