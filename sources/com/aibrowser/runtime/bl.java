package com.aibrowser.runtime;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bl implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ bl(tv3 tv3Var, pv3 pv3Var, boolean z) {
        this.k = (byte) 9;
        this.l = tv3Var;
        this.m = pv3Var;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0065 A[LOOP:0: B:9:0x0032->B:19:0x0065, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r6v11 */
    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        switch (this.k) {
            case 0:
                ((en0) this.l).l(this.m);
                return nm6.a;
            case 1:
                j10 j10Var = (j10) this.l;
                k63 k63Var = (k63) this.m;
                j10Var.G = j10Var.B.a(k63Var.k.h(), k63Var.getLayoutDirection(), k63Var);
                return nm6.a;
            case 2:
                bb6 bb6Var = (bb6) this.l;
                ku3 ku3Var = (ku3) this.m;
                if (!zb6.c(bb6Var.b, ((bb6) ku3Var.getValue()).b) || !qp2.o(bb6Var.c, ((bb6) ku3Var.getValue()).c)) {
                    ku3Var.setValue(bb6Var);
                }
                return nm6.a;
            case 3:
                ((wi0) this.l).A.A((xi0) this.m);
                return nm6.a;
            case 4:
                ((mh1) this.l).e((pv3) this.m, false);
                return nm6.a;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                au1 au1Var = (au1) this.l;
                String str = (String) this.m;
                Enum[] enumArr = au1Var.a;
                tt1 tt1Var = new tt1(enumArr.length, str);
                for (Enum r0 : enumArr) {
                    tt1Var.l(r0.name(), false);
                }
                return tt1Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((df2) this.l).d((kq3) this.m);
                return nm6.a;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                i63 i63Var = (i63) this.l;
                m15 m15Var = (m15) this.m;
                jz3 jz3Var = i63Var.P;
                if ((jz3Var.f.n & 8) != 0) {
                    for (kq3 kq3Var = jz3Var.e; kq3Var != null; kq3Var = kq3Var.o) {
                        if ((kq3Var.m & 8) != 0) {
                            ?? M = kq3Var;
                            ?? nu3Var = 0;
                            while (M != 0) {
                                if (M instanceof km5) {
                                    km5 km5Var = (km5) M;
                                    if (km5Var.K()) {
                                        hm5 hm5Var = new hm5();
                                        m15Var.k = hm5Var;
                                        hm5Var.n = true;
                                    }
                                    if (km5Var.L0()) {
                                        ((hm5) m15Var.k).m = true;
                                    }
                                    km5Var.Q0((um5) m15Var.k);
                                } else if ((M.m & 8) != 0 && (M instanceof ic1)) {
                                    kq3 kq3Var2 = ((ic1) M).z;
                                    int i = 0;
                                    while (kq3Var2 != null) {
                                        if ((kq3Var2.m & 8) != 0) {
                                            i++;
                                            if (i == 1) {
                                                M = M;
                                                nu3Var = nu3Var;
                                                nu3Var = nu3Var;
                                                M = kq3Var2;
                                            } else {
                                                if (nu3Var == 0) {
                                                    nu3Var = new nu3(0, new kq3[16]);
                                                }
                                                if (M != 0) {
                                                    nu3Var.b(M);
                                                    M = 0;
                                                }
                                                nu3Var.b(kq3Var2);
                                            }
                                        } else {
                                            M = M;
                                            nu3Var = nu3Var;
                                        }
                                        kq3Var2 = kq3Var2.p;
                                        M = M;
                                        nu3Var = nu3Var;
                                    }
                                    if (i == 1) {
                                        M = M;
                                        nu3Var = nu3Var;
                                    } else {
                                        M = M;
                                        nu3Var = nu3Var;
                                    }
                                }
                                M = t60.M(nu3Var);
                            }
                        }
                    }
                }
                return nm6.a;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return new wb3((ub5) this.l, mq1.k, (rb5) this.m);
            case lo8.a /* 9 */:
                tv3 tv3Var = (tv3) this.l;
                pv3 pv3Var = (pv3) this.m;
                pv3Var.getClass();
                synchronized (tv3Var.a) {
                    try {
                        xy5 xy5Var = tv3Var.b;
                        Iterable iterable = (Iterable) xy5Var.getValue();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : iterable) {
                            if (qp2.o((pv3) obj, pv3Var)) {
                                xy5Var.j(null, arrayList);
                            } else {
                                arrayList.add(obj);
                            }
                        }
                        xy5Var.j(null, arrayList);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return nm6.a;
            case lo8.b /* 10 */:
                kr krVar = (kr) this.l;
                t05 t05Var = (t05) this.m;
                if (((ky) krVar.l).get() == 0) {
                    t05Var.a();
                }
                return nm6.a;
            case 11:
                return hq2.k((String) this.l, s06.e, new nn5[0], new b6((x14) this.m, (byte) 18));
            case lo8.c /* 12 */:
                return new File(((Context) this.l).getApplicationContext().getFilesDir(), "datastore/".concat(((es4) this.m).a.concat(".preferences_pb")));
            case 13:
                eu3 eu3Var = (eu3) this.l;
                tx0 tx0Var = (tx0) this.m;
                Object[] objArr = eu3Var.b;
                long[] jArr = eu3Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j) < 128) {
                                    tx0Var.z(objArr[(i2 << 3) + i4]);
                                }
                                j >>= 8;
                            }
                            if (i3 == 8) {
                                if (i2 != length) {
                                    i2++;
                                }
                            }
                        } else if (i2 != length) {
                            i2++;
                        }
                    }
                }
                return nm6.a;
            default:
                ((i15) this.l).k = ((Boolean) ((z72) this.m).a()).booleanValue();
                return nm6.a;
        }
    }

    public /* synthetic */ bl(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }
}
