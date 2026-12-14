package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dv4 extends qa2 {
    public static final ix2 A = new ix2((byte) 7);
    public static final dv4 z;
    public final wf0 k;
    public int l;
    public cv4 m;
    public long n;
    public float o;
    public double p;
    public int q;
    public int r;
    public int s;
    public gv4 t;
    public List u;
    public int v;
    public int w;
    public byte x;
    public int y;

    static {
        dv4 dv4Var = new dv4();
        z = dv4Var;
        dv4Var.i();
    }

    public dv4(yr0 yr0Var, nw1 nw1Var) {
        fv4 fv4Var;
        this.x = (byte) -1;
        this.y = -1;
        i();
        vf0 vf0Var = new vf0();
        uq uqVarT = uq.t(vf0Var, 1);
        byte b = 0;
        boolean z2 = false;
        char c = 0;
        while (!z2) {
            try {
                try {
                    int iN = yr0Var.n();
                    switch (iN) {
                        case 0:
                            break;
                        case qs4.BYTES_FIELD_NUMBER /* 8 */:
                            int iK = yr0Var.k();
                            cv4 cv4VarB = cv4.b(iK);
                            if (cv4VarB == null) {
                                uqVarT.I(iN);
                                uqVarT.I(iK);
                            } else {
                                this.l |= 1;
                                this.m = cv4VarB;
                                continue;
                            }
                            break;
                        case 16:
                            this.l |= 2;
                            long jL = yr0Var.l();
                            this.n = (-(jL & 1)) ^ (jL >>> 1);
                            continue;
                        case 29:
                            this.l |= 4;
                            this.o = Float.intBitsToFloat(yr0Var.i());
                            continue;
                        case 33:
                            this.l |= 8;
                            this.p = Double.longBitsToDouble(yr0Var.j());
                            continue;
                        case 40:
                            this.l |= 16;
                            this.q = yr0Var.k();
                            continue;
                        case 48:
                            this.l |= 32;
                            this.r = yr0Var.k();
                            continue;
                        case 56:
                            this.l |= 64;
                            this.s = yr0Var.k();
                            continue;
                        case 66:
                            if ((this.l & 128) == 128) {
                                gv4 gv4Var = this.t;
                                gv4Var.getClass();
                                fv4Var = new fv4(b);
                                fv4Var.n = Collections.EMPTY_LIST;
                                fv4Var.i(gv4Var);
                            } else {
                                fv4Var = null;
                            }
                            gv4 gv4Var2 = (gv4) yr0Var.g(gv4.r, nw1Var);
                            this.t = gv4Var2;
                            if (fv4Var != null) {
                                fv4Var.i(gv4Var2);
                                this.t = fv4Var.g();
                            }
                            this.l |= 128;
                            continue;
                        case 74:
                            if ((c & 256) != 256) {
                                this.u = new ArrayList();
                                c = 256;
                            }
                            this.u.add(yr0Var.g(A, nw1Var));
                            continue;
                        case 80:
                            this.l |= 512;
                            this.w = yr0Var.k();
                            continue;
                        case 88:
                            this.l |= 256;
                            this.v = yr0Var.k();
                            continue;
                        default:
                            if (!yr0Var.q(iN, uqVarT)) {
                                break;
                            }
                            break;
                    }
                    z2 = true;
                } catch (zp2 e) {
                    e.k = this;
                    throw e;
                } catch (IOException e2) {
                    zp2 zp2Var = new zp2(e2.getMessage());
                    zp2Var.k = this;
                    throw zp2Var;
                }
            } catch (Throwable th) {
                if ((c & 256) == 256) {
                    this.u = Collections.unmodifiableList(this.u);
                }
                try {
                    uqVarT.x();
                } catch (IOException unused) {
                } finally {
                    this.k = vf0Var.d();
                }
                throw th;
            }
        }
        if ((c & 256) == 256) {
            this.u = Collections.unmodifiableList(this.u);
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
        int i = this.y;
        if (i != -1) {
            return i;
        }
        int iD = (this.l & 1) == 1 ? uq.d(1, this.m.k) : 0;
        if ((this.l & 2) == 2) {
            long j = this.n;
            iD += uq.j((j >> 63) ^ (j << 1)) + uq.k(2);
        }
        if ((this.l & 4) == 4) {
            iD += uq.k(3) + 4;
        }
        if ((this.l & 8) == 8) {
            iD += uq.k(4) + 8;
        }
        if ((this.l & 16) == 16) {
            iD += uq.e(5, this.q);
        }
        if ((this.l & 32) == 32) {
            iD += uq.e(6, this.r);
        }
        if ((this.l & 64) == 64) {
            iD += uq.e(7, this.s);
        }
        if ((this.l & 128) == 128) {
            iD += uq.g(8, this.t);
        }
        for (int i2 = 0; i2 < this.u.size(); i2++) {
            iD += uq.g(9, (d1) this.u.get(i2));
        }
        if ((this.l & 512) == 512) {
            iD += uq.e(10, this.w);
        }
        if ((this.l & 256) == 256) {
            iD += uq.e(11, this.v);
        }
        int size = this.k.size() + iD;
        this.y = size;
        return size;
    }

    @Override // com.aibrowser.runtime.jo3
    public final boolean c() {
        byte b = this.x;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if ((this.l & 128) == 128 && !this.t.c()) {
            this.x = (byte) 0;
            return false;
        }
        for (int i = 0; i < this.u.size(); i++) {
            if (!((dv4) this.u.get(i)).c()) {
                this.x = (byte) 0;
                return false;
            }
        }
        this.x = (byte) 1;
        return true;
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 d() {
        return bv4.h();
    }

    @Override // com.aibrowser.runtime.d1
    public final ja2 e() {
        bv4 bv4VarH = bv4.h();
        bv4VarH.i(this);
        return bv4VarH;
    }

    @Override // com.aibrowser.runtime.d1
    public final void f(uq uqVar) throws IOException {
        b();
        if ((this.l & 1) == 1) {
            uqVar.y(1, this.m.k);
        }
        if ((this.l & 2) == 2) {
            long j = this.n;
            uqVar.K(2, 0);
            uqVar.J((j >> 63) ^ (j << 1));
        }
        if ((this.l & 4) == 4) {
            float f = this.o;
            uqVar.K(3, 5);
            uqVar.G(Float.floatToRawIntBits(f));
        }
        if ((this.l & 8) == 8) {
            double d = this.p;
            uqVar.K(4, 1);
            uqVar.H(Double.doubleToRawLongBits(d));
        }
        if ((this.l & 16) == 16) {
            uqVar.z(5, this.q);
        }
        if ((this.l & 32) == 32) {
            uqVar.z(6, this.r);
        }
        if ((this.l & 64) == 64) {
            uqVar.z(7, this.s);
        }
        if ((this.l & 128) == 128) {
            uqVar.B(8, this.t);
        }
        for (int i = 0; i < this.u.size(); i++) {
            uqVar.B(9, (d1) this.u.get(i));
        }
        if ((this.l & 512) == 512) {
            uqVar.z(10, this.w);
        }
        if ((this.l & 256) == 256) {
            uqVar.z(11, this.v);
        }
        uqVar.E(this.k);
    }

    public final void i() {
        this.m = cv4.BYTE;
        this.n = 0L;
        this.o = 0.0f;
        this.p = 0.0d;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = gv4.q;
        this.u = Collections.EMPTY_LIST;
        this.v = 0;
        this.w = 0;
    }

    public dv4() {
        this.x = (byte) -1;
        this.y = -1;
        this.k = wf0.k;
    }

    public dv4(bv4 bv4Var) {
        this.x = (byte) -1;
        this.y = -1;
        this.k = bv4Var.k;
    }
}
