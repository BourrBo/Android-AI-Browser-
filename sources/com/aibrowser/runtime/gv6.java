package com.aibrowser.runtime;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gv6 implements b4 {
    public static final AccelerateInterpolator y = new AccelerateInterpolator();
    public static final DecelerateInterpolator z = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public v91 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public fv6 i;
    public fv6 j;
    public eh0 k;
    public boolean l;
    public final ArrayList m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public ts6 s;
    public boolean t;
    public boolean u;
    public final dv6 v;
    public final dv6 w;
    public final ev6 x;

    public gv6(Activity activity, boolean z2) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.r = true;
        this.v = new dv6(this, (byte) 0);
        this.w = new dv6(this, (byte) 1);
        this.x = new ev6(this);
        View decorView = activity.getWindow().getDecorView();
        c(decorView);
        if (z2) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z2) {
        rs6 rs6VarJ;
        rs6 rs6VarJ2;
        boolean z3 = this.q;
        if (z2) {
            if (!z3) {
                this.q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                f(false);
            }
        } else if (z3) {
            this.q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            f(false);
        }
        boolean zIsLaidOut = this.d.isLaidOut();
        v91 v91Var = this.e;
        if (!zIsLaidOut) {
            if (z2) {
                ((ye6) v91Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((ye6) v91Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z2) {
            ye6 ye6Var = (ye6) v91Var;
            rs6VarJ = xr6.a(ye6Var.a);
            rs6VarJ.a(0.0f);
            rs6VarJ.c(100L);
            rs6VarJ.d(new xe6(ye6Var, 4));
            rs6VarJ2 = this.f.j(200L, 0);
        } else {
            ye6 ye6Var2 = (ye6) v91Var;
            rs6 rs6VarA = xr6.a(ye6Var2.a);
            rs6VarA.a(1.0f);
            rs6VarA.c(200L);
            rs6VarA.d(new xe6(ye6Var2, 0));
            rs6VarJ = this.f.j(100L, 8);
            rs6VarJ2 = rs6VarA;
        }
        ts6 ts6Var = new ts6();
        ArrayList arrayList = ts6Var.a;
        arrayList.add(rs6VarJ);
        View view = (View) rs6VarJ.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) rs6VarJ2.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(rs6VarJ2);
        ts6Var.b();
    }

    public final Context b() {
        Context context = this.b;
        if (context != null) {
            return context;
        }
        TypedValue typedValue = new TypedValue();
        this.a.getTheme().resolveAttribute(com.google.ai.edge.litertlm.R.attr.actionBarWidgetTheme, typedValue, true);
        int i = typedValue.resourceId;
        if (i != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(this.a, i);
            this.b = contextThemeWrapper;
            return contextThemeWrapper;
        }
        Context context2 = this.a;
        this.b = context2;
        return context2;
    }

    public final void c(View view) {
        v91 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.google.ai.edge.litertlm.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.google.ai.edge.litertlm.R.id.action_bar);
        if (callbackFindViewById instanceof v91) {
            wrapper = (v91) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(com.google.ai.edge.litertlm.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.google.ai.edge.litertlm.R.id.action_bar_container);
        this.d = actionBarContainer;
        v91 v91Var = this.e;
        if (v91Var == null || this.f == null || actionBarContainer == null) {
            lw.r(gv6.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((ye6) v91Var).a.getContext();
        this.a = context;
        if ((((ye6) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        e(context.getResources().getBoolean(com.google.ai.edge.litertlm.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(null, jy4.a, com.google.ai.edge.litertlm.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.q) {
                lw.r("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.u = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = xr6.a;
            actionBarContainer2.setElevation(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void d(boolean z2) {
        if (this.h) {
            return;
        }
        int i = z2 ? 4 : 0;
        ye6 ye6Var = (ye6) this.e;
        int i2 = ye6Var.b;
        this.h = true;
        ye6Var.a((i & 4) | (i2 & (-5)));
    }

    public final void e(boolean z2) {
        if (z2) {
            this.d.setTabContainer(null);
            ((ye6) this.e).getClass();
        } else {
            ((ye6) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((ye6) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
    }

    public final void f(boolean z2) {
        boolean z3 = this.q || !this.p;
        boolean z4 = this.r;
        final ev6 ev6Var = this.x;
        View view = this.g;
        if (!z3) {
            if (z4) {
                this.r = false;
                ts6 ts6Var = this.s;
                if (ts6Var != null) {
                    ts6Var.a();
                }
                int i = this.n;
                dv6 dv6Var = this.v;
                if (i != 0 || (!this.t && !z2)) {
                    dv6Var.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                ts6 ts6Var2 = new ts6();
                float f = -this.d.getHeight();
                if (z2) {
                    int[] iArr = {0, 0};
                    this.d.getLocationInWindow(iArr);
                    f -= iArr[1];
                }
                rs6 rs6VarA = xr6.a(this.d);
                rs6VarA.e(f);
                final View view2 = (View) rs6VarA.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(ev6Var != null ? new ValueAnimator.AnimatorUpdateListener(view2) { // from class: com.aibrowser.runtime.qs6
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            ((View) ((gv6) this.a.k).d.getParent()).invalidate();
                        }
                    } : null);
                }
                boolean z5 = ts6Var2.e;
                ArrayList arrayList = ts6Var2.a;
                if (!z5) {
                    arrayList.add(rs6VarA);
                }
                if (this.o && view != null) {
                    rs6 rs6VarA2 = xr6.a(view);
                    rs6VarA2.e(f);
                    if (!ts6Var2.e) {
                        arrayList.add(rs6VarA2);
                    }
                }
                boolean z6 = ts6Var2.e;
                if (!z6) {
                    ts6Var2.c = y;
                }
                if (!z6) {
                    ts6Var2.b = 250L;
                }
                if (!z6) {
                    ts6Var2.d = dv6Var;
                }
                this.s = ts6Var2;
                ts6Var2.b();
                return;
            }
            return;
        }
        if (z4) {
            return;
        }
        this.r = true;
        ts6 ts6Var3 = this.s;
        if (ts6Var3 != null) {
            ts6Var3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        dv6 dv6Var2 = this.w;
        if (i2 == 0 && (this.t || z2)) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z2) {
                int[] iArr2 = {0, 0};
                this.d.getLocationInWindow(iArr2);
                f2 -= iArr2[1];
            }
            this.d.setTranslationY(f2);
            ts6 ts6Var4 = new ts6();
            rs6 rs6VarA3 = xr6.a(this.d);
            rs6VarA3.e(0.0f);
            final View view3 = (View) rs6VarA3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(ev6Var != null ? new ValueAnimator.AnimatorUpdateListener(view3) { // from class: com.aibrowser.runtime.qs6
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        ((View) ((gv6) this.a.k).d.getParent()).invalidate();
                    }
                } : null);
            }
            boolean z7 = ts6Var4.e;
            ArrayList arrayList2 = ts6Var4.a;
            if (!z7) {
                arrayList2.add(rs6VarA3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                rs6 rs6VarA4 = xr6.a(view);
                rs6VarA4.e(0.0f);
                if (!ts6Var4.e) {
                    arrayList2.add(rs6VarA4);
                }
            }
            boolean z8 = ts6Var4.e;
            if (!z8) {
                ts6Var4.c = z;
            }
            if (!z8) {
                ts6Var4.b = 250L;
            }
            if (!z8) {
                ts6Var4.d = dv6Var2;
            }
            this.s = ts6Var4;
            ts6Var4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            dv6Var2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = xr6.a;
            actionBarOverlayLayout.requestApplyInsets();
        }
    }

    public gv6(Dialog dialog) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.r = true;
        this.v = new dv6(this, (byte) 0);
        this.w = new dv6(this, (byte) 1);
        this.x = new ev6(this);
        c(dialog.getWindow().getDecorView());
    }
}
