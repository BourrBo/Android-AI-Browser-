package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vk4 extends x26 implements o82 {
    public bv3 k;
    public wk4 l;
    public int m;
    public int n;
    public boolean o;
    public final /* synthetic */ wk4 p;
    public final /* synthetic */ int q;
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk4(wk4 wk4Var, int i, int i2, g11 g11Var) {
        super(2, g11Var);
        this.p = wk4Var;
        this.q = i;
        this.r = i2;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new vk4(this.p, this.q, this.r, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((vk4) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        wk4 wk4Var;
        bv3 bv3Var;
        int i;
        int i2;
        vc4 vc4Var;
        boolean z = this.o;
        if (!z) {
            et2.M(obj);
            wk4Var = this.p;
            bv3 bv3Var2 = wk4Var.m;
            this.k = bv3Var2;
            this.l = wk4Var;
            int i3 = this.q;
            this.m = i3;
            int i4 = this.r;
            this.n = i4;
            this.o = true;
            Object objA = bv3Var2.a(this);
            e31 e31Var = e31.k;
            if (objA == e31Var) {
                return e31Var;
            }
            bv3Var = bv3Var2;
            i = i3;
            i2 = i4;
        } else {
            if (!z) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = this.n;
            i = this.m;
            wk4Var = this.l;
            bv3Var = this.k;
            et2.M(obj);
        }
        if (i >= 0) {
            try {
                int i5 = wk4Var.n;
                ga4 ga4Var = wk4Var.k;
                if (i < i5) {
                    nc4 nc4VarD = ga4Var.a().d();
                    vh0 vh0VarC = nc4VarD.c(i + 1, nc4VarD.k, 0);
                    nc4.h(vh0VarC);
                    float fO = et2.o(i2, 480, 2400) * 72.0f;
                    th0 th0VarE = nc4.e(ci0.f3, vh0VarC);
                    if (th0VarE instanceof rh0) {
                        vc4Var = new vc4((rh0) th0VarE);
                    } else {
                        Log.d("PdfBox-Android", "Can't find MediaBox, will use U.S. Letter");
                        vc4Var = vc4.l;
                    }
                    Bitmap bitmapI = new o(ga4Var).I(i, et2.n(fO / vc4Var.i(), 72.0f, 220.0f));
                    bv3Var.b(null);
                    return bitmapI;
                }
            } catch (Throwable th) {
                bv3Var.b(null);
                throw th;
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
