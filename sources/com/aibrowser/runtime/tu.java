package com.aibrowser.runtime;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tu extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tu(Object obj, Object obj2, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                return new tu((ku3) this.l, (ku3) obj2, g11Var, (byte) 0);
            case 1:
                return new tu((r46) this.l, (String) obj2, g11Var, (byte) 1);
            case 2:
                return new tu((cp) this.l, (m46) obj2, g11Var, (byte) 2);
            case 3:
                return new tu((ku3) this.l, (uk) obj2, g11Var, (byte) 3);
            case 4:
                tu tuVar = new tu((byte) 4, g11Var, (d41) obj2);
                tuVar.l = obj;
                return tuVar;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                tu tuVar2 = new tu(g11Var, (k82) obj2);
                tuVar2.l = obj;
                return tuVar2;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                tu tuVar3 = new tu((byte) 6, g11Var, (ob5) obj2);
                tuVar3.l = obj;
                return tuVar3;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                tu tuVar4 = new tu((byte) 7, g11Var, (gs4) obj2);
                tuVar4.l = obj;
                return tuVar4;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                tu tuVar5 = new tu((byte) 8, g11Var, (s6) obj2);
                tuVar5.l = obj;
                return tuVar5;
            case lo8.a /* 9 */:
                tu tuVar6 = new tu((byte) 9, g11Var, (ed3) obj2);
                tuVar6.l = obj;
                return tuVar6;
            case lo8.b /* 10 */:
                tu tuVar7 = new tu((byte) 10, g11Var, (oz5) obj2);
                tuVar7.l = obj;
                return tuVar7;
            case 11:
                return new tu((z24) this.l, (String) obj2, g11Var, (byte) 11);
            case lo8.c /* 12 */:
                return new tu((pl4) this.l, (String) obj2, g11Var, (byte) 12);
            case 13:
                tu tuVar8 = new tu((byte) 13, g11Var, (fr2) obj2);
                tuVar8.l = obj;
                return tuVar8;
            case 14:
                tu tuVar9 = new tu((byte) 14, g11Var, (o82) obj2);
                tuVar9.l = obj;
                return tuVar9;
            case xb8.e /* 15 */:
                return new tu((String) this.l, (bj5) obj2, g11Var, (byte) 15);
            case 16:
                tu tuVar10 = new tu((byte) 16, g11Var, (sr5) obj2);
                tuVar10.l = obj;
                return tuVar10;
            default:
                tu tuVar11 = new tu((byte) 17, g11Var, (ra6) obj2);
                tuVar11.l = obj;
                return tuVar11;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                ((tu) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case 1:
                ((tu) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case 2:
                ((tu) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case 3:
                ((tu) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case 4:
                return ((tu) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return ((tu) create((vi4) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((tu) create((yt3) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ((tu) create((yt3) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return ((tu) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.a /* 9 */:
                ((tu) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case lo8.b /* 10 */:
                return ((tu) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 11:
                ((tu) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case lo8.c /* 12 */:
                ((tu) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case 13:
                return ((tu) create((gk1) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 14:
                return ((tu) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case xb8.e /* 15 */:
                ((tu) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return nm6Var;
            case 16:
                return ((tu) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((tu) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0226 A[PHI: r9
  0x0226: PHI (r9v12 java.lang.String) = (r9v10 java.lang.String), (r9v15 java.lang.String) binds: [B:74:0x0243, B:68:0x0223] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.aibrowser.runtime.g11] */
    /* JADX WARN: Type inference failed for: r8v18 */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        Unsafe unsafe;
        long j;
        int intVolatile;
        Object a65Var;
        String strG0;
        Object a65Var2;
        Boolean bool;
        byte b = this.k;
        byte b2 = 2;
        boolean z = false;
        byte b3 = 1;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.m;
        String str = 0;
        g11 g11Var = null;
        switch (b) {
            case 0:
                et2.M(obj);
                if (((no5) ((ku3) this.l).getValue()).b == nr.k) {
                    ((ku3) obj2).setValue(null);
                }
                return nm6Var;
            case 1:
                et2.M(obj);
                r46 r46Var = (r46) this.l;
                String str2 = (String) obj2;
                str2.getClass();
                ac5 ac5Var = r46Var.h;
                Object objA = ac5Var.a("tabs_initialized");
                Boolean bool2 = Boolean.TRUE;
                if (!qp2.o(objA, bool2)) {
                    ac5Var.c("tabs_initialized", bool2);
                    qp2.U(b91.D(r46Var), null, null, new q46(r46Var, str2, null, (byte) 1), 3);
                }
                return nm6Var;
            case 2:
                et2.M(obj);
                cp cpVar = (cp) this.l;
                m46 m46Var = (m46) obj2;
                List list = m46Var.a.a;
                wc0 wc0Var = m46Var.b;
                str = wc0Var != null ? wc0Var.a : 0;
                LinkedHashMap linkedHashMap = (LinkedHashMap) cpVar.d;
                list.getClass();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(((wc0) it.next()).a);
                }
                Set setKeySet = linkedHashMap.keySet();
                setKeySet.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : setKeySet) {
                    if (!linkedHashSet.contains((String) obj3)) {
                        arrayList.add(obj3);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    cpVar.h((String) it2.next());
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    ((uk) entry.getValue()).n(qp2.o((String) entry.getKey(), str));
                }
                cpVar.l(str);
                return nm6Var;
            case 3:
                et2.M(obj);
                ku3 ku3Var = (ku3) this.l;
                w72 w72Var = (w72) ku3Var.getValue();
                if (w72Var != null) {
                    if (w72Var.a == ((uk) obj2)) {
                        w72Var = null;
                    }
                    if (w72Var != null) {
                        uk ukVar = w72Var.a;
                        if (qp2.o(ukVar.w, w72Var.b.a)) {
                            ukVar.c(false);
                        }
                        ku3Var.setValue(null);
                    }
                }
                return nm6Var;
            case 4:
                et2.M(obj);
                d31 d31Var = (d31) this.l;
                d41 d41Var = (d41) obj2;
                AtomicReference atomicReference = d41Var.b;
                vx5 vx5VarU = qp2.U(d31Var, null, null, new mg((bt2) atomicReference.getAndSet(null), d41Var, null, (byte) 3), 3);
                while (!atomicReference.compareAndSet(null, vx5VarU)) {
                    if (atomicReference.get() != null) {
                        return Boolean.valueOf(z);
                    }
                }
                z = true;
                return Boolean.valueOf(z);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                et2.M(obj);
                vi4 vi4Var = (vi4) this.l;
                vi4Var.getClass();
                return ((k82) obj2).A(vi4Var.c());
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                yt3 yt3Var = (yt3) this.l;
                et2.M(obj);
                yt3Var.e(g71.h, ((ob5) obj2).name());
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                yt3 yt3Var2 = (yt3) this.l;
                et2.M(obj);
                yt3Var2.d((gs4) obj2);
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                d31 d31Var2 = (d31) this.l;
                et2.M(obj);
                u21 u21VarW = d31Var2.w();
                s6 s6Var = (s6) obj2;
                try {
                    ed6 ed6Var = new ed6();
                    ed6Var.p = et2.D(et2.v(u21VarW), ed6Var);
                    try {
                        do {
                            unsafe = mx.a;
                            j = ed6.q;
                            intVolatile = unsafe.getIntVolatile(ed6Var, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    ed6.p(intVolatile);
                                    throw null;
                                }
                            }
                            return s6Var.a();
                        } while (!unsafe.compareAndSwapInt(ed6Var, j, intVolatile, 0));
                        return s6Var.a();
                    } finally {
                        ed6Var.o();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case lo8.a /* 9 */:
                et2.M(obj);
                d31 d31Var3 = (d31) this.l;
                ed3 ed3Var = (ed3) obj2;
                rd3 rd3Var = ed3Var.k;
                if (rd3Var.i.compareTo(cd3.l) >= 0) {
                    rd3Var.a(ed3Var);
                } else {
                    et2.k(d31Var3.w(), null);
                }
                return nm6Var;
            case lo8.b /* 10 */:
                et2.M(obj);
                oz5 oz5Var = (oz5) obj2;
                File file = (File) oz5Var.m;
                File file2 = (File) oz5Var.m;
                if (!file.isDirectory() && !file2.mkdirs()) {
                    lw.r("Could not create the private model directory.");
                    return null;
                }
                File file3 = new File(file2, "qwen3_0.6b_nothink_q4_block32_ekv1280.litertlm");
                if (file3.length() == 347251840) {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    FileInputStream fileInputStream = new FileInputStream(file3);
                    try {
                        DigestInputStream digestInputStream = new DigestInputStream(fileInputStream, messageDigest);
                        try {
                            do {
                                break;
                            } while (digestInputStream.read(new byte[1048576]) >= 0);
                            digestInputStream.close();
                            fileInputStream.close();
                            byte[] bArrDigest = messageDigest.digest();
                            bArrDigest.getClass();
                            if (ix.R0(bArrDigest, "", new hn2((byte) 26), 30).equalsIgnoreCase("2DF6821EC12702DAFD33915E7A1A1ADC7C4B053F3672FD9555DFAF3A114C4139")) {
                                oz5Var.h();
                                return file3;
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                t60.r(digestInputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            t60.r(fileInputStream, th3);
                            throw th4;
                        }
                    }
                }
                File file4 = new File(file2, "qwen3_0.6b_nothink_q4_block32_ekv1280.litertlm.part");
                if (file4.exists() && !file4.delete()) {
                    lw.r("Could not replace an incomplete model copy.");
                    return null;
                }
                MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                try {
                    Closeable closeable = (Closeable) ((p73) oz5Var.l).a();
                    try {
                        DigestInputStream digestInputStream2 = new DigestInputStream((InputStream) closeable, messageDigest2);
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file4);
                            try {
                                sa8.a(digestInputStream2, fileOutputStream, 1048576);
                                fileOutputStream.getFD().sync();
                                fileOutputStream.close();
                                digestInputStream2.close();
                                closeable.close();
                                if (file4.length() != 347251840) {
                                    throw new IllegalStateException("Bundled model size verification failed.");
                                }
                                byte[] bArrDigest2 = messageDigest2.digest();
                                bArrDigest2.getClass();
                                if (!ix.R0(bArrDigest2, "", new hn2((byte) 26), 30).equalsIgnoreCase("2DF6821EC12702DAFD33915E7A1A1ADC7C4B053F3672FD9555DFAF3A114C4139")) {
                                    throw new IllegalStateException("Bundled model integrity verification failed.");
                                }
                                if (file3.exists() && !file3.delete()) {
                                    throw new IllegalStateException("Could not replace an invalid private model copy.");
                                }
                                if (!file4.renameTo(file3)) {
                                    throw new IllegalStateException("Could not activate the verified model copy.");
                                }
                                oz5Var.h();
                                a65Var = file3;
                                if (b65.a(a65Var) != null) {
                                    file4.delete();
                                }
                                et2.M(a65Var);
                                return a65Var;
                            } catch (Throwable th5) {
                                try {
                                    throw th5;
                                } catch (Throwable th6) {
                                    t60.r(fileOutputStream, th5);
                                    throw th6;
                                }
                            }
                        } catch (Throwable th7) {
                            try {
                                throw th7;
                            } catch (Throwable th8) {
                                t60.r(digestInputStream2, th7);
                                throw th8;
                            }
                        }
                    } catch (Throwable th9) {
                        try {
                            throw th9;
                        } catch (Throwable th10) {
                            t60.r(closeable, th9);
                            throw th10;
                        }
                    }
                } catch (Throwable th11) {
                    a65Var = new a65(th11);
                }
                break;
            case 11:
                et2.M(obj);
                z24 z24Var = (z24) this.l;
                String str3 = (String) obj2;
                str3.getClass();
                xy5 xy5Var = z24Var.d;
                a34 a34Var = new a34(b2);
                xy5Var.getClass();
                xy5Var.j(null, a34Var);
                qp2.U(b91.D(z24Var), null, null, new y(z24Var, str3, null, (byte) 21), 3);
                return nm6Var;
            case lo8.c /* 12 */:
                et2.M(obj);
                pl4 pl4Var = (pl4) this.l;
                String str4 = (String) obj2;
                str4.getClass();
                if (qp2.o(pl4Var.h, str4)) {
                    return nm6Var;
                }
                pl4Var.h = str4;
                yk4 yk4Var = pl4Var.b;
                yk4Var.getClass();
                ll4 ll4Var = (ll4) yk4Var.a.remove(str4);
                xy5 xy5Var2 = pl4Var.e;
                if (ll4Var == null) {
                    xy5Var2.j(null, new ml4(510, null));
                    return nm6Var;
                }
                String str5 = "PDF document";
                if (ll4Var instanceof jl4) {
                    strG0 = ((jl4) ll4Var).c;
                    if (!j06.o0(strG0)) {
                        str5 = strG0;
                    }
                } else {
                    if (!(ll4Var instanceof kl4)) {
                        bv1.p();
                        return null;
                    }
                    String str6 = ((kl4) ll4Var).a.a;
                    strG0 = j06.G0(j06.E0('/', str6, str6), '?');
                    if (!j06.o0(strG0)) {
                        str5 = strG0;
                    }
                }
                xy5Var2.j(null, new ml4(1021, str5));
                boolean z2 = ll4Var instanceof kl4;
                kl4 kl4Var = z2 ? (kl4) ll4Var : null;
                pl4Var.j = kl4Var != null ? kl4Var.a.a : null;
                kl4 kl4Var2 = z2 ? (kl4) ll4Var : null;
                if (kl4Var2 != null && kl4Var2.a.e) {
                    z = true;
                }
                pl4Var.k = z;
                qp2.U(b91.D(pl4Var), null, null, new y(pl4Var, ll4Var, null, (byte) 24), 3);
                return nm6Var;
            case 13:
                gk1 gk1Var = (gk1) this.l;
                et2.M(obj);
                return fr2.E(gk1Var);
            case 14:
                et2.M(obj);
                s21 s21VarB0 = ((d31) this.l).w().b0(hq3.m);
                s21VarB0.getClass();
                w21 w21Var = (w21) s21VarB0;
                du0 du0VarI = qp2.i();
                qp2.T(kb2.k, w21Var, g31.n, new oa5(du0VarI, (o82) obj2, (g11) null, (byte) 0));
                while (!du0VarI.R()) {
                    try {
                        return ka8.c(w21Var, new sc((byte) 13, g11Var, du0VarI));
                    } catch (InterruptedException unused) {
                    }
                }
                Object objK = du0VarI.K();
                if (objK instanceof yj2) {
                    lw.r("This job has not completed yet");
                    return g11Var;
                }
                if (objK instanceof ku0) {
                    throw ((ku0) objK).a;
                }
                return t60.V(objK);
            case xb8.e /* 15 */:
                et2.M(obj);
                String str7 = (String) this.l;
                if (!j06.o0(str7)) {
                    bj5 bj5Var = (bj5) obj2;
                    String strJ0 = j06.J0(500, j06.K0(str7).toString());
                    if (!j06.o0(strJ0)) {
                        bj5Var.p = null;
                        xy5 xy5Var3 = bj5Var.h;
                        xy5Var3.getClass();
                        xy5Var3.j(null, strJ0);
                        xy5 xy5Var4 = bj5Var.k;
                        xy5Var4.getClass();
                        xy5Var4.j(null, strJ0);
                        bj5Var.j();
                    }
                }
                return nm6Var;
            case 16:
                et2.M(obj);
                sr5 sr5Var = (sr5) obj2;
                xy5 xy5Var5 = sr5Var.e;
                xy5 xy5Var6 = sr5Var.e;
                if (!((rt4) xy5Var5.getValue()).a || ((rt4) xy5Var6.getValue()).b) {
                    return Boolean.FALSE;
                }
                rt4 rt4VarA = rt4.a((rt4) xy5Var6.getValue(), true, 0, null, null, 13);
                xy5Var6.getClass();
                xy5Var6.j(null, rt4VarA);
                try {
                    a65Var2 = sr5Var.a();
                    break;
                } catch (Throwable th12) {
                    a65Var2 = new a65(th12);
                }
                Throwable thA = b65.a(a65Var2);
                if (thA == null) {
                    gh4 gh4Var = (gh4) a65Var2;
                    byte[] bArr = (byte[]) gh4Var.k;
                    String str8 = (String) gh4Var.l;
                    mf6 mf6VarB = o88.b(new lx(q06.S(bArr), (byte) 4));
                    int iA = mf6VarB.a();
                    if (100 > iA || iA >= 250001) {
                        lw.n("Filter rule count is invalid.");
                        return null;
                    }
                    if (!bm7.a(bArr, str8, sr5Var.d)) {
                        lw.n("Filter signature is invalid.");
                        return null;
                    }
                    File file5 = new File(sr5Var.a.getNoBackupFilesDir(), "privacy-filters");
                    file5.mkdirs();
                    am7.a(new File(file5, "current.txt"), bArr);
                    am7.a(new File(file5, "current.sig"), q06.T(str8));
                    lf6 lf6Var = sr5Var.b;
                    String strS = q06.S(bArr);
                    lf6Var.getClass();
                    lf6Var.a.set(o88.b(new lx(strS, (byte) 4)));
                    rt4 rt4VarA2 = rt4.a((rt4) xy5Var6.getValue(), false, mf6VarB.a(), new Long(System.currentTimeMillis()), null, 1);
                    xy5Var6.getClass();
                    xy5Var6.j(null, rt4VarA2);
                    bool = Boolean.TRUE;
                } else {
                    rt4 rt4Var = (rt4) xy5Var6.getValue();
                    String message = thA.getMessage();
                    rt4 rt4VarA3 = rt4.a(rt4Var, false, 0, null, message != null ? j06.J0(240, message) : "Filter update failed.", 13);
                    xy5Var6.getClass();
                    xy5Var6.j(null, rt4VarA3);
                    bool = Boolean.FALSE;
                }
                return bool;
            default:
                et2.M(obj);
                d31 d31Var4 = (d31) this.l;
                ra6 ra6Var = (ra6) obj2;
                qp2.U(d31Var4, null, null, new c86(ra6Var, str, b3), 3);
                return qp2.U(d31Var4, null, null, new c86(ra6Var, str, b2), 3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu(g11 g11Var, k82 k82Var) {
        super(2, g11Var);
        this.k = (byte) 5;
        this.m = k82Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tu(byte b, g11 g11Var, Object obj) {
        super(2, g11Var);
        this.k = b;
        this.m = obj;
    }
}
