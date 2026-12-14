package com.aibrowser.runtime;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import java.lang.reflect.Method;
import java.net.ProtocolException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.NoSuchElementException;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class vj8 implements e6, m11, l02, w60, bh7, a20, qf6, s01, n05, ue2 {
    public static vj8 l;
    public static volatile vj8 p;
    public final /* synthetic */ byte k;
    public static final vj8 m = new vj8((byte) 1);
    public static final vj8 n = new vj8((byte) 2);
    public static final Object o = new Object();
    public static final vj8 q = new vj8((byte) 4);
    public static final vj8 r = new vj8((byte) 5);
    public static final vj8 s = new vj8((byte) 6);
    public static final vj8 t = new vj8((byte) 7);
    public static final vj8 u = new vj8((byte) 8);
    public static final vj8 v = new vj8((byte) 9);
    public static final vj8 w = new vj8((byte) 10);
    public static final vj8 x = new vj8((byte) 11);
    public static final vj8 y = new vj8((byte) 12);
    public static final vj8 z = new vj8((byte) 13);
    public static final vj8 A = new vj8((byte) 14);

    public vj8() {
        this.k = (byte) 3;
        new ConcurrentHashMap();
    }

    public static en2 p(long j, int i) {
        long j2 = i;
        long j3 = j2 / 1000000000;
        if ((j2 ^ 1000000000) < 0 && j3 * 1000000000 != j2) {
            j3--;
        }
        long j4 = j + j3;
        if ((j ^ j4) < 0 && (j3 ^ j) >= 0) {
            return j > 0 ? en2.n : en2.m;
        }
        if (j4 < -31557014167219200L) {
            return en2.m;
        }
        if (j4 > 31556889864403199L) {
            return en2.n;
        }
        long j5 = j2 % 1000000000;
        return new en2(j4, (int) (j5 + ((((j5 ^ 1000000000) & ((-j5) | j5)) >> 63) & 1000000000)));
    }

    public static qw5 s(ak0 ak0Var) {
        while (ak0Var instanceof ck0) {
            ck0 ck0Var = (ck0) ak0Var;
            if (ck0Var.h() != 2) {
                break;
            }
            Collection collectionR = ck0Var.r();
            collectionR.getClass();
            ak0Var = (ck0) is0.a1(collectionR);
            if (ak0Var == null) {
                return null;
            }
        }
        return ak0Var.d();
    }

    public static synchronized void u() {
        if (l == null) {
            l = new vj8((byte) 0);
        }
    }

    @Override // com.aibrowser.runtime.bh7
    public ih7 a(Class cls) {
        if (!kg7.class.isAssignableFrom(cls)) {
            lw.n("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (ih7) kg7.l(cls.asSubclass(kg7.class)).i(3, null);
        } catch (Exception e) {
            zu3.l("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }

    @Override // com.aibrowser.runtime.bh7
    public boolean b(Class cls) {
        return kg7.class.isAssignableFrom(cls);
    }

    @Override // com.aibrowser.runtime.a20
    public Object b0(kd1 kd1Var) throws ProtocolException {
        switch (this.k) {
            case xb8.e /* 15 */:
                kd1Var.getClass();
                String strD = kd1Var.d();
                b20 b20Var = u5.a;
                TimeZone timeZone = TimeZone.getTimeZone("GMT");
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss'Z'");
                simpleDateFormat.setTimeZone(timeZone);
                try {
                    return Long.valueOf(simpleDateFormat.parse(strD).getTime());
                } catch (ParseException unused) {
                    throw new ProtocolException("Failed to parse GeneralizedTime ".concat(strD));
                }
            default:
                kd1Var.getClass();
                if (kd1Var.b() == -1 || kd1Var.f) {
                    throw new ProtocolException("constructed octet strings not supported for DER");
                }
                return kd1Var.b.j(kd1Var.b());
        }
    }

    @Override // com.aibrowser.runtime.s01
    public long c(long j, long j2) {
        float fMax = Math.max(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L);
        int i = fd5.a;
        return jFloatToRawIntBits;
    }

    @Override // com.aibrowser.runtime.m11
    public Object e(Object obj) {
        return (w45) obj;
    }

    @Override // com.aibrowser.runtime.e6
    public Collection f(uq3 uq3Var) {
        uq3Var.getClass();
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.e6
    public Collection g(uq3 uq3Var) {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.n05, com.aibrowser.runtime.mp6
    public s43 getType() {
        throw new IllegalStateException("This method should not be called");
    }

    @Override // com.aibrowser.runtime.l02
    public s43 h(rw4 rw4Var, String str, zr5 zr5Var, zr5 zr5Var2) {
        rw4Var.getClass();
        str.getClass();
        zr5Var.getClass();
        zr5Var2.getClass();
        throw new IllegalArgumentException("This method should not be used.");
    }

    @Override // com.aibrowser.runtime.e6
    public Collection i(uq3 uq3Var) {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.e6
    public Collection j(cv3 cv3Var, uq3 uq3Var) {
        uq3Var.getClass();
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.a20
    public void k(ld1 ld1Var, Object obj) {
        switch (this.k) {
            case xb8.e /* 15 */:
                long jLongValue = ((Number) obj).longValue();
                ld1Var.getClass();
                b20 b20Var = u5.a;
                TimeZone timeZone = TimeZone.getTimeZone("GMT");
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss'Z'");
                simpleDateFormat.setTimeZone(timeZone);
                String str = simpleDateFormat.format(Long.valueOf(jLongValue));
                str.getClass();
                ld1Var.m().A(str);
                break;
            default:
                xf0 xf0Var = (xf0) obj;
                ld1Var.getClass();
                xf0Var.getClass();
                ld1Var.m().a0(xf0Var);
                break;
        }
    }

    public boolean l(f91 f91Var, f91 f91Var2, boolean z2) {
        if ((f91Var instanceof uq3) && (f91Var2 instanceof uq3)) {
            return qp2.o(((uq3) f91Var).m(), ((uq3) f91Var2).m());
        }
        if ((f91Var instanceof tj6) && (f91Var2 instanceof tj6)) {
            return m((tj6) f91Var, (tj6) f91Var2, z2, n.u);
        }
        if (!(f91Var instanceof ak0) || !(f91Var2 instanceof ak0)) {
            return ((f91Var instanceof ie4) && (f91Var2 instanceof ie4)) ? qp2.o(((je4) ((ie4) f91Var)).o, ((je4) ((ie4) f91Var2)).o) : qp2.o(f91Var, f91Var2);
        }
        ak0 ak0Var = (ak0) f91Var;
        ak0 ak0Var2 = (ak0) f91Var2;
        if (!ak0Var.equals(ak0Var2)) {
            if (qp2.o(ak0Var.getName(), ak0Var2.getName()) && ((!(ak0Var instanceof km3) || !(ak0Var2 instanceof km3) || ((km3) ak0Var).C() == ((km3) ak0Var2).C()) && ((!qp2.o(ak0Var.q(), ak0Var2.q()) || (z2 && qp2.o(s(ak0Var), s(ak0Var2)))) && !rf1.m(ak0Var) && !rf1.m(ak0Var2)))) {
                f91 f91VarQ = ak0Var.q();
                f91 f91VarQ2 = ak0Var2.q();
                if (((f91VarQ instanceof ck0) || (f91VarQ2 instanceof ck0)) ? false : l(f91VarQ, f91VarQ2, z2)) {
                    y74 y74Var = new y74(new xk(ak0Var, ak0Var2, z2));
                    if (y74Var.m(ak0Var, ak0Var2, null, true).b() != 1 || y74Var.m(ak0Var2, ak0Var, null, true).b() != 1) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public boolean m(tj6 tj6Var, tj6 tj6Var2, boolean z2, o82 o82Var) {
        if (tj6Var.equals(tj6Var2)) {
            return true;
        }
        if (qp2.o(tj6Var.q(), tj6Var2.q())) {
            return false;
        }
        f91 f91VarQ = tj6Var.q();
        f91 f91VarQ2 = tj6Var2.q();
        return (((f91VarQ instanceof ck0) || (f91VarQ2 instanceof ck0)) ? ((Boolean) o82Var.invoke(f91VarQ, f91VarQ2)).booleanValue() : l(f91VarQ, f91VarQ2, z2)) && tj6Var.getIndex() == tj6Var2.getIndex();
    }

    public void n(br1 br1Var) {
        br1Var.a(mn8.class, o78.a);
        br1Var.a(pr8.class, li8.a);
        br1Var.a(on8.class, q78.a);
        br1Var.a(xn8.class, w78.a);
        br1Var.a(vn8.class, t78.a);
        br1Var.a(wn8.class, y78.a);
        br1Var.a(fl8.class, x38.a);
        br1Var.a(dl8.class, u38.a);
        br1Var.a(mm8.class, j68.a);
        br1Var.a(br8.class, tg8.a);
        br1Var.a(bl8.class, r38.a);
        br1Var.a(zk8.class, o38.a);
        br1Var.a(ep8.class, yb8.a);
        br1Var.a(ms8.class, n58.a);
        br1Var.a(hm8.class, w58.a);
        br1Var.a(xl8.class, k58.a);
        br1Var.a(fp8.class, bc8.a);
        br1Var.a(wq8.class, kg8.a);
        br1Var.a(zq8.class, ng8.a);
        br1Var.a(vq8.class, hg8.a);
        br1Var.a(bo8.class, m88.a);
        br1Var.a(ls8.class, r18.a);
        br1Var.a(co8.class, p88.a);
        br1Var.a(np8.class, wc8.a);
        br1Var.a(qp8.class, fd8.a);
        br1Var.a(pp8.class, cd8.a);
        br1Var.a(op8.class, zc8.a);
        br1Var.a(cq8.class, ge8.a);
        br1Var.a(dq8.class, je8.a);
        br1Var.a(fq8.class, pe8.a);
        br1Var.a(eq8.class, me8.a);
        br1Var.a(ao8.class, j88.a);
        br1Var.a(gq8.class, re8.a);
        br1Var.a(hq8.class, xe8.a);
        br1Var.a(iq8.class, af8.a);
        br1Var.a(jq8.class, df8.a);
        br1Var.a(nq8.class, mf8.a);
        br1Var.a(mq8.class, pf8.a);
        br1Var.a(bq8.class, ud8.a);
        br1Var.a(sm8.class, x68.a);
        br1Var.a(zp8.class, ae8.a);
        br1Var.a(vp8.class, xd8.a);
        br1Var.a(aq8.class, de8.a);
        br1Var.a(ar8.class, qg8.a);
        br1Var.a(wr8.class, aj8.a);
        br1Var.a(wj8.class, g28.a);
        br1Var.a(qj8.class, a28.a);
        br1Var.a(oj8.class, x18.a);
        br1Var.a(tj8.class, d28.a);
        br1Var.a(ak8.class, m28.a);
        br1Var.a(yj8.class, j28.a);
        br1Var.a(ck8.class, p28.a);
        br1Var.a(lk8.class, s28.a);
        br1Var.a(nk8.class, v28.a);
        br1Var.a(pk8.class, a38.a);
        br1Var.a(rk8.class, d38.a);
        br1Var.a(ew7.class, f18.a);
        br1Var.a(kw7.class, l18.a);
        br1Var.a(hw7.class, i18.a);
        br1Var.a(qm8.class, s68.a);
        br1Var.a(hl8.class, a48.a);
        br1Var.a(lr7.class, qw7.a);
        br1Var.a(ir7.class, ww7.a);
        br1Var.a(vl8.class, e58.a);
        br1Var.a(rr7.class, zw7.a);
        br1Var.a(or7.class, cx7.a);
        br1Var.a(bt7.class, jy7.a);
        br1Var.a(ys7.class, my7.a);
        br1Var.a(xr7.class, fx7.a);
        br1Var.a(ur7.class, ix7.a);
        br1Var.a(xt7.class, bz7.a);
        br1Var.a(qt7.class, ez7.a);
        br1Var.a(ju7.class, nz7.a);
        br1Var.a(gu7.class, qz7.a);
        br1Var.a(bw7.class, z08.a);
        br1Var.a(wv7.class, c18.a);
        br1Var.a(pu7.class, tz7.a);
        br1Var.a(mu7.class, yz7.a);
        br1Var.a(vu7.class, b08.a);
        br1Var.a(su7.class, e08.a);
        br1Var.a(gs8.class, ch8.a);
        br1Var.a(zr8.class, d48.a);
        br1Var.a(ds8.class, i88.a);
        br1Var.a(cs8.class, h88.a);
        br1Var.a(as8.class, q58.a);
        br1Var.a(fs8.class, zg8.a);
        br1Var.a(es8.class, wg8.a);
        br1Var.a(hs8.class, fh8.a);
        br1Var.a(bs8.class, m68.a);
        br1Var.a(ks8.class, ej8.a);
        br1Var.a(js8.class, hj8.a);
        br1Var.a(is8.class, cj8.a);
        br1Var.a(dr8.class, kh8.a);
        br1Var.a(om8.class, p68.a);
        br1Var.a(um8.class, a78.a);
        br1Var.a(mj8.class, u18.a);
        br1Var.a(im8.class, a68.a);
        br1Var.a(rm8.class, u68.a);
        br1Var.a(wl8.class, h58.a);
        br1Var.a(ll8.class, j48.a);
        br1Var.a(ml8.class, m48.a);
        br1Var.a(jl8.class, g48.a);
        br1Var.a(nl8.class, p48.a);
        br1Var.a(zn8.class, e88.a);
        br1Var.a(yn8.class, b88.a);
        br1Var.a(fr7.class, nw7.a);
        br1Var.a(tr8.class, ti8.a);
        br1Var.a(vr8.class, xi8.a);
        br1Var.a(ur8.class, vi8.a);
        br1Var.a(jj8.class, o18.a);
        br1Var.a(xk8.class, l38.a);
        br1Var.a(vk8.class, j38.a);
        br1Var.a(tk8.class, g38.a);
        br1Var.a(bp8.class, mb8.a);
        br1Var.a(dp8.class, sb8.a);
        br1Var.a(cp8.class, pb8.a);
        br1Var.a(vs7.class, dy7.a);
        br1Var.a(ss7.class, gy7.a);
        br1Var.a(gp8.class, ec8.a);
        br1Var.a(jp8.class, lc8.a);
        br1Var.a(hp8.class, fc8.a);
        br1Var.a(ip8.class, ic8.a);
        br1Var.a(ht7.class, py7.a);
        br1Var.a(et7.class, sy7.a);
        br1Var.a(jr8.class, yh8.a);
        br1Var.a(ir8.class, wh8.a);
        br1Var.a(sf.class, oi8.a);
        br1Var.a(rr8.class, qi8.a);
        br1Var.a(rp8.class, id8.a);
        br1Var.a(up8.class, rd8.a);
        br1Var.a(sp8.class, ld8.a);
        br1Var.a(tp8.class, od8.a);
        br1Var.a(km8.class, g68.a);
        br1Var.a(du7.class, hz7.a);
        br1Var.a(au7.class, kz7.a);
        br1Var.a(jm8.class, d68.a);
        br1Var.a(zl8.class, t58.a);
        br1Var.a(kp8.class, nc8.a);
        br1Var.a(mp8.class, tc8.a);
        br1Var.a(lp8.class, qc8.a);
        br1Var.a(nt7.class, vy7.a);
        br1Var.a(kt7.class, yy7.a);
        br1Var.a(qo8.class, ia8.a);
        br1Var.a(ro8.class, la8.a);
        br1Var.a(so8.class, oa8.a);
        br1Var.a(js7.class, rx7.a);
        br1Var.a(gs7.class, ux7.a);
        br1Var.a(no8.class, z98.a);
        br1Var.a(oo8.class, ca8.a);
        br1Var.a(po8.class, fa8.a);
        br1Var.a(ds7.class, lx7.a);
        br1Var.a(as7.class, ox7.a);
        br1Var.a(to8.class, ra8.a);
        br1Var.a(uo8.class, ua8.a);
        br1Var.a(wo8.class, xa8.a);
        br1Var.a(xo8.class, ab8.a);
        br1Var.a(ps7.class, xx7.a);
        br1Var.a(ms7.class, ay7.a);
        br1Var.a(gr8.class, nh8.a);
        br1Var.a(fr8.class, ph8.a);
        br1Var.a(wm8.class, d78.a);
        br1Var.a(an8.class, j78.a);
        br1Var.a(ym8.class, g78.a);
        br1Var.a(cn8.class, l78.a);
        br1Var.a(oq8.class, sf8.a);
        br1Var.a(pq8.class, vf8.a);
        br1Var.a(hv7.class, n08.a);
        br1Var.a(ev7.class, q08.a);
        br1Var.a(kr8.class, bi8.a);
        br1Var.a(kq8.class, gf8.a);
        br1Var.a(lq8.class, jf8.a);
        br1Var.a(bv7.class, h08.a);
        br1Var.a(yu7.class, k08.a);
        br1Var.a(hr8.class, rh8.a);
        br1Var.a(mo8.class, y88.a);
        br1Var.a(lo8.class, w98.a);
        br1Var.a(io8.class, n98.a);
        br1Var.a(ho8.class, k98.a);
        br1Var.a(jo8.class, q98.a);
        br1Var.a(ko8.class, t98.a);
        br1Var.a(go8.class, h98.a);
        br1Var.a(do8.class, v88.a);
        br1Var.a(fo8.class, e98.a);
        br1Var.a(eo8.class, b98.a);
        br1Var.a(zo8.class, gb8.a);
        br1Var.a(sl8.class, y48.a);
        br1Var.a(yo8.class, db8.a);
        br1Var.a(ap8.class, jb8.a);
        br1Var.a(ql8.class, v48.a);
        br1Var.a(tl8.class, b58.a);
        br1Var.a(cr8.class, ih8.a);
        br1Var.a(rq8.class, yf8.a);
        br1Var.a(nr8.class, ii8.a);
        br1Var.a(tq8.class, eg8.a);
        br1Var.a(sq8.class, bg8.a);
        br1Var.a(lr8.class, di8.a);
        br1Var.a(nv7.class, t08.a);
        br1Var.a(kv7.class, w08.a);
        br1Var.a(mr8.class, fi8.a);
        br1Var.a(pl8.class, s48.a);
    }

    public String o(Method method, int i) {
        return "parameter #" + (i + 1);
    }

    public Object q(Object obj, Method method, Object[] objArr) {
        throw new AssertionError();
    }

    public boolean r(Method method) {
        return false;
    }

    public void t(Context context, un8 un8Var) {
        try {
            context.unbindService(un8Var);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }

    public boolean v(Context context, String str, Intent intent, un8 un8Var, Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((ky6.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (executor == null) {
            executor = null;
        }
        return executor != null ? context.bindService(intent, 4225, executor, un8Var) : context.bindService(intent, un8Var, 4225);
    }

    @Override // com.aibrowser.runtime.w60
    public long x(jk5 jk5Var, int i) {
        String str = jk5Var.f.a.a.l;
        return fo2.d(i48.b(i, str), i48.a(i, str));
    }

    public /* synthetic */ vj8(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.ue2
    public void d(ft6 ft6Var) {
    }
}
