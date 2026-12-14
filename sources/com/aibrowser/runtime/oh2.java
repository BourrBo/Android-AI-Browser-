package com.aibrowser.runtime;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oh2 implements Closeable {
    public static final Logger n;
    public final oz4 k;
    public final nh2 l;
    public final tg2 m;

    static {
        Logger logger = Logger.getLogger(ch2.class.getName());
        logger.getClass();
        n = logger;
    }

    public oh2(oz4 oz4Var) {
        this.k = oz4Var;
        nh2 nh2Var = new nh2(oz4Var);
        this.l = nh2Var;
        this.m = new tg2(nh2Var);
    }

    /* JADX WARN: Code duplicated, block: B:185:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:193:0x02df  */
    /* JADX WARN: Code duplicated, block: B:196:0x02e6 A[Catch: all -> 0x02ec, TRY_LEAVE, TryCatch #5 {, blocks: (B:194:0x02e0, B:196:0x02e6), top: B:235:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:232:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x02e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0100  */
    /* JADX WARN: Code duplicated, block: B:68:0x0104  */
    /* JADX WARN: Code duplicated, block: B:75:0x012a  */
    /* JADX WARN: Code duplicated, block: B:95:0x015a  */
    public final boolean a(boolean z, h2 h2Var) throws Exception {
        lh2 lh2Var;
        sh2 sh2VarD;
        xf0 xf0VarJ;
        lh2 lh2Var2;
        try {
            this.k.J(9L);
            int iO = kz6.o(this.k);
            if (iO > 16384) {
                lw.u(ps4.h(iO, "FRAME_SIZE_ERROR: "));
                return false;
            }
            int iD = this.k.d() & 255;
            byte bD = this.k.d();
            int i = bD & 255;
            int iM = this.k.m();
            int i2 = Integer.MAX_VALUE & iM;
            if (iD != 8) {
                Logger logger = n;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(ch2.b(true, i2, iO, iD, i));
                }
            }
            if (z && iD != 4) {
                bv1.u("Expected a SETTINGS frame but was ", ch2.a(iD));
                return false;
            }
            ju1 ju1Var = null;
            byte b = 2;
            switch (iD) {
                case 0:
                    b(h2Var, iO, i, i2);
                    return true;
                case 1:
                    j(h2Var, iO, i, i2);
                    return true;
                case 2:
                    if (iO != 5) {
                        lw.u(ps4.i("TYPE_PRIORITY length: ", iO, " != 5"));
                        return false;
                    }
                    if (i2 == 0) {
                        lw.u("TYPE_PRIORITY streamId == 0");
                        return false;
                    }
                    oz4 oz4Var = this.k;
                    oz4Var.m();
                    oz4Var.d();
                    return true;
                case 3:
                    if (iO != 4) {
                        lw.u(ps4.i("TYPE_RST_STREAM length: ", iO, " != 4"));
                        return false;
                    }
                    if (i2 == 0) {
                        lw.u("TYPE_RST_STREAM streamId == 0");
                        return false;
                    }
                    int iM2 = this.k.m();
                    ju1.l.getClass();
                    for (ju1 ju1Var2 : ju1.values()) {
                        if (ju1Var2.k == iM2) {
                            ju1Var = ju1Var2;
                            if (ju1Var != null) {
                                lw.u(ps4.h(iM2, "TYPE_RST_STREAM unexpected error code: "));
                                return false;
                            }
                            lh2Var = (lh2) h2Var.l;
                            if (i2 == 0 && (iM & 1) == 0) {
                                o56.b(lh2Var.s, lh2Var.m + '[' + i2 + "] onReset", new dh2(lh2Var, i2, ju1Var, b));
                                return true;
                            }
                            sh2VarD = lh2Var.d(i2);
                            if (sh2VarD != null) {
                                synchronized (sh2VarD) {
                                    if (sh2VarD.g() == null) {
                                        sh2VarD.v = ju1Var;
                                        sh2VarD.notifyAll();
                                    }
                                    break;
                                }
                                return true;
                            }
                            return true;
                        }
                    }
                    if (ju1Var != null) {
                        lw.u(ps4.h(iM2, "TYPE_RST_STREAM unexpected error code: "));
                        return false;
                    }
                    lh2Var = (lh2) h2Var.l;
                    if (i2 == 0) {
                    }
                    sh2VarD = lh2Var.d(i2);
                    if (sh2VarD != null) {
                        synchronized (sh2VarD) {
                            if (sh2VarD.g() == null) {
                                sh2VarD.v = ju1Var;
                                sh2VarD.notifyAll();
                                break;
                            }
                            return true;
                        }
                    }
                    return true;
                case 4:
                    oz4 oz4Var2 = this.k;
                    if (i2 != 0) {
                        lw.u("TYPE_SETTINGS streamId != 0");
                        return false;
                    }
                    if ((bD & 1) != 0) {
                        if (iO != 0) {
                            lw.u("FRAME_SIZE_ERROR ack frame should be empty!");
                            return false;
                        }
                        return true;
                    }
                    if (iO % 6 != 0) {
                        lw.u(ps4.h(iO, "TYPE_SETTINGS length % 6 != 0: "));
                        return false;
                    }
                    lo5 lo5Var = new lo5();
                    wn2 wn2VarJ = et2.J(et2.R(0, iO), 6);
                    int i3 = wn2VarJ.k;
                    int i4 = wn2VarJ.l;
                    int i5 = wn2VarJ.m;
                    if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                        while (true) {
                            short sX = oz4Var2.x();
                            byte[] bArr = kz6.a;
                            int i6 = sX & 65535;
                            int iM3 = oz4Var2.m();
                            if (i6 != 2) {
                                if (i6 != 4) {
                                    if (i6 == 5 && (iM3 < 16384 || iM3 > 16777215)) {
                                        lw.u(ps4.h(iM3, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
                                        return false;
                                    }
                                } else if (iM3 < 0) {
                                    lw.u("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                    return false;
                                }
                            } else if (iM3 != 0 && iM3 != 1) {
                                lw.u("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                return false;
                            }
                            lo5Var.b(i6, iM3);
                            if (i3 != i4) {
                                i3 += i5;
                            }
                        }
                    }
                    lh2 lh2Var3 = (lh2) h2Var.l;
                    o56.b(lh2Var3.r, ps4.n(new StringBuilder(), lh2Var3.m, " applyAndAckSettings"), new f8(h2Var, lo5Var, (byte) 28));
                    return true;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    m(h2Var, iO, i, i2);
                    return true;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (iO != 8) {
                        lw.u(ps4.h(iO, "TYPE_PING length != 8: "));
                        return false;
                    }
                    if (i2 != 0) {
                        lw.u("TYPE_PING streamId != 0");
                        return false;
                    }
                    final int iM4 = this.k.m();
                    final int iM5 = this.k.m();
                    i = (bD & 1) != 0 ? 1 : 0;
                    lh2 lh2Var4 = (lh2) h2Var.l;
                    if (i == 0) {
                        o56 o56Var = lh2Var4.r;
                        String strN = ps4.n(new StringBuilder(), ((lh2) h2Var.l).m, " ping");
                        final lh2 lh2Var5 = (lh2) h2Var.l;
                        o56.b(o56Var, strN, new z72() { // from class: com.aibrowser.runtime.kh2
                            @Override // com.aibrowser.runtime.z72
                            public final Object a() {
                                lh2 lh2Var6 = lh2Var5;
                                try {
                                    lh2Var6.H.t(iM4, iM5, true);
                                } catch (IOException e) {
                                    ju1 ju1Var3 = ju1.PROTOCOL_ERROR;
                                    lh2Var6.a(ju1Var3, ju1Var3, e);
                                }
                                return nm6.a;
                            }
                        });
                        return true;
                    }
                    synchronized (lh2Var4) {
                        try {
                            if (iM4 == 1) {
                                lh2Var4.w++;
                            } else if (iM4 == 2) {
                                lh2Var4.y++;
                            } else if (iM4 == 3) {
                                lh2Var4.notifyAll();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return true;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (iO < 8) {
                        lw.u(ps4.h(iO, "TYPE_GOAWAY length < 8: "));
                        return false;
                    }
                    if (i2 != 0) {
                        lw.u("TYPE_GOAWAY streamId != 0");
                        return false;
                    }
                    int iM6 = this.k.m();
                    int iM7 = this.k.m();
                    int i7 = iO - 8;
                    ju1.l.getClass();
                    for (ju1 ju1Var3 : ju1.values()) {
                        if (ju1Var3.k == iM7) {
                            ju1Var = ju1Var3;
                            if (ju1Var != null) {
                                lw.u(ps4.h(iM7, "TYPE_GOAWAY unexpected error code: "));
                                return false;
                            }
                            xf0VarJ = xf0.n;
                            if (i7 > 0) {
                                xf0VarJ = this.k.j(i7);
                            }
                            xf0VarJ.getClass();
                            xf0VarJ.d();
                            lh2Var2 = (lh2) h2Var.l;
                            synchronized (lh2Var2) {
                                Object[] array = lh2Var2.l.values().toArray(new sh2[0]);
                                lh2Var2.p = true;
                            }
                            for (sh2 sh2Var : (sh2[]) array) {
                                if (sh2Var.k <= iM6 && sh2Var.h()) {
                                    ju1 ju1Var4 = ju1.REFUSED_STREAM;
                                    synchronized (sh2Var) {
                                        if (sh2Var.g() == null) {
                                            sh2Var.v = ju1Var4;
                                            sh2Var.notifyAll();
                                        }
                                        break;
                                    }
                                    ((lh2) h2Var.l).d(sh2Var.k);
                                }
                            }
                            return true;
                        }
                    }
                    if (ju1Var != null) {
                        lw.u(ps4.h(iM7, "TYPE_GOAWAY unexpected error code: "));
                        return false;
                    }
                    xf0VarJ = xf0.n;
                    if (i7 > 0) {
                        xf0VarJ = this.k.j(i7);
                    }
                    xf0VarJ.getClass();
                    xf0VarJ.d();
                    lh2Var2 = (lh2) h2Var.l;
                    synchronized (lh2Var2) {
                        Object[] array2 = lh2Var2.l.values().toArray(new sh2[0]);
                        lh2Var2.p = true;
                        while (i < r13) {
                            if (sh2Var.k <= iM6) {
                            }
                        }
                        return true;
                    }
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    try {
                        if (iO != 4) {
                            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + iO);
                        }
                        long jM = ((long) this.k.m()) & 2147483647L;
                        if (jM == 0) {
                            throw new IOException("windowSizeIncrement was 0");
                        }
                        Logger logger2 = n;
                        if (logger2.isLoggable(Level.FINE)) {
                            logger2.fine(ch2.c(true, i2, iO, jM));
                        }
                        lh2 lh2Var6 = (lh2) h2Var.l;
                        if (i2 == 0) {
                            synchronized (lh2Var6) {
                                lh2Var6.F += jM;
                                lh2Var6.notifyAll();
                            }
                            return true;
                        }
                        sh2 sh2VarB = lh2Var6.b(i2);
                        if (sh2VarB != null) {
                            synchronized (sh2VarB) {
                                sh2VarB.o += jM;
                                if (jM > 0) {
                                    sh2VarB.notifyAll();
                                }
                                break;
                            }
                            return true;
                        }
                        return true;
                    } catch (Exception e) {
                        n.fine(ch2.b(true, i2, iO, 8, i));
                        throw e;
                    }
                default:
                    this.k.L(iO);
                    return true;
            }
        } catch (EOFException unused) {
        }
    }

    public final void b(h2 h2Var, int i, int i2, int i3) throws IOException {
        int i4;
        boolean z;
        boolean z2;
        if (i3 == 0) {
            lw.u("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
            return;
        }
        boolean z3 = true;
        if ((i2 & 1) == 0) {
            z3 = false;
        }
        if ((i2 & 32) != 0) {
            lw.u("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
            return;
        }
        if ((i2 & 8) != 0) {
            byte bD = this.k.d();
            byte[] bArr = kz6.a;
            i4 = bD & 255;
        } else {
            i4 = 0;
        }
        int iA = tk8.a(i, i2, i4);
        oz4 oz4Var = this.k;
        lh2 lh2Var = (lh2) h2Var.l;
        if (i3 != 0 && (i3 & 1) == 0) {
            id0 id0Var = new id0();
            long j = iA;
            oz4Var.J(j);
            oz4Var.l(id0Var, j);
            o56.b(lh2Var.s, lh2Var.m + '[' + i3 + "] onData", new hh2(lh2Var, i3, id0Var, iA, z3));
        } else {
            sh2 sh2VarB = lh2Var.b(i3);
            if (sh2VarB == null) {
                ((lh2) h2Var.l).w(i3, ju1.PROTOCOL_ERROR);
                long j2 = iA;
                ((lh2) h2Var.l).m(j2);
                oz4Var.L(j2);
            } else {
                TimeZone timeZone = mz6.a;
                qh2 qh2Var = sh2VarB.r;
                long j3 = iA;
                qh2Var.getClass();
                long j4 = j3;
                while (true) {
                    sh2 sh2Var = qh2Var.p;
                    if (j4 <= 0) {
                        TimeZone timeZone2 = mz6.a;
                        sh2Var.l.m(j3);
                        qh2Var.p.l.A.getClass();
                        break;
                    }
                    synchronized (sh2Var) {
                        z = qh2Var.l;
                        z2 = qh2Var.n.l + j4 > qh2Var.k;
                    }
                    if (z2) {
                        oz4Var.L(j4);
                        qh2Var.p.f(ju1.FLOW_CONTROL_ERROR);
                        break;
                    }
                    if (z) {
                        oz4Var.L(j4);
                        break;
                    }
                    long jL = oz4Var.l(qh2Var.m, j4);
                    if (jL == -1) {
                        bv1.b();
                        return;
                    }
                    j4 -= jL;
                    sh2 sh2Var2 = qh2Var.p;
                    synchronized (sh2Var2) {
                        try {
                            if (qh2Var.o) {
                                qh2Var.m.a();
                            } else {
                                id0 id0Var2 = qh2Var.n;
                                boolean z4 = id0Var2.l == 0;
                                id0Var2.E(qh2Var.m);
                                if (z4) {
                                    sh2Var2.notifyAll();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (z3) {
                    sh2VarB.j(he2.l, true);
                }
            }
        }
        this.k.L(i4);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.k.close();
    }

    public final List d(int i, int i2, int i3, int i4) throws IOException {
        nh2 nh2Var = this.l;
        nh2Var.n = i;
        nh2Var.o = i2;
        nh2Var.l = i3;
        nh2Var.m = i4;
        tg2 tg2Var = this.m;
        oz4 oz4Var = tg2Var.d;
        while (!oz4Var.a()) {
            byte bD = oz4Var.d();
            byte[] bArr = kz6.a;
            int i5 = bD & 255;
            if (i5 == 128) {
                lw.u("index == 0");
                return null;
            }
            if ((bD & 128) == 128) {
                int iF = tg2Var.f(i5, 127);
                int i6 = iF - 1;
                if (i6 >= 0) {
                    ce2[] ce2VarArr = vg2.a;
                    if (i6 <= ce2VarArr.length - 1) {
                        tg2Var.a(ce2VarArr[i6]);
                    }
                }
                int length = tg2Var.f + 1 + (i6 - vg2.a.length);
                if (length >= 0) {
                    ce2[] ce2VarArr2 = tg2Var.e;
                    if (length < ce2VarArr2.length) {
                        ce2 ce2Var = ce2VarArr2[length];
                        ce2Var.getClass();
                        tg2Var.a(ce2Var);
                    }
                }
                lw.u(ps4.h(iF, "Header index too large "));
                return null;
            }
            if (i5 == 64) {
                ce2[] ce2VarArr3 = vg2.a;
                xf0 xf0VarE = tg2Var.e();
                vg2.a(xf0VarE);
                tg2Var.d(new ce2(xf0VarE, tg2Var.e()));
            } else if ((bD & 64) == 64) {
                tg2Var.d(new ce2(tg2Var.c(tg2Var.f(i5, 63) - 1), tg2Var.e()));
            } else if ((bD & 32) == 32) {
                int iF2 = tg2Var.f(i5, 31);
                tg2Var.a = iF2;
                if (iF2 < 0 || iF2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + tg2Var.a);
                }
                int i7 = tg2Var.h;
                if (iF2 < i7) {
                    if (iF2 == 0) {
                        ce2[] ce2VarArr4 = tg2Var.e;
                        ix.E0(0, ce2VarArr4.length, null, ce2VarArr4);
                        tg2Var.f = tg2Var.e.length - 1;
                        tg2Var.g = 0;
                        tg2Var.h = 0;
                    } else {
                        tg2Var.b(i7 - iF2);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                ce2[] ce2VarArr5 = vg2.a;
                xf0 xf0VarE2 = tg2Var.e();
                vg2.a(xf0VarE2);
                tg2Var.a(new ce2(xf0VarE2, tg2Var.e()));
            } else {
                tg2Var.a(new ce2(tg2Var.c(tg2Var.f(i5, 15) - 1), tg2Var.e()));
            }
        }
        ArrayList arrayList = tg2Var.b;
        List listJ1 = is0.j1(arrayList);
        arrayList.clear();
        tg2Var.c = 0L;
        return listJ1;
    }

    public final void j(h2 h2Var, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            lw.u("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
            return;
        }
        boolean z = false;
        boolean z2 = (i2 & 1) != 0;
        if ((i2 & 8) != 0) {
            byte bD = this.k.d();
            byte[] bArr = kz6.a;
            i4 = bD & 255;
        } else {
            i4 = 0;
        }
        if ((i2 & 32) != 0) {
            oz4 oz4Var = this.k;
            oz4Var.m();
            oz4Var.d();
            byte[] bArr2 = kz6.a;
            i -= 5;
        }
        List listD = d(tk8.a(i, i2, i4), i4, i2, i3);
        lh2 lh2Var = (lh2) h2Var.l;
        if (i3 != 0 && (i3 & 1) == 0) {
            z = true;
        }
        if (z) {
            o56.b(lh2Var.s, lh2Var.m + '[' + i3 + "] onHeaders", new dh2(lh2Var, i3, listD, z2));
            return;
        }
        synchronized (lh2Var) {
            sh2 sh2VarB = lh2Var.b(i3);
            if (sh2VarB != null) {
                sh2VarB.j(mz6.j(listD), z2);
                return;
            }
            if (lh2Var.p) {
                return;
            }
            if (i3 <= lh2Var.n) {
                return;
            }
            if (i3 % 2 == lh2Var.o % 2) {
                return;
            }
            sh2 sh2Var = new sh2(i3, lh2Var, false, z2, mz6.j(listD));
            lh2Var.n = i3;
            lh2Var.l.put(Integer.valueOf(i3), sh2Var);
            o56.b(lh2Var.q.d(), lh2Var.m + '[' + i3 + "] onStream", new f8(lh2Var, sh2Var, (byte) 27));
        }
    }

    public final void m(h2 h2Var, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            lw.u("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
            return;
        }
        if ((i2 & 8) != 0) {
            byte bD = this.k.d();
            byte[] bArr = kz6.a;
            i4 = bD & 255;
        } else {
            i4 = 0;
        }
        int iM = this.k.m() & Integer.MAX_VALUE;
        List listD = d(tk8.a(i - 4, i2, i4), i4, i2, i3);
        lh2 lh2Var = (lh2) h2Var.l;
        synchronized (lh2Var) {
            if (lh2Var.J.contains(Integer.valueOf(iM))) {
                lh2Var.w(iM, ju1.PROTOCOL_ERROR);
                return;
            }
            lh2Var.J.add(Integer.valueOf(iM));
            o56.b(lh2Var.s, lh2Var.m + '[' + iM + "] onRequest", new dh2(lh2Var, iM, (Object) listD, (byte) 1));
        }
    }
}
