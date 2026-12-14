package com.aibrowser.runtime;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uz6 implements lc2, mc2 {
    public final fo d;
    public final to e;
    public final wx6 f;
    public final int i;
    public final g07 j;
    public boolean k;
    public final /* synthetic */ nc2 o;
    public final LinkedList c = new LinkedList();
    public final HashSet g = new HashSet();
    public final HashMap h = new HashMap();
    public final ArrayList l = new ArrayList();
    public uy0 m = null;
    public int n = 0;

    public uz6(nc2 nc2Var, u07 u07Var) {
        this.o = nc2Var;
        Looper looper = nc2Var.m.getLooper();
        oz5 oz5VarA = u07Var.a();
        lc lcVar = new lc((String) oz5VarA.m, (String) oz5VarA.n, (gx) oz5VarA.l);
        fo foVarA = ((oz6) u07Var.c.l).a(u07Var.a, looper, lcVar, u07Var.d, this, this);
        String str = u07Var.b;
        if (str != null && (foVarA instanceof com.google.android.gms.common.internal.a)) {
            ((com.google.android.gms.common.internal.a) foVarA).r = str;
        }
        if (str != null && (foVarA instanceof a04)) {
            ps4.w(foVarA);
            throw null;
        }
        this.d = foVarA;
        this.e = u07Var.e;
        wx6 wx6Var = new wx6();
        wx6Var.k = Collections.synchronizedMap(new WeakHashMap());
        wx6Var.l = Collections.synchronizedMap(new WeakHashMap());
        this.f = wx6Var;
        this.i = u07Var.f;
        if (!foVarA.j()) {
            this.j = null;
            return;
        }
        Context context = nc2Var.e;
        z07 z07Var = nc2Var.m;
        oz5 oz5VarA2 = u07Var.a();
        this.j = new g07(context, z07Var, new lc((String) oz5VarA2.m, (String) oz5VarA2.n, (gx) oz5VarA2.l));
    }

    @Override // com.aibrowser.runtime.mc2
    public final void a(uy0 uy0Var) {
        o(uy0Var, null);
    }

    public final void b(uy0 uy0Var) {
        HashSet hashSet = this.g;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
        } else if (it.next() != null) {
            zu3.c();
        } else {
            if (es8.a(uy0Var, uy0.o)) {
                this.d.e();
            }
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.lc2
    public final void c(int i) {
        Looper looperMyLooper = Looper.myLooper();
        z07 z07Var = this.o.m;
        if (looperMyLooper == z07Var.getLooper()) {
            i(i);
        } else {
            z07Var.post(new tz6(this, i));
        }
    }

    @Override // com.aibrowser.runtime.lc2
    public final void d() {
        Looper looperMyLooper = Looper.myLooper();
        z07 z07Var = this.o.m;
        if (looperMyLooper == z07Var.getLooper()) {
            h();
        } else {
            z07Var.post(new mc((Object) this, (byte) 13));
        }
    }

    public final void e(Status status) {
        ip2.f(this.o.m);
        f(status, null, false);
    }

    public final void f(Status status, Exception exc, boolean z) {
        ip2.f(this.o.m);
        if ((status == null) == (exc == null)) {
            lw.n("Status XOR exception should be null");
            return;
        }
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            b07 b07Var = (b07) it.next();
            if (!z || b07Var.a == 2) {
                if (status != null) {
                    b07Var.c(status);
                } else {
                    b07Var.d(exc);
                }
                it.remove();
            }
        }
    }

    public final void g() {
        LinkedList linkedList = this.c;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            b07 b07Var = (b07) arrayList.get(i);
            if (!this.d.f()) {
                return;
            }
            if (k(b07Var)) {
                linkedList.remove(b07Var);
            }
        }
    }

    public final void h() {
        nc2 nc2Var = this.o;
        ip2.f(nc2Var.m);
        this.m = null;
        b(uy0.o);
        z07 z07Var = nc2Var.m;
        if (this.k) {
            to toVar = this.e;
            z07Var.removeMessages(11, toVar);
            z07Var.removeMessages(9, toVar);
            this.k = false;
        }
        Iterator it = this.h.values().iterator();
        if (it.hasNext()) {
            throw null;
        }
        g();
        j();
    }

    public final void i(int i) {
        nc2 nc2Var = this.o;
        z07 z07Var = nc2Var.m;
        ip2.f(nc2Var.m);
        this.m = null;
        this.k = true;
        String strI = this.d.i();
        wx6 wx6Var = this.f;
        wx6Var.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (strI != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(strI);
        }
        wx6Var.c(true, new Status(20, sb.toString(), null, null));
        to toVar = this.e;
        z07Var.sendMessageDelayed(Message.obtain(z07Var, 9, toVar), 5000L);
        z07Var.sendMessageDelayed(Message.obtain(z07Var, 11, toVar), 120000L);
        ((SparseIntArray) nc2Var.g.k).clear();
        Iterator it = this.h.values().iterator();
        if (it.hasNext()) {
            ((f07) it.next()).getClass();
            throw null;
        }
    }

    public final void j() {
        nc2 nc2Var = this.o;
        z07 z07Var = nc2Var.m;
        to toVar = this.e;
        z07Var.removeMessages(12, toVar);
        z07Var.sendMessageDelayed(z07Var.obtainMessage(12, toVar), nc2Var.a);
    }

    public final boolean k(b07 b07Var) {
        tx1 tx1Var;
        if (b07Var == null) {
            wx6 wx6Var = this.f;
            fo foVar = this.d;
            b07Var.f(wx6Var, foVar.j());
            try {
                b07Var.e(this);
                return true;
            } catch (DeadObjectException unused) {
                c(1);
                foVar.b("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        tx1[] tx1VarArrB = b07Var.b(this);
        if (tx1VarArrB == null || tx1VarArrB.length == 0) {
            tx1Var = null;
            break;
        }
        tx1[] tx1VarArrH = this.d.h();
        if (tx1VarArrH == null) {
            tx1VarArrH = new tx1[0];
        }
        cx cxVar = new cx(tx1VarArrH.length);
        for (tx1 tx1Var2 : tx1VarArrH) {
            cxVar.put(tx1Var2.k, Long.valueOf(tx1Var2.a()));
        }
        int length = tx1VarArrB.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                tx1Var = null;
                break;
            }
            tx1Var = tx1VarArrB[i];
            Long l = (Long) cxVar.get(tx1Var.k);
            if (l == null || l.longValue() < tx1Var.a()) {
                break;
            }
            i++;
        }
        if (tx1Var == null) {
            wx6 wx6Var2 = this.f;
            fo foVar2 = this.d;
            b07Var.f(wx6Var2, foVar2.j());
            try {
                b07Var.e(this);
                return true;
            } catch (DeadObjectException unused2) {
                c(1);
                foVar2.b("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        Log.w("GoogleApiManager", this.d.getClass().getName() + " could not execute call because it requires feature (" + tx1Var.k + ", " + tx1Var.a() + ").");
        if (!this.o.n || !b07Var.a(this)) {
            b07Var.d(new on6(tx1Var));
            return true;
        }
        vz6 vz6Var = new vz6(this.e, tx1Var);
        int iIndexOf = this.l.indexOf(vz6Var);
        ArrayList arrayList = this.l;
        if (iIndexOf >= 0) {
            vz6 vz6Var2 = (vz6) arrayList.get(iIndexOf);
            this.o.m.removeMessages(15, vz6Var2);
            z07 z07Var = this.o.m;
            z07Var.sendMessageDelayed(Message.obtain(z07Var, 15, vz6Var2), 5000L);
        } else {
            arrayList.add(vz6Var);
            z07 z07Var2 = this.o.m;
            z07Var2.sendMessageDelayed(Message.obtain(z07Var2, 15, vz6Var), 5000L);
            z07 z07Var3 = this.o.m;
            z07Var3.sendMessageDelayed(Message.obtain(z07Var3, 16, vz6Var), 120000L);
            uy0 uy0Var = new uy0(2, null);
            if (!l(uy0Var)) {
                this.o.b(uy0Var, this.i);
            }
        }
        return false;
    }

    public final boolean l(uy0 uy0Var) {
        synchronized (nc2.q) {
        }
        return false;
    }

    public final void m() {
        nc2 nc2Var = this.o;
        ip2.f(nc2Var.m);
        fo foVar = this.d;
        if (foVar.f() || foVar.d()) {
            return;
        }
        try {
            ev6 ev6Var = nc2Var.g;
            Context context = nc2Var.e;
            SparseIntArray sparseIntArray = (SparseIntArray) ev6Var.k;
            ip2.i(context);
            int iG = foVar.g();
            int iD = ((SparseIntArray) ev6Var.k).get(iG, -1);
            if (iD == -1) {
                iD = 0;
                int i = 0;
                while (true) {
                    if (i >= sparseIntArray.size()) {
                        iD = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray.keyAt(i);
                    if (iKeyAt > iG && sparseIntArray.get(iKeyAt) == 0) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (iD == -1) {
                    iD = jc2.d.d(context, iG);
                }
                sparseIntArray.put(iG, iD);
            }
            if (iD != 0) {
                uy0 uy0Var = new uy0(iD, null);
                Log.w("GoogleApiManager", "The service for " + foVar.getClass().getName() + " is not available: " + uy0Var.toString());
                o(uy0Var, null);
                return;
            }
            wz6 wz6Var = new wz6(nc2Var, foVar, this.e);
            if (foVar.j()) {
                g07 g07Var = this.j;
                ip2.i(g07Var);
                Handler handler = g07Var.e;
                lc lcVar = g07Var.h;
                jr5 jr5Var = g07Var.i;
                if (jr5Var != null) {
                    jr5Var.n();
                }
                lcVar.p = Integer.valueOf(System.identityHashCode(g07Var));
                g07Var.i = (jr5) g07Var.f.a(g07Var.d, handler.getLooper(), lcVar, (kr5) lcVar.o, g07Var, g07Var);
                g07Var.j = wz6Var;
                Set set = g07Var.g;
                if (set == null || set.isEmpty()) {
                    handler.post(new mc((Object) g07Var, (byte) 15));
                } else {
                    jr5 jr5Var2 = g07Var.i;
                    jr5Var2.getClass();
                    jr5Var2.c(new u95((Object) jr5Var2, (byte) 8));
                }
            }
            try {
                foVar.c(wz6Var);
            } catch (SecurityException e) {
                o(new uy0(10), e);
            }
        } catch (IllegalStateException e2) {
            o(new uy0(10), e2);
        }
    }

    public final void n(b07 b07Var) {
        ip2.f(this.o.m);
        boolean zF = this.d.f();
        LinkedList linkedList = this.c;
        if (zF) {
            if (k(b07Var)) {
                j();
                return;
            } else {
                linkedList.add(b07Var);
                return;
            }
        }
        linkedList.add(b07Var);
        uy0 uy0Var = this.m;
        if (uy0Var == null || uy0Var.l == 0 || uy0Var.m == null) {
            m();
        } else {
            o(uy0Var, null);
        }
    }

    public final void o(uy0 uy0Var, RuntimeException runtimeException) {
        jr5 jr5Var;
        ip2.f(this.o.m);
        g07 g07Var = this.j;
        if (g07Var != null && (jr5Var = g07Var.i) != null) {
            jr5Var.n();
        }
        ip2.f(this.o.m);
        this.m = null;
        ((SparseIntArray) this.o.g.k).clear();
        b(uy0Var);
        if ((this.d instanceof w07) && uy0Var.l != 24) {
            nc2 nc2Var = this.o;
            nc2Var.b = true;
            z07 z07Var = nc2Var.m;
            z07Var.sendMessageDelayed(z07Var.obtainMessage(19), 300000L);
        }
        if (uy0Var.l == 4) {
            e(nc2.p);
            return;
        }
        if (this.c.isEmpty()) {
            this.m = uy0Var;
            return;
        }
        nc2 nc2Var2 = this.o;
        if (runtimeException != null) {
            ip2.f(nc2Var2.m);
            f(null, runtimeException, false);
            return;
        }
        boolean z = nc2Var2.n;
        to toVar = this.e;
        if (!z) {
            e(nc2.c(toVar, uy0Var));
            return;
        }
        f(nc2.c(toVar, uy0Var), null, true);
        if (this.c.isEmpty() || l(uy0Var) || this.o.b(uy0Var, this.i)) {
            return;
        }
        if (uy0Var.l == 18) {
            this.k = true;
        }
        if (!this.k) {
            e(nc2.c(this.e, uy0Var));
            return;
        }
        nc2 nc2Var3 = this.o;
        to toVar2 = this.e;
        z07 z07Var2 = nc2Var3.m;
        z07Var2.sendMessageDelayed(Message.obtain(z07Var2, 9, toVar2), 5000L);
    }

    public final void p(uy0 uy0Var) {
        ip2.f(this.o.m);
        fo foVar = this.d;
        foVar.b("onSignInFailed for " + foVar.getClass().getName() + " with " + String.valueOf(uy0Var));
        o(uy0Var, null);
    }

    public final void q() {
        ip2.f(this.o.m);
        Status status = nc2.o;
        e(status);
        this.f.c(false, status);
        for (dg3 dg3Var : (dg3[]) this.h.keySet().toArray(new dg3[0])) {
            n(new q07(null, new l56()));
        }
        b(new uy0(4));
        fo foVar = this.d;
        if (foVar.f()) {
            foVar.l(new ev6(this));
        }
    }
}
