package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.util.TypedValue;
import com.google.ai.edge.litertlm.R;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m55 {
    public static m55 g;
    public WeakHashMap a;
    public final WeakHashMap b = new WeakHashMap(0);
    public TypedValue c;
    public boolean d;
    public lc e;
    public static final PorterDuff.Mode f = PorterDuff.Mode.SRC_IN;
    public static final l55 h = new l55(6);

    public static synchronized m55 c() {
        m55 m55Var;
        m55Var = g;
        if (m55Var == null) {
            m55Var = new m55();
            g = m55Var;
        }
        return m55Var;
    }

    public static synchronized PorterDuffColorFilter f(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        l55 l55Var = h;
        l55Var.getClass();
        int i2 = (31 + i) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) l55Var.c(Integer.valueOf(mode.hashCode() + i2));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        }
        return porterDuffColorFilter;
    }

    public static void i(Drawable drawable, wy0 wy0Var, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z = wy0Var.b;
        if (!z && !wy0Var.a) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterF = null;
        ColorStateList colorStateList = z ? (ColorStateList) wy0Var.c : null;
        PorterDuff.Mode mode = wy0Var.a ? (PorterDuff.Mode) wy0Var.d : f;
        if (colorStateList != null && mode != null) {
            porterDuffColorFilterF = f(colorStateList.getColorForState(iArr, 0), mode);
        }
        drawable.setColorFilter(porterDuffColorFilterF);
    }

    public final void a(Context context, int i, ColorStateList colorStateList) {
        WeakHashMap weakHashMap = this.a;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            this.a = weakHashMap;
        }
        ax5 ax5Var = (ax5) weakHashMap.get(context);
        if (ax5Var == null) {
            ax5Var = new ax5(0);
            this.a.put(context, ax5Var);
        }
        int i2 = ax5Var.n;
        if (i2 != 0 && i <= ax5Var.l[i2 - 1]) {
            ax5Var.d(i, colorStateList);
            return;
        }
        if (ax5Var.k && i2 >= ax5Var.l.length) {
            qp2.M(ax5Var);
        }
        int i3 = ax5Var.n;
        if (i3 >= ax5Var.l.length) {
            int i4 = (i3 + 1) * 4;
            for (int i5 = 4; i5 < 32; i5++) {
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
            }
            int i7 = i4 / 4;
            ax5Var.l = Arrays.copyOf(ax5Var.l, i7);
            ax5Var.m = Arrays.copyOf(ax5Var.m, i7);
        }
        ax5Var.l[i3] = i;
        ax5Var.m[i3] = colorStateList;
        ax5Var.n = i3 + 1;
    }

    public final Drawable b(Context context, int i) {
        LayerDrawable layerDrawableV;
        WeakReference weakReference;
        Drawable drawableNewDrawable;
        TypedValue typedValue = this.c;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.c = typedValue;
        }
        context.getResources().getValue(i, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            aj3 aj3Var = (aj3) this.b.get(context);
            layerDrawableV = null;
            if (aj3Var != null && (weakReference = (WeakReference) aj3Var.c(j)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    aj3Var.f(j);
                }
            }
            drawableNewDrawable = null;
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        if (this.e != null) {
            if (i == R.drawable.abc_cab_background_top_material) {
                layerDrawableV = new LayerDrawable(new Drawable[]{d(context, R.drawable.abc_cab_background_internal_bg), d(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i == R.drawable.abc_ratingbar_material) {
                layerDrawableV = lc.v(this, context, R.dimen.abc_star_big);
            } else if (i == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableV = lc.v(this, context, R.dimen.abc_star_medium);
            } else if (i == R.drawable.abc_ratingbar_small_material) {
                layerDrawableV = lc.v(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableV == null) {
            return layerDrawableV;
        }
        layerDrawableV.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawableV.getConstantState();
                if (constantState2 == null) {
                    return layerDrawableV;
                }
                aj3 aj3Var2 = (aj3) this.b.get(context);
                if (aj3Var2 == null) {
                    aj3Var2 = new aj3();
                    this.b.put(context, aj3Var2);
                }
                aj3Var2.e(j, new WeakReference(constantState2));
                return layerDrawableV;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized Drawable d(Context context, int i) {
        return e(context, i, false);
    }

    public final synchronized Drawable e(Context context, int i, boolean z) {
        Drawable drawableB;
        try {
            if (!this.d) {
                this.d = true;
                Drawable drawableD = d(context, R.drawable.abc_vector_test);
                if (drawableD == null || !"android.graphics.drawable.VectorDrawable".equals(drawableD.getClass().getName())) {
                    this.d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableB = b(context, i);
            if (drawableB == null) {
                drawableB = context.getDrawable(i);
            }
            if (drawableB != null) {
                drawableB = h(context, i, z, drawableB);
            }
            if (drawableB != null) {
                jn1.a(drawableB);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableB;
    }

    public final synchronized ColorStateList g(Context context, int i) {
        ColorStateList colorStateList;
        ax5 ax5Var;
        WeakHashMap weakHashMap = this.a;
        ColorStateList colorStateListX = null;
        colorStateList = (weakHashMap == null || (ax5Var = (ax5) weakHashMap.get(context)) == null) ? null : (ColorStateList) qp2.z(ax5Var, i);
        if (colorStateList == null) {
            lc lcVar = this.e;
            if (lcVar != null) {
                colorStateListX = lcVar.x(context, i);
            }
            if (colorStateListX != null) {
                a(context, i, colorStateListX);
            }
            colorStateList = colorStateListX;
        }
        return colorStateList;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00fb A[RETURN] */
    public final Drawable h(Context context, int i, boolean z, Drawable drawable) {
        int iRound;
        PorterDuffColorFilter porterDuffColorFilterF;
        ColorStateList colorStateListG = g(context, i);
        PorterDuff.Mode mode = null;
        if (colorStateListG != null) {
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setTintList(colorStateListG);
            if (this.e != null && i == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                drawableMutate.setTintMode(mode);
            }
            return drawableMutate;
        }
        lc lcVar = this.e;
        int i2 = R.attr.colorControlNormal;
        if (lcVar != null) {
            if (i == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC = wc6.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = yp.b;
                lc.H(drawableFindDrawableByLayerId, iC, mode2);
                lc.H(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), wc6.c(context, R.attr.colorControlNormal), mode2);
                lc.H(layerDrawable.findDrawableByLayerId(android.R.id.progress), wc6.c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i == R.drawable.abc_ratingbar_material || i == R.drawable.abc_ratingbar_indicator_material || i == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = wc6.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = yp.b;
                lc.H(drawableFindDrawableByLayerId2, iB, mode3);
                lc.H(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), wc6.c(context, R.attr.colorControlActivated), mode3);
                lc.H(layerDrawable2.findDrawableByLayerId(android.R.id.progress), wc6.c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        if (lcVar != null) {
            PorterDuff.Mode mode4 = yp.b;
            boolean z2 = true;
            if (lc.c((int[]) lcVar.k, i)) {
                iRound = -1;
            } else {
                if (lc.c((int[]) lcVar.m, i)) {
                    i2 = R.attr.colorControlActivated;
                } else {
                    boolean zC = lc.c((int[]) lcVar.n, i);
                    i2 = android.R.attr.colorBackground;
                    if (zC) {
                        mode4 = PorterDuff.Mode.MULTIPLY;
                    } else if (i == R.drawable.abc_list_divider_mtrl_alpha) {
                        iRound = Math.round(40.8f);
                        i2 = android.R.attr.colorForeground;
                    } else if (i != R.drawable.abc_dialog_material_background) {
                        i2 = 0;
                        z2 = false;
                    }
                }
                iRound = -1;
            }
            if (z2) {
                Drawable drawableMutate2 = drawable.mutate();
                int iC2 = wc6.c(context, i2);
                synchronized (yp.class) {
                    porterDuffColorFilterF = f(iC2, mode4);
                }
                drawableMutate2.setColorFilter(porterDuffColorFilterF);
                if (iRound != -1) {
                    drawableMutate2.setAlpha(iRound);
                    return drawable;
                }
            } else if (z) {
                return null;
            }
        } else if (z) {
            return null;
        }
        return drawable;
    }
}
