package com.aibrowser.runtime;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q6 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public /* synthetic */ Object l;
    public /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(z72 z72Var, pl4 pl4Var, ku3 ku3Var, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 10;
        this.n = z72Var;
        this.l = pl4Var;
        this.m = ku3Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                return new q6((String) this.l, (lw3) this.m, (z72) obj2, g11Var, (byte) 0);
            case 1:
                return new q6((qs) this.l, (char[]) this.m, (qr) obj2, g11Var, (byte) 1);
            case 2:
                return new q6((m46) this.l, (w80) this.m, (r46) obj2, g11Var, (byte) 2);
            case 3:
                return new q6((m46) this.l, (ku3) this.m, (ku3) obj2, g11Var, (byte) 3);
            case 4:
                return new q6((String) this.l, (eh0) this.m, (fg5) obj2, g11Var, (byte) 4);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                q6 q6Var = new q6((String) this.l, (g71) obj2, g11Var);
                q6Var.m = obj;
                return q6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                q6 q6Var2 = new q6((kg5) this.m, (g71) obj2, g11Var, (byte) 6);
                q6Var2.l = obj;
                return q6Var2;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                q6 q6Var3 = new q6((gs4) obj2, (String) this.l, g11Var);
                q6Var3.m = obj;
                return q6Var3;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                q6 q6Var4 = new q6((fp4) this.m, (i76) obj2, g11Var, (byte) 8);
                q6Var4.l = obj;
                return q6Var4;
            case lo8.a /* 9 */:
                q6 q6Var5 = new q6((tk4) this.m, (ll4) obj2, g11Var, (byte) 9);
                q6Var5.l = obj;
                return q6Var5;
            case lo8.b /* 10 */:
                return new q6((z72) obj2, (pl4) this.l, (ku3) this.m, g11Var);
            case 11:
                q6 q6Var6 = new q6((d86) this.m, (fp4) obj2, g11Var, (byte) 11);
                q6Var6.l = obj;
                return q6Var6;
            default:
                q6 q6Var7 = new q6((ra6) this.m, (fp4) obj2, g11Var, (byte) 12);
                q6Var7.l = obj;
                return q6Var7;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                ((q6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case 1:
                return ((q6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 2:
                ((q6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case 3:
                ((q6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case 4:
                return ((q6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((q6) create((yt3) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((q6) create((yt3) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ((q6) create((yt3) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return ((q6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.a /* 9 */:
                return ((q6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.b /* 10 */:
                ((q6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case 11:
                ((q6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            default:
                return ((q6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:129:0x033a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.aibrowser.runtime.g11] */
    /* JADX WARN: Type inference failed for: r12v4 */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte[] bArrDecode;
        long jD;
        Object a65Var;
        Integer numE;
        wf5 wf5Var;
        Object a65Var2;
        Object a65Var3;
        Object value;
        byte b = this.k;
        gs4 gs4Var = g71.i;
        gs4 gs4Var2 = g71.j;
        byte b2 = 2;
        g31 g31Var = g31.n;
        boolean z = false;
        z = false;
        nm6 nm6Var = nm6.a;
        byte b3 = 1;
        Object obj2 = this.n;
        byte[] bArr = 0;
        byte[] bArr2 = null;
        switch (b) {
            case 0:
                et2.M(obj);
                String str = (String) this.l;
                if (str != null) {
                    lw3.a((lw3) this.m, new eu6(str));
                    ((z72) obj2).a();
                }
                return nm6Var;
            case 1:
                et2.M(obj);
                nt ntVar = ((qs) this.l).e;
                char[] cArr = (char[]) this.m;
                ts tsVar = ((qr) obj2).c;
                if (tsVar == null) {
                    lw.n("Required value was null.");
                    return null;
                }
                ntVar.getClass();
                cArr.getClass();
                int i = tsVar.c;
                try {
                    if (!d88.b(cArr)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (tsVar.a != 1) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (!qp2.o(tsVar.b, "PBKDF2WithHmacSHA256")) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (i != 600000) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (tsVar.g != 1) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String str2 = tsVar.d;
                    str2.getClass();
                    byte[] bArrDecode2 = Base64.getDecoder().decode(str2);
                    bArrDecode2.getClass();
                    try {
                        String str3 = tsVar.e;
                        str3.getClass();
                        bArrDecode = Base64.getDecoder().decode(str3);
                        bArrDecode.getClass();
                        try {
                            if (bArrDecode2.length != 32) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            if (bArrDecode.length != 32) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            byte[] bArrF0 = zs8.f0(cArr, bArrDecode2, i);
                            try {
                                boolean zIsEqual = MessageDigest.isEqual(bArrF0, bArrDecode);
                                Arrays.fill(bArrF0, 0, bArrF0.length, (byte) 0);
                                Arrays.fill(bArrDecode2, 0, bArrDecode2.length, (byte) 0);
                                Arrays.fill(bArrDecode, 0, bArrDecode.length, (byte) 0);
                                z = zIsEqual;
                            } catch (Throwable th) {
                                Arrays.fill(bArrF0, 0, bArrF0.length, (byte) 0);
                                throw th;
                            }
                        } catch (Exception unused) {
                            bArr2 = bArrDecode2;
                            if (bArr2 != null) {
                                Arrays.fill(bArr2, 0, bArr2.length, (byte) 0);
                            }
                            if (bArrDecode != null) {
                                Arrays.fill(bArrDecode, 0, bArrDecode.length, (byte) 0);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            bArr = bArrDecode2;
                            if (bArr != 0) {
                                Arrays.fill(bArr, 0, bArr.length, (byte) 0);
                            }
                            if (bArrDecode != null) {
                                Arrays.fill(bArrDecode, 0, bArrDecode.length, (byte) 0);
                            }
                            throw th;
                        }
                    } catch (Exception unused2) {
                        bArrDecode = null;
                    } catch (Throwable th3) {
                        th = th3;
                        bArrDecode = null;
                    }
                    return Boolean.valueOf(z);
                } catch (Exception unused3) {
                    bArrDecode = null;
                } catch (Throwable th4) {
                    th = th4;
                    bArrDecode = null;
                }
                break;
            case 2:
                w80 w80Var = (w80) this.m;
                et2.M(obj);
                g80 g80Var = ((m46) this.l).j;
                int i2 = g80Var == null ? -1 : lc0.a[g80Var.ordinal()];
                if (i2 == -1) {
                    return nm6Var;
                }
                if (i2 == 1) {
                    w80Var.k.a();
                } else if (i2 == 2) {
                    w80Var.l.a();
                } else {
                    if (i2 != 3) {
                        bv1.p();
                        return null;
                    }
                    w80Var.m.a();
                }
                r46.k((r46) obj2, null, null, 3);
                return nm6Var;
            case 3:
                et2.M(obj);
                ku3 ku3Var = (ku3) this.m;
                Set set = uc0.a;
                String str4 = ((bb6) ku3Var.getValue()).a.l;
                m46 m46Var = (m46) this.l;
                String str5 = m46Var.c;
                String str6 = m46Var.c;
                if (!qp2.o(str4, str5)) {
                    if (((Boolean) ((ku3) obj2).getValue()).booleanValue()) {
                        long j = ((bb6) ku3Var.getValue()).b;
                        int i3 = zb6.c;
                        jD = fo2.d(et2.o((int) (j >> 32), 0, str6.length()), et2.o((int) (((bb6) ku3Var.getValue()).b & 4294967295L), 0, str6.length()));
                    } else {
                        int length = str6.length();
                        jD = fo2.d(length, length);
                    }
                    ku3Var.setValue(new bb6(4, jD, str6));
                }
                return nm6Var;
            case 4:
                et2.M(obj);
                String strA = et7.a((String) this.l);
                if (strA == null) {
                    lw.n("Required value was null.");
                    return null;
                }
                yh2 yh2Var = new yh2();
                yh2Var.d(null, strA);
                zh2 zh2VarI = yh2Var.b().i("/v1/config");
                if (zh2VarI == null) {
                    lw.u("Invalid connector configuration path.");
                    return null;
                }
                try {
                    yu2 yu2VarG = gu2.g(jz0.a.c(((eh0) this.m).B(zh2VarI, 65536L, (fg5) obj2)));
                    eu2 eu2Var = (eu2) yu2VarG.get("protocol_version");
                    if (eu2Var == null || (numE = gu2.e(gu2.h(eu2Var))) == null || numE.intValue() != 1) {
                        a65Var = wf5Var;
                        a65Var = null;
                    } else {
                        String strJ0 = j06.J0(100, j06.K0(jz0.a(yu2VarG, "name")).toString());
                        eu2 eu2Var2 = (eu2) yu2VarG.get("categories");
                        Iterable iterableF = eu2Var2 != null ? gu2.f(eu2Var2) : null;
                        if (iterableF == null) {
                            iterableF = lq1.k;
                        }
                        ArrayList arrayList = new ArrayList();
                        Iterator it = iterableF.iterator();
                        while (it.hasNext()) {
                            try {
                                a65Var2 = gu2.h((eu2) it.next()).a();
                            } catch (Throwable th5) {
                                a65Var2 = new a65(th5);
                            }
                            boolean z2 = a65Var2 instanceof a65;
                            Object obj3 = a65Var2;
                            if (z2) {
                                obj3 = null;
                            }
                            String str7 = (String) obj3;
                            if (str7 != null) {
                                arrayList.add(str7);
                            }
                            break;
                        }
                        Set setN1 = is0.n1(arrayList);
                        wt1 wt1Var = mf5.q;
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        for (Object obj4 : wt1Var) {
                            if (setN1.contains(((mf5) obj4).k)) {
                                linkedHashSet.add(obj4);
                            }
                        }
                        wf5Var = new wf5(strJ0, linkedHashSet);
                        if (j06.o0(strJ0) || !linkedHashSet.contains(mf5.WEB)) {
                            a65Var = wf5Var;
                            a65Var = null;
                        }
                    }
                } catch (Throwable th6) {
                    a65Var = new a65(th6);
                }
                a65Var = wf5Var;
                boolean z3 = a65Var instanceof a65;
                Object obj5 = a65Var;
                if (z3) {
                    obj5 = null;
                }
                wf5 wf5Var2 = (wf5) obj5;
                if (wf5Var2 != null) {
                    return wf5Var2;
                }
                lw.u("The server is not a compatible AI Browser index connector.");
                return null;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                yt3 yt3Var = (yt3) this.m;
                et2.M(obj);
                yt3Var.d(g71.k);
                yt3Var.d(g71.l);
                yt3Var.d(g71.m);
                yt3Var.d(g71.n);
                String str8 = (String) this.l;
                if (str8 == null) {
                    yt3Var.d(gs4Var2);
                    if (((g71) obj2).c == null && qp2.o(yt3Var.c(gs4Var), "ai_browser")) {
                        yt3Var.f(gs4Var, "brave");
                    }
                } else {
                    yt3Var.e(gs4Var2, str8);
                }
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                yt3 yt3Var2 = (yt3) this.l;
                et2.M(obj);
                kg5 kg5Var = (kg5) this.m;
                if (kg5Var == kg5.o) {
                    String str9 = (String) yt3Var2.c(gs4Var2);
                    kg5.n.getClass();
                    if (wz7.h(str9) == null && ((g71) obj2).c == null) {
                        lw.n("Configure an HTTPS AI Browser Search server before selecting it.");
                        return null;
                    }
                }
                yt3Var2.e(gs4Var, kg5Var.k);
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                yt3 yt3Var3 = (yt3) this.m;
                et2.M(obj);
                yt3Var3.e((gs4) obj2, (String) this.l);
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                et2.M(obj);
                d31 d31Var = (d31) this.l;
                fp4 fp4Var = (fp4) this.m;
                i76 i76Var = (i76) obj2;
                qp2.U(d31Var, null, g31Var, new k21(fp4Var, i76Var, bArr, b3), 1);
                return qp2.U(d31Var, null, g31Var, new k21(fp4Var, i76Var, bArr, b2), 1);
            case lo8.a /* 9 */:
                et2.M(obj);
                tk4 tk4Var = (tk4) this.m;
                Context context = tk4Var.a;
                File file = new File(context.getCacheDir(), "pdf-viewer");
                file.mkdirs();
                long jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (File file2 : fileArrListFiles) {
                        if (file2.isFile() && file2.lastModified() < jCurrentTimeMillis) {
                            arrayList2.add(file2);
                        }
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        ((File) it2.next()).delete();
                    }
                }
                File fileCreateTempFile = File.createTempFile("document-", ".pdf", file);
                ll4 ll4Var = (ll4) obj2;
                try {
                    if (ll4Var instanceof kl4) {
                        x80 x80Var = ((kl4) ll4Var).a;
                        fileCreateTempFile.getClass();
                        tk4Var.c(x80Var, fileCreateTempFile);
                    } else {
                        if (!(ll4Var instanceof jl4)) {
                            throw new lu0();
                        }
                        fileCreateTempFile.getClass();
                        tk4Var.a((jl4) ll4Var, fileCreateTempFile);
                    }
                    pp2.b = context.getApplicationContext().getApplicationContext().getAssets();
                    cn3 cn3Var = new cn3(false, true, 0L);
                    int i4 = ga4.q;
                    qy4 qy4Var = new qy4(fileCreateTempFile);
                    try {
                        sd5 sd5Var = new sd5(cn3Var);
                        try {
                            ma4 ma4Var = new ma4(qy4Var, sd5Var);
                            ma4Var.I();
                            ga4 ga4VarC = ma4Var.C();
                            int iR0 = ga4VarC.a().d().k.r0(ci0.L0, null, 0);
                            if (1 > iR0 || iR0 >= 2001) {
                                throw new IllegalArgumentException("The PDF page count is unsupported.");
                            }
                            a65Var3 = new wk4(ga4VarC, fileCreateTempFile);
                            if (b65.a(a65Var3) != null) {
                                fileCreateTempFile.delete();
                            }
                            et2.M(a65Var3);
                            return a65Var3;
                        } catch (IOException e) {
                            wk8.b(sd5Var);
                            throw e;
                        }
                    } catch (IOException e2) {
                        wk8.b(qy4Var);
                        throw e2;
                    }
                } catch (Throwable th7) {
                    a65Var3 = new a65(th7);
                }
                break;
            case lo8.b /* 10 */:
                et2.M(obj);
                if (((ml4) ((ku3) this.m).getValue()).i) {
                    ((z72) obj2).a();
                    xy5 xy5Var = ((pl4) this.l).e;
                    do {
                        value = xy5Var.getValue();
                    } while (!xy5Var.h(value, ml4.a((ml4) value, 0, null, null, false, null, false, false, null, 767)));
                }
                return nm6Var;
            case 11:
                et2.M(obj);
                d31 d31Var2 = (d31) this.l;
                d86 d86Var = (d86) this.m;
                ra6 ra6Var = d86Var.C;
                fp4 fp4Var2 = (fp4) obj2;
                m73 m73Var = new m73(ra6Var, d86Var, (byte) 23);
                qp2.U(d31Var2, null, g31Var, new b86(ra6Var, fp4Var2, bArr, z ? (byte) 1 : (byte) 0), 1);
                qp2.U(d31Var2, null, g31Var, new j7(d86Var, ra6Var, fp4Var2, m73Var, null, (byte) 12), 1);
                qp2.U(d31Var2, null, g31Var, new oa5(ra6Var, fp4Var2, m73Var, (g11) null), 1);
                return nm6Var;
            default:
                et2.M(obj);
                d31 d31Var3 = (d31) this.l;
                ra6 ra6Var2 = (ra6) this.m;
                fp4 fp4Var3 = (fp4) obj2;
                qp2.U(d31Var3, null, g31Var, new b86(ra6Var2, fp4Var3, bArr, b3), 1);
                qp2.U(d31Var3, null, g31Var, new b86(ra6Var2, fp4Var3, bArr, b2), 1);
                return qp2.U(d31Var3, null, g31Var, new b86(fp4Var3, ra6Var2, null), 1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(gs4 gs4Var, String str, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 7;
        this.n = gs4Var;
        this.l = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q6(Object obj, Object obj2, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = obj;
        this.n = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q6(Object obj, Object obj2, Object obj3, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(String str, g71 g71Var, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 5;
        this.l = str;
        this.n = g71Var;
    }
}
