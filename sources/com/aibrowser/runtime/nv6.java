package com.aibrowser.runtime;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.google.ai.edge.litertlm.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nv6 extends rv6 {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final px1 f = new px1();
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public nv6(int i, Interpolator interpolator, long j) {
        super(i, interpolator, j);
    }

    public static void f(View view, sv6 sv6Var) {
        vn0 vn0VarJ = j(view);
        if (vn0VarJ != null) {
            vn0VarJ.e(sv6Var);
            if (vn0VarJ.k == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(viewGroup.getChildAt(i), sv6Var);
            }
        }
    }

    public static void g(View view, sv6 sv6Var, mw6 mw6Var, boolean z) {
        vn0 vn0VarJ = j(view);
        if (vn0VarJ != null) {
            vn0VarJ.l = mw6Var;
            if (!z) {
                vn0VarJ.f(sv6Var);
                z = vn0VarJ.k == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g(viewGroup.getChildAt(i), sv6Var, mw6Var, z);
            }
        }
    }

    public static void h(View view, mw6 mw6Var, List list) {
        vn0 vn0VarJ = j(view);
        if (vn0VarJ != null) {
            mw6Var = vn0VarJ.g(mw6Var, list);
            if (vn0VarJ.k == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                h(viewGroup.getChildAt(i), mw6Var, list);
            }
        }
    }

    public static void i(View view, sv6 sv6Var, d14 d14Var) {
        vn0 vn0VarJ = j(view);
        if (vn0VarJ != null) {
            vn0VarJ.h(sv6Var, d14Var);
            if (vn0VarJ.k == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                i(viewGroup.getChildAt(i), sv6Var, d14Var);
            }
        }
    }

    public static vn0 j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof mv6) {
            return ((mv6) tag).a;
        }
        return null;
    }

    public static void k(View view, vn0 vn0Var) {
        View.OnApplyWindowInsetsListener mv6Var = vn0Var != null ? new mv6(view, vn0Var) : null;
        view.setTag(R.id.tag_window_insets_animation_callback, mv6Var);
        if (view.getTag(R.id.tag_compat_insets_dispatch) == null && view.getTag(R.id.tag_on_apply_window_listener) == null) {
            view.setOnApplyWindowInsetsListener(mv6Var);
        }
    }
}
