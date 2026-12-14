package com.aibrowser.runtime;

import java.io.ByteArrayInputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lr1 {
    public final o51 a;
    public final oc b;
    public final hs1 c;
    public final bv3 d;
    public final pu2 e;
    public final xy5 f;
    public final xy5 g;

    public lr1(o51 o51Var, oc ocVar, hs1 hs1Var) {
        o51Var.getClass();
        ocVar.getClass();
        hs1Var.getClass();
        this.a = o51Var;
        this.b = ocVar;
        this.c = hs1Var;
        this.d = new bv3();
        this.e = qu2.a(new vm0((byte) 14));
        xy5 xy5VarM = rl3.m(xs.a);
        this.f = xy5VarM;
        this.g = xy5VarM;
    }

    public static void h(qr qrVar) {
        int i = qrVar.a;
        ts tsVar = qrVar.c;
        if (i != 1) {
            lw.n("Unsupported app-lock schema version.");
            return;
        }
        if (qrVar.f < 0) {
            lw.n("Failed password attempts cannot be negative.");
            return;
        }
        if (qrVar.g < 0) {
            lw.n("Cooldown time cannot be negative.");
            return;
        }
        int iOrdinal = qrVar.b.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                if (tsVar == null) {
                    lw.n("Master-password mode requires a credential.");
                    return;
                }
                if (tsVar.a != 1) {
                    lw.n("Unsupported credential schema version.");
                    return;
                }
                if (!qp2.o(tsVar.b, "PBKDF2WithHmacSHA256")) {
                    lw.n("Unsupported credential algorithm.");
                    return;
                }
                if (tsVar.c != 600000) {
                    lw.n("Unsupported credential iterations.");
                    return;
                }
                if (tsVar.g != 1) {
                    lw.n("Unsupported credential integrity version.");
                    return;
                }
                if (tsVar.f < 0) {
                    lw.n("Credential creation time cannot be negative.");
                    return;
                }
                byte[] bArrDecode = Base64.getDecoder().decode(tsVar.d);
                try {
                    byte[] bArrDecode2 = Base64.getDecoder().decode(tsVar.e);
                    try {
                        if (bArrDecode.length != 32) {
                            throw new IllegalArgumentException("Invalid credential salt length.");
                        }
                        if (bArrDecode2.length != 32) {
                            throw new IllegalArgumentException("Invalid credential verifier length.");
                        }
                        Arrays.fill(bArrDecode, 0, bArrDecode.length, (byte) 0);
                        Arrays.fill(bArrDecode2, 0, bArrDecode2.length, (byte) 0);
                        return;
                    } catch (Throwable th) {
                        bArrDecode.getClass();
                        Arrays.fill(bArrDecode, 0, bArrDecode.length, (byte) 0);
                        bArrDecode2.getClass();
                        Arrays.fill(bArrDecode2, 0, bArrDecode2.length, (byte) 0);
                        throw th;
                    }
                } catch (IllegalArgumentException e) {
                    bArrDecode.getClass();
                    Arrays.fill(bArrDecode, 0, bArrDecode.length, (byte) 0);
                    throw e;
                }
            }
            if (iOrdinal != 2) {
                bv1.p();
                return;
            }
        }
        if (tsVar == null) {
            return;
        }
        lw.n("Only master-password mode may retain a credential.");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(nj5 nj5Var, h11 h11Var) throws Throwable {
        fr1 fr1Var;
        Object a65Var;
        if (h11Var instanceof fr1) {
            fr1Var = (fr1) h11Var;
            int i = fr1Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                fr1Var.m = i - Integer.MIN_VALUE;
            } else {
                fr1Var = new fr1(this, h11Var);
            }
        } else {
            fr1Var = new fr1(this, h11Var);
        }
        Object obj = fr1Var.k;
        int i2 = fr1Var.m;
        nm6 nm6Var = nm6.a;
        try {
            if (i2 == 0) {
                et2.M(obj);
                hs1 hs1Var = this.c;
                nj5 nj5VarA = nj5.a(nj5Var, null, false, false, null, false, false, false, null, null, false, false, null, false, false, false, false, false, null, null, 983039);
                fr1Var.m = 1;
                Object objD = hs1Var.d(nj5VarA, fr1Var);
                e31 e31Var = e31.k;
                if (objD == e31Var) {
                    return e31Var;
                }
            } else {
                if (i2 != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
            }
            a65Var = nm6Var;
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        Throwable thA = b65.a(a65Var);
        if (thA instanceof CancellationException) {
            throw thA;
        }
        return nm6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(h11 h11Var) {
        gr1 gr1Var;
        if (h11Var instanceof gr1) {
            gr1Var = (gr1) h11Var;
            int i = gr1Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                gr1Var.m = i - Integer.MIN_VALUE;
            } else {
                gr1Var = new gr1(this, h11Var);
            }
        } else {
            gr1Var = new gr1(this, h11Var);
        }
        Object objT = gr1Var.k;
        int i2 = gr1Var.m;
        nm6 nm6Var = nm6.a;
        g11 g11Var = null;
        byte b = 1;
        int i3 = 2;
        Object obj = e31.k;
        if (i2 == 0) {
            et2.M(objT);
            mz4 mz4Var = this.c.e;
            hj0 hj0Var = new hj0(i3, g11Var, b);
            gr1Var.m = 1;
            objT = b91.t(mz4Var, hj0Var, gr1Var);
            if (objT != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                et2.M(objT);
                return nm6Var;
            }
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        et2.M(objT);
        nj5 nj5Var = ((kj5) objT).a;
        if (nj5Var.q) {
            gr1Var.m = 2;
            if (a(nj5Var, gr1Var) == obj) {
                return obj;
            }
        }
        return nm6Var;
    }

    public final qr c(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        oc ocVar = this.b;
        ocVar.getClass();
        List listB0 = j06.B0(str, new String[]{"."}, 2);
        if (listB0.size() == 2) {
            if (!listB0.isEmpty()) {
                Iterator it = listB0.iterator();
                while (it.hasNext()) {
                    if (((String) it.next()).length() > 0) {
                    }
                }
            }
            byte[] bArrDecode = android.util.Base64.decode((String) listB0.get(0), 2);
            byte[] bArrDecode2 = android.util.Base64.decode((String) listB0.get(1), 2);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, ocVar.b(), new GCMParameterSpec(128, bArrDecode));
            cipher.updateAAD(oc.b);
            byte[] bArrDoFinal = cipher.doFinal(bArrDecode2);
            bArrDoFinal.getClass();
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrDoFinal);
                try {
                    qr qrVar = (qr) xn8.a(this.e, qr.Companion.serializer(), byteArrayInputStream);
                    byteArrayInputStream.close();
                    h(qrVar);
                    Arrays.fill(bArrDoFinal, 0, bArrDoFinal.length, (byte) 0);
                    return qrVar;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        t60.r(byteArrayInputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Arrays.fill(bArrDoFinal, 0, bArrDoFinal.length, (byte) 0);
                throw th3;
            }
        }
        lw.n("Invalid encrypted app-lock payload.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0088  */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x0099  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:61:0x011f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object d(h11 h11Var) throws Throwable {
        hr1 hr1Var;
        Object a65Var;
        kj5 kj5Var;
        nj5 nj5Var;
        qr qrVar;
        qr qrVar2;
        if (h11Var instanceof hr1) {
            hr1Var = (hr1) h11Var;
            int i = hr1Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                hr1Var.o = i - Integer.MIN_VALUE;
            } else {
                hr1Var = new hr1(this, h11Var);
            }
        } else {
            hr1Var = new hr1(this, h11Var);
        }
        Object objA = hr1Var.m;
        int i2 = hr1Var.o;
        byte b = 2;
        nm6 nm6Var = nm6.a;
        xy5 xy5Var = this.f;
        g11 g11Var = null;
        Object obj = e31.k;
        if (i2 == 0) {
            et2.M(objA);
            hr1Var.o = 1;
            objA = this.a.a(hr1Var);
            if (objA != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            et2.M(objA);
        } else {
            if (i2 == 2) {
                et2.M(objA);
                kj5Var = (kj5) objA;
                if (kj5Var.b != fs4.k) {
                    xy5Var.j(null, new ws("LEGACY_SETTINGS_UNTRUSTED"));
                    return nm6Var;
                }
                nj5Var = kj5Var.a;
                if (nj5Var.q) {
                    xy5Var.j(null, new ys(new qr(null, null, false, null, 127)));
                    return nm6Var;
                }
                qrVar = new qr(bt.n, null, true, xu.n, 101);
                hr1Var.k = nj5Var;
                hr1Var.l = qrVar;
                hr1Var.o = 3;
                if (i(qrVar, hr1Var) != obj) {
                    qrVar2 = qrVar;
                }
                return obj;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    et2.M(objA);
                    return nm6Var;
                }
                if (i2 != 5) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(objA);
                return nm6Var;
            }
            qrVar2 = hr1Var.l;
            nj5Var = hr1Var.k;
            et2.M(objA);
        }
        xy5Var.j(null, new ys(qrVar2));
        hr1Var.k = null;
        hr1Var.l = null;
        hr1Var.o = 4;
        if (a(nj5Var, hr1Var) != obj) {
            return obj;
        }
        return nm6Var;
        String str = (String) objA;
        if (str != null) {
            try {
                a65Var = c(str);
            } catch (Throwable th) {
                a65Var = new a65(th);
            }
            Throwable thA = b65.a(a65Var);
            if (thA instanceof CancellationException) {
                throw thA;
            }
            if (thA != null) {
                xy5Var.j(null, new ws("APP_LOCK_DATA_CORRUPT"));
                return nm6Var;
            }
            et2.M(a65Var);
            qr qrVar3 = (qr) a65Var;
            xy5Var.j(null, new ys(qrVar3));
            if (qrVar3.b == bt.n) {
                hr1Var.k = null;
                hr1Var.l = null;
                hr1Var.o = 5;
                if (b(hr1Var) == obj) {
                }
            }
            return nm6Var;
        }
        mz4 mz4Var = this.c.e;
        hj0 hj0Var = new hj0(b, g11Var, b);
        hr1Var.o = 2;
        objA = b91.t(mz4Var, hj0Var, hr1Var);
        if (objA != obj) {
            kj5Var = (kj5) objA;
            if (kj5Var.b != fs4.k) {
                xy5Var.j(null, new ws("LEGACY_SETTINGS_UNTRUSTED"));
                return nm6Var;
            }
            nj5Var = kj5Var.a;
            if (nj5Var.q) {
                xy5Var.j(null, new ys(new qr(null, null, false, null, 127)));
                return nm6Var;
            }
            qrVar = new qr(bt.n, null, true, xu.n, 101);
            hr1Var.k = nj5Var;
            hr1Var.l = qrVar;
            hr1Var.o = 3;
            if (i(qrVar, hr1Var) != obj) {
                qrVar2 = qrVar;
                xy5Var.j(null, new ys(qrVar2));
                hr1Var.k = null;
                hr1Var.l = null;
                hr1Var.o = 4;
                if (a(nj5Var, hr1Var) != obj) {
                    return nm6Var;
                }
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(h11 h11Var) throws Throwable {
        ir1 ir1Var;
        yu3 yu3Var;
        Throwable th;
        yu3 yu3Var2;
        if (h11Var instanceof ir1) {
            ir1Var = (ir1) h11Var;
            int i = ir1Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ir1Var.n = i - Integer.MIN_VALUE;
            } else {
                ir1Var = new ir1(this, h11Var);
            }
        } else {
            ir1Var = new ir1(this, h11Var);
        }
        Object obj = ir1Var.l;
        int i2 = ir1Var.n;
        Object obj2 = e31.k;
        try {
            if (i2 == 0) {
                et2.M(obj);
                yu3Var = this.d;
                ir1Var.k = yu3Var;
                ir1Var.n = 1;
                if (yu3Var.a(ir1Var) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yu3Var2 = ir1Var.k;
                try {
                    et2.M(obj);
                    yu3Var2.b(null);
                    return nm6.a;
                } catch (Throwable th2) {
                    th = th2;
                    yu3Var2.b(null);
                    throw th;
                }
            }
            yu3 yu3Var3 = ir1Var.k;
            et2.M(obj);
            yu3Var = yu3Var3;
            ir1Var.k = yu3Var;
            ir1Var.n = 2;
            if (d(ir1Var) != obj2) {
                yu3Var2 = yu3Var;
                yu3Var2.b(null);
                return nm6.a;
            }
            return obj2;
        } catch (Throwable th3) {
            yu3 yu3Var4 = yu3Var;
            th = th3;
            yu3Var2 = yu3Var4;
            yu3Var2.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(qr qrVar, h11 h11Var) throws Throwable {
        jr1 jr1Var;
        yu3 yu3Var;
        yu3 yu3Var2;
        qr qrVar2;
        if (h11Var instanceof jr1) {
            jr1Var = (jr1) h11Var;
            int i = jr1Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                jr1Var.o = i - Integer.MIN_VALUE;
            } else {
                jr1Var = new jr1(this, h11Var);
            }
        } else {
            jr1Var = new jr1(this, h11Var);
        }
        Object obj = jr1Var.m;
        int i2 = jr1Var.o;
        Object obj2 = e31.k;
        try {
            if (i2 == 0) {
                et2.M(obj);
                jr1Var.k = qrVar;
                yu3Var = this.d;
                jr1Var.l = yu3Var;
                jr1Var.o = 1;
                if (yu3Var.a(jr1Var) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yu3Var2 = jr1Var.l;
                qrVar2 = jr1Var.k;
                try {
                    et2.M(obj);
                    this.f.j(null, new ys(qrVar2));
                    yu3Var2.b(null);
                    return nm6.a;
                } catch (Throwable th) {
                    th = th;
                    yu3Var2.b(null);
                    throw th;
                }
            }
            yu3 yu3Var3 = jr1Var.l;
            qr qrVar3 = jr1Var.k;
            et2.M(obj);
            yu3Var = yu3Var3;
            qrVar = qrVar3;
            jr1Var.k = qrVar;
            jr1Var.l = yu3Var;
            jr1Var.o = 2;
            if (i(qrVar, jr1Var) != obj2) {
                qrVar2 = qrVar;
                yu3Var2 = yu3Var;
                this.f.j(null, new ys(qrVar2));
                yu3Var2.b(null);
                return nm6.a;
            }
            return obj2;
        } catch (Throwable th2) {
            th = th2;
            yu3Var2 = yu3Var;
            yu3Var2.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b1 A[Catch: all -> 0x00e6, TRY_LEAVE, TryCatch #1 {all -> 0x00e6, blocks: (B:37:0x0097, B:43:0x00a7, B:46:0x00b1, B:55:0x00e9, B:56:0x00f6, B:57:0x00f7, B:58:0x00f8, B:59:0x00ff, B:42:0x00a1, B:34:0x0086, B:39:0x009b), top: B:68:0x0086, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e9 A[Catch: all -> 0x00e6, TRY_ENTER, TryCatch #1 {all -> 0x00e6, blocks: (B:37:0x0097, B:43:0x00a7, B:46:0x00b1, B:55:0x00e9, B:56:0x00f6, B:57:0x00f7, B:58:0x00f8, B:59:0x00ff, B:42:0x00a1, B:34:0x0086, B:39:0x009b), top: B:68:0x0086, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f7 A[Catch: all -> 0x00e6, TryCatch #1 {all -> 0x00e6, blocks: (B:37:0x0097, B:43:0x00a7, B:46:0x00b1, B:55:0x00e9, B:56:0x00f6, B:57:0x00f7, B:58:0x00f8, B:59:0x00ff, B:42:0x00a1, B:34:0x0086, B:39:0x009b), top: B:68:0x0086, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f8 A[Catch: all -> 0x00e6, TryCatch #1 {all -> 0x00e6, blocks: (B:37:0x0097, B:43:0x00a7, B:46:0x00b1, B:55:0x00e9, B:56:0x00f6, B:57:0x00f7, B:58:0x00f8, B:59:0x00ff, B:42:0x00a1, B:34:0x0086, B:39:0x009b), top: B:68:0x0086, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x009b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Object g(int i, long j, h11 h11Var) throws Throwable {
        kr1 kr1Var;
        yu3 yu3Var;
        Object objA;
        yu3 yu3Var2;
        int i2;
        long j2;
        String str;
        Object a65Var;
        Throwable thA;
        qr qrVarA;
        int i3 = i;
        long j3 = j;
        if (h11Var instanceof kr1) {
            kr1Var = (kr1) h11Var;
            int i4 = kr1Var.q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                kr1Var.q = i4 - Integer.MIN_VALUE;
            } else {
                kr1Var = new kr1(this, h11Var);
            }
        } else {
            kr1Var = new kr1(this, h11Var);
        }
        Object obj = kr1Var.o;
        int i5 = kr1Var.q;
        xy5 xy5Var = this.f;
        Object obj2 = e31.k;
        try {
            if (i5 == 0) {
                et2.M(obj);
                if (i3 < 0) {
                    lw.n("Failed password attempts cannot be negative.");
                    return null;
                }
                if (j3 < 0) {
                    lw.n("Cooldown time cannot be negative.");
                    return null;
                }
                yu3Var = this.d;
                kr1Var.m = yu3Var;
                kr1Var.k = i3;
                kr1Var.l = j3;
                kr1Var.q = 1;
                if (yu3Var.a(kr1Var) != obj2) {
                }
                return obj2;
            }
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    qrVarA = kr1Var.n;
                    yu3Var2 = kr1Var.m;
                    try {
                        et2.M(obj);
                        xy5Var.j(null, new ys(qrVarA));
                        yu3Var2.b(null);
                        return nm6.a;
                    } catch (Throwable th) {
                        th = th;
                        yu3Var2.b(null);
                        throw th;
                    }
                }
                j3 = kr1Var.l;
                i3 = kr1Var.k;
                yu3 yu3Var3 = kr1Var.m;
                try {
                    et2.M(obj);
                    objA = obj;
                    yu3Var = yu3Var3;
                    i2 = i3;
                    j2 = j3;
                    str = (String) objA;
                    if (str != null) {
                        throw new xt("APP_LOCK_DATA_MISSING");
                    }
                    try {
                        a65Var = c(str);
                    } catch (Throwable th2) {
                        a65Var = new a65(th2);
                    }
                    thA = b65.a(a65Var);
                    if (!(thA instanceof CancellationException)) {
                        throw thA;
                    }
                    if (thA == null) {
                        xy5Var.j(null, new ws("APP_LOCK_DATA_CORRUPT"));
                        throw new xt("APP_LOCK_DATA_CORRUPT");
                    }
                    et2.M(a65Var);
                    qrVarA = qr.a((qr) a65Var, null, false, null, i2, j2, 31);
                    kr1Var.m = yu3Var;
                    kr1Var.n = qrVarA;
                    kr1Var.k = i2;
                    kr1Var.l = j2;
                    kr1Var.q = 3;
                    if (i(qrVarA, kr1Var) != obj2) {
                        yu3Var2 = yu3Var;
                        xy5Var.j(null, new ys(qrVarA));
                        yu3Var2.b(null);
                        return nm6.a;
                    }
                    return obj2;
                } catch (Throwable th3) {
                    th = th3;
                    yu3Var2 = yu3Var3;
                    yu3Var2.b(null);
                    throw th;
                }
            }
            j3 = kr1Var.l;
            i3 = kr1Var.k;
            yu3 yu3Var4 = kr1Var.m;
            et2.M(obj);
            yu3Var = yu3Var4;
            o51 o51Var = this.a;
            kr1Var.m = yu3Var;
            kr1Var.k = i3;
            kr1Var.l = j3;
            kr1Var.q = 2;
            objA = o51Var.a(kr1Var);
            if (objA != obj2) {
                i2 = i3;
                j2 = j3;
                str = (String) objA;
                if (str != null) {
                    throw new xt("APP_LOCK_DATA_MISSING");
                }
                a65Var = c(str);
                thA = b65.a(a65Var);
                if (!(thA instanceof CancellationException)) {
                    throw thA;
                }
                if (thA == null) {
                    xy5Var.j(null, new ws("APP_LOCK_DATA_CORRUPT"));
                    throw new xt("APP_LOCK_DATA_CORRUPT");
                }
                et2.M(a65Var);
                qrVarA = qr.a((qr) a65Var, null, false, null, i2, j2, 31);
                kr1Var.m = yu3Var;
                kr1Var.n = qrVarA;
                kr1Var.k = i2;
                kr1Var.l = j2;
                kr1Var.q = 3;
                if (i(qrVarA, kr1Var) != obj2) {
                    yu3Var2 = yu3Var;
                    xy5Var.j(null, new ys(qrVarA));
                    yu3Var2.b(null);
                    return nm6.a;
                }
            }
            return obj2;
        } catch (Throwable th4) {
            th = th4;
            yu3Var2 = yu3Var;
            yu3Var2.b(null);
            throw th;
        }
    }

    public final Object i(qr qrVar, h11 h11Var) {
        h(qrVar);
        byte[] bArrT = q06.T(this.e.b(qr.Companion.serializer(), qrVar));
        try {
            String strA = this.b.a(bArrT);
            Arrays.fill(bArrT, 0, bArrT.length, (byte) 0);
            Object objB = this.a.b(strA, h11Var);
            return objB == e31.k ? objB : nm6.a;
        } catch (Throwable th) {
            Arrays.fill(bArrT, 0, bArrT.length, (byte) 0);
            throw th;
        }
    }
}
