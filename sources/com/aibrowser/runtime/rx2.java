package com.aibrowser.runtime;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rx2 extends qa2 {
    public static final rx2 w;
    public static final ix2 x = new ix2((byte) 4);
    public final wf0 k;
    public int l;
    public int m;
    public int n;
    public Object o;
    public qx2 p;
    public List q;
    public int r;
    public List s;
    public int t;
    public byte u;
    public int v;

    static {
        rx2 rx2Var = new rx2();
        w = rx2Var;
        rx2Var.m = 1;
        rx2Var.n = 0;
        rx2Var.o = "";
        rx2Var.p = qx2.NONE;
        List list = Collections.EMPTY_LIST;
        rx2Var.q = list;
        rx2Var.s = list;
    }

    public rx2(yr0 yr0Var) {
        this.r = -1;
        this.t = -1;
        this.u = (byte) -1;
        this.v = -1;
        this.m = 1;
        boolean z = false;
        this.n = 0;
        this.o = "";
        qx2 qx2Var = qx2.NONE;
        this.p = qx2Var;
        List list = Collections.EMPTY_LIST;
        this.q = list;
        this.s = list;
        vf0 vf0Var = new vf0();
        uq uqVarT = uq.t(vf0Var, 1);
        int i = 0;
        while (!z) {
            try {
                try {
                    int iN = yr0Var.n();
                    if (iN != 0) {
                        if (iN == 8) {
                            this.l |= 1;
                            this.m = yr0Var.k();
                        } else if (iN == 16) {
                            this.l |= 2;
                            this.n = yr0Var.k();
                        } else if (iN == 24) {
                            int iK = yr0Var.k();
                            qx2 qx2Var2 = iK != 0 ? iK != 1 ? iK != 2 ? null : qx2.DESC_TO_CLASS_ID : qx2.INTERNAL_TO_CLASS_ID : qx2Var;
                            if (qx2Var2 == null) {
                                uqVarT.I(iN);
                                uqVarT.I(iK);
                            } else {
                                this.l |= 8;
                                this.p = qx2Var2;
                            }
                        } else if (iN == 32) {
                            if ((i & 16) != 16) {
                                this.q = new ArrayList();
                                i |= 16;
                            }
                            this.q.add(Integer.valueOf(yr0Var.k()));
                        } else if (iN == 34) {
                            int iE = yr0Var.e(yr0Var.k());
                            if ((i & 16) != 16 && yr0Var.c() > 0) {
                                this.q = new ArrayList();
                                i |= 16;
                            }
                            while (yr0Var.c() > 0) {
                                this.q.add(Integer.valueOf(yr0Var.k()));
                            }
                            yr0Var.d(iE);
                        } else if (iN == 40) {
                            if ((i & 32) != 32) {
                                this.s = new ArrayList();
                                i |= 32;
                            }
                            this.s.add(Integer.valueOf(yr0Var.k()));
                        } else if (iN == 42) {
                            int iE2 = yr0Var.e(yr0Var.k());
                            if ((i & 32) != 32 && yr0Var.c() > 0) {
                                this.s = new ArrayList();
                                i |= 32;
                            }
                            while (yr0Var.c() > 0) {
                                this.s.add(Integer.valueOf(yr0Var.k()));
                            }
                            yr0Var.d(iE2);
                        } else if (iN == 50) {
                            eg3 eg3VarF = yr0Var.f();
                            this.l |= 4;
                            this.o = eg3VarF;
                        } else if (!yr0Var.q(iN, uqVarT)) {
                        }
                    }
                    z = true;
                } catch (Throwable th) {
                    if ((i & 16) == 16) {
                        this.q = Collections.unmodifiableList(this.q);
                    }
                    if ((i & 32) == 32) {
                        this.s = Collections.unmodifiableList(this.s);
                    }
                    try {
                        uqVarT.x();
                    } catch (IOException unused) {
                    } finally {
                        this.k = vf0Var.d();
                    }
                    throw th;
                }
            } catch (zp2 e) {
                e.k = this;
                throw e;
            } catch (IOException e2) {
                zp2 zp2Var = new zp2(e2.getMessage());
                zp2Var.k = this;
                throw zp2Var;
            }
        }
        if ((i & 16) == 16) {
            this.q = Collections.unmodifiableList(this.q);
        }
        if ((i & 32) == 32) {
            this.s = Collections.unmodifiableList(this.s);
        }
        try {
            uqVarT.x();
        } catch (IOException unused2) {
        } finally {
            this.k = vf0Var.d();
        }
    }

    @Override // com.aibrowser.runtime.d1
    public final int b() {
        List list;
        List list2;
        wf0 eg3Var;
        int i = this.v;
        if (i != -1) {
            return i;
        }
        int iE = (this.l & 1) == 1 ? uq.e(1, this.m) : 0;
        if ((this.l & 2) == 2) {
            iE += uq.e(2, this.n);
        }
        if ((this.l & 8) == 8) {
            iE += uq.d(3, this.p.k);
        }
        int i2 = 0;
        int iF = 0;
        while (true) {
            int size = this.q.size();
            list = this.q;
            if (i2 >= size) {
                break;
            }
            iF += uq.f(((Integer) list.get(i2)).intValue());
            i2++;
        }
        int iF2 = iE + iF;
        if (!list.isEmpty()) {
            iF2 = iF2 + 1 + uq.f(iF);
        }
        this.r = iF;
        int i3 = 0;
        int iF3 = 0;
        while (true) {
            int size2 = this.s.size();
            list2 = this.s;
            if (i3 >= size2) {
                break;
            }
            iF3 += uq.f(((Integer) list2.get(i3)).intValue());
            i3++;
        }
        int size3 = iF2 + iF3;
        if (!list2.isEmpty()) {
            size3 = size3 + 1 + uq.f(iF3);
        }
        this.t = iF3;
        if ((this.l & 4) == 4) {
            Object obj = this.o;
            if (obj instanceof String) {
                try {
                    eg3Var = new eg3(((String) obj).getBytes("UTF-8"));
                    this.o = eg3Var;
                } catch (UnsupportedEncodingException e) {
                    zu3.l("UTF-8 not supported?", e);
                    return 0;
                }
            } else {
                eg3Var = (wf0) obj;
            }
            size3 += eg3Var.size() + uq.i(eg3Var.size()) + uq.k(6);
        }
        int size4 = this.k.size() + size3;
        this.v = size4;
        return size4;
    }

    @Override // com.aibrowser.runtime.jo3
    public final boolean c() {
        byte b = this.u;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.u = (byte) 1;
        return true;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        return px2.h();
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        px2 px2VarH = px2.h();
        px2VarH.i(this);
        return px2VarH;
    }

    @Override // com.aibrowser.runtime.d1
    public final void f(uq uqVar) throws IOException {
        wf0 eg3Var;
        b();
        if ((this.l & 1) == 1) {
            uqVar.z(1, this.m);
        }
        if ((this.l & 2) == 2) {
            uqVar.z(2, this.n);
        }
        if ((this.l & 8) == 8) {
            uqVar.y(3, this.p.k);
        }
        if (this.q.size() > 0) {
            uqVar.I(34);
            uqVar.I(this.r);
        }
        for (int i = 0; i < this.q.size(); i++) {
            uqVar.A(((Integer) this.q.get(i)).intValue());
        }
        if (this.s.size() > 0) {
            uqVar.I(42);
            uqVar.I(this.t);
        }
        for (int i2 = 0; i2 < this.s.size(); i2++) {
            uqVar.A(((Integer) this.s.get(i2)).intValue());
        }
        if ((this.l & 4) == 4) {
            Object obj = this.o;
            if (obj instanceof String) {
                try {
                    eg3Var = new eg3(((String) obj).getBytes("UTF-8"));
                    this.o = eg3Var;
                } catch (UnsupportedEncodingException e) {
                    zu3.l("UTF-8 not supported?", e);
                    return;
                }
            } else {
                eg3Var = (wf0) obj;
            }
            uqVar.K(6, 2);
            uqVar.I(eg3Var.size());
            uqVar.E(eg3Var);
        }
        uqVar.E(this.k);
    }

    public rx2() {
        this.r = -1;
        this.t = -1;
        this.u = (byte) -1;
        this.v = -1;
        this.k = wf0.k;
    }

    public rx2(px2 px2Var) {
        this.r = -1;
        this.t = -1;
        this.u = (byte) -1;
        this.v = -1;
        this.k = px2Var.k;
    }
}
