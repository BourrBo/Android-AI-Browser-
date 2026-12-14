package com.aibrowser.runtime;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l62 implements ComponentCallbacks, View.OnCreateContextMenuListener, od3, ns6, yd2, jc5 {
    public static final Object h0 = new Object();
    public boolean A;
    public boolean B;
    public int C;
    public a72 D;
    public n62 E;
    public l62 G;
    public int H;
    public int I;
    public String J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean O;
    public ViewGroup P;
    public boolean Q;
    public k62 S;
    public boolean T;
    public boolean U;
    public String V;
    public cd3 W;
    public rd3 X;
    public final w01 Y;
    public l72 Z;
    public final it3 a0;
    public lc5 b0;
    public gm2 c0;
    public final sj3 d0;
    public final ArrayList e0;
    public final i62 f0;
    public final i62 g0;
    public Bundle l;
    public SparseArray m;
    public Bundle n;
    public Bundle p;
    public l62 q;
    public int s;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public int k = -1;
    public String o = UUID.randomUUID().toString();
    public String r = null;
    public Boolean t = null;
    public a72 F = new a72();
    public final boolean N = true;
    public boolean R = true;

    public l62() {
        new mc((Object) this, (byte) 6);
        this.W = cd3.o;
        this.Y = new w01();
        this.a0 = new it3();
        this.d0 = new sj3((Object) this, (byte) 23);
        new AtomicInteger();
        this.e0 = new ArrayList();
        this.f0 = new i62(this, (byte) 0);
        this.g0 = new i62(this, (byte) 1);
        w();
    }

    public static l62 y(Context context, String str) {
        try {
            return (l62) u62.b(context.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new lu0(ps4.l("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new lu0(ps4.l("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new lu0(ps4.l("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new lu0(ps4.l("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }

    public final boolean A() {
        if (this.K) {
            return true;
        }
        a72 a72Var = this.D;
        if (a72Var != null) {
            l62 l62Var = this.G;
            a72Var.getClass();
            if (l62Var == null ? false : l62Var.A()) {
                return true;
            }
        }
        return false;
    }

    public final boolean B() {
        return this.C > 0;
    }

    public final boolean C() {
        if (!this.N) {
            return false;
        }
        if (this.D != null) {
            l62 l62Var = this.G;
            if (!(l62Var == null ? true : l62Var.C())) {
                return false;
            }
        }
        return true;
    }

    public final void D() {
        this.F.P();
    }

    public void E() {
        this.O = true;
    }

    public void F(int i, int i2, Intent intent) {
        if (a72.J(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void G(Context context) {
        this.O = true;
        n62 n62Var = this.E;
        if ((n62Var == null ? null : n62Var.Y) != null) {
            this.O = true;
        }
    }

    public void H(Bundle bundle) {
        Bundle bundle2;
        this.O = true;
        Bundle bundle3 = this.l;
        if (bundle3 != null && (bundle2 = bundle3.getBundle("childFragmentManager")) != null) {
            this.F.V(bundle2);
            a72 a72Var = this.F;
            a72Var.H = false;
            a72Var.I = false;
            a72Var.O.g = false;
            a72Var.v(1);
        }
        a72 a72Var2 = this.F;
        if (a72Var2.v >= 1) {
            return;
        }
        a72Var2.H = false;
        a72Var2.I = false;
        a72Var2.O.g = false;
        a72Var2.v(1);
    }

    public void I() {
        this.O = true;
    }

    public void J() {
        this.O = true;
    }

    public LayoutInflater K(Bundle bundle) {
        n62 n62Var = this.E;
        if (n62Var == null) {
            lw.r("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        o62 o62Var = n62Var.c0;
        LayoutInflater layoutInflaterCloneInContext = o62Var.getLayoutInflater().cloneInContext(o62Var);
        layoutInflaterCloneInContext.setFactory2(this.F.f);
        return layoutInflaterCloneInContext;
    }

    public final void L() {
        this.O = true;
        n62 n62Var = this.E;
        if ((n62Var == null ? null : n62Var.Y) != null) {
            this.O = true;
        }
    }

    public void M() {
        this.O = true;
    }

    public void N() {
        this.O = true;
    }

    public abstract void P();

    public void Q() {
        this.O = true;
    }

    public final void R() {
        this.O = true;
    }

    public final boolean S() {
        if (this.K) {
            return false;
        }
        return this.F.k();
    }

    public final boolean T() {
        if (this.K) {
            return false;
        }
        return this.F.l();
    }

    public void U(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.F.P();
        this.B = true;
        this.Z = new l72(this, f(), new f62(this, (byte) 7));
        this.d0.E(new h62(this, layoutInflater, viewGroup, bundle), "Fragment#onCreateView");
        if (this.Z.o == null) {
            this.Z = null;
        } else {
            lw.r("Called getViewLifecycleOwner() but onCreateView() returned null");
        }
    }

    public final void V() {
        this.O = true;
    }

    public final boolean W() {
        if (this.K) {
            return false;
        }
        return this.F.q();
    }

    public final void X() {
        if (this.K) {
            return;
        }
        this.F.r();
    }

    public final boolean Y() {
        if (this.K) {
            return false;
        }
        return this.F.u();
    }

    public final void Z() {
        this.D.getClass();
        boolean zM = a72.M(this);
        Boolean bool = this.t;
        if (bool == null || bool.booleanValue() != zM) {
            this.t = Boolean.valueOf(zM);
            a72 a72Var = this.F;
            a72Var.f0();
            a72Var.s(a72Var.z);
        }
    }

    public final Context a0() {
        Context contextL = l();
        if (contextL != null) {
            return contextL;
        }
        lw.t("Fragment ", this, " not attached to a context.");
        return null;
    }

    public t60 b() {
        return new eh1(this);
    }

    public final void b0(int i, int i2, int i3, int i4) {
        if (this.S == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        g().b = i;
        g().c = i2;
        g().d = i3;
        g().e = i4;
    }

    public void c(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.H));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.I));
        printWriter.print(" mTag=");
        printWriter.println(this.J);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.k);
        printWriter.print(" mWho=");
        printWriter.print(this.o);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.C);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.u);
        printWriter.print(" mRemoving=");
        printWriter.print(this.v);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.x);
        printWriter.print(" mInLayout=");
        printWriter.println(this.y);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.K);
        printWriter.print(" mDetached=");
        printWriter.print(this.L);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.N);
        printWriter.print(" mHasMenu=");
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.M);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.R);
        if (this.D != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.D);
        }
        if (this.E != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.E);
        }
        if (this.G != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.G);
        }
        if (this.p != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.p);
        }
        if (this.l != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.l);
        }
        if (this.m != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.m);
        }
        if (this.n != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.n);
        }
        l62 l62VarO = this.q;
        if (l62VarO == null) {
            a72 a72Var = this.D;
            l62VarO = (a72Var == null || (str2 = this.r) == null) ? null : a72Var.c.o(str2);
        }
        if (l62VarO != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(l62VarO);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.s);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(s());
        if (n() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(n());
        }
        if (o() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(o());
        }
        if (t() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(t());
        }
        if (u() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(u());
        }
        if (this.P != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.P);
        }
        if (l() != null) {
            ba1.u(this).q(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.F + ":");
        this.F.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final void c0(boolean z) {
        if (this.S == null) {
            return;
        }
        g().a = z;
    }

    @Override // com.aibrowser.runtime.yd2
    public final ks6 d() {
        Application application = null;
        if (this.D == null) {
            lw.r("Can't access ViewModels from detached fragment");
            return null;
        }
        lc5 lc5Var = this.b0;
        if (lc5Var != null) {
            return lc5Var;
        }
        for (Context applicationContext = a0().getApplicationContext(); applicationContext instanceof ContextWrapper; applicationContext = ((ContextWrapper) applicationContext).getBaseContext()) {
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
        }
        if (application == null && a72.J(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + a0().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        lc5 lc5Var2 = new lc5(application, this, this.p);
        this.b0 = lc5Var2;
        return lc5Var2;
    }

    @Override // com.aibrowser.runtime.yd2
    public final bt3 e() {
        Application application;
        Context applicationContext = a0().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && a72.J(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + a0().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        bt3 bt3Var = new bt3(0);
        LinkedHashMap linkedHashMap = bt3Var.a;
        if (application != null) {
            linkedHashMap.put(js6.d, application);
        }
        linkedHashMap.put(y75.J, this);
        linkedHashMap.put(y75.K, this);
        Bundle bundle = this.p;
        if (bundle != null) {
            linkedHashMap.put(y75.L, bundle);
        }
        return bt3Var;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // com.aibrowser.runtime.ns6
    public final ms6 f() {
        if (this.D == null) {
            lw.r("Can't access ViewModels from detached fragment");
            return null;
        }
        if (q() == 1) {
            lw.r("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap map = this.D.O.d;
        ms6 ms6Var = (ms6) map.get(this.o);
        if (ms6Var != null) {
            return ms6Var;
        }
        ms6 ms6Var2 = new ms6();
        map.put(this.o, ms6Var2);
        return ms6Var2;
    }

    public final k62 g() {
        k62 k62Var = this.S;
        if (k62Var != null) {
            return k62Var;
        }
        k62 k62Var2 = new k62();
        Object obj = h0;
        k62Var2.f = obj;
        k62Var2.g = obj;
        k62Var2.h = obj;
        k62Var2.i = null;
        this.S = k62Var2;
        return k62Var2;
    }

    public final l62 h(String str) {
        return str.equals(this.o) ? this : this.F.c.p(str);
    }

    public final o62 i() {
        n62 n62Var = this.E;
        if (n62Var == null) {
            return null;
        }
        return (o62) n62Var.Y;
    }

    @Override // com.aibrowser.runtime.jc5
    public final gm2 j() {
        return (gm2) this.c0.l;
    }

    public final a72 k() {
        if (this.E != null) {
            return this.F;
        }
        lw.t("Fragment ", this, " has not been attached yet.");
        return null;
    }

    public final Context l() {
        n62 n62Var = this.E;
        if (n62Var == null) {
            return null;
        }
        return n62Var.Z;
    }

    @Override // com.aibrowser.runtime.od3
    public final rd3 m() {
        return this.X;
    }

    public final int n() {
        k62 k62Var = this.S;
        if (k62Var == null) {
            return 0;
        }
        return k62Var.b;
    }

    public final int o() {
        k62 k62Var = this.S;
        if (k62Var == null) {
            return 0;
        }
        return k62Var.c;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.O = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        o62 o62VarI = i();
        if (o62VarI != null) {
            o62VarI.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            lw.t("Fragment ", this, " not attached to an activity.");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.O = true;
    }

    public final o62 p() {
        n62 n62Var = this.E;
        if (n62Var == null) {
            return null;
        }
        return n62Var.c0;
    }

    public final int q() {
        cd3 cd3Var = this.W;
        return (cd3Var == cd3.l || this.G == null) ? cd3Var.ordinal() : Math.min(cd3Var.ordinal(), this.G.q());
    }

    public final a72 r() {
        a72 a72Var = this.D;
        if (a72Var != null) {
            return a72Var;
        }
        lw.t("Fragment ", this, " not associated with a fragment manager.");
        return null;
    }

    public final boolean s() {
        k62 k62Var = this.S;
        if (k62Var == null) {
            return false;
        }
        return k62Var.a;
    }

    public final int t() {
        k62 k62Var = this.S;
        if (k62Var == null) {
            return 0;
        }
        return k62Var.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.o);
        if (this.H != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.H));
        }
        if (this.J != null) {
            sb.append(" tag=");
            sb.append(this.J);
        }
        sb.append(")");
        return sb.toString();
    }

    public final int u() {
        k62 k62Var = this.S;
        if (k62Var == null) {
            return 0;
        }
        return k62Var.e;
    }

    public final String v(int i) {
        return a0().getResources().getString(i);
    }

    public final void w() {
        this.X = new rd3(this, true);
        this.c0 = new gm2(new ic5(this, new ai(this, (byte) 29)));
        this.b0 = null;
        ArrayList arrayList = this.e0;
        i62 i62Var = this.f0;
        if (!arrayList.contains(i62Var)) {
            if (this.k >= 0) {
                i62Var.a();
            } else {
                arrayList.add(i62Var);
            }
        }
        i62 i62Var2 = this.g0;
        if (arrayList.contains(i62Var2)) {
            return;
        }
        if (this.k >= 0) {
            i62Var2.a();
        } else {
            arrayList.add(i62Var2);
        }
    }

    public final void x() {
        w();
        this.V = this.o;
        this.o = UUID.randomUUID().toString();
        this.u = false;
        this.v = false;
        this.x = false;
        this.y = false;
        this.A = false;
        this.C = 0;
        this.D = null;
        this.F = new a72();
        this.E = null;
        this.H = 0;
        this.I = 0;
        this.J = null;
        this.K = false;
        this.L = false;
    }

    public final boolean z() {
        return this.E != null && this.u;
    }

    public void O(Bundle bundle) {
    }
}
