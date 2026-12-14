package com.aibrowser.runtime;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.autofill.AutofillId;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ne implements va1, View.OnAttachStateChangeListener {
    public final sd k;
    public final nd l;
    public d01 m;
    public final ArrayList n = new ArrayList();
    public je o = je.k;
    public boolean p = true;
    public final rd0 q = qp2.h(1, 6, null);
    public et3 r;
    public long s;
    public final et3 t;
    public om5 u;
    public boolean v;
    public final j0 w;

    public ne(sd sdVar, nd ndVar) {
        this.k = sdVar;
        this.l = ndVar;
        new Handler(Looper.getMainLooper());
        et3 et3Var = un2.a;
        et3Var.getClass();
        this.r = et3Var;
        this.t = new et3();
        this.u = new om5(sdVar.getSemanticsOwner().a(), et3Var);
        this.w = new j0(this, (byte) 3);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x0070 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (com.aibrowser.runtime.he.x(100, r0) == r4) goto L33;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0083 -> B:13:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(com.aibrowser.runtime.h11 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.aibrowser.runtime.me
            if (r0 == 0) goto L13
            r0 = r9
            com.aibrowser.runtime.me r0 = (com.aibrowser.runtime.me) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            com.aibrowser.runtime.me r0 = new com.aibrowser.runtime.me
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.l
            int r1 = r0.n
            r2 = 2
            r3 = 1
            com.aibrowser.runtime.e31 r4 = com.aibrowser.runtime.e31.k
            if (r1 == 0) goto L3a
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2d
            com.aibrowser.runtime.md0 r1 = r0.k
            com.aibrowser.runtime.et2.M(r9)
        L2b:
            r9 = r1
            goto L44
        L2d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r8)
            r8 = 0
            return r8
        L34:
            com.aibrowser.runtime.md0 r1 = r0.k
            com.aibrowser.runtime.et2.M(r9)
            goto L52
        L3a:
            com.aibrowser.runtime.et2.M(r9)
            com.aibrowser.runtime.md0 r9 = new com.aibrowser.runtime.md0
            com.aibrowser.runtime.rd0 r1 = r8.q
            r9.<init>(r1)
        L44:
            r0.k = r9
            r0.n = r3
            java.lang.Object r1 = r9.b(r0)
            if (r1 != r4) goto L4f
            goto L85
        L4f:
            r7 = r1
            r1 = r9
            r9 = r7
        L52:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L86
            r1.c()
            boolean r9 = r8.e()
            if (r9 == 0) goto L66
            r8.f()
        L66:
            com.aibrowser.runtime.sd r9 = r8.k
            android.os.Handler r9 = r9.getHandler()
            boolean r5 = r8.v
            if (r5 != 0) goto L79
            if (r9 == 0) goto L79
            r8.v = r3
            com.aibrowser.runtime.j0 r5 = r8.w
            r9.post(r5)
        L79:
            r0.k = r1
            r0.n = r2
            r5 = 100
            java.lang.Object r9 = com.aibrowser.runtime.he.x(r5, r0)
            if (r9 != r4) goto L2b
        L85:
            return r4
        L86:
            com.aibrowser.runtime.nm6 r8 = com.aibrowser.runtime.nm6.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.ne.a(com.aibrowser.runtime.h11):java.lang.Object");
    }

    public final void c(tn2 tn2Var) {
        int[] iArr;
        long[] jArr;
        int[] iArr2;
        long[] jArr2;
        long j;
        char c;
        long j2;
        int i;
        int i2;
        long[] jArr3;
        om5 om5Var;
        int i3;
        String str;
        long j3;
        String str2;
        tn2 tn2Var2 = tn2Var;
        int[] iArr3 = tn2Var2.b;
        long[] jArr4 = tn2Var2.a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            long j4 = jArr4[i4];
            char c2 = 7;
            long j5 = -9187201950435737472L;
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8;
                int i6 = 8 - ((~(i4 - length)) >>> 31);
                int i7 = 0;
                while (i7 < i6) {
                    if ((j4 & 255) < 128) {
                        int i8 = iArr3[(i4 << 3) + i7];
                        c = c2;
                        om5 om5Var2 = (om5) this.t.b(i8);
                        pm5 pm5Var = (pm5) tn2Var2.b(i8);
                        nm5 nm5Var = pm5Var != null ? pm5Var.a : null;
                        if (nm5Var == null) {
                            rl2.c("no value for specified key");
                            lw.m();
                            return;
                        }
                        j2 = j5;
                        int i9 = nm5Var.f;
                        du3 du3Var = nm5Var.d.k;
                        String str3 = "Invalid content capture ID";
                        if (om5Var2 != null) {
                            iArr2 = iArr3;
                            jArr2 = jArr4;
                            j = j4;
                            i = i7;
                            Object[] objArr = du3Var.b;
                            long[] jArr5 = du3Var.a;
                            int length2 = jArr5.length - 2;
                            if (length2 >= 0) {
                                int i10 = 0;
                                while (true) {
                                    long j6 = jArr5[i10];
                                    Object[] objArr2 = objArr;
                                    long[] jArr6 = jArr5;
                                    if ((((~j6) << c) & j6 & j2) != j2) {
                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                        int i12 = 0;
                                        while (i12 < i11) {
                                            if ((j6 & 255) < 128) {
                                                tm5 tm5Var = (tm5) objArr2[(i10 << 3) + i12];
                                                i3 = i12;
                                                tm5 tm5Var2 = rm5.C;
                                                if (qp2.o(tm5Var, tm5Var2)) {
                                                    Object objG = om5Var2.a.k.g(tm5Var2);
                                                    if (objG == null) {
                                                        objG = null;
                                                    }
                                                    List list = (List) objG;
                                                    an anVar = list != null ? (an) is0.F0(list) : null;
                                                    Object objG2 = du3Var.g(tm5Var2);
                                                    if (objG2 == null) {
                                                        objG2 = null;
                                                    }
                                                    List list2 = (List) objG2;
                                                    an anVar2 = list2 != null ? (an) is0.F0(list2) : null;
                                                    if (!qp2.o(anVar, anVar2)) {
                                                        String strValueOf = String.valueOf(anVar2);
                                                        d01 d01Var = this.m;
                                                        if (d01Var != null) {
                                                            eh0 eh0Var = (eh0) d01Var;
                                                            AutofillId autofillIdO = eh0Var.O(i9);
                                                            if (autofillIdO == null) {
                                                                rl2.c("Invalid content capture ID");
                                                                lw.m();
                                                                return;
                                                            }
                                                            eh0Var.T(autofillIdO, strValueOf);
                                                        }
                                                    }
                                                }
                                                j6 >>= 8;
                                                i12 = i3 + 1;
                                                om5Var2 = om5Var2;
                                                jArr6 = jArr6;
                                            } else {
                                                i3 = i12;
                                            }
                                            j6 >>= 8;
                                            i12 = i3 + 1;
                                            om5Var2 = om5Var2;
                                            jArr6 = jArr6;
                                        }
                                        jArr3 = jArr6;
                                        om5Var = om5Var2;
                                        if (i11 != 8) {
                                            break;
                                        }
                                    } else {
                                        jArr3 = jArr6;
                                        om5Var = om5Var2;
                                    }
                                    if (i10 == length2) {
                                        break;
                                    }
                                    i10++;
                                    objArr = objArr2;
                                    om5Var2 = om5Var;
                                    jArr5 = jArr3;
                                }
                            }
                        } else {
                            Object[] objArr3 = du3Var.b;
                            long[] jArr7 = du3Var.a;
                            int i13 = i5;
                            int length3 = jArr7.length - 2;
                            iArr2 = iArr3;
                            jArr2 = jArr4;
                            if (length3 >= 0) {
                                int i14 = 0;
                                while (true) {
                                    long j7 = jArr7[i14];
                                    j = j4;
                                    if ((((~j7) << c) & j7 & j2) != j2) {
                                        int i15 = 8 - ((~(i14 - length3)) >>> 31);
                                        int i16 = 0;
                                        while (i16 < i15) {
                                            if ((j7 & 255) < 128) {
                                                j3 = j7;
                                                tm5 tm5Var3 = (tm5) objArr3[(i14 << 3) + i16];
                                                tm5 tm5Var4 = rm5.C;
                                                if (qp2.o(tm5Var3, tm5Var4)) {
                                                    Object objG3 = du3Var.g(tm5Var4);
                                                    if (objG3 == null) {
                                                        objG3 = null;
                                                    }
                                                    List list3 = (List) objG3;
                                                    String strValueOf2 = String.valueOf(list3 != null ? (an) is0.F0(list3) : null);
                                                    d01 d01Var2 = this.m;
                                                    if (d01Var2 != null) {
                                                        str2 = str3;
                                                        eh0 eh0Var2 = (eh0) d01Var2;
                                                        AutofillId autofillIdO2 = eh0Var2.O(i9);
                                                        if (autofillIdO2 == null) {
                                                            rl2.c(str2);
                                                            lw.m();
                                                            return;
                                                        }
                                                        eh0Var2.T(autofillIdO2, strValueOf2);
                                                    }
                                                }
                                                j7 = j3 >> i13;
                                                i16++;
                                                i7 = i7;
                                                str3 = str2;
                                            } else {
                                                j3 = j7;
                                            }
                                            str2 = str3;
                                            j7 = j3 >> i13;
                                            i16++;
                                            i7 = i7;
                                            str3 = str2;
                                        }
                                        str = str3;
                                        i = i7;
                                        if (i15 != i13) {
                                            break;
                                        }
                                    } else {
                                        str = str3;
                                        i = i7;
                                    }
                                    if (i14 == length3) {
                                        break;
                                    }
                                    i14++;
                                    j4 = j;
                                    i7 = i;
                                    str3 = str;
                                    i13 = 8;
                                }
                            } else {
                                j = j4;
                                i = i7;
                            }
                        }
                        i2 = 8;
                    } else {
                        iArr2 = iArr3;
                        jArr2 = jArr4;
                        j = j4;
                        c = c2;
                        j2 = j5;
                        i = i7;
                        i2 = i5;
                    }
                    j4 = j >> i2;
                    i7 = i + 1;
                    tn2Var2 = tn2Var;
                    i5 = i2;
                    c2 = c;
                    j5 = j2;
                    iArr3 = iArr2;
                    jArr4 = jArr2;
                }
                iArr = iArr3;
                jArr = jArr4;
                if (i6 != i5) {
                    return;
                }
            } else {
                iArr = iArr3;
                jArr = jArr4;
            }
            if (i4 == length) {
                return;
            }
            i4++;
            tn2Var2 = tn2Var;
            iArr3 = iArr;
            jArr4 = jArr;
        }
    }

    public final tn2 d() {
        if (this.p) {
            this.p = false;
            this.r = b91.v(this.k.getSemanticsOwner(), new w1((byte) 11));
            this.s = System.currentTimeMillis();
        }
        return this.r;
    }

    public final boolean e() {
        return this.m != null;
    }

    public final void f() {
        d01 d01Var = this.m;
        if (d01Var == null) {
            return;
        }
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            b01 b01Var = (b01) arrayList.get(i);
            int iOrdinal = b01Var.c().ordinal();
            if (iOrdinal == 0) {
                ln3 ln3VarB = b01Var.b();
                if (ln3VarB != null) {
                    ((eh0) d01Var).R(ln3VarB.y());
                }
            } else {
                if (iOrdinal != 1) {
                    lw.q();
                    return;
                }
                eh0 eh0Var = (eh0) d01Var;
                AutofillId autofillIdO = eh0Var.O(b01Var.a());
                if (autofillIdO != null) {
                    eh0Var.S(autofillIdO);
                }
            }
        }
        ((eh0) d01Var).E();
        arrayList.clear();
    }

    public final void g(nm5 nm5Var, om5 om5Var) {
        wa0 wa0Var = new wa0(om5Var, this, (byte) 7);
        nm5Var.getClass();
        List listI = nm5Var.i((4 & 1) != 0 ? !nm5Var.b : false, (4 & 2) == 0);
        int size = listI.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = listI.get(i2);
            if (d().a(((nm5) obj).f)) {
                wa0Var.invoke(Integer.valueOf(i), obj);
                i++;
            }
        }
        List listI2 = nm5Var.i((4 & 1) != 0 ? !nm5Var.b : false, (4 & 2) == 0);
        int size2 = listI2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            nm5 nm5Var2 = (nm5) listI2.get(i3);
            tn2 tn2VarD = d();
            int i4 = nm5Var2.f;
            if (tn2VarD.a(i4)) {
                et3 et3Var = this.t;
                if (et3Var.a(i4)) {
                    Object objB = et3Var.b(i4);
                    if (objB == null) {
                        rl2.c("node not present in pruned tree before this change");
                        lw.m();
                        return;
                    }
                    g(nm5Var2, (om5) objB);
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x008e A[PHI: r1
  0x008e: PHI (r1v9 android.view.autofill.AutofillId) = (r1v8 android.view.autofill.AutofillId), (r1v21 android.view.autofill.AutofillId) binds: [B:36:0x007f, B:38:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00de  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:69:0x0100  */
    /* JADX WARN: Code duplicated, block: B:72:0x0110  */
    /* JADX WARN: Code duplicated, block: B:75:0x0115  */
    /* JADX WARN: Code duplicated, block: B:78:0x0124  */
    /* JADX WARN: Code duplicated, block: B:86:0x013a  */
    /* JADX WARN: Code duplicated, block: B:89:0x015b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0163  */
    /* JADX WARN: Code duplicated, block: B:93:0x0166  */
    /* JADX WARN: Code duplicated, block: B:94:0x016b  */
    public final void h(int i, nm5 nm5Var) {
        k82 k82Var;
        ln3 ln3VarP;
        hm5 hm5Var;
        tm5 tm5Var;
        du3 du3Var;
        Bundle bundleO;
        Object objG;
        String str;
        Object objG2;
        Object objG3;
        List list;
        Object objG4;
        an anVar;
        Object objG5;
        List list2;
        Object objG6;
        l75 l75Var;
        pb6 pb6VarT;
        qz3 qz3VarD;
        c15 c15VarA;
        ln3 ln3Var;
        qz3 qz3Var;
        String strJ;
        k82 k82Var2;
        if (e()) {
            du3 du3Var2 = nm5Var.d.k;
            Object objG7 = du3Var2.g(rm5.E);
            if (objG7 == null) {
                objG7 = null;
            }
            Boolean bool = (Boolean) objG7;
            if (this.o == je.k && qp2.o(bool, Boolean.TRUE)) {
                Object objG8 = du3Var2.g(gm5.m);
                if (objG8 == null) {
                    objG8 = null;
                }
                q2 q2Var = (q2) objG8;
                if (q2Var != null && (k82Var2 = (k82) q2Var.b) != null) {
                }
            } else if (this.o == je.l && qp2.o(bool, Boolean.FALSE)) {
                Object objG9 = du3Var2.g(gm5.m);
                if (objG9 == null) {
                    objG9 = null;
                }
                q2 q2Var2 = (q2) objG9;
                if (q2Var2 != null && (k82Var = (k82) q2Var2.b) != null) {
                }
            }
            int i2 = nm5Var.f;
            d01 d01Var = this.m;
            if (d01Var == null) {
                ln3Var = null;
            } else {
                AutofillId autofillId = this.k.getAutofillId();
                nm5 nm5VarL = nm5Var.l();
                int i3 = nm5Var.f;
                if (nm5VarL != null) {
                    autofillId = ((eh0) d01Var).O(nm5VarL.f);
                    if (autofillId == null) {
                        ln3Var = null;
                    } else {
                        ln3VarP = ((eh0) d01Var).P(autofillId, i3);
                        hm5Var = nm5Var.d;
                        tm5Var = rm5.N;
                        du3Var = hm5Var.k;
                        if (du3Var.c(tm5Var)) {
                            ln3Var = null;
                        } else {
                            bundleO = ln3VarP.o();
                            if (bundleO != null) {
                                bundleO.putLong("android.view.contentcapture.EventTimestamp", this.s);
                                bundleO.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i);
                            }
                            objG = du3Var.g(rm5.A);
                            if (objG == null) {
                                objG = null;
                            }
                            str = (String) objG;
                            if (str != null) {
                                ln3VarP.u(i3, str);
                            }
                            objG2 = du3Var.g(rm5.n);
                            if (objG2 == null) {
                                objG2 = null;
                            }
                            if (((Boolean) objG2) != null) {
                                ln3VarP.r("android.widget.ViewGroup");
                            }
                            objG3 = du3Var.g(rm5.C);
                            if (objG3 == null) {
                                objG3 = null;
                            }
                            list = (List) objG3;
                            if (list != null) {
                                ln3VarP.r("android.widget.TextView");
                                ln3VarP.v(bg3.a(list, "\n", null, 62));
                            }
                            objG4 = du3Var.g(rm5.G);
                            if (objG4 == null) {
                                objG4 = null;
                            }
                            anVar = (an) objG4;
                            if (anVar != null) {
                                ln3VarP.r("android.widget.EditText");
                                ln3VarP.v(anVar);
                            }
                            objG5 = du3Var.g(rm5.a);
                            if (objG5 == null) {
                                objG5 = null;
                            }
                            list2 = (List) objG5;
                            if (list2 != null) {
                                ln3VarP.s(bg3.a(list2, "\n", null, 62));
                            }
                            objG6 = du3Var.g(rm5.z);
                            if (objG6 == null) {
                                objG6 = null;
                            }
                            l75Var = (l75) objG6;
                            if (l75Var != null && (strJ = ip2.J(l75Var.a)) != null) {
                                ln3VarP.r(strJ);
                            }
                            pb6VarT = ip2.t(hm5Var);
                            if (pb6VarT != null) {
                                ob6 ob6Var = pb6VarT.a;
                                jc6 jc6Var = ob6Var.b;
                                wc1 wc1Var = ob6Var.g;
                                ln3VarP.w(wc1Var.e0() * wc1Var.a() * qc6.c(jc6Var.a.b));
                            }
                            qz3VarD = nm5Var.d();
                            if (qz3VarD == null) {
                                c15VarA = c15.e;
                            } else {
                                qz3Var = qz3VarD.Y0().x ? qz3VarD : null;
                                if (qz3Var != null) {
                                    c15VarA = nm5Var.a(qz3Var);
                                } else {
                                    c15VarA = c15.e;
                                }
                            }
                            float f = c15VarA.a;
                            float f2 = c15VarA.b;
                            ln3VarP.t((int) f, (int) f2, (int) (c15VarA.c - f), (int) (c15VarA.d - f2));
                            ln3Var = ln3VarP;
                        }
                    }
                } else {
                    ln3VarP = ((eh0) d01Var).P(autofillId, i3);
                    hm5Var = nm5Var.d;
                    tm5Var = rm5.N;
                    du3Var = hm5Var.k;
                    if (du3Var.c(tm5Var)) {
                        ln3Var = null;
                    } else {
                        bundleO = ln3VarP.o();
                        if (bundleO != null) {
                            bundleO.putLong("android.view.contentcapture.EventTimestamp", this.s);
                            bundleO.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i);
                        }
                        objG = du3Var.g(rm5.A);
                        if (objG == null) {
                            objG = null;
                        }
                        str = (String) objG;
                        if (str != null) {
                            ln3VarP.u(i3, str);
                        }
                        objG2 = du3Var.g(rm5.n);
                        if (objG2 == null) {
                            objG2 = null;
                        }
                        if (((Boolean) objG2) != null) {
                            ln3VarP.r("android.widget.ViewGroup");
                        }
                        objG3 = du3Var.g(rm5.C);
                        if (objG3 == null) {
                            objG3 = null;
                        }
                        list = (List) objG3;
                        if (list != null) {
                            ln3VarP.r("android.widget.TextView");
                            ln3VarP.v(bg3.a(list, "\n", null, 62));
                        }
                        objG4 = du3Var.g(rm5.G);
                        if (objG4 == null) {
                            objG4 = null;
                        }
                        anVar = (an) objG4;
                        if (anVar != null) {
                            ln3VarP.r("android.widget.EditText");
                            ln3VarP.v(anVar);
                        }
                        objG5 = du3Var.g(rm5.a);
                        if (objG5 == null) {
                            objG5 = null;
                        }
                        list2 = (List) objG5;
                        if (list2 != null) {
                            ln3VarP.s(bg3.a(list2, "\n", null, 62));
                        }
                        objG6 = du3Var.g(rm5.z);
                        if (objG6 == null) {
                            objG6 = null;
                        }
                        l75Var = (l75) objG6;
                        if (l75Var != null) {
                            ln3VarP.r(strJ);
                        }
                        pb6VarT = ip2.t(hm5Var);
                        if (pb6VarT != null) {
                            ob6 ob6Var2 = pb6VarT.a;
                            jc6 jc6Var2 = ob6Var2.b;
                            wc1 wc1Var2 = ob6Var2.g;
                            ln3VarP.w(wc1Var2.e0() * wc1Var2.a() * qc6.c(jc6Var2.a.b));
                        }
                        qz3VarD = nm5Var.d();
                        if (qz3VarD == null) {
                            c15VarA = c15.e;
                        } else {
                            if (qz3VarD.Y0().x) {
                            }
                            if (qz3Var != null) {
                                c15VarA = nm5Var.a(qz3Var);
                            } else {
                                c15VarA = c15.e;
                            }
                        }
                        float f3 = c15VarA.a;
                        float f4 = c15VarA.b;
                        ln3VarP.t((int) f3, (int) f4, (int) (c15VarA.c - f3), (int) (c15VarA.d - f4));
                        ln3Var = ln3VarP;
                    }
                }
            }
            if (ln3Var != null) {
                this.n.add(new b01(i2, this.s, c01.k, ln3Var));
            }
            List listI = nm5Var.i((4 & 1) != 0 ? !nm5Var.b : false, (4 & 2) == 0);
            int size = listI.size();
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                Object obj = listI.get(i5);
                if (d().a(((nm5) obj).f)) {
                    h(i4, (nm5) obj);
                    i4++;
                }
            }
        }
    }

    public final void i(nm5 nm5Var) {
        if (e()) {
            this.n.add(new b01(nm5Var.f, this.s, c01.l, null));
            List listI = nm5Var.i((4 & 1) != 0 ? !nm5Var.b : false, (4 & 2) == 0);
            int size = listI.size();
            for (int i = 0; i < size; i++) {
                i((nm5) listI.get(i));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005b A[LOOP:0: B:5:0x0017->B:15:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x005e A[EDGE_INSN: B:19:0x005e->B:16:0x005e BREAK  A[LOOP:0: B:5:0x0017->B:15:0x005b], SYNTHETIC] */
    public final void j() {
        et3 et3Var = this.t;
        et3Var.c();
        tn2 tn2VarD = d();
        int[] iArr = tn2VarD.b;
        Object[] objArr = tn2VarD.c;
        long[] jArr = tn2VarD.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            et3Var.h(iArr[i4], new om5(((pm5) objArr[i4]).a, d()));
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        this.u = new om5(this.k.getSemanticsOwner().a(), d());
    }

    @Override // com.aibrowser.runtime.va1
    public final void onStart(od3 od3Var) {
        this.m = (d01) this.l.a();
        h(-1, this.k.getSemanticsOwner().a());
        f();
    }

    @Override // com.aibrowser.runtime.va1
    public final void onStop(od3 od3Var) {
        i(this.k.getSemanticsOwner().a());
        f();
        this.m = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.k.getHandler();
        handler.getClass();
        handler.removeCallbacks(this.w);
        this.m = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
