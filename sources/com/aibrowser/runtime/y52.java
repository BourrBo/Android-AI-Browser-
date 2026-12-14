package com.aibrowser.runtime;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y52 implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public final float k;
    public final int l;
    public final int m;
    public final View n;
    public x52 o;
    public x52 p;
    public boolean q;
    public int r;
    public final int[] s = new int[2];

    public y52(View view) {
        this.n = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.k = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.l = tapTimeout;
        this.m = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        x52 x52Var = this.p;
        View view = this.n;
        if (x52Var != null) {
            view.removeCallbacks(x52Var);
        }
        x52 x52Var2 = this.o;
        if (x52Var2 != null) {
            view.removeCallbacks(x52Var2);
        }
    }

    public abstract ir5 b();

    public abstract boolean c();

    public boolean d() {
        ir5 ir5VarB = b();
        if (ir5VarB == null || !ir5VarB.b()) {
            return true;
        }
        ir5VarB.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        nn1 nn1VarJ;
        boolean z2 = this.q;
        View view2 = this.n;
        if (z2) {
            ir5 ir5VarB = b();
            if (ir5VarB != null && ir5VarB.b() && (nn1VarJ = ir5VarB.j()) != null && nn1VarJ.isShown()) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.s;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                nn1VarJ.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = nn1VarJ.b(motionEventObtainNoHistory, this.r);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z3 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z3) {
                    z = true;
                } else if (d()) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (d()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.r = motionEvent.getPointerId(0);
                    x52 x52Var = this.o;
                    if (x52Var == null) {
                        x52Var = new x52(this, (byte) 0);
                        this.o = x52Var;
                    }
                    view2.postDelayed(x52Var, this.l);
                    x52 x52Var2 = this.p;
                    if (x52Var2 == null) {
                        x52Var2 = new x52(this, (byte) 1);
                        this.p = x52Var2;
                    }
                    view2.postDelayed(x52Var2, this.m);
                } else if (actionMasked2 == 1) {
                    a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.r);
                    if (iFindPointerIndex >= 0) {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y = motionEvent.getY(iFindPointerIndex);
                        float f = this.k;
                        float f2 = -f;
                        if (x < f2 || y < f2 || x >= (view2.getRight() - view2.getLeft()) + f || y >= (view2.getBottom() - view2.getTop()) + f) {
                            a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            if (c()) {
                                z = true;
                            }
                        }
                    }
                } else if (actionMasked2 == 3) {
                    a();
                }
                z = false;
            } else {
                z = false;
            }
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.q = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.q = false;
        this.r = -1;
        x52 x52Var = this.o;
        if (x52Var != null) {
            this.n.removeCallbacks(x52Var);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
