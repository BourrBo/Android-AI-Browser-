package com.aibrowser.runtime;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kc4 implements hi0, z94 {
    public final vh0 k;
    public wc4 l;
    public final lc m;
    public vc4 n;

    public kc4(vh0 vh0Var, lc lcVar) {
        this.k = vh0Var;
        this.m = lcVar;
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.z94
    public final sl3 c() {
        return new sl3();
    }

    @Override // com.aibrowser.runtime.z94
    public final vc4 d() {
        return h();
    }

    @Override // com.aibrowser.runtime.z94
    public final InputStream e() {
        th0 th0VarL0 = this.k.l0(ci0.K0);
        if (th0VarL0 instanceof ki0) {
            return ((ki0) th0VarL0).F0(o91.b);
        }
        if (th0VarL0 instanceof rh0) {
            rh0 rh0Var = (rh0) th0VarL0;
            ArrayList arrayList = rh0Var.k;
            if (arrayList.size() > 0) {
                byte[] bArr = {10};
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    th0 th0VarJ0 = rh0Var.j0(i);
                    if (th0VarJ0 instanceof ki0) {
                        arrayList2.add(((ki0) th0VarJ0).F0(o91.b));
                        arrayList2.add(new ByteArrayInputStream(bArr));
                    }
                }
                return new SequenceInputStream(Collections.enumeration(arrayList2));
            }
        }
        return new ByteArrayInputStream(new byte[0]);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof kc4) && ((kc4) obj).k == this.k;
    }

    @Override // com.aibrowser.runtime.z94
    public final wc4 f() {
        if (this.l == null) {
            th0 th0VarE = nc4.e(ci0.k4, this.k);
            if (th0VarE instanceof vh0) {
                this.l = new wc4((vh0) th0VarE, this.m);
            }
        }
        return this.l;
    }

    public final sh0 g() {
        ci0 ci0Var = ci0.z;
        vh0 vh0Var = this.k;
        th0 th0VarL0 = vh0Var.l0(ci0Var);
        if (!(th0VarL0 instanceof rh0)) {
            return new sh0(ci0Var, vh0Var);
        }
        rh0 rh0Var = (rh0) th0VarL0;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < rh0Var.k.size(); i++) {
            th0 th0VarJ0 = rh0Var.j0(i);
            if (th0VarJ0 != null) {
                arrayList.add(x84.d(th0VarJ0));
            }
        }
        return new sh0(arrayList, rh0Var);
    }

    public final vc4 h() {
        th0 th0VarE = nc4.e(ci0.P0, this.k);
        if (!(th0VarE instanceof rh0)) {
            return i();
        }
        vc4 vc4Var = new vc4((rh0) th0VarE);
        vc4 vc4VarI = i();
        vc4 vc4Var2 = new vc4();
        vc4Var2.k(Math.max(vc4VarI.e(), vc4Var.e()));
        vc4Var2.l(Math.max(vc4VarI.f(), vc4Var.f()));
        vc4Var2.n(Math.min(vc4VarI.g(), vc4Var.g()));
        vc4Var2.o(Math.min(vc4VarI.h(), vc4Var.h()));
        return vc4Var2;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final vc4 i() {
        vc4 vc4Var = this.n;
        if (vc4Var != null) {
            return vc4Var;
        }
        th0 th0VarE = nc4.e(ci0.f3, this.k);
        if (th0VarE instanceof rh0) {
            vc4 vc4Var2 = new vc4((rh0) th0VarE);
            this.n = vc4Var2;
            return vc4Var2;
        }
        Log.d("PdfBox-Android", "Can't find MediaBox, will use U.S. Letter");
        vc4 vc4Var3 = vc4.l;
        this.n = vc4Var3;
        return vc4Var3;
    }

    public final int k() {
        th0 th0VarE = nc4.e(ci0.p4, this.k);
        if (!(th0VarE instanceof ei0)) {
            return 0;
        }
        int iH0 = ((ei0) th0VarE).h0();
        if (iH0 % 90 == 0) {
            return ((iH0 % 360) + 360) % 360;
        }
        return 0;
    }

    public final boolean l() {
        th0 th0VarL0 = this.k.l0(ci0.K0);
        if (th0VarL0 instanceof ki0) {
            return ((ki0) th0VarL0).k.size() > 0;
        }
        return (th0VarL0 instanceof rh0) && ((rh0) th0VarL0).k.size() > 0;
    }

    public kc4(vh0 vh0Var) {
        this.k = vh0Var;
    }
}
