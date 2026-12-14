package com.aibrowser.runtime;

import android.view.inputmethod.BaseInputConnection;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ne5 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ ne5(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0139 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x013b A[Catch: all -> 0x0150, LOOP:4: B:57:0x010c->B:67:0x013b, LOOP_END, TryCatch #0 {all -> 0x0150, blocks: (B:54:0x00f6, B:57:0x010c, B:59:0x0118, B:61:0x0122, B:63:0x0128, B:64:0x0131, B:67:0x013b, B:68:0x0142), top: B:105:0x00f6 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        char c;
        boolean z;
        boolean z2;
        long j;
        long j2 = -9187201950435737472L;
        char c2 = 7;
        boolean z3 = false;
        boolean z4 = true;
        switch (this.k) {
            case 0:
                oe5 oe5Var = (oe5) this.l;
                nf nfVar = (nf) t60.s(oe5Var, b84.a);
                oe5Var.K = nfVar;
                oe5Var.L = nfVar != null ? new mf(nfVar.a, nfVar.b, nfVar.c, nfVar.d) : null;
                return nm6.a;
            case 1:
                wj5 wj5Var = (wj5) this.l;
                pg6 pg6Var = wj5Var.e;
                wj5Var.f = pg6Var != null ? ((Number) pg6Var.m.getValue()).longValue() : 0L;
                return nm6.a;
            case 2:
                return this.l;
            case 3:
                pn5 pn5Var = (pn5) this.l;
                return Integer.valueOf(nl7.a(pn5Var, pn5Var.k));
            case 4:
                long j3 = 128;
                ew5 ew5Var = (ew5) this.l;
                while (true) {
                    synchronized (ew5Var.g) {
                        try {
                            if (ew5Var.c) {
                                c = c2;
                                z = z3;
                            } else {
                                ew5Var.c = z4;
                                try {
                                    nu3 nu3Var = ew5Var.f;
                                    Object[] objArr = nu3Var.k;
                                    int i = nu3Var.m;
                                    for (?? r4 = z3; r4 < i; r4++) {
                                        try {
                                            dw5 dw5Var = (dw5) objArr[r4];
                                            eu3 eu3Var = dw5Var.g;
                                            k82 k82Var = dw5Var.a;
                                            Object[] objArr2 = eu3Var.b;
                                            long[] jArr = eu3Var.a;
                                            int length = jArr.length - 2;
                                            char c3 = c2;
                                            if (length >= 0) {
                                                ?? r14 = z3;
                                                while (true) {
                                                    long j4 = jArr[r14];
                                                    if ((((~j4) << c3) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i2 = 8 - ((~(r14 - length)) >>> 31);
                                                        int i3 = 0;
                                                        while (i3 < i2) {
                                                            if ((j4 & 255) < j3) {
                                                                k82Var.A(objArr2[(r14 << 3) + i3]);
                                                            }
                                                            j4 >>= 8;
                                                            i3++;
                                                            j3 = 128;
                                                        }
                                                        if (i2 == 8) {
                                                            if (r14 != length) {
                                                                j3 = 128;
                                                                r14++;
                                                            }
                                                        }
                                                    } else if (r14 != length) {
                                                        j3 = 128;
                                                        r14++;
                                                    }
                                                }
                                            }
                                            eu3Var.b();
                                            c2 = c3;
                                            z3 = false;
                                            j3 = 128;
                                        } catch (Throwable th) {
                                            th = th;
                                            z2 = false;
                                            ew5Var.c = z2;
                                            throw th;
                                        }
                                    }
                                    c = c2;
                                    z = z3;
                                    ew5Var.c = z;
                                } catch (Throwable th2) {
                                    th = th2;
                                    z2 = z3;
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    if (!ew5Var.c()) {
                        return nm6.a;
                    }
                    z3 = z;
                    c2 = c;
                    z4 = true;
                    j3 = 128;
                }
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                x63 x63VarA = ((e16) this.l).a();
                i63 i63Var = x63VarA.k;
                if (x63VarA.x != ((mu3) i63Var.o()).k.m) {
                    du3 du3Var = x63VarA.p;
                    Object[] objArr3 = du3Var.c;
                    long[] jArr2 = du3Var.a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i4 = 0;
                        while (true) {
                            long j5 = jArr2[i4];
                            if ((((~j5) << 7) & j5 & j2) != j2) {
                                int i5 = 8 - ((~(i4 - length2)) >>> 31);
                                int i6 = 0;
                                while (i6 < i5) {
                                    if ((j5 & 255) < 128) {
                                        ((o63) objArr3[(i4 << 3) + i6]).d = true;
                                    }
                                    j5 >>= 8;
                                    i6++;
                                    j2 = j2;
                                }
                                j = j2;
                                if (i5 == 8) {
                                }
                            } else {
                                j = j2;
                            }
                            if (i4 != length2) {
                                i4++;
                                j2 = j;
                            }
                        }
                    }
                    if (i63Var.r != null) {
                        if (!i63Var.Q.e) {
                            i63.U(i63Var, false, 7);
                        }
                    } else if (!i63Var.q()) {
                        i63.W(i63Var, false, 7);
                    }
                }
                return nm6.a;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                c76 c76Var = (c76) this.l;
                if (c76Var.x) {
                    return f68.a(c76Var);
                }
                m66 m66Var = m66.b;
                c68.a();
                return m66.b;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return new BaseInputConnection(((jb6) this.l).a, false);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ic6 ic6Var = (ic6) this.l;
                ic6Var.I = null;
                hw2.q(ic6Var);
                ip2.y(ic6Var);
                t60.D(ic6Var);
                return Boolean.TRUE;
            default:
                je6 je6Var = (je6) this.l;
                je6Var.X.A(Boolean.valueOf(!je6Var.W));
                return nm6.a;
        }
    }
}
