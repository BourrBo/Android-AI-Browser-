package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class v84 implements hi0, z94 {
    public final /* synthetic */ byte k;
    public final vh0 l;
    public Object m;

    public v84(vh0 vh0Var, byte b) {
        this.k = b;
        switch (b) {
            case 2:
                this.l = vh0Var;
                return;
            default:
                this.l = vh0Var;
                jj5 jj5Var = jj5.b;
                Class cls = (Class) jj5Var.a.get(vh0Var.u0(ci0.F1));
                ij5 ij5Var = null;
                if (cls != null) {
                    try {
                        ij5Var = (ij5) cls.getDeclaredConstructor(null).newInstance(null);
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    } catch (InstantiationException e2) {
                        throw new RuntimeException(e2);
                    } catch (NoSuchMethodException e3) {
                        throw new RuntimeException(e3);
                    } catch (InvocationTargetException e4) {
                        throw new RuntimeException(e4);
                    }
                    break;
                }
                this.m = ij5Var;
                return;
        }
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        byte b = this.k;
        vh0 vh0Var = this.l;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return vh0Var;
            default:
                return (ki0) vh0Var;
        }
    }

    @Override // com.aibrowser.runtime.z94
    public sl3 c() {
        return ((zd4) this.m).d();
    }

    @Override // com.aibrowser.runtime.z94
    public vc4 d() {
        th0 th0VarL0 = ((zd4) this.m).k.l0(ci0.N1);
        if (th0VarL0 instanceof rh0) {
            return new vc4((rh0) th0VarL0);
        }
        return null;
    }

    @Override // com.aibrowser.runtime.z94
    public InputStream e() {
        return ((ki0) this.l).F0(o91.b);
    }

    @Override // com.aibrowser.runtime.z94
    public wc4 f() {
        ki0 ki0Var = (ki0) this.l;
        ci0 ci0Var = ci0.k4;
        if (ki0Var.k.containsKey(ci0Var)) {
            Log.w("PdfBox-Android", "Using resources dictionary found in charproc entry");
            Log.w("PdfBox-Android", "This should have been in the font or in the page dictionary");
            return new wc4((vh0) ki0Var.l0(ci0Var));
        }
        zd4 zd4Var = (zd4) this.m;
        if (zd4Var.x == null) {
            th0 th0VarL0 = zd4Var.k.l0(ci0Var);
            if (th0VarL0 instanceof vh0) {
                zd4Var.x = new wc4((vh0) th0VarL0, zd4Var.B);
            }
        }
        return zd4Var.x;
    }

    public j94 g(ci0 ci0Var) {
        th0 th0VarL0 = this.l.l0(ci0.s0);
        if (!(th0VarL0 instanceof vh0)) {
            return null;
        }
        th0 th0VarL1 = ((vh0) th0VarL0).l0(ci0Var);
        if (!(th0VarL1 instanceof vh0)) {
            return null;
        }
        j94 j94Var = new j94((byte) 6);
        j94Var.l = (vh0) th0VarL1;
        return j94Var;
    }

    public wc4 h() {
        th0 th0VarL0 = this.l.l0(ci0.p1);
        if (th0VarL0 instanceof vh0) {
            return new wc4((vh0) th0VarL0, ((ga4) this.m).p);
        }
        return null;
    }

    public List i() {
        va4 va4VarB;
        rh0 rh0VarH0 = this.l.h0(ci0.E1);
        if (rh0VarH0 == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < rh0VarH0.k.size(); i++) {
            th0 th0VarJ0 = rh0VarH0.j0(i);
            if ((th0VarJ0 instanceof vh0) && (va4VarB = uy2.b(this, (vh0) th0VarJ0, null)) != null) {
                arrayList.add(va4VarB);
            }
        }
        return new sh0(arrayList, rh0VarH0);
    }

    public vc4 k() {
        ArrayList arrayList = new ArrayList();
        oa4 oa4Var = new oa4(this);
        for (Object objW = oa4Var.w(); objW != null; objW = oa4Var.w()) {
            if (objW instanceof p64) {
                if (!((p64) objW).a.equals("d1") || arrayList.size() != 6) {
                    return null;
                }
                for (int i = 0; i < 6; i++) {
                    if (!(arrayList.get(i) instanceof ei0)) {
                        return null;
                    }
                }
                float fF0 = ((ei0) arrayList.get(2)).f0();
                float fF1 = ((ei0) arrayList.get(3)).f0();
                return new vc4(fF0, fF1, ((ei0) arrayList.get(4)).f0() - fF0, ((ei0) arrayList.get(5)).f0() - fF1);
            }
            arrayList.add((th0) objW);
        }
        return null;
    }

    public int l() {
        return this.l.r0(ci0.M2, null, 40);
    }

    public ij5 n() throws IOException {
        ij5 ij5Var = (ij5) this.m;
        if (ij5Var != null) {
            return ij5Var;
        }
        bv1.u("No security handler for filter ", this.l.u0(ci0.F1));
        return null;
    }

    public int o() {
        return this.l.r0(ci0.f5, null, 0);
    }

    public boolean p() {
        th0 th0VarL0 = this.l.l0(ci0.z1);
        if (th0VarL0 instanceof uh0) {
            return ((uh0) th0VarL0).k;
        }
        return true;
    }

    public void q() {
        wa4 wa4Var = new wa4(this);
        while (wa4Var.hasNext()) {
            va4 va4Var = (va4) wa4Var.next();
            if (va4Var instanceof pd4) {
                ((pd4) va4Var).e();
            }
        }
    }

    public /* synthetic */ v84(Object obj, vh0 vh0Var, byte b) {
        this.k = b;
        this.m = obj;
        this.l = vh0Var;
    }
}
