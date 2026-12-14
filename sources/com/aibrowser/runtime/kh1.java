package com.aibrowser.runtime;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kh1 extends k0 implements oh1, u34 {
    public final Window t;
    public final hi4 u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;

    public kh1(Context context, Window window) {
        super(context);
        this.t = window;
        this.u = ip2.A(zk7.a);
        WeakHashMap weakHashMap = xr6.a;
        rr6.c(this, this);
        sv6.a(this, new ak(this, (byte) 1));
    }

    @Override // com.aibrowser.runtime.k0
    public final void a(int i, z92 z92Var) {
        z92Var.X(1735448596);
        int i2 = (z92Var.h(this) ? 4 : 2) | i;
        if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
            ((o82) this.u.getValue()).invoke(z92Var, 0);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ik3(this, i, (byte) 19);
        }
    }

    @Override // com.aibrowser.runtime.u34
    public final mw6 b(View view, mw6 mw6Var) {
        if (!this.w) {
            View childAt = getChildAt(0);
            int iMax = Math.max(0, childAt.getLeft());
            int iMax2 = Math.max(0, childAt.getTop());
            int iMax3 = Math.max(0, getWidth() - childAt.getRight());
            int iMax4 = Math.max(0, getHeight() - childAt.getBottom());
            if (iMax != 0 || iMax2 != 0 || iMax3 != 0 || iMax4 != 0) {
                return mw6Var.a.r(iMax, iMax2, iMax3, iMax4);
            }
        }
        return mw6Var;
    }

    @Override // com.aibrowser.runtime.k0
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.y;
    }

    @Override // com.aibrowser.runtime.oh1
    public final Window getWindow() {
        return this.t;
    }

    @Override // com.aibrowser.runtime.k0
    public final void h(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int paddingLeft = (((i5 - measuredWidth) - paddingRight) / 2) + getPaddingLeft();
        int paddingTop = (((i6 - measuredHeight) - paddingBottom) / 2) + getPaddingTop();
        childAt.layout(paddingLeft, paddingTop, measuredWidth + paddingLeft, measuredHeight + paddingTop);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    @Override // com.aibrowser.runtime.k0
    public final void i(int i, int i2) {
        int iA;
        int iMin;
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.i(i, i2);
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        Window window = this.t;
        if (mode != Integer.MIN_VALUE || this.v || window.getAttributes().height != -2) {
            iA = size2;
        } else if (this.w) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 < 30) {
                iA = go.a.a(window);
            } else if (i3 < 32) {
                iA = io.a.a(window);
            } else {
                iA = size2;
            }
        } else {
            iA = size2 + 1;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i4 = size - paddingRight;
        if (i4 < 0) {
            i4 = 0;
        }
        int i5 = iA - paddingBottom;
        int i6 = i5 >= 0 ? i5 : 0;
        int mode2 = View.MeasureSpec.getMode(i);
        if (mode2 != 0) {
            i = View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE);
        }
        if (mode != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE);
        }
        childAt.measure(i, i2);
        if (mode2 == Integer.MIN_VALUE) {
            size = Math.min(size, childAt.getMeasuredWidth() + paddingRight);
        } else if (mode2 != 1073741824) {
            size = childAt.getMeasuredWidth() + paddingRight;
        }
        if (mode != Integer.MIN_VALUE) {
            iMin = mode != 1073741824 ? childAt.getMeasuredHeight() + paddingBottom : size2;
        } else {
            iMin = Math.min(size2, childAt.getMeasuredHeight() + paddingBottom);
        }
        setMeasuredDimension(size, iMin);
        if (this.w || childAt.getMeasuredHeight() + paddingBottom <= size2 || window.getAttributes().height != -2) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        if (this.v) {
            return;
        }
        window.setLayout(-1, -1);
    }
}
