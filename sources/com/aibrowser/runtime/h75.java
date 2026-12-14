package com.aibrowser.runtime;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class h75 extends View {
    public static final int[] p = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] q = new int[0];
    public zm6 k;
    public Boolean l;
    public Long m;
    public j0 n;
    public ai o;

    private final void setRippleState(boolean z) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.n;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l = this.m;
        long jLongValue = jCurrentAnimationTimeMillis - (l != null ? l.longValue() : 0L);
        if (z || jLongValue >= 5) {
            int[] iArr = z ? p : q;
            zm6 zm6Var = this.k;
            if (zm6Var != null) {
                zm6Var.setState(iArr);
            }
        } else {
            j0 j0Var = new j0(this, (byte) 8);
            this.n = j0Var;
            postDelayed(j0Var, 50L);
        }
        this.m = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    public static final void setRippleState$lambda$1(h75 h75Var) {
        zm6 zm6Var = h75Var.k;
        if (zm6Var != null) {
            zm6Var.setState(q);
        }
        h75Var.n = null;
    }

    public final void b(at4 at4Var, boolean z, long j, int i, long j2, ai aiVar) {
        long j3 = at4Var.a;
        if (this.k == null || !Boolean.valueOf(z).equals(this.l)) {
            zm6 zm6Var = new zm6(z);
            setBackground(zm6Var);
            this.k = zm6Var;
            this.l = Boolean.valueOf(z);
        }
        zm6 zm6Var2 = this.k;
        zm6Var2.getClass();
        this.o = aiVar;
        e(i, j, j2);
        if (z) {
            zm6Var2.setHotspot(Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (4294967295L & j3)));
        } else {
            zm6Var2.setHotspot(zm6Var2.getBounds().centerX(), zm6Var2.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.o = null;
        j0 j0Var = this.n;
        if (j0Var != null) {
            removeCallbacks(j0Var);
            j0 j0Var2 = this.n;
            j0Var2.getClass();
            j0Var2.run();
        } else {
            zm6 zm6Var = this.k;
            if (zm6Var != null) {
                zm6Var.setState(q);
            }
        }
        zm6 zm6Var2 = this.k;
        if (zm6Var2 == null) {
            return;
        }
        zm6Var2.setVisible(false, false);
        unscheduleDrawable(zm6Var2);
    }

    public final void d() {
        setRippleState(false);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (isAttachedToWindow()) {
            super.draw(canvas);
        } else {
            c();
        }
    }

    public final void e(int i, long j, long j2) {
        zm6 zm6Var = this.k;
        if (zm6Var == null) {
            return;
        }
        if (zm6Var.getRadius() != i) {
            zm6Var.setRadius(i);
        }
        long jB = ps0.b(0.1f, j2);
        ps0 ps0Var = zm6Var.l;
        if (!(ps0Var == null ? false : pl6.a(ps0Var.a, jB))) {
            zm6Var.l = new ps0(jB);
            zm6Var.setColor(ColorStateList.valueOf(rl3.X(jB)));
        }
        Rect rect = new Rect(0, 0, rl3.U(kt5.d(j)), rl3.U(kt5.b(j)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        zm6Var.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        ai aiVar = this.o;
        if (aiVar != null) {
            aiVar.a();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
