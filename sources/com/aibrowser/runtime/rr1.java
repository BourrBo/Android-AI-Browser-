package com.aibrowser.runtime;

import android.content.Context;
import android.net.Uri;
import java.security.SecureRandom;
import java.time.Clock;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rr1 {
    public static final m35 i = new m35("[a-z0-9_]{1,64}");
    public final Context a;
    public final ln3 b;
    public final hs1 c;
    public final g71 d;
    public final Clock e;
    public final bv3 f;
    public final SecureRandom g;
    public final pu2 h;

    public rr1(Context context, ln3 ln3Var, hs1 hs1Var, g71 g71Var, Clock clock) {
        hs1Var.getClass();
        g71Var.getClass();
        clock.getClass();
        this.a = context;
        this.b = ln3Var;
        this.c = hs1Var;
        this.d = g71Var;
        this.e = clock;
        this.f = new bv3();
        this.g = new SecureRandom();
        this.h = qu2.a(new vm0((byte) 15));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Uri uri, char[] cArr, h11 h11Var) throws Throwable {
        nr1 nr1Var;
        Uri uri2;
        yu3 yu3Var;
        Throwable th;
        yu3 yu3Var2;
        if (h11Var instanceof nr1) {
            nr1Var = (nr1) h11Var;
            int i2 = nr1Var.p;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nr1Var.p = i2 - Integer.MIN_VALUE;
            } else {
                nr1Var = new nr1(this, h11Var);
            }
        } else {
            nr1Var = new nr1(this, h11Var);
        }
        Object obj = nr1Var.n;
        int i3 = nr1Var.p;
        e31 e31Var = e31.k;
        try {
            if (i3 == 0) {
                et2.M(obj);
                nr1Var.k = uri;
                nr1Var.l = cArr;
                bv3 bv3Var = this.f;
                nr1Var.m = bv3Var;
                nr1Var.p = 1;
                if (bv3Var.a(nr1Var) != e31Var) {
                    uri2 = uri;
                    yu3Var = bv3Var;
                }
                return e31Var;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yu3Var2 = nr1Var.m;
                try {
                    et2.M(obj);
                    nm6 nm6Var = nm6.a;
                    yu3Var2.b(null);
                    return nm6Var;
                } catch (Throwable th2) {
                    th = th2;
                    yu3Var2.b(null);
                    throw th;
                }
            }
            yu3Var = nr1Var.m;
            cArr = nr1Var.l;
            uri2 = nr1Var.k;
            et2.M(obj);
            int length = cArr.length;
            if (12 > length || length >= 257) {
                throw new IllegalArgumentException("Use a passphrase between 12 and 256 characters.");
            }
            za1 za1Var = ui1.a;
            qa1 qa1Var = qa1.m;
            or1 or1Var = new or1(uri2, null, this, cArr);
            nr1Var.k = null;
            nr1Var.l = null;
            nr1Var.m = yu3Var;
            nr1Var.p = 2;
            if (qp2.o0(qa1Var, or1Var, nr1Var) != e31Var) {
                yu3Var2 = yu3Var;
                nm6 nm6Var2 = nm6.a;
                yu3Var2.b(null);
                return nm6Var2;
            }
            return e31Var;
        } catch (Throwable th3) {
            yu3 yu3Var3 = yu3Var;
            th = th3;
            yu3Var2 = yu3Var3;
            yu3Var2.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Uri uri, char[] cArr, h11 h11Var) throws Throwable {
        pr1 pr1Var;
        Uri uri2;
        yu3 yu3Var;
        Throwable th;
        yu3 yu3Var2;
        if (h11Var instanceof pr1) {
            pr1Var = (pr1) h11Var;
            int i2 = pr1Var.p;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pr1Var.p = i2 - Integer.MIN_VALUE;
            } else {
                pr1Var = new pr1(this, h11Var);
            }
        } else {
            pr1Var = new pr1(this, h11Var);
        }
        Object obj = pr1Var.n;
        int i3 = pr1Var.p;
        e31 e31Var = e31.k;
        try {
            if (i3 == 0) {
                et2.M(obj);
                pr1Var.k = uri;
                pr1Var.l = cArr;
                bv3 bv3Var = this.f;
                pr1Var.m = bv3Var;
                pr1Var.p = 1;
                if (bv3Var.a(pr1Var) != e31Var) {
                    uri2 = uri;
                    yu3Var = bv3Var;
                }
                return e31Var;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yu3Var2 = pr1Var.m;
                try {
                    et2.M(obj);
                    nm6 nm6Var = nm6.a;
                    yu3Var2.b(null);
                    return nm6Var;
                } catch (Throwable th2) {
                    th = th2;
                    yu3Var2.b(null);
                    throw th;
                }
            }
            yu3Var = pr1Var.m;
            cArr = pr1Var.l;
            uri2 = pr1Var.k;
            et2.M(obj);
            int length = cArr.length;
            if (12 > length || length >= 257) {
                throw new IllegalArgumentException("Use a passphrase between 12 and 256 characters.");
            }
            za1 za1Var = ui1.a;
            qa1 qa1Var = qa1.m;
            qr1 qr1Var = new qr1(uri2, null, this, cArr);
            pr1Var.k = null;
            pr1Var.l = null;
            pr1Var.m = yu3Var;
            pr1Var.p = 2;
            if (qp2.o0(qa1Var, qr1Var, pr1Var) != e31Var) {
                yu3Var2 = yu3Var;
                nm6 nm6Var2 = nm6.a;
                yu3Var2.b(null);
                return nm6Var2;
            }
            return e31Var;
        } catch (Throwable th3) {
            yu3 yu3Var3 = yu3Var;
            th = th3;
            yu3Var2 = yu3Var3;
            yu3Var2.b(null);
            throw th;
        }
    }
}
