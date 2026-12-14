package com.aibrowser.runtime;

import android.graphics.drawable.Drawable;
import android.webkit.WebView;
import java.io.IOException;
import java.math.BigInteger;
import java.net.ProtocolException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TimeZone;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class sr8 implements m11, vu6, t41, rn4, cg6, a20, ow, s01, ir0, og0, t21 {
    public static sr8 l;
    public static final sr8 m = new sr8((byte) 1);
    public static final sr8 n = new sr8((byte) 2);
    public static final sr8 o = new sr8((byte) 3);
    public static final sr8 p = new sr8((byte) 4);
    public static final String[] q = new String[0];
    public static final sr8 r = new sr8((byte) 6);
    public static final sr8 s = new sr8((byte) 7);
    public static final sr8 t = new sr8((byte) 8);
    public static final sr8 u = new sr8((byte) 11);
    public static final sr8 v = new sr8((byte) 12);
    public static final sr8 w = new sr8((byte) 13);
    public static final /* synthetic */ sr8 x = new sr8((byte) 14);
    public final /* synthetic */ byte k;

    public /* synthetic */ sr8(byte b) {
        this.k = b;
    }

    public static void d(StringBuilder sb, ey2 ey2Var) throws IOException {
        List listG = ey2Var.g();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG) {
            if (((rz2) obj).h() == qz2.l) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        is0.K0(arrayList, sb, null, "context(", ") ", hb3.x, 50);
    }

    public static void f(StringBuilder sb, String str) {
        sb.append(nr8.b(cv3.e(str)));
    }

    public static void g(StringBuilder sb, ey2 ey2Var) {
        List listR = ((r25) ey2Var).r();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listR) {
            rz2 rz2Var = (rz2) obj;
            if (rz2Var.h() == qz2.k || rz2Var.h() == qz2.m) {
                arrayList.add(obj);
            }
        }
        rz2 rz2Var2 = (rz2) is0.G0(0, arrayList);
        if (rz2Var2 != null) {
            sb.append(u(rz2Var2.getType(), false));
            sb.append(".");
        }
        rz2 rz2Var3 = (rz2) is0.G0(1, arrayList);
        if (rz2Var3 != null) {
            sb.append("(");
            sb.append(u(rz2Var3.getType(), false));
            sb.append(".");
            sb.append(")");
        }
    }

    public static zj6 h(tj6 tj6Var, qs2 qs2Var, d14 d14Var, s43 s43Var) {
        qs2Var.getClass();
        if (!qs2Var.c) {
            qs2Var = qs2.a(qs2Var, ss2.k, false, null, null, 61);
        }
        int iOrdinal = qs2Var.b.ordinal();
        yp6 yp6Var = yp6.m;
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2) {
                return new jy5(s43Var, yp6Var);
            }
            bv1.p();
            return null;
        }
        if (!tj6Var.D().l) {
            return new jy5(tf1.e(tj6Var).o(), yp6Var);
        }
        List listG = s43Var.o0().g();
        listG.getClass();
        return !listG.isEmpty() ? new jy5(s43Var, yp6.o) : lk6.k(tj6Var, qs2Var);
    }

    public static String[] m(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add("<init>(" + str + ")V");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static LinkedHashSet o(String str, String... strArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str2 : strArr) {
            linkedHashSet.add(str + '.' + str2);
        }
        return linkedHashSet;
    }

    public static LinkedHashSet p(String str, String... strArr) {
        return o("java/lang/".concat(str), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static LinkedHashSet q(String str, String... strArr) {
        return o("java/util/".concat(str), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static op0 r(String str) {
        op0 op0Var = new op0(str);
        op0.d.put(str, op0Var);
        return op0Var;
    }

    public static String s(zy2 zy2Var) throws IOException {
        StringBuilder sb = new StringBuilder();
        d(sb, zy2Var);
        sb.append("fun ");
        g(sb, zy2Var);
        f(sb, zy2Var.getName());
        is0.K0(yn8.a(zy2Var), sb, ", ", "(", ")", hb3.y, 48);
        sb.append(": ");
        sb.append(u(zy2Var.k(), false));
        return sb.toString();
    }

    public static void t(StringBuilder sb, gy2 gy2Var, d62 d62Var, List list, boolean z, boolean z2) throws IOException {
        StringBuilder sb2;
        boolean z3;
        if (gy2Var.getTypeParameters().size() >= list.size() || hw2.m(gy2Var).getDeclaringClass() == null) {
            sb2 = sb;
            z3 = z2;
            sb2.append(nr8.a(d62Var));
        } else {
            Class<?> declaringClass = hw2.m(gy2Var).getDeclaringClass();
            declaringClass.getClass();
            sb2 = sb;
            z3 = z2;
            t(sb2, f35.a.b(declaringClass), d62Var.e(), is0.A0(gy2Var.getTypeParameters().size(), list), false, z3);
            sb2.append(".");
            sb2.append(nr8.b(d62Var.g()));
        }
        w(sb2, is0.e1(list, gy2Var.getTypeParameters().size()), z, z3);
    }

    public static String u(a03 a03Var, boolean z) throws IOException {
        d62 d62Var;
        a03Var.getClass();
        v0 v0Var = (v0) a03Var;
        if (v0Var.F()) {
            v0 v0VarO = v0Var.O();
            v0VarO.getClass();
            return u(v0VarO, true);
        }
        v0 v0VarO2 = v0Var.O();
        v0 v0VarT = v0Var.T();
        if (v0VarO2 != null && v0VarT != null) {
            String strV = v(v0VarO2);
            String strV2 = v(v0VarT);
            if (qp2.o(strV, q06.a0(strV2, "?", ""))) {
                return q06.a0(strV2, "?", "!");
            }
            if (q06.U(strV2, "?", false)) {
                if ((strV + '?').equals(strV2)) {
                    return strV + '!';
                }
            }
            if (("(" + strV + ")?").equals(strV2)) {
                return ps4.l("(", strV, ")!");
            }
            String strB = jn7.b(strV, strV2, new k35(strV, (byte) 0), new k35(strV, (byte) 1), hb3.B);
            if (strB != null) {
                return strB;
            }
            return "(" + strV + ".." + strV2 + ')';
        }
        StringBuilder sb = new StringBuilder();
        a03 a03VarA = v0Var.a();
        if (a03VarA != null) {
            sb.append(a03VarA);
            sb.append(" /* = ");
        }
        vy2 vy2VarJ = a03Var.J();
        if (vy2VarJ instanceof c03) {
            f(sb, ((c03) vy2VarJ).m);
            if (a03Var.z()) {
                sb.append("?");
            } else if (v0Var.w()) {
                sb.append(" & Any");
            }
        } else if (vy2VarJ instanceof gy2) {
            gy2 gy2Var = (gy2) vy2VarJ;
            if (v0Var.A()) {
                d62Var = dy5.b;
            } else {
                gy2 gy2VarF = v0Var.f();
                if (gy2VarF == null) {
                    gy2VarF = gy2Var;
                }
                String strQ = gy2VarF.q();
                d62Var = strQ != null ? new d62(strQ) : null;
            }
            if (d62Var == null) {
                d62Var = new d62(((oy2) gy2Var).l.getName());
            }
            if (d62Var.h(ey5.j) && qp2.o(xj8.e(d62Var), k92.d) && !a03Var.I().contains(f03.c)) {
                if (v0Var.z()) {
                    sb.append("(");
                }
                if (v0Var.K()) {
                    sb.append("suspend ");
                }
                is0.K0(is0.B0(1, v0Var.I()), sb, null, "(", ") -> ", null, 114);
                sb.append(is0.N0(v0Var.I()));
                if (v0Var.z()) {
                    sb.append(")?");
                }
            } else {
                t(sb, gy2Var, d62Var, a03Var.I(), a03Var.z(), z);
            }
        } else if (vy2VarJ instanceof b03) {
            d62 d62Var2 = ((b03) vy2VarJ).k.a;
            d62Var2.getClass();
            is0.K0(d62.f(d62Var2), sb, ".", null, null, hb3.A, 60);
            sb = sb;
            w(sb, a03Var.I(), a03Var.z(), z);
        } else {
            sb.append("???");
        }
        if (v0Var.a() != null) {
            sb.append(" */");
        }
        return sb.toString();
    }

    public static /* synthetic */ String v(a03 a03Var) {
        return u(a03Var, false);
    }

    public static void w(StringBuilder sb, List list, boolean z, boolean z2) throws IOException {
        StringBuilder sb2;
        if (list.isEmpty()) {
            sb2 = sb;
        } else {
            sb2 = sb;
            is0.K0(list, sb2, null, "<", ">", new j35(z2), 50);
        }
        if (z) {
            sb2.append("?");
        }
    }

    @Override // com.aibrowser.runtime.ir0
    public en2 I() {
        en2 en2Var = en2.m;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis / 1000;
        if ((jCurrentTimeMillis ^ 1000) < 0 && j * 1000 != jCurrentTimeMillis) {
            j--;
        }
        long j2 = jCurrentTimeMillis % 1000;
        int i = (int) ((j2 + (1000 & (((j2 ^ 1000) & ((-j2) | j2)) >> 63))) * 1000000);
        if (j < -31557014167219200L) {
            return en2.m;
        }
        return j > 31556889864403199L ? en2.n : vj8.p(j, i);
    }

    public void a(Drawable drawable, z92 z92Var, int i) {
        z92Var.X(257732500);
        int i2 = (z92Var.h(drawable) ? 4 : 2) | i;
        if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
            lq3 lq3VarH = qt5.h(iq3.k, c11.e);
            boolean zH = z92Var.h(drawable);
            Object objK = z92Var.K();
            if (zH || objK == dx0.a) {
                objK = new cl5(drawable, (byte) 4);
                z92Var.g0(objK);
            }
            g70.a(qp2.G(lq3VarH, (k82) objK), z92Var, 0);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ow3((byte) 17, i, this, drawable);
        }
    }

    @Override // com.aibrowser.runtime.cg6
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // com.aibrowser.runtime.a20
    public Object b0(kd1 kd1Var) throws ProtocolException {
        switch (this.k) {
            case xb8.e /* 15 */:
                kd1Var.getClass();
                if (kd1Var.b() != 0) {
                    oz4 oz4Var = kd1Var.b;
                    long jB = kd1Var.b();
                    oz4Var.J(jB);
                    return new BigInteger(oz4Var.l.L(jB));
                }
                throw new ProtocolException("unexpected length: " + kd1Var.b() + " at " + kd1Var);
            default:
                kd1Var.getClass();
                String strD = kd1Var.d();
                b20 b20Var = u5.a;
                TimeZone timeZone = TimeZone.getTimeZone("GMT");
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyMMddHHmmss'Z'");
                simpleDateFormat.setTimeZone(timeZone);
                simpleDateFormat.set2DigitYearStart(new Date(-631152000000L));
                try {
                    return Long.valueOf(simpleDateFormat.parse(strD).getTime());
                } catch (ParseException unused) {
                    throw new ProtocolException("Failed to parse UTCTime ".concat(strD));
                }
        }
    }

    @Override // com.aibrowser.runtime.s01
    public long c(long j, long j2) {
        float fA = nd8.a(j, j2);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fA)) << 32) | (((long) Float.floatToRawIntBits(fA)) & 4294967295L);
        int i = fd5.a;
        return jFloatToRawIntBits;
    }

    @Override // com.aibrowser.runtime.ow
    public void c0(wc1 wc1Var, int i, int[] iArr, p53 p53Var, int[] iArr2) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        int length = iArr.length;
        int i5 = i - i3;
        int i6 = 0;
        while (i2 < length) {
            int i7 = iArr[i2];
            iArr2[i6] = i5;
            i5 += i7;
            i2++;
            i6++;
        }
    }

    @Override // com.aibrowser.runtime.vu6
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // com.aibrowser.runtime.m11
    public Object e(Object obj) {
        ((v55) obj).close();
        return nm6.a;
    }

    @Override // com.aibrowser.runtime.vu6
    public ProfileStoreBoundaryInterface getProfileStore() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // com.aibrowser.runtime.vu6
    public StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // com.aibrowser.runtime.vu6
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    public void i(br1 br1Var) {
        br1Var.a(l88.class, mv7.a);
        br1Var.a(we8.class, f28.a);
        br1Var.a(o88.class, pv7.a);
        br1Var.a(a98.class, tv7.a);
        br1Var.a(u88.class, rv7.a);
        br1Var.a(x88.class, vv7.a);
        br1Var.a(s58.class, rs7.a);
        br1Var.a(p58.class, os7.a);
        br1Var.a(i78.class, ru7.a);
        br1Var.a(ce8.class, h18.a);
        br1Var.a(m58.class, ls7.a);
        br1Var.a(j58.class, is7.a);
        br1Var.a(ba8.class, ex7.a);
        br1Var.a(eh8.class, zt7.a);
        br1Var.a(z68.class, iu7.a);
        br1Var.a(r68.class, wt7.a);
        br1Var.a(ea8.class, hx7.a);
        br1Var.a(td8.class, y08.a);
        br1Var.a(wd8.class, b18.a);
        br1Var.a(qd8.class, v08.a);
        br1Var.a(m98.class, mw7.a);
        br1Var.a(bh8.class, nq7.a);
        br1Var.a(p98.class, pw7.a);
        br1Var.a(cb8.class, fy7.a);
        br1Var.a(lb8.class, oy7.a);
        br1Var.a(ib8.class, ly7.a);
        br1Var.a(fb8.class, iy7.a);
        br1Var.a(ki6.class, pz7.a);
        br1Var.a(pc8.class, sz7.a);
        br1Var.a(vc8.class, a08.a);
        br1Var.a(sc8.class, xz7.a);
        br1Var.a(j98.class, jw7.a);
        br1Var.a(yc8.class, d08.a);
        br1Var.a(bd8.class, g08.a);
        br1Var.a(ed8.class, j08.a);
        br1Var.a(hd8.class, m08.a);
        br1Var.a(nd8.class, p08.a);
        br1Var.a(kd8.class, s08.a);
        br1Var.a(kc8.class, dz7.a);
        br1Var.a(a88.class, gv7.a);
        br1Var.a(gc8.class, jz7.a);
        br1Var.a(dc8.class, gz7.a);
        br1Var.a(hc8.class, mz7.a);
        br1Var.a(zd8.class, e18.a);
        br1Var.a(of8.class, z28.a);
        br1Var.a(c48.class, cr7.a);
        br1Var.a(w38.class, xq7.a);
        br1Var.a(t38.class, vq7.a);
        br1Var.a(z38.class, ar7.a);
        br1Var.a(i48.class, hr7.a);
        br1Var.a(f48.class, er7.a);
        br1Var.a(l48.class, kr7.a);
        br1Var.a(o48.class, nr7.a);
        br1Var.a(r48.class, qr7.a);
        br1Var.a(u48.class, tr7.a);
        br1Var.a(x48.class, wr7.a);
        br1Var.a(hn7.class, cq7.a);
        br1Var.a(mn7.class, hq7.a);
        br1Var.a(kn7.class, eq7.a);
        br1Var.a(v78.class, av7.a);
        br1Var.a(v58.class, us7.a);
        br1Var.a(vk7.class, qn7.a);
        br1Var.a(tk7.class, sn7.a);
        br1Var.a(l68.class, mt7.a);
        br1Var.a(al7.class, un7.a);
        br1Var.a(yk7.class, xn7.a);
        br1Var.a(ol7.class, ko7.a);
        br1Var.a(ll7.class, mo7.a);
        br1Var.a(fl7.class, zn7.a);
        br1Var.a(cl7.class, bo7.a);
        br1Var.a(hm7.class, ap7.a);
        br1Var.a(fm7.class, dp7.a);
        br1Var.a(rm7.class, kp7.a);
        br1Var.a(om7.class, np7.a);
        br1Var.a(fn7.class, xp7.a);
        br1Var.a(dn7.class, aq7.a);
        br1Var.a(xm7.class, pp7.a);
        br1Var.a(um7.class, rp7.a);
        br1Var.a(bn7.class, tp7.a);
        br1Var.a(zm7.class, vp7.a);
        br1Var.a(mg8.class, q18.a);
        br1Var.a(rf8.class, xs7.a);
        br1Var.a(dg8.class, gw7.a);
        br1Var.a(ag8.class, dw7.a);
        br1Var.a(uf8.class, cu7.a);
        br1Var.a(jg8.class, n18.a);
        br1Var.a(gg8.class, k18.a);
        br1Var.a(pg8.class, t18.a);
        br1Var.a(xf8.class, uu7.a);
        br1Var.a(yg8.class, f38.a);
        br1Var.a(vg8.class, i38.a);
        br1Var.a(sg8.class, c38.a);
        br1Var.a(fe8.class, w18.a);
        br1Var.a(s78.class, xu7.a);
        br1Var.a(d88.class, jv7.a);
        br1Var.a(q38.class, pq7.a);
        br1Var.a(c78.class, lu7.a);
        br1Var.a(x78.class, dv7.a);
        br1Var.a(o68.class, pt7.a);
        br1Var.a(c68.class, dt7.a);
        br1Var.a(f68.class, gt7.a);
        br1Var.a(z58.class, at7.a);
        br1Var.a(i68.class, jt7.a);
        br1Var.a(g98.class, aw7.a);
        br1Var.a(d98.class, yv7.a);
        br1Var.a(qk7.class, on7.a);
        br1Var.a(ff8.class, o28.a);
        br1Var.a(lf8.class, u28.a);
        br1Var.a(if8.class, r28.a);
        br1Var.a(n38.class, kq7.a);
        br1Var.a(g58.class, fs7.a);
        br1Var.a(d58.class, cs7.a);
        br1Var.a(a58.class, zr7.a);
        br1Var.a(s98.class, vw7.a);
        br1Var.a(y98.class, bx7.a);
        br1Var.a(v98.class, yw7.a);
        br1Var.a(jl7.class, go7.a);
        br1Var.a(hl7.class, io7.a);
        br1Var.a(ha8.class, kx7.a);
        br1Var.a(qa8.class, tx7.a);
        br1Var.a(ka8.class, nx7.a);
        br1Var.a(na8.class, qx7.a);
        br1Var.a(zl7.class, po7.a);
        br1Var.a(wl7.class, so7.a);
        br1Var.a(le8.class, c28.a);
        br1Var.a(ie8.class, z18.a);
        br1Var.a(ze8.class, i28.a);
        br1Var.a(cf8.class, l28.a);
        br1Var.a(ob8.class, ry7.a);
        br1Var.a(ac8.class, az7.a);
        br1Var.a(rb8.class, uy7.a);
        br1Var.a(xb8.class, xy7.a);
        br1Var.a(mm7.class, gp7.a);
        br1Var.a(jm7.class, ip7.a);
        br1Var.a(f78.class, ou7.a);
        br1Var.a(t68.class, fu7.a);
        br1Var.a(ta8.class, wx7.a);
        br1Var.a(za8.class, cy7.a);
        br1Var.a(wa8.class, zx7.a);
        br1Var.a(dm7.class, vo7.a);
        br1Var.a(bm7.class, yo7.a);
    }

    @Override // com.aibrowser.runtime.vu6
    public String[] j() {
        return q;
    }

    @Override // com.aibrowser.runtime.a20
    public void k(ld1 ld1Var, Object obj) {
        switch (this.k) {
            case xb8.e /* 15 */:
                BigInteger bigInteger = (BigInteger) obj;
                ld1Var.getClass();
                bigInteger.getClass();
                vd0 vd0VarM = ld1Var.m();
                byte[] byteArray = bigInteger.toByteArray();
                byteArray.getClass();
                vd0VarM.write(byteArray);
                break;
            default:
                long jLongValue = ((Number) obj).longValue();
                ld1Var.getClass();
                b20 b20Var = u5.a;
                TimeZone timeZone = TimeZone.getTimeZone("GMT");
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyMMddHHmmss'Z'");
                simpleDateFormat.setTimeZone(timeZone);
                simpleDateFormat.set2DigitYearStart(new Date(-631152000000L));
                String str = simpleDateFormat.format(Long.valueOf(jLongValue));
                str.getClass();
                ld1Var.m().A(str);
                break;
        }
    }

    @Override // com.aibrowser.runtime.t41
    public Iterable l(Object obj) {
        yz2[] yz2VarArr = cw2.r;
        return ((ck0) obj).s0().r();
    }

    public synchronized op0 n(String str) {
        op0 op0Var;
        String strConcat;
        try {
            str.getClass();
            LinkedHashMap linkedHashMap = op0.d;
            op0Var = (op0) linkedHashMap.get(str);
            if (op0Var == null) {
                if (q06.c0(str, "TLS_", false)) {
                    strConcat = "SSL_".concat(str.substring(4));
                } else {
                    strConcat = q06.c0(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str;
                }
                op0Var = (op0) linkedHashMap.get(strConcat);
                if (op0Var == null) {
                    op0Var = new op0(str);
                }
                linkedHashMap.put(str, op0Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return op0Var;
    }

    public String toString() {
        switch (this.k) {
            case 17:
                return "AbsoluteArrangement#Right";
            default:
                return super.toString();
        }
    }

    @Override // com.aibrowser.runtime.rn4
    public boolean x(uq3 uq3Var, ug1 ug1Var) {
        uq3Var.getClass();
        return true;
    }
}
