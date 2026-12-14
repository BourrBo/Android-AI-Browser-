package com.aibrowser.runtime;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bk implements am3 {
    public final /* synthetic */ bs6 a;
    public final /* synthetic */ i63 b;

    public bk(bs6 bs6Var, i63 i63Var) {
        this.a = bs6Var;
        this.b = i63Var;
    }

    @Override // com.aibrowser.runtime.am3
    public final int a(jp2 jp2Var, List list, int i) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        bs6 bs6Var = this.a;
        ViewGroup.LayoutParams layoutParams = bs6Var.getLayoutParams();
        layoutParams.getClass();
        bs6Var.measure(iMakeMeasureSpec, dk.l(0, i, layoutParams.height));
        return bs6Var.getMeasuredWidth();
    }

    @Override // com.aibrowser.runtime.am3
    public final int c(jp2 jp2Var, List list, int i) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        bs6 bs6Var = this.a;
        ViewGroup.LayoutParams layoutParams = bs6Var.getLayoutParams();
        layoutParams.getClass();
        bs6Var.measure(iMakeMeasureSpec, dk.l(0, i, layoutParams.height));
        return bs6Var.getMeasuredWidth();
    }

    @Override // com.aibrowser.runtime.am3
    public final int d(jp2 jp2Var, List list, int i) {
        bs6 bs6Var = this.a;
        ViewGroup.LayoutParams layoutParams = bs6Var.getLayoutParams();
        layoutParams.getClass();
        bs6Var.measure(dk.l(0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return bs6Var.getMeasuredHeight();
    }

    @Override // com.aibrowser.runtime.am3
    public final int g(jp2 jp2Var, List list, int i) {
        bs6 bs6Var = this.a;
        ViewGroup.LayoutParams layoutParams = bs6Var.getLayoutParams();
        layoutParams.getClass();
        bs6Var.measure(dk.l(0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return bs6Var.getMeasuredHeight();
    }

    @Override // com.aibrowser.runtime.am3
    public final bm3 i(cm3 cm3Var, List list, long j) {
        bs6 bs6Var = this.a;
        int childCount = bs6Var.getChildCount();
        mq1 mq1Var = mq1.k;
        if (childCount == 0) {
            return cm3Var.Z(tz0.j(j), tz0.i(j), mq1Var, new w1((byte) 20));
        }
        if (tz0.j(j) != 0) {
            bs6Var.getChildAt(0).setMinimumWidth(tz0.j(j));
        }
        if (tz0.i(j) != 0) {
            bs6Var.getChildAt(0).setMinimumHeight(tz0.i(j));
        }
        int iJ = tz0.j(j);
        int iH = tz0.h(j);
        ViewGroup.LayoutParams layoutParams = bs6Var.getLayoutParams();
        layoutParams.getClass();
        int iL = dk.l(iJ, iH, layoutParams.width);
        int i = tz0.i(j);
        int iG = tz0.g(j);
        ViewGroup.LayoutParams layoutParams2 = bs6Var.getLayoutParams();
        layoutParams2.getClass();
        bs6Var.measure(iL, dk.l(i, iG, layoutParams2.height));
        return cm3Var.Z(bs6Var.getMeasuredWidth(), bs6Var.getMeasuredHeight(), mq1Var, new xj(bs6Var, this.b, (byte) 2));
    }
}
