package com.aibrowser.runtime;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import com.google.ai.edge.litertlm.R;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mv6 implements View.OnApplyWindowInsetsListener {
    public final vn0 a;
    public mw6 b;

    public mv6(View view, vn0 vn0Var) {
        mw6 mw6VarB;
        this.a = vn0Var;
        WeakHashMap weakHashMap = xr6.a;
        mw6 mw6VarA = sr6.a(view);
        if (mw6VarA != null) {
            int i = Build.VERSION.SDK_INT;
            mw6VarB = (i >= 36 ? new yv6(mw6VarA) : i >= 35 ? new xv6(mw6VarA) : i >= 34 ? new wv6(mw6VarA) : i >= 31 ? new vv6(mw6VarA) : i >= 30 ? new uv6(mw6VarA) : new tv6(mw6VarA)).b();
        } else {
            mw6VarB = null;
        }
        this.b = mw6VarB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        if (!view.isLaidOut()) {
            this.b = mw6.c(windowInsets, view);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        mw6 mw6VarC = mw6.c(windowInsets, view);
        iw6 iw6Var = mw6VarC.a;
        mw6 mw6VarA = this.b;
        if (mw6VarA == null) {
            WeakHashMap weakHashMap = xr6.a;
            mw6VarA = sr6.a(view);
            this.b = mw6VarA;
        }
        if (mw6VarA == null) {
            this.b = mw6VarC;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            vn0 vn0VarJ = nv6.j(view);
            if (vn0VarJ == null || !Objects.equals((mw6) vn0VarJ.l, mw6VarC)) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                mw6 mw6Var = this.b;
                int i = 1;
                while (i <= 512) {
                    qm2 qm2VarI = iw6Var.i(i);
                    qm2 qm2VarI2 = mw6Var.a.i(i);
                    int i2 = qm2VarI.a;
                    int i3 = qm2VarI.d;
                    int i4 = qm2VarI.c;
                    int i5 = qm2VarI.b;
                    int i6 = qm2VarI2.a;
                    int i7 = qm2VarI2.d;
                    int[] iArr3 = iArr;
                    int i8 = qm2VarI2.c;
                    int i9 = qm2VarI2.b;
                    boolean z = i2 > i6 || i5 > i9 || i4 > i8 || i3 > i7;
                    if (z != (i2 < i6 || i5 < i9 || i4 < i8 || i3 < i7)) {
                        if (z) {
                            iArr3[0] = iArr3[0] | i;
                        } else {
                            iArr2[0] = iArr2[0] | i;
                        }
                    }
                    i <<= 1;
                    iArr = iArr3;
                    iArr2 = iArr2;
                }
                int i10 = iArr[0];
                int i11 = iArr2[0];
                int i12 = i10 | i11;
                if (i12 == 0) {
                    this.b = mw6VarC;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                } else {
                    mw6 mw6Var2 = this.b;
                    if ((i10 & 8) != 0) {
                        interpolator = nv6.e;
                    } else if ((i11 & 8) != 0) {
                        interpolator = nv6.f;
                    } else if ((i10 & 519) != 0) {
                        interpolator = nv6.g;
                    } else {
                        interpolator = (i11 & 519) != 0 ? nv6.h : null;
                    }
                    sv6 sv6Var = new sv6(i12, interpolator, (i12 & 8) != 0 ? 160L : 250L);
                    sv6Var.a.e(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(sv6Var.a.b());
                    qm2 qm2VarI3 = iw6Var.i(i12);
                    qm2 qm2VarI4 = mw6Var2.a.i(i12);
                    int iMin = Math.min(qm2VarI3.a, qm2VarI4.a);
                    int i13 = qm2VarI3.b;
                    int i14 = qm2VarI4.b;
                    int iMin2 = Math.min(i13, i14);
                    int i15 = qm2VarI3.c;
                    int i16 = qm2VarI4.c;
                    int iMin3 = Math.min(i15, i16);
                    int i17 = qm2VarI3.d;
                    int i18 = qm2VarI4.d;
                    d14 d14Var = new d14((byte) 29, qm2.b(iMin, iMin2, iMin3, Math.min(i17, i18)), qm2.b(Math.max(qm2VarI3.a, qm2VarI4.a), Math.max(i13, i14), Math.max(i15, i16), Math.max(i17, i18)), false);
                    nv6.g(view, sv6Var, mw6VarC, false);
                    duration.addUpdateListener(new kv6(sv6Var, mw6VarC, mw6Var2, i12, view));
                    duration.addListener(new lv6(view, sv6Var));
                    pm0 pm0Var = new pm0(view, sv6Var, d14Var, duration, (byte) 1);
                    if (view != null) {
                        a54 a54Var = new a54(view, pm0Var);
                        view.getViewTreeObserver().addOnPreDrawListener(a54Var);
                        view.addOnAttachStateChangeListener(a54Var);
                    } else {
                        zu3.f("view == null");
                    }
                    this.b = mw6VarC;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                }
            } else if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        }
        return windowInsets;
    }
}
