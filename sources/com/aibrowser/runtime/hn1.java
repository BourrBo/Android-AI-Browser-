package com.aibrowser.runtime;

import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hn1 extends dh4 implements w35 {
    public final Drawable p;
    public final hi4 r;
    public final hi4 q = ip2.A(0);
    public final o36 s = new o36(new s6(this, 22));

    public hn1(Drawable drawable) {
        this.p = drawable;
        this.r = ip2.A(new kt5(in1.a(drawable)));
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    @Override // com.aibrowser.runtime.dh4
    public final boolean a(float f) {
        this.p.setAlpha(et2.o(rl3.U(f * 255.0f), 0, 255));
        return true;
    }

    @Override // com.aibrowser.runtime.dh4
    public final boolean b(g50 g50Var) {
        this.p.setColorFilter(g50Var != null ? g50Var.a : null);
        return true;
    }

    @Override // com.aibrowser.runtime.w35
    public final void c() {
        e();
    }

    @Override // com.aibrowser.runtime.dh4
    public final void d(p53 p53Var) {
        int i;
        p53Var.getClass();
        int iOrdinal = p53Var.ordinal();
        if (iOrdinal != 0) {
            i = 1;
            if (iOrdinal != 1) {
                bv1.p();
                return;
            }
        } else {
            i = 0;
        }
        this.p.setLayoutDirection(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.w35
    public final void e() {
        Drawable drawable = this.p;
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        drawable.setVisible(false, false);
        drawable.setCallback(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.w35
    public final void f() {
        Drawable.Callback callback = (Drawable.Callback) this.s.getValue();
        Drawable drawable = this.p;
        drawable.setCallback(callback);
        drawable.setVisible(true, true);
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
    }

    @Override // com.aibrowser.runtime.dh4
    public final long h() {
        return ((kt5) this.r.getValue()).a;
    }

    @Override // com.aibrowser.runtime.dh4
    public final void i(k63 k63Var) {
        rl0 rl0Var = k63Var.k;
        pl0 pl0VarV = rl0Var.l.v();
        ((Number) this.q.getValue()).intValue();
        try {
            pl0VarV.e();
            int i = Build.VERSION.SDK_INT;
            Drawable drawable = this.p;
            if (i >= 31 || !(drawable instanceof AnimatedImageDrawable)) {
                drawable.setBounds(0, 0, rl3.U(kt5.d(rl0Var.h())), rl3.U(kt5.b(rl0Var.h())));
            } else {
                pl0VarV.a(kt5.d(rl0Var.h()) / kt5.d(h()), kt5.b(rl0Var.h()) / kt5.b(h()));
            }
            Canvas canvas = vc.a;
            drawable.draw(((uc) pl0VarV).a);
        } finally {
            pl0VarV.p();
        }
    }
}
