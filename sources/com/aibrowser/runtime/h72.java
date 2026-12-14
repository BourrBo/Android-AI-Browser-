package com.aibrowser.runtime;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h72 {
    public final gm2 a;
    public final u51 b;
    public final l62 c;
    public boolean d = false;
    public int e = -1;

    public h72(gm2 gm2Var, u51 u51Var, ClassLoader classLoader, u62 u62Var, Bundle bundle) {
        this.a = gm2Var;
        this.b = u51Var;
        g72 g72Var = (g72) bundle.getParcelable("state");
        l62 l62VarY = l62.y(u62Var.a.w.Z, g72Var.k);
        l62VarY.o = g72Var.l;
        l62VarY.x = g72Var.m;
        l62VarY.z = g72Var.n;
        l62VarY.A = true;
        l62VarY.H = g72Var.o;
        l62VarY.I = g72Var.p;
        l62VarY.J = g72Var.q;
        l62VarY.M = g72Var.r;
        l62VarY.v = g72Var.s;
        l62VarY.L = g72Var.t;
        l62VarY.K = g72Var.u;
        l62VarY.W = cd3.values()[g72Var.v];
        l62VarY.r = g72Var.w;
        l62VarY.s = g72Var.x;
        l62VarY.R = g72Var.y;
        this.c = l62VarY;
        l62VarY.l = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a72 a72Var = l62VarY.D;
        if (a72Var != null && a72Var.N()) {
            lw.r("Fragment already added and state has been saved");
            throw null;
        }
        l62VarY.p = bundle2;
        if (a72.J(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + l62VarY);
        }
    }

    public final void a() {
        boolean zJ = a72.J(3);
        l62 l62Var = this.c;
        if (zJ) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + l62Var);
        }
        Bundle bundle = l62Var.l;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        l62Var.F.P();
        l62Var.k = 3;
        l62Var.O = false;
        l62Var.d0.E(new f62(l62Var, bundle2), "Fragment#onActivityCreated");
        if (!l62Var.O) {
            bv1.i(l62Var, " did not call through to super.onActivityCreated()");
            return;
        }
        if (a72.J(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + l62Var);
        }
        l62Var.l = null;
        a72 a72Var = l62Var.F;
        a72Var.H = false;
        a72Var.I = false;
        a72Var.O.g = false;
        a72Var.v(4);
        this.a.m(l62Var, false);
    }

    public final void b() {
        boolean zJ = a72.J(3);
        l62 l62Var = this.c;
        if (zJ) {
            Log.d("FragmentManager", "moveto ATTACHED: " + l62Var);
        }
        l62 l62Var2 = l62Var.q;
        h72 h72Var = null;
        u51 u51Var = this.b;
        if (l62Var2 != null) {
            h72 h72Var2 = (h72) ((HashMap) u51Var.l).get(l62Var2.o);
            if (h72Var2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(l62Var);
                l62 l62Var3 = l62Var.q;
                sb.append(" declared target fragment ");
                sb.append(l62Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            l62Var.r = l62Var.q.o;
            l62Var.q = null;
            h72Var = h72Var2;
        } else {
            String str = l62Var.r;
            if (str != null && (h72Var = (h72) ((HashMap) u51Var.l).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(l62Var);
                sb2.append(" declared target fragment ");
                lw.r(ps4.n(sb2, l62Var.r, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (h72Var != null) {
            h72Var.k();
        }
        a72 a72Var = l62Var.D;
        l62Var.E = a72Var.w;
        l62Var.G = a72Var.y;
        gm2 gm2Var = this.a;
        gm2Var.s(l62Var, false);
        ArrayList arrayList = l62Var.e0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((i62) it.next()).a();
        }
        arrayList.clear();
        l62Var.F.b(l62Var.E, l62Var.b(), l62Var);
        l62Var.k = 0;
        l62Var.O = false;
        l62Var.d0.E(new f62(l62Var, (byte) 13), "Fragment#onAttach");
        if (!l62Var.O) {
            bv1.i(l62Var, " did not call through to super.onAttach()");
            return;
        }
        Iterator it2 = l62Var.D.p.iterator();
        while (it2.hasNext()) {
            ((e72) it2.next()).b();
        }
        a72 a72Var2 = l62Var.F;
        a72Var2.H = false;
        a72Var2.I = false;
        a72Var2.O.g = false;
        a72Var2.v(0);
        gm2Var.n(l62Var, false);
    }

    public final int c() {
        l62 l62Var = this.c;
        if (l62Var.D == null) {
            return l62Var.k;
        }
        int iMin = this.e;
        int iOrdinal = l62Var.W.ordinal();
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (l62Var.x) {
            boolean z = l62Var.y;
            int i = this.e;
            if (z) {
                iMin = Math.max(i, 2);
            } else {
                iMin = i < 4 ? Math.min(iMin, l62Var.k) : Math.min(iMin, 1);
            }
        }
        if (l62Var.z && l62Var.P == null) {
            iMin = Math.min(iMin, 4);
        }
        if (!l62Var.u) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = l62Var.P;
        if (viewGroup != null) {
            lb1 lb1VarF = lb1.f(viewGroup, l62Var.r());
            Iterator it = lb1VarF.b.iterator();
            if (it.hasNext()) {
                throw null;
            }
            Iterator it2 = lb1VarF.c.iterator();
            if (it2.hasNext()) {
                throw null;
            }
        }
        if (l62Var.v) {
            iMin = l62Var.B() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (l62Var.Q && l62Var.k < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (l62Var.w) {
            iMin = Math.max(iMin, 3);
        }
        if (a72.J(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + l62Var);
        }
        return iMin;
    }

    public final void d() {
        Bundle bundle;
        boolean zJ = a72.J(3);
        l62 l62Var = this.c;
        if (zJ) {
            Log.d("FragmentManager", "moveto CREATED: " + l62Var);
        }
        Bundle bundle2 = l62Var.l;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
        if (l62Var.U) {
            l62Var.k = 1;
            Bundle bundle4 = l62Var.l;
            if (bundle4 == null || (bundle = bundle4.getBundle("childFragmentManager")) == null) {
                return;
            }
            l62Var.F.V(bundle);
            a72 a72Var = l62Var.F;
            a72Var.H = false;
            a72Var.I = false;
            a72Var.O.g = false;
            a72Var.v(1);
            return;
        }
        gm2 gm2Var = this.a;
        gm2Var.t(l62Var, false);
        l62Var.F.P();
        l62Var.k = 1;
        l62Var.O = false;
        l62Var.X.a(new j62());
        sj3 sj3Var = l62Var.d0;
        sj3Var.E(new g62(l62Var, bundle3, (byte) 0), "Fragment#onCreate");
        l62Var.U = true;
        if (!l62Var.O) {
            bv1.i(l62Var, " did not call through to super.onCreate()");
        } else {
            sj3Var.E(new f62(l62Var, (byte) 6), "FragmentLifecycle#handleLifecycleEvent(ON_CREATE)");
            gm2Var.o(l62Var, false);
        }
    }

    public final void e() {
        String resourceName;
        l62 l62Var = this.c;
        if (l62Var.x) {
            return;
        }
        if (a72.J(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + l62Var);
        }
        Bundle bundle = l62Var.l;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterK = l62Var.K(bundle2);
        ViewGroup viewGroup2 = l62Var.P;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = l62Var.I;
            if (i != 0) {
                if (i == -1) {
                    lw.v("Cannot create fragment ", l62Var, " for a container view with no id");
                    return;
                }
                viewGroup = (ViewGroup) l62Var.D.x.J(i);
                if (viewGroup == null) {
                    if (!l62Var.A && !l62Var.z) {
                        try {
                            resourceName = l62Var.a0().getResources().getResourceName(l62Var.I);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(l62Var.I) + " (" + resourceName + ") for fragment " + l62Var);
                    }
                } else if (!(viewGroup instanceof p62)) {
                    i72 i72Var = j72.a;
                    j72.b(new f72(l62Var, "Attempting to add fragment " + l62Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    j72.a(l62Var).getClass();
                }
            }
        }
        l62Var.P = viewGroup;
        l62Var.U(layoutInflaterK, viewGroup, bundle2);
        l62Var.k = 2;
    }

    public final void f() {
        boolean z;
        l62 l62VarO;
        boolean zJ = a72.J(3);
        l62 l62Var = this.c;
        if (zJ) {
            Log.d("FragmentManager", "movefrom CREATED: " + l62Var);
        }
        boolean z2 = l62Var.v && !l62Var.B();
        u51 u51Var = this.b;
        if (z2) {
            u51Var.x(l62Var.o, null);
        }
        if (!z2) {
            d72 d72Var = (d72) u51Var.n;
            if (!((d72Var.b.containsKey(l62Var.o) && d72Var.e) ? d72Var.f : true)) {
                String str = l62Var.r;
                if (str != null && (l62VarO = u51Var.o(str)) != null && l62VarO.M) {
                    l62Var.q = l62VarO;
                }
                l62Var.k = 0;
                return;
            }
        }
        n62 n62Var = l62Var.E;
        if (n62Var != null) {
            z = ((d72) u51Var.n).f;
        } else {
            Context context = n62Var.Z;
            z = context instanceof Activity ? !((Activity) context).isChangingConfigurations() : true;
        }
        if (z2 || z) {
            ((d72) u51Var.n).e(l62Var, false);
        }
        l62Var.F.m();
        sj3 sj3Var = l62Var.d0;
        sj3Var.E(new f62(l62Var, (byte) 0), "FragmentLifecycle#handleLifecycleEvent(ON_DESTROY)");
        l62Var.k = 0;
        l62Var.O = false;
        l62Var.U = false;
        sj3Var.E(new f62(l62Var, (byte) 1), "Fragment#onDestroy");
        if (!l62Var.O) {
            bv1.i(l62Var, " did not call through to super.onDestroy()");
            return;
        }
        this.a.p(l62Var, false);
        for (h72 h72Var : u51Var.q()) {
            if (h72Var != null) {
                l62 l62Var2 = h72Var.c;
                if (l62Var.o.equals(l62Var2.r)) {
                    l62Var2.q = l62Var;
                    l62Var2.r = null;
                }
            }
        }
        String str2 = l62Var.r;
        if (str2 != null) {
            l62Var.q = u51Var.o(str2);
        }
        u51Var.v(this);
    }

    public final void g() {
        boolean zJ = a72.J(3);
        l62 l62Var = this.c;
        if (zJ) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + l62Var);
        }
        sj3 sj3Var = l62Var.d0;
        l62Var.F.v(1);
        l62Var.k = 1;
        l62Var.O = false;
        sj3Var.E(new f62(l62Var, (byte) 5), "Fragment#onDestroyView");
        if (!l62Var.O) {
            bv1.i(l62Var, " did not call through to super.onDestroyView()");
            return;
        }
        ax5 ax5Var = ((pg3) ba1.u(l62Var).m).b;
        if (ax5Var.e() > 0) {
            ax5Var.f(0).getClass();
            zu3.c();
            return;
        }
        l62Var.B = false;
        this.a.z(l62Var, false);
        l62Var.P = null;
        l62Var.Z = null;
        l62Var.a0.e(null);
        l62Var.y = false;
    }

    public final void h() {
        if (a72.J(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.c);
        }
        l62 l62Var = this.c;
        l62Var.k = -1;
        l62Var.O = false;
        l62Var.d0.E(new f62(l62Var, (byte) 2), "Fragment#onDetach");
        if (!l62Var.O) {
            bv1.i(l62Var, " did not call through to super.onDetach()");
            return;
        }
        a72 a72Var = l62Var.F;
        if (!a72Var.J) {
            a72Var.m();
            l62Var.F = new a72();
        }
        this.a.q(this.c, false);
        l62 l62Var2 = this.c;
        l62Var2.k = -1;
        l62Var2.E = null;
        l62Var2.Y.b = null;
        l62 l62Var3 = this.c;
        l62Var3.G = null;
        l62Var3.D = null;
        if (!l62Var3.v || l62Var3.B()) {
            d72 d72Var = (d72) this.b.n;
            if (!((d72Var.b.containsKey(this.c.o) && d72Var.e) ? d72Var.f : true)) {
                return;
            }
        }
        if (a72.J(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.c);
        }
        this.c.x();
    }

    public final void i() {
        l62 l62Var = this.c;
        if (l62Var.x && l62Var.y && !l62Var.B) {
            if (a72.J(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + l62Var);
            }
            Bundle bundle = l62Var.l;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            l62Var.U(l62Var.K(bundle2), null, bundle2);
        }
    }

    public final l62 j() {
        return this.c;
    }

    public final void k() {
        u51 u51Var = this.b;
        boolean z = this.d;
        l62 l62Var = this.c;
        if (z) {
            if (a72.J(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + l62Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int iC = c();
                int i = l62Var.k;
                if (iC == i) {
                    if (!z2 && i == -1 && l62Var.v && !l62Var.B()) {
                        if (a72.J(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + l62Var);
                        }
                        ((d72) u51Var.n).e(l62Var, true);
                        u51Var.v(this);
                        if (a72.J(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + l62Var);
                        }
                        l62Var.x();
                    }
                    if (l62Var.T) {
                        a72 a72Var = l62Var.D;
                        if (a72Var != null && l62Var.u && a72.K(l62Var)) {
                            a72Var.G = true;
                        }
                        l62Var.T = false;
                        l62Var.F.p();
                    }
                    return;
                }
                if (iC <= i) {
                    switch (i - 1) {
                        case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                            h();
                            break;
                        case 0:
                            f();
                            break;
                        case 1:
                            g();
                            l62Var.k = 1;
                            break;
                        case 2:
                            l62Var.y = false;
                            l62Var.k = 2;
                            break;
                        case 3:
                            if (a72.J(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + l62Var);
                            }
                            l62Var.k = 3;
                            break;
                        case 4:
                            r();
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            l62Var.k = 5;
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            l();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            b();
                            break;
                        case 1:
                            d();
                            break;
                        case 2:
                            i();
                            e();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            l62Var.k = 4;
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            q();
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            l62Var.k = 6;
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            n();
                            break;
                    }
                }
                z2 = true;
            }
        } finally {
            this.d = false;
        }
    }

    public final void l() {
        boolean zJ = a72.J(3);
        l62 l62Var = this.c;
        if (zJ) {
            Log.d("FragmentManager", "movefrom RESUMED: " + l62Var);
        }
        sj3 sj3Var = l62Var.d0;
        a72 a72Var = l62Var.F;
        if (a72Var.h != null) {
            a72Var.d();
        }
        a72Var.v(5);
        sj3Var.E(new f62(l62Var, (byte) 14), "FragmentLifecycle#handleLifecycleEvent(ON_PAUSE)");
        l62Var.k = 6;
        l62Var.O = false;
        sj3Var.E(new f62(l62Var, (byte) 15), "Fragment#onPause");
        if (l62Var.O) {
            this.a.r(l62Var, false);
        } else {
            bv1.i(l62Var, " did not call through to super.onPause()");
        }
    }

    public final void m(ClassLoader classLoader) {
        l62 l62Var = this.c;
        Bundle bundle = l62Var.l;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (l62Var.l.getBundle("savedInstanceState") == null) {
            l62Var.l.putBundle("savedInstanceState", new Bundle());
        }
        try {
            l62Var.m = l62Var.l.getSparseParcelableArray("viewState");
            l62Var.n = l62Var.l.getBundle("viewRegistryState");
            g72 g72Var = (g72) l62Var.l.getParcelable("state");
            if (g72Var != null) {
                l62Var.r = g72Var.w;
                l62Var.s = g72Var.x;
                l62Var.R = g72Var.y;
            }
            if (l62Var.R) {
                return;
            }
            l62Var.Q = true;
        } catch (BadParcelableException e) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + l62Var, e);
        }
    }

    public final void n() {
        boolean zJ = a72.J(3);
        l62 l62Var = this.c;
        if (zJ) {
            Log.d("FragmentManager", "moveto RESUMED: " + l62Var);
        }
        k62 k62Var = l62Var.S;
        View view = k62Var == null ? null : k62Var.i;
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        l62Var.g().i = null;
        l62Var.F.P();
        l62Var.F.A(true);
        l62Var.k = 7;
        l62Var.O = false;
        sj3 sj3Var = l62Var.d0;
        sj3Var.E(new f62(l62Var, (byte) 3), "Fragment#onResume");
        if (!l62Var.O) {
            bv1.i(l62Var, " did not call through to super.onResume()");
            return;
        }
        sj3Var.E(new f62(l62Var, (byte) 4), "FragmentLifecycle#handleLifecycleEvent(ON_RESUME)");
        a72 a72Var = l62Var.F;
        a72Var.H = false;
        a72Var.I = false;
        a72Var.O.g = false;
        a72Var.v(7);
        this.a.u(l62Var, false);
        this.b.x(l62Var.o, null);
        l62Var.l = null;
        l62Var.m = null;
        l62Var.n = null;
    }

    public final Bundle o() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        l62 l62Var = this.c;
        if (l62Var.k == -1 && (bundle = l62Var.l) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new g72(l62Var));
        if (l62Var.k > 0) {
            Bundle bundle3 = new Bundle();
            l62Var.d0.E(new g62(l62Var, bundle3, (byte) 1), "Fragment#onSaveInstanceState");
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.a.v(l62Var, bundle3, false);
            Bundle bundle4 = new Bundle();
            l62Var.c0.H(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleW = l62Var.F.W();
            if (!bundleW.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleW);
            }
            SparseArray<? extends Parcelable> sparseArray = l62Var.m;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = l62Var.n;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = l62Var.p;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    public final void p(int i) {
        this.e = i;
    }

    public final void q() {
        boolean zJ = a72.J(3);
        l62 l62Var = this.c;
        if (zJ) {
            Log.d("FragmentManager", "moveto STARTED: " + l62Var);
        }
        l62Var.F.P();
        l62Var.F.A(true);
        l62Var.k = 5;
        l62Var.O = false;
        sj3 sj3Var = l62Var.d0;
        sj3Var.E(new f62(l62Var, (byte) 11), "Fragment#onStart");
        if (!l62Var.O) {
            bv1.i(l62Var, " did not call through to super.onStart()");
            return;
        }
        sj3Var.E(new f62(l62Var, (byte) 12), "FragmentLifecycle#handleLifecycleEvent(ON_START)");
        a72 a72Var = l62Var.F;
        a72Var.H = false;
        a72Var.I = false;
        a72Var.O.g = false;
        a72Var.v(5);
        this.a.w(l62Var, false);
    }

    public final void r() {
        boolean zJ = a72.J(3);
        l62 l62Var = this.c;
        if (zJ) {
            Log.d("FragmentManager", "movefrom STARTED: " + l62Var);
        }
        sj3 sj3Var = l62Var.d0;
        a72 a72Var = l62Var.F;
        a72Var.I = true;
        a72Var.O.g = true;
        a72Var.v(4);
        sj3Var.E(new f62(l62Var, (byte) 8), "FragmentLifecycle#handleLifecycleEvent(ON_STOP)");
        l62Var.k = 4;
        l62Var.O = false;
        sj3Var.E(new f62(l62Var, (byte) 9), "Fragment#onStop");
        if (l62Var.O) {
            this.a.y(l62Var, false);
        } else {
            bv1.i(l62Var, " did not call through to super.onStop()");
        }
    }

    public h72(gm2 gm2Var, u51 u51Var, l62 l62Var) {
        this.a = gm2Var;
        this.b = u51Var;
        this.c = l62Var;
    }

    public h72(gm2 gm2Var, u51 u51Var, l62 l62Var, Bundle bundle) {
        this.a = gm2Var;
        this.b = u51Var;
        this.c = l62Var;
        l62Var.m = null;
        l62Var.n = null;
        l62Var.C = 0;
        l62Var.y = false;
        l62Var.u = false;
        l62 l62Var2 = l62Var.q;
        l62Var.r = l62Var2 != null ? l62Var2.o : null;
        l62Var.q = null;
        l62Var.l = bundle;
        l62Var.p = bundle.getBundle("arguments");
    }
}
