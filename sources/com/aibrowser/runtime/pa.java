package com.aibrowser.runtime;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.google.ai.edge.litertlm.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pa extends bv0 implements DialogInterface, fp {
    public wp o;
    public final xp p;
    public final na q;

    public pa(ContextThemeWrapper contextThemeWrapper, int i) {
        int i2;
        int iH = h(contextThemeWrapper, i);
        if (iH == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = iH;
        }
        super(contextThemeWrapper, i2);
        this.p = new xp(this);
        mp mpVarF = f();
        if (iH == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            iH = typedValue2.resourceId;
        }
        ((wp) mpVarF).b0 = iH;
        mpVarF.e();
        this.q = new na(getContext(), this, getWindow());
    }

    public static int h(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // com.aibrowser.runtime.bv0, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        d();
        wp wpVar = (wp) f();
        wpVar.x();
        ((ViewGroup) wpVar.J.findViewById(android.R.id.content)).addView(view, layoutParams);
        wpVar.w.a(wpVar.v.getCallback());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        f().f();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        xp xpVar = this.p;
        if (xpVar == null) {
            return false;
        }
        return xpVar.k.k(keyEvent);
    }

    public final mp f() {
        wp wpVar = this.o;
        if (wpVar != null) {
            return wpVar;
        }
        kp kpVar = mp.k;
        wp wpVar2 = new wp(getContext(), getWindow(), this, this);
        this.o = wpVar2;
        return wpVar2;
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        wp wpVar = (wp) f();
        wpVar.x();
        return wpVar.v.findViewById(i);
    }

    public final void g(Bundle bundle) {
        f().c();
        super.onCreate(bundle);
        f().e();
    }

    public final void i(CharSequence charSequence) {
        super.setTitle(charSequence);
        f().m(charSequence);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        wp wpVar = (wp) f();
        if (wpVar.x != null) {
            wpVar.B();
            wpVar.x.getClass();
            wpVar.C(0);
        }
    }

    public final boolean k(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // com.aibrowser.runtime.bv0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        CharSequence charSequence;
        int i;
        ListAdapter listAdapter;
        View viewFindViewById;
        g(bundle);
        na naVar = this.q;
        naVar.b.setContentView(naVar.u);
        Context context = naVar.a;
        Window window = naVar.c;
        View viewFindViewById2 = window.findViewById(R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(R.id.customPanel);
        View view = naVar.f;
        if (view == null) {
            view = null;
        }
        boolean z = view != null;
        if (!z || !na.a(view)) {
            window.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            charSequence = null;
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (naVar.g) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (naVar.e != null) {
                ((LinearLayout.LayoutParams) ((pe3) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            charSequence = null;
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupB = na.b(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupB2 = na.b(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupB3 = na.b(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        naVar.m = nestedScrollView;
        nestedScrollView.setFocusable(false);
        naVar.m.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupB2.findViewById(android.R.id.message);
        naVar.q = textView;
        if (textView != null) {
            textView.setVisibility(8);
            naVar.m.removeView(naVar.q);
            if (naVar.e != null) {
                ViewGroup viewGroup2 = (ViewGroup) naVar.m.getParent();
                int iIndexOfChild = viewGroup2.indexOfChild(naVar.m);
                viewGroup2.removeViewAt(iIndexOfChild);
                viewGroup2.addView(naVar.e, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                viewGroupB2.setVisibility(8);
            }
        }
        Button button = (Button) viewGroupB3.findViewById(android.R.id.button1);
        naVar.h = button;
        y3 y3Var = naVar.A;
        button.setOnClickListener(y3Var);
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        Button button2 = naVar.h;
        if (zIsEmpty) {
            button2.setVisibility(8);
            i = 0;
        } else {
            button2.setText(charSequence);
            naVar.h.setVisibility(0);
            i = 1;
        }
        Button button3 = (Button) viewGroupB3.findViewById(android.R.id.button2);
        naVar.i = button3;
        button3.setOnClickListener(y3Var);
        boolean zIsEmpty2 = TextUtils.isEmpty(naVar.j);
        Button button4 = naVar.i;
        if (zIsEmpty2) {
            button4.setVisibility(8);
        } else {
            button4.setText(naVar.j);
            naVar.i.setVisibility(0);
            i |= 2;
        }
        Button button5 = (Button) viewGroupB3.findViewById(android.R.id.button3);
        naVar.l = button5;
        button5.setOnClickListener(y3Var);
        boolean zIsEmpty3 = TextUtils.isEmpty(null);
        Button button6 = naVar.l;
        if (zIsEmpty3) {
            button6.setVisibility(8);
        } else {
            button6.setText((CharSequence) null);
            naVar.l.setVisibility(0);
            i |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i == 1) {
                Button button7 = naVar.h;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button7.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button7.setLayoutParams(layoutParams);
            } else if (i == 2) {
                Button button8 = naVar.i;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button8.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button8.setLayoutParams(layoutParams2);
            } else if (i == 4) {
                Button button9 = naVar.l;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button9.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button9.setLayoutParams(layoutParams3);
            }
        }
        if (i == 0) {
            viewGroupB3.setVisibility(8);
        }
        if (naVar.r != null) {
            viewGroupB.addView(naVar.r, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            naVar.o = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(naVar.d) || !naVar.y) {
                window.findViewById(R.id.title_template).setVisibility(8);
                naVar.o.setVisibility(8);
                viewGroupB.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                naVar.p = textView2;
                textView2.setText(naVar.d);
                Drawable drawable = naVar.n;
                if (drawable != null) {
                    naVar.o.setImageDrawable(drawable);
                } else {
                    naVar.p.setPadding(naVar.o.getPaddingLeft(), naVar.o.getPaddingTop(), naVar.o.getPaddingRight(), naVar.o.getPaddingBottom());
                    naVar.o.setVisibility(8);
                }
            }
        }
        boolean z2 = viewGroup.getVisibility() != 8;
        int i2 = (viewGroupB == null || viewGroupB.getVisibility() == 8) ? 0 : 1;
        boolean z3 = viewGroupB3.getVisibility() != 8;
        if (!z3 && (viewFindViewById = viewGroupB2.findViewById(R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i2 != 0) {
            NestedScrollView nestedScrollView2 = naVar.m;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = naVar.e != null ? viewGroupB.findViewById(R.id.titleDividerNoCustom) : null;
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupB2.findViewById(R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = naVar.e;
        if (alertController$RecycleListView != null && (!z3 || i2 == 0)) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i2 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.k, alertController$RecycleListView.getPaddingRight(), z3 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.l);
        }
        if (!z2) {
            View view2 = naVar.e;
            if (view2 == null) {
                view2 = naVar.m;
            }
            if (view2 != null) {
                int i3 = z3 ? 2 : 0;
                View viewFindViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = xr6.a;
                view2.setScrollIndicators(i2 | i3, 3);
                if (viewFindViewById11 != null) {
                    viewGroupB2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupB2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = naVar.e;
        if (alertController$RecycleListView2 == null || (listAdapter = naVar.s) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i4 = naVar.t;
        if (i4 > -1) {
            alertController$RecycleListView2.setItemChecked(i4, true);
            alertController$RecycleListView2.setSelection(i4);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.q.m;
        if (nestedScrollView == null || !nestedScrollView.j(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.q.m;
        if (nestedScrollView == null || !nestedScrollView.j(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // com.aibrowser.runtime.bv0, android.app.Dialog
    public final void onStop() {
        super.onStop();
        wp wpVar = (wp) f();
        wpVar.B();
        gv6 gv6Var = wpVar.x;
        if (gv6Var != null) {
            gv6Var.t = false;
            ts6 ts6Var = gv6Var.s;
            if (ts6Var != null) {
                ts6Var.a();
            }
        }
    }

    @Override // com.aibrowser.runtime.bv0, android.app.Dialog
    public final void setContentView(int i) {
        d();
        f().j(i);
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        i(charSequence);
        na naVar = this.q;
        naVar.d = charSequence;
        TextView textView = naVar.p;
        if (textView != null) {
            textView.setText(charSequence);
        }
        naVar.c.setTitle(charSequence);
    }

    @Override // com.aibrowser.runtime.bv0, android.app.Dialog
    public final void setContentView(View view) {
        d();
        f().k(view);
    }

    @Override // com.aibrowser.runtime.bv0, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        d();
        f().l(view, layoutParams);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        f().m(getContext().getString(i));
    }
}
