package com.aibrowser.runtime;

import android.graphics.Bitmap;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qb4 implements nb4 {
    public final vh0 k;
    public final wc4 l;
    public final byte[] m;

    /* JADX WARN: Code duplicated, block: B:12:0x0058  */
    public qb4(vh0 vh0Var, byte[] bArr, wc4 wc4Var) {
        this.k = vh0Var;
        this.l = wc4Var;
        List listC = c();
        p91 p91VarA = null;
        if (listC != null) {
            ArrayList arrayList = ((sh0) listC).l;
            if (arrayList.isEmpty()) {
                this.m = bArr;
            } else {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
                for (int i = 0; i < arrayList.size(); i++) {
                    byteArrayOutputStream.reset();
                    cz1 cz1Var = cz1.b;
                    String str = (String) arrayList.get(i);
                    cz1Var.getClass();
                    p91VarA = cz1Var.a(ci0.f0(str)).a(byteArrayInputStream, byteArrayOutputStream, vh0Var, i);
                    byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                }
                this.m = byteArrayOutputStream.toByteArray();
            }
        } else {
            this.m = bArr;
        }
        if (p91VarA != null) {
            vh0Var.f0(p91VarA.a);
        }
    }

    public static th0 d(th0 th0Var) {
        if (ci0.l4.equals(th0Var)) {
            return ci0.j1;
        }
        if (ci0.B0.equals(th0Var)) {
            return ci0.g1;
        }
        return ci0.c2.equals(th0Var) ? ci0.h1 : th0Var;
    }

    @Override // com.aibrowser.runtime.nb4
    public final InputStream D(o91 o91Var) {
        return b0();
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.nb4
    public final int S() {
        if (m()) {
            return 1;
        }
        return this.k.r0(ci0.d0, ci0.V, -1);
    }

    @Override // com.aibrowser.runtime.nb4
    public final rh0 X() {
        return (rh0) this.k.m0(ci0.S0, ci0.X0);
    }

    @Override // com.aibrowser.runtime.nb4
    public final int a() {
        return this.k.r0(ci0.e2, ci0.g2, -1);
    }

    @Override // com.aibrowser.runtime.nb4
    public final int b() {
        return this.k.r0(ci0.k5, ci0.m5, -1);
    }

    @Override // com.aibrowser.runtime.nb4
    public final InputStream b0() {
        return new ByteArrayInputStream(this.m);
    }

    public final List c() {
        ci0 ci0Var = ci0.C1;
        ci0 ci0Var2 = ci0.F1;
        vh0 vh0Var = this.k;
        th0 th0VarM0 = vh0Var.m0(ci0Var, ci0Var2);
        if (th0VarM0 instanceof ci0) {
            ci0 ci0Var3 = (ci0) th0VarM0;
            return new sh0(ci0Var3.k, ci0Var3, vh0Var, ci0Var2);
        }
        if (!(th0VarM0 instanceof rh0)) {
            return null;
        }
        rh0 rh0Var = (rh0) th0VarM0;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < rh0Var.k.size(); i++) {
            arrayList.add(((ci0) rh0Var.j0(i)).k);
        }
        return new sh0(arrayList, rh0Var);
    }

    @Override // com.aibrowser.runtime.nb4
    public final String c0() {
        List listC = c();
        if (listC == null) {
            return "png";
        }
        ArrayList arrayList = ((sh0) listC).l;
        if (arrayList.isEmpty()) {
            return "png";
        }
        if (arrayList.contains(ci0.V0.k) || arrayList.contains(ci0.W0.k)) {
            return "jpg";
        }
        return (arrayList.contains(ci0.q0.k) || arrayList.contains(ci0.r0.k)) ? "tiff" : "png";
    }

    @Override // com.aibrowser.runtime.nb4
    public final boolean isEmpty() {
        return this.m.length == 0;
    }

    @Override // com.aibrowser.runtime.nb4
    public final Bitmap j() {
        return as7.e(this, 1, null);
    }

    @Override // com.aibrowser.runtime.nb4
    public final boolean m() {
        return this.k.g0(ci0.r2, ci0.t2, false);
    }

    @Override // com.aibrowser.runtime.nb4
    public final boolean t() {
        return this.k.g0(ci0.j2, ci0.y2, false);
    }

    @Override // com.aibrowser.runtime.nb4
    public final x94 w() throws IOException {
        th0 th0VarM0 = this.k.m0(ci0.R0, ci0.H0);
        if (th0VarM0 == null) {
            if (m()) {
                return da4.l;
            }
            lw.u("could not determine inline image color space");
            return null;
        }
        boolean z = th0VarM0 instanceof ci0;
        wc4 wc4Var = this.l;
        if (z) {
            return x94.c(d(th0VarM0), wc4Var, false);
        }
        if (th0VarM0 instanceof rh0) {
            rh0 rh0Var = (rh0) th0VarM0;
            ArrayList arrayList = rh0Var.k;
            if (arrayList.size() > 1) {
                th0 th0VarG0 = rh0Var.g0(0);
                if (!ci0.j2.equals(th0VarG0) && !ci0.v2.equals(th0VarG0)) {
                    zu3.w("Illegal type of inline image color space: ", th0VarG0);
                    return null;
                }
                rh0 rh0Var2 = new rh0();
                rh0Var2.k.addAll(arrayList);
                rh0Var2.m0(0, ci0.v2);
                rh0Var2.m0(1, d(rh0Var.g0(1)));
                return x94.c(rh0Var2, wc4Var, false);
            }
        }
        zu3.w("Illegal type of object for inline image color space: ", th0VarM0);
        return null;
    }
}
