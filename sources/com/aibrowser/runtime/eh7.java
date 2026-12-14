package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class eh7 implements jh7 {
    public final nf7 a;
    public final nr5 b;
    public final boolean c;

    public eh7(nr5 nr5Var, nf7 nf7Var) {
        pw5 pw5Var = zf7.a;
        this.b = nr5Var;
        this.c = nf7Var instanceof hg7;
        this.a = nf7Var;
    }

    @Override // com.aibrowser.runtime.jh7
    public final int a(kg7 kg7Var) {
        int iHashCode = kg7Var.zbc.hashCode();
        if (!this.c) {
            return iHashCode;
        }
        return ((hg7) kg7Var).zbb.a.hashCode() + (iHashCode * 53);
    }

    @Override // com.aibrowser.runtime.jh7
    public final int b(nf7 nf7Var) {
        ph7 ph7Var = ((kg7) nf7Var).zbc;
        int iC = ph7Var.d;
        if (iC == -1) {
            iC = 0;
            for (int i = 0; i < ph7Var.a; i++) {
                int i2 = ph7Var.b[i] >>> 3;
                vf7 vf7Var = (vf7) ph7Var.c[i];
                int iB = wf7.b(8);
                int iB2 = wf7.b(i2) + wf7.b(16);
                int iB3 = wf7.b(24);
                int iC2 = vf7Var.c();
                iC += iB + iB + iB2 + gt2.c(iC2, iC2, iB3);
            }
            ph7Var.d = iC;
        }
        if (this.c) {
            mh7 mh7Var = ((hg7) nf7Var).zbb.a;
            if (mh7Var.l > 0) {
                ag7.i(mh7Var.c(0));
                throw null;
            }
            Iterator it = mh7Var.a().iterator();
            if (it.hasNext()) {
                ag7.i((Map.Entry) it.next());
                throw null;
            }
        }
        return iC;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0094  */
    /* JADX WARN: Code duplicated, block: B:54:0x009a A[EDGE_INSN: B:54:0x009a->B:30:0x009a BREAK  A[LOOP:1: B:16:0x005a->B:57:0x005a], SYNTHETIC] */
    @Override // com.aibrowser.runtime.jh7
    public final void c(Object obj, byte[] bArr, int i, int i2, rf7 rf7Var) throws tg7 {
        int i3;
        kg7 kg7Var = (kg7) obj;
        ph7 ph7VarB = kg7Var.zbc;
        if (ph7VarB == ph7.f) {
            ph7VarB = ph7.b();
            kg7Var.zbc = ph7VarB;
        }
        ph7 ph7Var = ph7VarB;
        hg7 hg7Var = (hg7) obj;
        ag7 ag7Var = hg7Var.zbb;
        if (ag7Var.b) {
            hg7Var.zbb = ag7Var.clone();
        }
        while (i < i2) {
            int i4 = ad8.i(bArr, i, rf7Var);
            int i5 = rf7Var.a;
            yf7 yf7Var = rf7Var.d;
            nf7 nf7Var = this.a;
            if (i5 == 11) {
                byte[] bArr2 = bArr;
                int i6 = i2;
                rf7 rf7Var2 = rf7Var;
                vf7 vf7Var = null;
                int i7 = 0;
                while (true) {
                    if (i4 >= i6) {
                        i3 = i4;
                        break;
                    }
                    i3 = ad8.i(bArr2, i4, rf7Var2);
                    int i8 = rf7Var2.a;
                    int i9 = i8 >>> 3;
                    int i10 = i8 & 7;
                    if (i9 == 2) {
                        if (i10 != 0) {
                            if (i8 != 12) {
                                break;
                                break;
                            }
                            i4 = ad8.o(i8, bArr2, i3, i6, rf7Var2);
                        } else {
                            i4 = ad8.i(bArr2, i3, rf7Var2);
                            i7 = rf7Var2.a;
                            yf7Var.getClass();
                        }
                    } else if (i9 != 3 || i10 != 2) {
                        if (i8 != 12) {
                            break;
                        } else {
                            i4 = ad8.o(i8, bArr2, i3, i6, rf7Var2);
                        }
                    } else {
                        i4 = ad8.b(bArr2, i3, rf7Var2);
                        vf7Var = (vf7) rf7Var2.c;
                    }
                }
                if (vf7Var != null) {
                    ph7Var.c((i7 << 3) | 2, vf7Var);
                }
                i = i3;
                bArr = bArr2;
                i2 = i6;
                rf7Var = rf7Var2;
            } else if ((i5 & 7) == 2) {
                yf7Var.getClass();
                i = ad8.h(i5, bArr, i4, i2, ph7Var, rf7Var);
            } else {
                i = ad8.o(i5, bArr, i4, i2, rf7Var);
            }
        }
        if (i == i2) {
            return;
        }
        b35.b("Failed to parse the message.");
    }

    @Override // com.aibrowser.runtime.jh7
    public final void d(Object obj, Object obj2) {
        kh7.p(obj, obj2);
        if (this.c) {
            pw5 pw5Var = zf7.a;
            kh7.o(obj, obj2);
        }
    }

    @Override // com.aibrowser.runtime.jh7
    public final void e(Object obj) {
        this.b.getClass();
        ph7 ph7Var = ((kg7) obj).zbc;
        if (ph7Var.e) {
            ph7Var.e = false;
        }
        pw5 pw5Var = zf7.a;
        ((hg7) obj).zbb.d();
    }

    @Override // com.aibrowser.runtime.jh7
    public final boolean f(Object obj) {
        return ((hg7) obj).zbb.f();
    }

    @Override // com.aibrowser.runtime.jh7
    public final boolean g(kg7 kg7Var, kg7 kg7Var2) {
        if (!kg7Var.zbc.equals(kg7Var2.zbc)) {
            return false;
        }
        if (this.c) {
            return ((hg7) kg7Var).zbb.equals(((hg7) kg7Var2).zbb);
        }
        return true;
    }

    @Override // com.aibrowser.runtime.jh7
    public final Object h() {
        nf7 nf7Var = this.a;
        return nf7Var instanceof kg7 ? (kg7) ((kg7) nf7Var).i(4, null) : ((eg7) ((kg7) nf7Var).i(5, null)).d();
    }

    @Override // com.aibrowser.runtime.jh7
    public final void i(Object obj, ln3 ln3Var) {
        Iterator itC = ((hg7) obj).zbb.c();
        if (itC.hasNext()) {
            throw null;
        }
        ph7 ph7Var = ((kg7) obj).zbc;
        for (int i = 0; i < ph7Var.a; i++) {
            int i2 = ph7Var.b[i] >>> 3;
            Object obj2 = ph7Var.c[i];
            boolean z = obj2 instanceof vf7;
            wf7 wf7Var = (wf7) ln3Var.l;
            if (z) {
                wf7Var.p(11);
                wf7Var.o(2, i2);
                wf7Var.p(26);
                wf7Var.f((vf7) obj2);
                wf7Var.p(12);
            } else {
                wf7Var.p(11);
                wf7Var.o(2, i2);
                wf7Var.p(26);
                kg7 kg7Var = (kg7) ((nf7) obj2);
                wf7Var.p(kg7Var.j());
                kg7Var.h(wf7Var);
                wf7Var.p(12);
            }
        }
    }
}
