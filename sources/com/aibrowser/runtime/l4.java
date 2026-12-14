package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.google.ai.edge.litertlm.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l4 implements do3 {
    public boolean A;
    public h4 C;
    public h4 D;
    public j4 E;
    public i4 F;
    public final Context k;
    public Context l;
    public gn3 m;
    public final LayoutInflater n;
    public co3 o;
    public fo3 r;
    public k4 s;
    public Drawable t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public int y;
    public int z;
    public final int p = R.layout.abc_action_menu_layout;
    public final int q = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray B = new SparseBooleanArray();
    public final sj3 G = new sj3((Object) this, (byte) 2);

    public l4(Context context) {
        this.k = context;
        this.n = LayoutInflater.from(context);
    }

    @Override // com.aibrowser.runtime.do3
    public final void a(gn3 gn3Var, boolean z) {
        h();
        h4 h4Var = this.D;
        if (h4Var != null && h4Var.b()) {
            h4Var.i.dismiss();
        }
        co3 co3Var = this.o;
        if (co3Var != null) {
            co3Var.a(gn3Var, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b(mn3 mn3Var, View view, ViewGroup viewGroup) {
        View actionView = mn3Var.getActionView();
        if (actionView == null || mn3Var.e()) {
            eo3 eo3Var = view instanceof eo3 ? (eo3) view : (eo3) this.n.inflate(this.q, viewGroup, false);
            eo3Var.c(mn3Var);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) eo3Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.r);
            i4 i4Var = this.F;
            if (i4Var == null) {
                i4Var = new i4(this);
                this.F = i4Var;
            }
            actionMenuItemView.setPopupCallback(i4Var);
            actionView = (View) eo3Var;
        }
        actionView.setVisibility(mn3Var.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof n4)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    @Override // com.aibrowser.runtime.do3
    public final void c(co3 co3Var) {
        throw null;
    }

    @Override // com.aibrowser.runtime.do3
    public final boolean d(mn3 mn3Var) {
        return false;
    }

    @Override // com.aibrowser.runtime.do3
    public final boolean e() {
        int size;
        ArrayList arrayListL;
        int i;
        boolean z;
        l4 l4Var = this;
        gn3 gn3Var = l4Var.m;
        if (gn3Var != null) {
            arrayListL = gn3Var.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i2 = l4Var.z;
        int i3 = l4Var.y;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) l4Var.r;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i4 >= size) {
                break;
            }
            mn3 mn3Var = (mn3) arrayListL.get(i4);
            int i7 = mn3Var.y;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z2 = true;
            }
            if (l4Var.A && mn3Var.C) {
                i2 = 0;
            }
            i4++;
        }
        if (l4Var.v && (z2 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = l4Var.B;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            mn3 mn3Var2 = (mn3) arrayListL.get(i9);
            int i11 = mn3Var2.y;
            boolean z3 = (i11 & 2) == i ? z : false;
            int i12 = mn3Var2.b;
            if (z3) {
                View viewB = l4Var.b(mn3Var2, null, viewGroup);
                viewB.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewB.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                }
                mn3Var2.f(z);
            } else {
                if ((i11 & 1) == z) {
                    boolean z4 = sparseBooleanArray.get(i12);
                    boolean z5 = ((i8 > 0 || z4) && i3 > 0) ? z : false;
                    if (z5) {
                        View viewB2 = l4Var.b(mn3Var2, null, viewGroup);
                        viewB2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewB2.getMeasuredWidth();
                        i3 -= measuredWidth2;
                        if (i10 == 0) {
                            i10 = measuredWidth2;
                        }
                        z5 &= i3 + i10 > 0;
                    }
                    if (z5 && i12 != 0) {
                        sparseBooleanArray.put(i12, true);
                    } else if (z4) {
                        sparseBooleanArray.put(i12, false);
                        for (int i13 = 0; i13 < i9; i13++) {
                            mn3 mn3Var3 = (mn3) arrayListL.get(i13);
                            if (mn3Var3.b == i12) {
                                if ((mn3Var3.x & 32) == 32) {
                                    i8++;
                                }
                                mn3Var3.f(false);
                            }
                        }
                    }
                    if (z5) {
                        i8--;
                    }
                    mn3Var2.f(z5);
                } else {
                    mn3Var2.f(false);
                }
                i9++;
                i = 2;
                l4Var = this;
                z = true;
            }
            i9++;
            i = 2;
            l4Var = this;
            z = true;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.do3
    public final boolean f(z06 z06Var) {
        boolean z;
        if (z06Var.hasVisibleItems()) {
            z06 z06Var2 = z06Var;
            while (true) {
                gn3 gn3Var = z06Var2.z;
                if (gn3Var == this.m) {
                    break;
                }
                z06Var2 = (z06) gn3Var;
            }
            mn3 mn3Var = z06Var2.A;
            ViewGroup viewGroup = (ViewGroup) this.r;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof eo3) && ((eo3) childAt).getItemData() == mn3Var) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                int size = z06Var.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = z06Var.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                h4 h4Var = new h4(this, this.l, z06Var, view);
                this.D = h4Var;
                h4Var.g = z;
                vn3 vn3Var = h4Var.i;
                if (vn3Var != null) {
                    vn3Var.o(z);
                }
                h4 h4Var2 = this.D;
                if (!h4Var2.b()) {
                    if (h4Var2.e == null) {
                        lw.r("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    h4Var2.d(0, 0, false, false);
                }
                co3 co3Var = this.o;
                if (co3Var != null) {
                    co3Var.M(z06Var);
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.do3
    public final boolean g(mn3 mn3Var) {
        return false;
    }

    public final boolean h() {
        Object obj;
        j4 j4Var = this.E;
        if (j4Var != null && (obj = this.r) != null) {
            ((View) obj).removeCallbacks(j4Var);
            this.E = null;
            return true;
        }
        h4 h4Var = this.C;
        if (h4Var == null) {
            return false;
        }
        if (h4Var.b()) {
            h4Var.i.dismiss();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.do3
    public final void i() {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.r;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            gn3 gn3Var = this.m;
            if (gn3Var != null) {
                gn3Var.i();
                ArrayList arrayListL = this.m.l();
                int size = arrayListL.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    mn3 mn3Var = (mn3) arrayListL.get(i2);
                    if ((mn3Var.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        mn3 itemData = childAt instanceof eo3 ? ((eo3) childAt).getItemData() : null;
                        View viewB = b(mn3Var, childAt, viewGroup);
                        if (mn3Var != itemData) {
                            viewB.setPressed(false);
                            viewB.jumpDrawablesToCurrentState();
                        }
                        if (viewB != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewB.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewB);
                            }
                            ((ViewGroup) this.r).addView(viewB, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.s) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.r).requestLayout();
        gn3 gn3Var2 = this.m;
        if (gn3Var2 != null) {
            gn3Var2.i();
            ArrayList arrayList2 = gn3Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                nn3 nn3Var = ((mn3) arrayList2.get(i3)).A;
            }
        }
        gn3 gn3Var3 = this.m;
        if (gn3Var3 != null) {
            gn3Var3.i();
            arrayList = gn3Var3.j;
        }
        if (this.v && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((mn3) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z = true;
            }
        }
        k4 k4Var = this.s;
        if (z) {
            if (k4Var == null) {
                k4Var = new k4(this, this.k);
                this.s = k4Var;
            }
            ViewGroup viewGroup3 = (ViewGroup) k4Var.getParent();
            if (viewGroup3 != this.r) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.s);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.r;
                k4 k4Var2 = this.s;
                actionMenuView.getClass();
                n4 n4VarI = ActionMenuView.i();
                n4VarI.a = true;
                actionMenuView.addView(k4Var2, n4VarI);
            }
        } else if (k4Var != null) {
            Object parent = k4Var.getParent();
            Object obj = this.r;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.s);
            }
        }
        ((ActionMenuView) this.r).setOverflowReserved(this.v);
    }

    public final boolean j() {
        h4 h4Var = this.C;
        return h4Var != null && h4Var.b();
    }

    @Override // com.aibrowser.runtime.do3
    public final void k(Context context, gn3 gn3Var) {
        this.l = context;
        LayoutInflater.from(context);
        this.m = gn3Var;
        Resources resources = context.getResources();
        if (!this.w) {
            this.v = true;
        }
        int i = 2;
        this.x = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.z = i;
        int measuredWidth = this.x;
        if (this.v) {
            if (this.s == null) {
                k4 k4Var = new k4(this, this.k);
                this.s = k4Var;
                if (this.u) {
                    k4Var.setImageDrawable(this.t);
                    this.t = null;
                    this.u = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.s.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.s.getMeasuredWidth();
        } else {
            this.s = null;
        }
        this.y = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    public final boolean l() {
        gn3 gn3Var;
        byte b = 0;
        if (this.v && !j() && (gn3Var = this.m) != null && this.r != null && this.E == null) {
            gn3Var.i();
            if (!gn3Var.j.isEmpty()) {
                j4 j4Var = new j4(this, new h4(this, this.l, this.m, this.s), b);
                this.E = j4Var;
                ((View) this.r).post(j4Var);
                return true;
            }
        }
        return false;
    }
}
