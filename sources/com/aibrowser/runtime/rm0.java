package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.google.ai.edge.litertlm.R;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rm0 extends vn3 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public boolean F;
    public co3 G;
    public ViewTreeObserver H;
    public PopupWindow.OnDismissListener I;
    public boolean J;
    public final Context l;
    public final int m;
    public final int n;
    public final boolean o;
    public final Handler p;
    public View x;
    public View y;
    public int z;
    public final ArrayList q = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final lq s = new lq(this, (byte) 2);
    public final om0 t = new om0(this, (byte) 0);
    public final u95 u = new u95(this, (byte) 12);
    public int v = 0;
    public int w = 0;
    public boolean E = false;

    public rm0(Context context, View view, int i, boolean z) {
        this.l = context;
        this.x = view;
        this.n = i;
        this.o = z;
        this.z = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.m = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.p = new Handler();
    }

    @Override // com.aibrowser.runtime.do3
    public final void a(gn3 gn3Var, boolean z) {
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (gn3Var == ((qm0) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((qm0) arrayList.get(i2)).b.c(false);
        }
        qm0 qm0Var = (qm0) arrayList.remove(i);
        gn3 gn3Var2 = qm0Var.b;
        zn3 zn3Var = qm0Var.a;
        fq fqVar = zn3Var.I;
        gn3Var2.r(this);
        if (this.J) {
            fqVar.setExitTransition(null);
            fqVar.setAnimationStyle(0);
        }
        zn3Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.z = ((qm0) arrayList.get(size2 - 1)).c;
        } else {
            this.z = this.x.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((qm0) arrayList.get(0)).b.c(false);
                return;
            }
            return;
        }
        dismiss();
        co3 co3Var = this.G;
        if (co3Var != null) {
            co3Var.a(gn3Var, true);
        }
        ViewTreeObserver viewTreeObserver = this.H;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.H.removeGlobalOnLayoutListener(this.s);
            }
            this.H = null;
        }
        this.y.removeOnAttachStateChangeListener(this.t);
        this.I.onDismiss();
    }

    @Override // com.aibrowser.runtime.ir5
    public final boolean b() {
        ArrayList arrayList = this.r;
        return arrayList.size() > 0 && ((qm0) arrayList.get(0)).a.I.isShowing();
    }

    @Override // com.aibrowser.runtime.do3
    public final void c(co3 co3Var) {
        this.G = co3Var;
    }

    @Override // com.aibrowser.runtime.ir5
    public final void dismiss() {
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        if (size > 0) {
            qm0[] qm0VarArr = (qm0[]) arrayList.toArray(new qm0[size]);
            for (int i = size - 1; i >= 0; i--) {
                qm0 qm0Var = qm0VarArr[i];
                if (qm0Var.a.I.isShowing()) {
                    qm0Var.a.dismiss();
                }
            }
        }
    }

    @Override // com.aibrowser.runtime.do3
    public final boolean e() {
        return false;
    }

    @Override // com.aibrowser.runtime.do3
    public final boolean f(z06 z06Var) {
        for (qm0 qm0Var : this.r) {
            if (z06Var == qm0Var.b) {
                qm0Var.a.m.requestFocus();
                return true;
            }
        }
        if (!z06Var.hasVisibleItems()) {
            return false;
        }
        l(z06Var);
        co3 co3Var = this.G;
        if (co3Var != null) {
            co3Var.M(z06Var);
        }
        return true;
    }

    @Override // com.aibrowser.runtime.ir5
    public final void h() {
        if (b()) {
            return;
        }
        ArrayList arrayList = this.q;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            u((gn3) it.next());
        }
        arrayList.clear();
        View view = this.x;
        this.y = view;
        if (view != null) {
            boolean z = this.H == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.H = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.s);
            }
            this.y.addOnAttachStateChangeListener(this.t);
        }
    }

    @Override // com.aibrowser.runtime.do3
    public final void i() {
        Iterator it = this.r.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((qm0) it.next()).a.m.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((dn3) adapter).notifyDataSetChanged();
        }
    }

    @Override // com.aibrowser.runtime.ir5
    public final nn1 j() {
        ArrayList arrayList = this.r;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((qm0) ps4.e(1, arrayList)).a.m;
    }

    @Override // com.aibrowser.runtime.vn3
    public final void l(gn3 gn3Var) {
        gn3Var.b(this, this.l);
        if (b()) {
            u(gn3Var);
        } else {
            this.q.add(gn3Var);
        }
    }

    @Override // com.aibrowser.runtime.vn3
    public final void n(View view) {
        if (this.x != view) {
            this.x = view;
            this.w = Gravity.getAbsoluteGravity(this.v, view.getLayoutDirection());
        }
    }

    @Override // com.aibrowser.runtime.vn3
    public final void o(boolean z) {
        this.E = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        qm0 qm0Var;
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                qm0Var = null;
                break;
            }
            qm0Var = (qm0) arrayList.get(i);
            if (!qm0Var.a.I.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (qm0Var != null) {
            qm0Var.b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // com.aibrowser.runtime.vn3
    public final void p(int i) {
        if (this.v != i) {
            this.v = i;
            this.w = Gravity.getAbsoluteGravity(i, this.x.getLayoutDirection());
        }
    }

    @Override // com.aibrowser.runtime.vn3
    public final void q(int i) {
        this.A = true;
        this.C = i;
    }

    @Override // com.aibrowser.runtime.vn3
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.I = onDismissListener;
    }

    @Override // com.aibrowser.runtime.vn3
    public final void s(boolean z) {
        this.F = z;
    }

    @Override // com.aibrowser.runtime.vn3
    public final void t(int i) {
        this.B = true;
        this.D = i;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0144  */
    public final void u(gn3 gn3Var) {
        boolean z;
        int i;
        View childAt;
        qm0 qm0Var;
        int i2;
        int i3;
        MenuItem item;
        dn3 dn3Var;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.l;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        dn3 dn3Var2 = new dn3(gn3Var, layoutInflaterFrom, this.o, R.layout.abc_cascading_menu_item_layout);
        int i4 = 1;
        if (!b() && this.E) {
            dn3Var2.c = true;
        } else if (b()) {
            int size = gn3Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item2 = gn3Var.getItem(i5);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            dn3Var2.c = z;
        }
        int iM = vn3.m(dn3Var2, context, this.m);
        zn3 zn3Var = new zn3(context, null, this.n);
        zn3Var.J = this.u;
        zn3Var.z = this;
        fq fqVar = zn3Var.I;
        fqVar.setOnDismissListener(this);
        zn3Var.y = this.x;
        zn3Var.v = this.w;
        zn3Var.H = true;
        fqVar.setFocusable(true);
        fqVar.setInputMethodMode(2);
        zn3Var.p(dn3Var2);
        zn3Var.q(iM);
        zn3Var.v = this.w;
        ArrayList arrayList = this.r;
        if (arrayList.size() > 0) {
            qm0Var = (qm0) ps4.e(1, arrayList);
            gn3 gn3Var2 = qm0Var.b;
            int size2 = gn3Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    i = i4;
                    item = null;
                    break;
                }
                item = gn3Var2.getItem(i6);
                if (item.hasSubMenu()) {
                    i = i4;
                    if (gn3Var == item.getSubMenu()) {
                        break;
                    }
                } else {
                    i = i4;
                }
                i6++;
                i4 = i;
            }
            if (item == null) {
                childAt = null;
            } else {
                nn1 nn1Var = qm0Var.a.m;
                ListAdapter adapter = nn1Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    dn3Var = (dn3) headerViewListAdapter.getWrappedAdapter();
                } else {
                    dn3Var = (dn3) adapter;
                    headersCount = 0;
                }
                int count = dn3Var.getCount();
                int i7 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (item == dn3Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                childAt = (i7 != -1 && (firstVisiblePosition = (i7 + headersCount) - nn1Var.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < nn1Var.getChildCount()) ? nn1Var.getChildAt(firstVisiblePosition) : null;
            }
        } else {
            i = 1;
            childAt = null;
            qm0Var = null;
        }
        if (childAt != null) {
            fqVar.setTouchModal(false);
            fqVar.setEnterTransition(null);
            nn1 nn1Var2 = ((qm0) arrayList.get(arrayList.size() - 1)).a.m;
            int[] iArr = new int[2];
            nn1Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.y.getWindowVisibleDisplayFrame(rect);
            if (this.z == i) {
                if (nn1Var2.getWidth() + iArr[0] + iM > rect.right) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
            } else if (iArr[0] - iM < 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            boolean z2 = i2 == 1;
            this.z = i2;
            zn3Var.y = childAt;
            if ((this.w & 5) != 5) {
                i3 = 0;
                iM = z2 ? childAt.getWidth() : 0 - iM;
            } else if (z2) {
                i3 = 0;
            } else {
                i3 = 0;
                iM = 0 - childAt.getWidth();
            }
            zn3Var.p = iM;
            zn3Var.u = true;
            zn3Var.t = true;
            zn3Var.l(i3);
        } else {
            if (this.A) {
                zn3Var.p = this.C;
            }
            if (this.B) {
                zn3Var.l(this.D);
            }
            Rect rect2 = this.k;
            zn3Var.G = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new qm0(zn3Var, gn3Var, this.z));
        zn3Var.h();
        nn1 nn1Var3 = zn3Var.m;
        nn1Var3.setOnKeyListener(this);
        if (qm0Var == null && this.F && gn3Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) nn1Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(gn3Var.m);
            nn1Var3.addHeaderView(frameLayout, null, false);
            zn3Var.h();
        }
    }
}
