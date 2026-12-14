package com.aibrowser.runtime;

import android.os.Looper;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class rd3 {
    public final boolean b;
    public final yt6 d;
    public int e;
    public boolean f;
    public boolean g;
    public cd3 i;
    public final xy5 j;
    public d45 a = new d45((byte) 7);
    public kr c = new kr((byte) 7);
    public final ArrayList h = new ArrayList();

    public rd3(od3 od3Var, boolean z) {
        this.b = z;
        this.d = new yt6(od3Var);
        cd3 cd3Var = cd3.l;
        this.i = cd3Var;
        this.j = rl3.m(cd3Var);
    }

    public final void a(nd3 nd3Var) {
        ld3 sc3Var;
        qd3 qd3Var;
        od3 od3Var;
        bd3 bd3Var;
        nd3Var.getClass();
        c("addObserver");
        cd3 cd3Var = this.i;
        cd3 cd3Var2 = cd3.k;
        if (cd3Var != cd3Var2) {
            cd3Var2 = cd3.l;
        }
        qd3 qd3Var2 = new qd3();
        qd3Var2.a = cd3Var2;
        HashMap map = ae3.a;
        boolean z = nd3Var instanceof ld3;
        boolean z2 = nd3Var instanceof va1;
        if (z && z2) {
            sc3Var = new xa1((va1) nd3Var, (ld3) nd3Var);
        } else if (z2) {
            sc3Var = new xa1((va1) nd3Var, null);
        } else if (z) {
            sc3Var = (ld3) nd3Var;
        } else {
            Class<?> cls = nd3Var.getClass();
            if (ae3.b(cls) == 2) {
                Object obj = ae3.b.get(cls);
                obj.getClass();
                List list = (List) obj;
                if (list.size() == 1) {
                    ae3.a((Constructor) list.get(0), nd3Var);
                    throw null;
                }
                int size = list.size();
                fa2[] fa2VarArr = new fa2[size];
                if (size > 0) {
                    ae3.a((Constructor) list.get(0), nd3Var);
                    throw null;
                }
                sc3Var = new lx0(fa2VarArr);
            } else {
                sc3Var = new sc3(nd3Var);
            }
        }
        qd3Var2.b = sc3Var;
        kr krVar = this.c;
        krVar.getClass();
        du3 du3Var = (du3) krVar.l;
        qx1 qx1Var = (qx1) du3Var.g(nd3Var);
        if (qx1Var != null) {
            qd3Var = qx1Var.l;
        } else {
            qx1 qx1Var2 = new qx1(nd3Var, qd3Var2);
            du3Var.n(nd3Var, qx1Var2);
            qx1 qx1Var3 = (qx1) krVar.n;
            if (qx1Var3 == null) {
                krVar.m = qx1Var2;
                krVar.n = qx1Var2;
            } else {
                qx1Var3.m = qx1Var2;
                qx1Var2.n = qx1Var3;
                krVar.n = qx1Var2;
            }
            qd3Var = null;
        }
        if (qd3Var == null && (od3Var = (od3) this.d.a.get()) != null) {
            boolean z3 = this.e != 0 || this.f;
            cd3 cd3VarB = b(nd3Var);
            this.e++;
            while (qd3Var2.a.compareTo(cd3VarB) < 0) {
                kr krVar2 = this.c;
                krVar2.getClass();
                if (!((du3) krVar2.l).c(nd3Var)) {
                    break;
                }
                cd3 cd3Var3 = qd3Var2.a;
                ArrayList arrayList = this.h;
                arrayList.add(cd3Var3);
                zc3 zc3Var = bd3.Companion;
                cd3 cd3Var4 = qd3Var2.a;
                zc3Var.getClass();
                cd3Var4.getClass();
                int iOrdinal = cd3Var4.ordinal();
                if (iOrdinal == 1) {
                    bd3Var = bd3.ON_CREATE;
                } else if (iOrdinal != 2) {
                    bd3Var = iOrdinal != 3 ? null : bd3.ON_RESUME;
                } else {
                    bd3Var = bd3.ON_START;
                }
                if (bd3Var == null) {
                    lw.s("no event up from ", qd3Var2.a);
                    return;
                } else {
                    qd3Var2.a(od3Var, bd3Var);
                    ns0.w0(arrayList);
                    cd3VarB = b(nd3Var);
                }
            }
            if (!z3) {
                h();
            }
            this.e--;
        }
    }

    public final cd3 b(nd3 nd3Var) {
        kr krVar = this.c;
        krVar.getClass();
        nd3Var.getClass();
        qx1 qx1Var = (qx1) ((du3) krVar.l).g(nd3Var);
        qx1 qx1Var2 = qx1Var != null ? qx1Var.n : null;
        cd3 cd3Var = qx1Var2 != null ? qx1Var2.l.a : null;
        ArrayList arrayList = this.h;
        cd3 cd3Var2 = arrayList.isEmpty() ? null : (cd3) ps4.e(1, arrayList);
        cd3 cd3Var3 = this.i;
        if (cd3Var == null || cd3Var.compareTo(cd3Var3) >= 0) {
            cd3Var = cd3Var3;
        }
        return (cd3Var2 == null || cd3Var2.compareTo(cd3Var) >= 0) ? cd3Var : cd3Var2;
    }

    public final void c(String str) {
        if (this.b) {
            iw.G().getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            zu3.e(ps4.l("Method ", str, " must be called on the main thread"));
        }
    }

    public final void d(bd3 bd3Var) {
        bd3Var.getClass();
        c("handleLifecycleEvent");
        e(bd3Var.a());
    }

    public final void e(cd3 cd3Var) {
        if (this.i == cd3Var) {
            return;
        }
        od3 od3Var = (od3) this.d.a.get();
        cd3 cd3Var2 = this.i;
        cd3 cd3Var3 = cd3.l;
        cd3 cd3Var4 = cd3.k;
        if (cd3Var2 == cd3Var3 && cd3Var == cd3Var4) {
            throw new IllegalStateException(("State must be at least '" + cd3.m + "' to be moved to '" + cd3Var + "' in component " + od3Var).toString());
        }
        if (cd3Var2 == cd3Var4 && cd3Var2 != cd3Var) {
            throw new IllegalStateException(("State is '" + cd3Var4 + "' and cannot be moved to `" + cd3Var + "` in component " + od3Var).toString());
        }
        this.i = cd3Var;
        if (this.f || this.e != 0) {
            this.g = true;
            return;
        }
        this.f = true;
        h();
        this.f = false;
        if (this.i == cd3Var4) {
            this.c = new kr((byte) 7);
        }
    }

    public final void f(nd3 nd3Var) {
        nd3Var.getClass();
        c("removeObserver");
        kr krVar = this.c;
        krVar.getClass();
        qx1 qx1Var = (qx1) ((du3) krVar.l).l(nd3Var);
        if (qx1Var == null) {
            return;
        }
        qx1 qx1Var2 = qx1Var.n;
        qx1 qx1Var3 = qx1Var.m;
        if (qx1Var2 == null) {
            krVar.m = qx1Var3;
        } else {
            qx1Var2.m = qx1Var3;
        }
        qx1 qx1Var4 = qx1Var.m;
        if (qx1Var4 == null) {
            krVar.n = qx1Var2;
        } else {
            qx1Var4.n = qx1Var2;
        }
        qx1Var.o = true;
    }

    public final void g(cd3 cd3Var) {
        cd3Var.getClass();
        c("setCurrentState");
        e(cd3Var);
    }

    public final void h() {
        Object obj = this.d.a.get();
        if (obj == null) {
            lw.r("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        final od3 od3Var = (od3) obj;
        while (true) {
            kr krVar = this.c;
            final byte b = 0;
            if (((du3) krVar.l).e == 0) {
                break;
            }
            qx1 qx1Var = (qx1) krVar.m;
            if (qx1Var == null) {
                zu3.n("Collection is empty.");
                return;
            }
            cd3 cd3Var = qx1Var.l.a;
            qx1 qx1Var2 = (qx1) krVar.n;
            if (qx1Var2 == null) {
                zu3.n("Collection is empty.");
                return;
            }
            cd3 cd3Var2 = qx1Var2.l.a;
            if (cd3Var == cd3Var2 && this.i == cd3Var2) {
                break;
            }
            this.g = false;
            cd3 cd3Var3 = this.i;
            if (qx1Var == null) {
                zu3.n("Collection is empty.");
                return;
            }
            if (cd3Var3.compareTo(cd3Var) < 0) {
                kr krVar2 = this.c;
                k82 k82Var = new k82(this) { // from class: com.aibrowser.runtime.pd3
                    public final /* synthetic */ rd3 l;

                    {
                        this.l = this;
                    }

                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj2) {
                        bd3 bd3Var;
                        bd3 bd3Var2;
                        byte b2 = b;
                        nm6 nm6Var = nm6.a;
                        od3 od3Var2 = od3Var;
                        rd3 rd3Var = this.l;
                        Map.Entry entry = (Map.Entry) obj2;
                        switch (b2) {
                            case 0:
                                entry.getClass();
                                nd3 nd3Var = (nd3) entry.getKey();
                                qd3 qd3Var = (qd3) entry.getValue();
                                while (true) {
                                    cd3 cd3Var4 = qd3Var.a;
                                    cd3 cd3Var5 = rd3Var.i;
                                    ArrayList arrayList = rd3Var.h;
                                    if (cd3Var4.compareTo(cd3Var5) <= 0 || rd3Var.g) {
                                        return nm6Var;
                                    }
                                    kr krVar3 = rd3Var.c;
                                    krVar3.getClass();
                                    nd3Var.getClass();
                                    if (!((du3) krVar3.l).c(nd3Var)) {
                                        return nm6Var;
                                    }
                                    zc3 zc3Var = bd3.Companion;
                                    cd3 cd3Var6 = qd3Var.a;
                                    zc3Var.getClass();
                                    cd3Var6.getClass();
                                    int iOrdinal = cd3Var6.ordinal();
                                    if (iOrdinal == 2) {
                                        bd3Var = bd3.ON_DESTROY;
                                    } else if (iOrdinal != 3) {
                                        bd3Var = iOrdinal != 4 ? null : bd3.ON_PAUSE;
                                    } else {
                                        bd3Var = bd3.ON_STOP;
                                    }
                                    if (bd3Var == null) {
                                        zu3.g("no event down from ", qd3Var.a);
                                        return null;
                                    }
                                    arrayList.add(bd3Var.a());
                                    qd3Var.a(od3Var2, bd3Var);
                                    ns0.w0(arrayList);
                                }
                                break;
                            default:
                                entry.getClass();
                                nd3 nd3Var2 = (nd3) entry.getKey();
                                qd3 qd3Var2 = (qd3) entry.getValue();
                                while (true) {
                                    cd3 cd3Var7 = qd3Var2.a;
                                    cd3 cd3Var8 = rd3Var.i;
                                    ArrayList arrayList2 = rd3Var.h;
                                    if (cd3Var7.compareTo(cd3Var8) >= 0 || rd3Var.g) {
                                        return nm6Var;
                                    }
                                    kr krVar4 = rd3Var.c;
                                    krVar4.getClass();
                                    nd3Var2.getClass();
                                    if (!((du3) krVar4.l).c(nd3Var2)) {
                                        return nm6Var;
                                    }
                                    arrayList2.add(qd3Var2.a);
                                    zc3 zc3Var2 = bd3.Companion;
                                    cd3 cd3Var9 = qd3Var2.a;
                                    zc3Var2.getClass();
                                    cd3Var9.getClass();
                                    int iOrdinal2 = cd3Var9.ordinal();
                                    if (iOrdinal2 == 1) {
                                        bd3Var2 = bd3.ON_CREATE;
                                    } else if (iOrdinal2 != 2) {
                                        bd3Var2 = iOrdinal2 != 3 ? null : bd3.ON_RESUME;
                                    } else {
                                        bd3Var2 = bd3.ON_START;
                                    }
                                    if (bd3Var2 == null) {
                                        zu3.g("no event up from ", qd3Var2.a);
                                        return null;
                                    }
                                    qd3Var2.a(od3Var2, bd3Var2);
                                    ns0.w0(arrayList2);
                                }
                                break;
                        }
                    }
                };
                krVar2.getClass();
                for (qx1 qx1Var3 = (qx1) krVar2.n; qx1Var3 != null; qx1Var3 = qx1Var3.n) {
                    if (!qx1Var3.o) {
                        k82Var.A(qx1Var3);
                    }
                }
            }
            qx1 qx1Var4 = (qx1) this.c.n;
            if (!this.g && qx1Var4 != null && this.i.compareTo(qx1Var4.l.a) > 0) {
                kr krVar3 = this.c;
                final byte b2 = 1;
                k82 k82Var2 = new k82(this) { // from class: com.aibrowser.runtime.pd3
                    public final /* synthetic */ rd3 l;

                    {
                        this.l = this;
                    }

                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj2) {
                        bd3 bd3Var;
                        bd3 bd3Var2;
                        byte b3 = b2;
                        nm6 nm6Var = nm6.a;
                        od3 od3Var2 = od3Var;
                        rd3 rd3Var = this.l;
                        Map.Entry entry = (Map.Entry) obj2;
                        switch (b3) {
                            case 0:
                                entry.getClass();
                                nd3 nd3Var = (nd3) entry.getKey();
                                qd3 qd3Var = (qd3) entry.getValue();
                                while (true) {
                                    cd3 cd3Var4 = qd3Var.a;
                                    cd3 cd3Var5 = rd3Var.i;
                                    ArrayList arrayList = rd3Var.h;
                                    if (cd3Var4.compareTo(cd3Var5) <= 0 || rd3Var.g) {
                                        return nm6Var;
                                    }
                                    kr krVar4 = rd3Var.c;
                                    krVar4.getClass();
                                    nd3Var.getClass();
                                    if (!((du3) krVar4.l).c(nd3Var)) {
                                        return nm6Var;
                                    }
                                    zc3 zc3Var = bd3.Companion;
                                    cd3 cd3Var6 = qd3Var.a;
                                    zc3Var.getClass();
                                    cd3Var6.getClass();
                                    int iOrdinal = cd3Var6.ordinal();
                                    if (iOrdinal == 2) {
                                        bd3Var = bd3.ON_DESTROY;
                                    } else if (iOrdinal != 3) {
                                        bd3Var = iOrdinal != 4 ? null : bd3.ON_PAUSE;
                                    } else {
                                        bd3Var = bd3.ON_STOP;
                                    }
                                    if (bd3Var == null) {
                                        zu3.g("no event down from ", qd3Var.a);
                                        return null;
                                    }
                                    arrayList.add(bd3Var.a());
                                    qd3Var.a(od3Var2, bd3Var);
                                    ns0.w0(arrayList);
                                }
                                break;
                            default:
                                entry.getClass();
                                nd3 nd3Var2 = (nd3) entry.getKey();
                                qd3 qd3Var2 = (qd3) entry.getValue();
                                while (true) {
                                    cd3 cd3Var7 = qd3Var2.a;
                                    cd3 cd3Var8 = rd3Var.i;
                                    ArrayList arrayList2 = rd3Var.h;
                                    if (cd3Var7.compareTo(cd3Var8) >= 0 || rd3Var.g) {
                                        return nm6Var;
                                    }
                                    kr krVar5 = rd3Var.c;
                                    krVar5.getClass();
                                    nd3Var2.getClass();
                                    if (!((du3) krVar5.l).c(nd3Var2)) {
                                        return nm6Var;
                                    }
                                    arrayList2.add(qd3Var2.a);
                                    zc3 zc3Var2 = bd3.Companion;
                                    cd3 cd3Var9 = qd3Var2.a;
                                    zc3Var2.getClass();
                                    cd3Var9.getClass();
                                    int iOrdinal2 = cd3Var9.ordinal();
                                    if (iOrdinal2 == 1) {
                                        bd3Var2 = bd3.ON_CREATE;
                                    } else if (iOrdinal2 != 2) {
                                        bd3Var2 = iOrdinal2 != 3 ? null : bd3.ON_RESUME;
                                    } else {
                                        bd3Var2 = bd3.ON_START;
                                    }
                                    if (bd3Var2 == null) {
                                        zu3.g("no event up from ", qd3Var2.a);
                                        return null;
                                    }
                                    qd3Var2.a(od3Var2, bd3Var2);
                                    ns0.w0(arrayList2);
                                }
                                break;
                        }
                    }
                };
                krVar3.getClass();
                for (qx1 qx1Var5 = (qx1) krVar3.m; qx1Var5 != null; qx1Var5 = qx1Var5.m) {
                    if (!qx1Var5.o) {
                        k82Var2.A(qx1Var5);
                    }
                }
            }
        }
        this.g = false;
        this.j.i(this.i);
    }
}
