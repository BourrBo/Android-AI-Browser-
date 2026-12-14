package com.aibrowser.runtime;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kv6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ sv6 a;
    public final /* synthetic */ mw6 b;
    public final /* synthetic */ mw6 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public kv6(sv6 sv6Var, mw6 mw6Var, mw6 mw6Var2, int i, View view) {
        this.a = sv6Var;
        this.b = mw6Var;
        this.c = mw6Var2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        zv6 uv6Var;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        sv6 sv6Var = this.a;
        rv6 rv6Var = sv6Var.a;
        rv6Var.e(animatedFraction);
        float fC = rv6Var.c();
        PathInterpolator pathInterpolator = nv6.e;
        int i = Build.VERSION.SDK_INT;
        mw6 mw6Var = this.b;
        if (i >= 36) {
            uv6Var = new yv6(mw6Var);
        } else if (i >= 35) {
            uv6Var = new xv6(mw6Var);
        } else if (i >= 34) {
            uv6Var = new wv6(mw6Var);
        } else if (i >= 31) {
            uv6Var = new vv6(mw6Var);
        } else {
            uv6Var = i >= 30 ? new uv6(mw6Var) : new tv6(mw6Var);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            iw6 iw6Var = mw6Var.a;
            if (i3 == 0) {
                uv6Var.d(i2, iw6Var.i(i2));
            } else {
                qm2 qm2VarI = iw6Var.i(i2);
                qm2 qm2VarI2 = this.c.a.i(i2);
                float f = 1.0f - fC;
                uv6Var.d(i2, mw6.a(qm2VarI, (int) (((double) ((qm2VarI.a - qm2VarI2.a) * f)) + 0.5d), (int) (((double) ((qm2VarI.b - qm2VarI2.b) * f)) + 0.5d), (int) (((double) ((qm2VarI.c - qm2VarI2.c) * f)) + 0.5d), (int) (((double) ((qm2VarI.d - qm2VarI2.d) * f)) + 0.5d)));
            }
        }
        nv6.h(this.e, uv6Var.b(), Collections.singletonList(sv6Var));
    }
}
