package com.aibrowser.runtime;

import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.ArrayDeque;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k94 implements Closeable {
    public final ji0 k;
    public final wc4 l;
    public boolean m;
    public final ArrayDeque n;
    public final ArrayDeque o;
    public final ArrayDeque p;
    public final NumberFormat q;
    public final byte[] r;

    public k94(ji0 ji0Var, wc4 wc4Var) {
        this.m = false;
        this.n = new ArrayDeque();
        this.o = new ArrayDeque();
        this.p = new ArrayDeque();
        NumberFormat numberInstance = NumberFormat.getNumberInstance(Locale.US);
        this.q = numberInstance;
        this.r = new byte[32];
        this.k = ji0Var;
        this.l = wc4Var;
        numberInstance.setMaximumFractionDigits(4);
        numberInstance.setGroupingUsed(false);
    }

    public final void D() {
        if (this.m) {
            lw.r("Error: fill is not allowed within a text block.");
        } else {
            v0("f");
        }
    }

    public final void G() throws IOException {
        if (this.m) {
            lw.r("Error: fillAndStroke is not allowed within a text block.");
        } else {
            v0("B");
        }
    }

    public final void H(float f, float f2) {
        if (this.m) {
            lw.r("Error: lineTo is not allowed within a text block.");
            return;
        }
        t0(f);
        t0(f2);
        v0("l");
    }

    public final void J(float f, float f2) {
        if (this.m) {
            lw.r("Error: moveTo is not allowed within a text block.");
            return;
        }
        t0(f);
        t0(f2);
        v0("m");
    }

    public final void L(float f, float f2) throws IOException {
        if (!this.m) {
            lw.r("Error: must call beginText() before newLineAtOffset()");
            return;
        }
        t0(f);
        t0(f2);
        v0("Td");
    }

    public final void P() throws IOException {
        if (this.m) {
            lw.r("Error: Restoring the graphics state is not allowed within text objects.");
            return;
        }
        ArrayDeque arrayDeque = this.n;
        if (!arrayDeque.isEmpty()) {
            arrayDeque.pop();
        }
        ArrayDeque arrayDeque2 = this.p;
        if (!arrayDeque2.isEmpty()) {
            arrayDeque2.pop();
        }
        ArrayDeque arrayDeque3 = this.o;
        if (!arrayDeque3.isEmpty()) {
            arrayDeque3.pop();
        }
        v0("Q");
    }

    public final void S() throws IOException {
        if (this.m) {
            lw.r("Error: Saving the graphics state is not allowed within text objects.");
            return;
        }
        ArrayDeque arrayDeque = this.n;
        if (!arrayDeque.isEmpty()) {
            arrayDeque.push(arrayDeque.peek());
        }
        ArrayDeque arrayDeque2 = this.p;
        if (!arrayDeque2.isEmpty()) {
            arrayDeque2.push(arrayDeque2.peek());
        }
        ArrayDeque arrayDeque3 = this.o;
        if (!arrayDeque3.isEmpty()) {
            arrayDeque3.push(arrayDeque3.peek());
        }
        v0("q");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0030  */
    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    public void T(float f, j94 j94Var, rh0 rh0Var) throws IOException {
        if (j94Var != null) {
            vh0 vh0Var = j94Var.l;
            if (vh0Var.k.containsKey(ci0.S0)) {
                String strU0 = vh0Var.u0(ci0.t4);
                if (strU0 == null) {
                    strU0 = o94.l;
                }
                if (strU0.equals(o94.m)) {
                    f0((float[]) j94Var.f().l.clone());
                } else if (j94Var == null) {
                    if (rh0Var.j0(3) instanceof rh0) {
                        f0(((rh0) rh0Var.j0(3)).n0());
                    } else {
                        f0(new float[1]);
                    }
                }
            } else if (j94Var == null && rh0Var.k.size() > 3) {
                if (rh0Var.j0(3) instanceof rh0) {
                    f0(((rh0) rh0Var.j0(3)).n0());
                } else {
                    f0(new float[1]);
                }
            }
        } else if (j94Var == null) {
            if (rh0Var.j0(3) instanceof rh0) {
                f0(((rh0) rh0Var.j0(3)).n0());
            } else {
                f0(new float[1]);
            }
        }
        if (Math.abs(f - 1.0f) >= 1.0E-6d) {
            h0(f);
        }
    }

    public final void X(ya4 ya4Var, float f) throws IOException {
        ArrayDeque arrayDeque = this.n;
        if (arrayDeque.isEmpty()) {
            arrayDeque.add(ya4Var);
        } else {
            arrayDeque.pop();
            arrayDeque.push(ya4Var);
        }
        if (ya4Var.F()) {
            Log.w("PdfBox-Android", "Using the subsetted font '" + ya4Var.getName() + "' without a PDDocument context; call subset() before saving");
        }
        wc4 wc4Var = this.l;
        wc4Var.getClass();
        u0(wc4Var.c(ci0.M1, "F", ya4Var));
        t0(f);
        v0("Tf");
    }

    public final void a(float f, float f2, float f3, float f4) {
        if (this.m) {
            lw.r("Error: addRect is not allowed within a text block.");
            return;
        }
        t0(f);
        t0(f2);
        t0(f3);
        t0(f4);
        v0("re");
    }

    public final void b() throws IOException {
        if (this.m) {
            lw.r("Error: clip is not allowed within a text block.");
        } else {
            v0("W");
            v0("n");
        }
    }

    public final void b0(ja4 ja4Var) {
        wc4 wc4Var = this.l;
        wc4Var.getClass();
        u0(wc4Var.c(ci0.B1, "gs", ja4Var));
        v0("gs");
    }

    public final void c0(int i) throws IOException {
        if (i < 0 || i > 2) {
            lw.n("Error: unknown value for line cap style");
            return;
        }
        s0(this.q.format(i));
        this.k.write(32);
        v0("J");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.m) {
            Log.w("PdfBox-Android", "You did not call endText(), some viewers won't display your text");
        }
        this.k.close();
    }

    public final void d() throws IOException {
        if (this.m) {
            lw.r("Error: closeAndFillAndStroke is not allowed within a text block.");
        } else {
            v0("b");
        }
    }

    public final void f0(float[] fArr) throws IOException {
        s0("[");
        for (float f : fArr) {
            t0(f);
        }
        s0("] ");
        t0(0.0f);
        v0("d");
    }

    public final void g0(int i) throws IOException {
        if (i < 0 || i > 2) {
            lw.n("Error: unknown value for line join style");
            return;
        }
        s0(this.q.format(i));
        this.k.write(32);
        v0("j");
    }

    public final void h0(float f) throws IOException {
        t0(f);
        v0("w");
    }

    public final void i0(float f) throws IOException {
        if (f <= 0.0d) {
            lw.n("A miter limit <= 0 is invalid and will not render in Acrobat Reader");
        } else {
            t0(f);
            v0("M");
        }
    }

    public final void j() {
        if (this.m) {
            lw.r("Error: closePath is not allowed within a text block.");
        } else {
            v0("h");
        }
    }

    public final void j0() throws IOException {
        t0(1.0f);
        v0("g");
        da4 da4Var = da4.l;
        ArrayDeque arrayDeque = this.o;
        if (arrayDeque.isEmpty()) {
            arrayDeque.add(da4Var);
        } else {
            arrayDeque.pop();
            arrayDeque.push(da4Var);
        }
    }

    public final void k0(w94 w94Var) throws IOException {
        ci0 ci0VarF0;
        ArrayDeque arrayDeque = this.o;
        if (arrayDeque.isEmpty() || arrayDeque.peek() != w94Var.c) {
            x94 x94Var = w94Var.c;
            if ((x94Var instanceof da4) || (x94Var instanceof ea4)) {
                ci0VarF0 = ci0.f0(x94Var.f());
            } else {
                wc4 wc4Var = this.l;
                wc4Var.getClass();
                ci0VarF0 = wc4Var.c(ci0.H0, "cs", x94Var);
            }
            u0(ci0VarF0);
            v0("cs");
            x94 x94Var2 = w94Var.c;
            if (arrayDeque.isEmpty()) {
                arrayDeque.add(x94Var2);
            } else {
                arrayDeque.pop();
                arrayDeque.push(x94Var2);
            }
        }
        for (float f : w94Var.a()) {
            t0(f);
        }
        v0("sc");
    }

    public void l0(float[] fArr) throws IOException {
        for (float f : fArr) {
            t0(f);
        }
        int length = fArr.length;
        if (length == 1) {
            v0("g");
        } else if (length == 3) {
            v0("rg");
        } else {
            if (length != 4) {
                return;
            }
            v0("k");
        }
    }

    public final void m(float f, float f2, float f3, float f4, float f5, float f6) {
        if (this.m) {
            lw.r("Error: curveTo is not allowed within a text block.");
            return;
        }
        t0(f);
        t0(f2);
        t0(f3);
        t0(f4);
        t0(f5);
        t0(f6);
        v0("c");
    }

    public boolean m0(w94 w94Var) throws IOException {
        if (w94Var == null) {
            return false;
        }
        float[] fArrA = w94Var.a();
        if (fArrA.length <= 0) {
            return false;
        }
        l0(fArrA);
        return true;
    }

    public final void n0(w94 w94Var) throws IOException {
        ci0 ci0VarF0;
        ArrayDeque arrayDeque = this.p;
        if (arrayDeque.isEmpty() || arrayDeque.peek() != w94Var.c) {
            x94 x94Var = w94Var.c;
            if ((x94Var instanceof da4) || (x94Var instanceof ea4)) {
                ci0VarF0 = ci0.f0(x94Var.f());
            } else {
                wc4 wc4Var = this.l;
                wc4Var.getClass();
                ci0VarF0 = wc4Var.c(ci0.H0, "cs", x94Var);
            }
            u0(ci0VarF0);
            v0("CS");
            x94 x94Var2 = w94Var.c;
            if (arrayDeque.isEmpty()) {
                arrayDeque.add(x94Var2);
            } else {
                arrayDeque.pop();
                arrayDeque.push(x94Var2);
            }
        }
        for (float f : w94Var.a()) {
            t0(f);
        }
        v0("SC");
    }

    public boolean o0(w94 w94Var) throws IOException {
        boolean z = false;
        z = false;
        if (w94Var != null) {
            float[] fArrA = w94Var.a();
            if (fArrA.length > 0) {
                for (float f : fArrA) {
                    t0(f);
                }
                int length = fArrA.length;
                z = true;
                z = true;
                z = true;
                z = true;
                if (length == 1) {
                    v0("G");
                } else if (length == 3) {
                    v0("RG");
                } else if (length == 4) {
                    v0("K");
                }
            }
        }
        return z;
    }

    public final void p0(String str) throws IOException {
        if (!this.m) {
            lw.r("Must call beginText() before showText()");
            return;
        }
        ArrayDeque arrayDeque = this.n;
        if (arrayDeque.isEmpty()) {
            lw.r("Must call setFont() before showText()");
            return;
        }
        ya4 ya4Var = (ya4) arrayDeque.peek();
        byte[] bArrL = ya4Var.l(str);
        if (ya4Var.F()) {
            int iCharCount = 0;
            while (iCharCount < str.length()) {
                int iCodePointAt = str.codePointAt(iCharCount);
                ya4Var.i(iCodePointAt);
                iCharCount += Character.charCount(iCodePointAt);
            }
        }
        mi0.a(this.k, bArrL);
        s0(" ");
        v0("Tj");
    }

    public final void q0() throws IOException {
        if (this.m) {
            lw.r("Error: stroke is not allowed within a text block.");
        } else {
            v0(o94.l);
        }
    }

    public final void r0(sl3 sl3Var) throws IOException {
        if (this.m) {
            lw.r("Error: Modifying the current transformation matrix is not allowed within text objects.");
            return;
        }
        double[] dArr = new double[6];
        sl3Var.c().c(dArr);
        for (int i = 0; i < 6; i++) {
            t0((float) dArr[i]);
        }
        v0("cm");
    }

    public final void s0(String str) throws IOException {
        this.k.write(str.getBytes(go0.a));
    }

    public final void t(bb4 bb4Var) throws IOException {
        if (this.m) {
            lw.r("Error: drawForm is not allowed within a text block.");
            return;
        }
        wc4 wc4Var = this.l;
        wc4Var.getClass();
        u0(wc4Var.c(ci0.r5, hy5.W, bb4Var));
        v0("Do");
    }

    public final void t0(float f) throws IOException {
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            throw new IllegalArgumentException(f + " is not a finite number");
        }
        NumberFormat numberFormat = this.q;
        int maximumFractionDigits = numberFormat.getMaximumFractionDigits();
        byte[] bArr = this.r;
        int iA = l14.a(f, maximumFractionDigits, bArr);
        ji0 ji0Var = this.k;
        if (iA == -1) {
            s0(numberFormat.format(f));
        } else {
            ji0Var.write(bArr, 0, iA);
        }
        ji0Var.write(32);
    }

    public final void u0(ci0 ci0Var) throws IOException {
        ji0 ji0Var = this.k;
        ci0Var.g0(ji0Var);
        ji0Var.write(32);
    }

    public final void v0(String str) throws IOException {
        byte[] bytes = str.getBytes(go0.a);
        ji0 ji0Var = this.k;
        ji0Var.write(bytes);
        ji0Var.write(10);
    }

    public void w(float f, boolean z, boolean z2) {
        if (f < 1.0E-6d) {
            z = false;
        }
        if (z2 && z) {
            G();
            return;
        }
        if (z) {
            q0();
        } else if (z2) {
            D();
        } else {
            v0("n");
        }
    }

    public final void x() throws IOException {
        if (!this.m) {
            lw.r("Error: You must call beginText() before calling endText.");
        } else {
            v0("ET");
            this.m = false;
        }
    }

    public k94(bb4 bb4Var) {
        this(((ki0) bb4Var.k.l).G0(null), bb4Var.f());
    }
}
