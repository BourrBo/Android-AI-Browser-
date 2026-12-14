package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.aibrowser.runtime.b17;
import com.aibrowser.runtime.ci2;
import com.aibrowser.runtime.ej7;
import com.aibrowser.runtime.em8;
import com.aibrowser.runtime.ev6;
import com.aibrowser.runtime.fb2;
import com.aibrowser.runtime.fo;
import com.aibrowser.runtime.ip2;
import com.aibrowser.runtime.jc2;
import com.aibrowser.runtime.kc2;
import com.aibrowser.runtime.l07;
import com.aibrowser.runtime.l85;
import com.aibrowser.runtime.lc;
import com.aibrowser.runtime.lc2;
import com.aibrowser.runtime.ln3;
import com.aibrowser.runtime.lw;
import com.aibrowser.runtime.mc;
import com.aibrowser.runtime.mc2;
import com.aibrowser.runtime.nz6;
import com.aibrowser.runtime.oj7;
import com.aibrowser.runtime.sw7;
import com.aibrowser.runtime.t10;
import com.aibrowser.runtime.tl7;
import com.aibrowser.runtime.tx1;
import com.aibrowser.runtime.ub8;
import com.aibrowser.runtime.uq7;
import com.aibrowser.runtime.uy0;
import com.aibrowser.runtime.uz6;
import com.aibrowser.runtime.vt7;
import com.aibrowser.runtime.vz7;
import com.aibrowser.runtime.xq8;
import com.aibrowser.runtime.zu3;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements fo {
    public static final tx1[] x = new tx1[0];
    public volatile String a;
    public l85 b;
    public final Context c;
    public final xq8 d;
    public final tl7 e;
    public final Object f;
    public final Object g;
    public oj7 h;
    public t10 i;
    public IInterface j;
    public final ArrayList k;
    public vt7 l;
    public byte m;
    public final ln3 n;
    public final ev6 o;
    public final short p;
    public final String q;
    public volatile String r;
    public uy0 s;
    public boolean t;
    public volatile ub8 u;
    public final AtomicInteger v;
    public final Set w;

    /* JADX WARN: Multi-variable type inference failed */
    public a(Context context, Looper looper, int i, lc lcVar, lc2 lc2Var, mc2 mc2Var) {
        xq8 xq8Var;
        synchronized (xq8.g) {
            try {
                xq8Var = xq8.h;
                if (xq8Var == null) {
                    xq8Var = new xq8(context.getApplicationContext(), context.getMainLooper());
                    xq8.h = xq8Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object obj = jc2.c;
        ip2.i(lc2Var);
        ip2.i(mc2Var);
        ln3 ln3Var = new ln3((Object) lc2Var, (byte) 21);
        ev6 ev6Var = new ev6(mc2Var);
        String str = (String) lcVar.n;
        this.a = null;
        this.f = new Object();
        this.g = new Object();
        this.k = new ArrayList();
        this.m = (byte) 1;
        this.s = null;
        this.t = false;
        this.u = null;
        this.v = new AtomicInteger(0);
        ip2.j("Context must not be null", context);
        this.c = context;
        ip2.j("Looper must not be null", looper);
        this.d = xq8Var;
        this.e = new tl7(this, looper);
        this.p = i;
        this.n = ln3Var;
        this.o = ev6Var;
        this.q = str;
        Set set = (Set) lcVar.l;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                lw.r("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.w = set;
    }

    public static /* bridge */ /* synthetic */ boolean u(a aVar, int i, int i2, IInterface iInterface) {
        synchronized (aVar.f) {
            try {
                if (aVar.m != i) {
                    return false;
                }
                aVar.v(i2, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.aibrowser.runtime.fo
    public final Set a() {
        return j() ? this.w : Collections.EMPTY_SET;
    }

    @Override // com.aibrowser.runtime.fo
    public final void b(String str) {
        this.a = str;
        n();
    }

    @Override // com.aibrowser.runtime.fo
    public final void c(t10 t10Var) {
        this.i = t10Var;
        v(2, null);
    }

    @Override // com.aibrowser.runtime.fo
    public final boolean d() {
        boolean z;
        synchronized (this.f) {
            byte b = this.m;
            z = true;
            if (b != 2 && b != 3) {
                z = false;
            }
        }
        return z;
    }

    @Override // com.aibrowser.runtime.fo
    public final void e() {
        if (!f() || this.b == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    @Override // com.aibrowser.runtime.fo
    public final boolean f() {
        boolean z;
        synchronized (this.f) {
            z = this.m == 4;
        }
        return z;
    }

    @Override // com.aibrowser.runtime.fo
    public final tx1[] h() {
        ub8 ub8Var = this.u;
        if (ub8Var == null) {
            return null;
        }
        return ub8Var.l;
    }

    @Override // com.aibrowser.runtime.fo
    public final String i() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.fo
    public boolean j() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.fo
    public final void k(ci2 ci2Var, Set set) {
        Bundle bundleP = p();
        String str = this.r;
        int i = kc2.a;
        Scope[] scopeArr = fb2.y;
        Bundle bundle = new Bundle();
        short s = this.p;
        tx1[] tx1VarArr = fb2.z;
        fb2 fb2Var = new fb2(6, s, i, null, null, scopeArr, bundle, null, tx1VarArr, tx1VarArr, true, 0, false, str);
        fb2Var.n = this.c.getPackageName();
        fb2Var.q = bundleP;
        if (set != null) {
            fb2Var.p = (Scope[]) set.toArray(new Scope[0]);
        }
        if (j()) {
            fb2Var.r = new Account("<<default account>>", "com.google");
            if (ci2Var != 0) {
                fb2Var.o = ((nz6) ci2Var).d;
            }
        }
        fb2Var.s = x;
        fb2Var.t = o();
        if (this instanceof b17) {
            fb2Var.w = true;
        }
        try {
            try {
                synchronized (this.g) {
                    try {
                        oj7 oj7Var = this.h;
                        if (oj7Var != null) {
                            oj7Var.a(new uq7(this, this.v.get()), fb2Var);
                        } else {
                            Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (RemoteException | RuntimeException e) {
                Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
                int i2 = this.v.get();
                sw7 sw7Var = new sw7(this, 8, null, null);
                tl7 tl7Var = this.e;
                tl7Var.sendMessage(tl7Var.obtainMessage(1, i2, -1, sw7Var));
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            int i3 = this.v.get();
            tl7 tl7Var2 = this.e;
            tl7Var2.sendMessage(tl7Var2.obtainMessage(6, i3, 3));
        } catch (SecurityException e3) {
            throw e3;
        }
    }

    @Override // com.aibrowser.runtime.fo
    public final void l(ev6 ev6Var) {
        ((uz6) ev6Var.k).o.m.post(new mc((Object) ev6Var, (byte) 14));
    }

    public IInterface m(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof l07 ? (l07) iInterfaceQueryLocalInterface : new l07(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 0);
    }

    public final void n() {
        this.v.incrementAndGet();
        synchronized (this.k) {
            try {
                int size = this.k.size();
                int i = 0;
                while (true) {
                    ArrayList arrayList = this.k;
                    if (i < size) {
                        ej7 ej7Var = (ej7) arrayList.get(i);
                        synchronized (ej7Var) {
                            ej7Var.a = null;
                        }
                        i++;
                    } else {
                        arrayList.clear();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.g) {
            this.h = null;
        }
        v(1, null);
    }

    public tx1[] o() {
        return x;
    }

    public Bundle p() {
        return new Bundle();
    }

    public final IInterface q() {
        IInterface iInterface;
        synchronized (this.f) {
            try {
                if (this.m == 5) {
                    throw new DeadObjectException();
                }
                if (!f()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.j;
                ip2.j("Client is connected but service is null", iInterface);
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public String r() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    public String s() {
        return "com.google.android.gms.signin.service.START";
    }

    public boolean t() {
        return g() >= 211700000;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v(int i, IInterface iInterface) {
        l85 l85Var;
        if ((i == 4) != (iInterface != null)) {
            zu3.m();
            return;
        }
        synchronized (this.f) {
            try {
                this.m = i;
                this.j = iInterface;
                if (i == 1) {
                    vt7 vt7Var = this.l;
                    if (vt7Var != null) {
                        xq8 xq8Var = this.d;
                        String str = this.b.a;
                        ip2.i(str);
                        this.b.getClass();
                        if (this.q == null) {
                            this.c.getClass();
                        }
                        xq8Var.a(str, vt7Var, this.b.b);
                        this.l = null;
                    }
                } else if (i == 2 || i == 3) {
                    vt7 vt7Var2 = this.l;
                    if (vt7Var2 != null && (l85Var = this.b) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + l85Var.a + " on com.google.android.gms");
                        xq8 xq8Var2 = this.d;
                        String str2 = this.b.a;
                        ip2.i(str2);
                        this.b.getClass();
                        if (this.q == null) {
                            this.c.getClass();
                        }
                        xq8Var2.a(str2, vt7Var2, this.b.b);
                        this.v.incrementAndGet();
                    }
                    vt7 vt7Var3 = new vt7(this, this.v.get());
                    this.l = vt7Var3;
                    String strS = s();
                    boolean zT = t();
                    this.b = new l85(strS, zT);
                    if (zT && g() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.b.a)));
                    }
                    xq8 xq8Var3 = this.d;
                    String str3 = this.b.a;
                    ip2.i(str3);
                    this.b.getClass();
                    String name = this.q;
                    if (name == null) {
                        name = this.c.getClass().getName();
                    }
                    if (!xq8Var3.b(new em8(str3, this.b.b), vt7Var3, name)) {
                        Log.w("GmsClient", "unable to connect to service: " + this.b.a + " on com.google.android.gms");
                        int i2 = this.v.get();
                        vz7 vz7Var = new vz7(this, 16);
                        tl7 tl7Var = this.e;
                        tl7Var.sendMessage(tl7Var.obtainMessage(7, i2, -1, vz7Var));
                    }
                } else if (i == 4) {
                    ip2.i(iInterface);
                    System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
