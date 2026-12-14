package com.aibrowser.runtime;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qe0 implements b70, vt1, l02, k14, d96, zr6, cg6, a20, tf0, q36, t41, og0 {
    public static final qe0 l = new qe0(1);
    public static final qe0 m = new qe0(2);
    public static final bv1 n = new bv1();
    public static final qe0 o = new qe0(4);
    public static final qe0 p = new qe0(5);
    public static final qe0 q = new qe0(6);
    public static final qe0 r = new qe0(8);
    public static final qe0 s = new qe0(9);
    public static final qe0 t = new qe0(11);
    public static final qe0 u = new qe0(12);
    public static final qe0 v = new qe0(13);
    public static final /* synthetic */ qe0 w = new qe0(14);
    public final /* synthetic */ byte k;

    public qe0(Point point, Point point2, float[] fArr, float[] fArr2) throws CloneNotSupportedException {
        this.k = (byte) 26;
        fArr.clone();
        fArr2.clone();
        int i = point.x;
        int i2 = point.y;
        int i3 = point2.x;
        int i4 = point2.y;
        HashSet hashSet = new HashSet(3);
        int iAbs = Math.abs(i3 - i);
        int iAbs2 = Math.abs(i4 - i2);
        int i5 = i < i3 ? 1 : -1;
        int i6 = i2 < i4 ? 1 : -1;
        int i7 = iAbs - iAbs2;
        while (true) {
            hashSet.add(new Point(i, i2));
            if (i == i3 && i2 == i4) {
                return;
            }
            int i8 = i7 * 2;
            if (i8 > (-iAbs2)) {
                i7 -= iAbs2;
                i += i5;
            }
            if (i8 < iAbs) {
                i7 += iAbs;
                i2 += i6;
            }
        }
    }

    public static final boolean e(hk6 hk6Var, d75 d75Var) {
        hk6Var.getClass();
        if (!hk6Var.G(d75Var)) {
            if (!(d75Var instanceof em0)) {
                return false;
            }
            dm0 dm0VarH0 = hk6Var.h0((em0) d75Var);
            dm0VarH0.getClass();
            ti6 ti6VarW = hk6Var.W(dm0VarH0);
            ti6VarW.getClass();
            w43 w43VarP0 = hk6Var.p0(ti6VarW);
            if (w43VarP0 == null || !hk6Var.G(hk6Var.L(w43VarP0))) {
                return false;
            }
        }
        return true;
    }

    public static final boolean f(hk6 hk6Var, xi6 xi6Var, d75 d75Var, d75 d75Var2, boolean z) {
        hk6Var.getClass();
        Collection<w43> collectionC = hk6Var.C(d75Var);
        if ((collectionC instanceof Collection) && collectionC.isEmpty()) {
            return false;
        }
        for (w43 w43Var : collectionC) {
            w43Var.getClass();
            if (qp2.o(hk6Var.s0(w43Var), hk6Var.u(d75Var2))) {
                return true;
            }
            if (z && s(l, xi6Var, d75Var2, w43Var)) {
                return true;
            }
        }
        return false;
    }

    public static List g(xi6 xi6Var, hk6 hk6Var, d75 d75Var, aj6 aj6Var) {
        g98 g98VarA;
        wi6 wi6Var = wi6.c;
        hk6Var.getClass();
        hk6Var.k0(d75Var, aj6Var);
        if (hk6Var.t(aj6Var) || !hk6Var.a0(d75Var)) {
            if (!hk6Var.w(aj6Var)) {
                qu5 qu5Var = new qu5();
                xi6Var.b();
                hk6 hk6Var2 = xi6Var.c;
                ArrayDeque arrayDeque = xi6Var.g;
                arrayDeque.getClass();
                ru5 ru5Var = xi6Var.h;
                ru5Var.getClass();
                arrayDeque.push(d75Var);
                while (!arrayDeque.isEmpty()) {
                    d75 d75Var2 = (d75) arrayDeque.pop();
                    d75Var2.getClass();
                    if (ru5Var.add(d75Var2)) {
                        d75 d75VarY0 = hk6Var.y0(d75Var2);
                        if (d75VarY0 == null) {
                            d75VarY0 = d75Var2;
                        }
                        if (hk6Var.S(hk6Var.u(d75VarY0), aj6Var)) {
                            qu5Var.add(d75VarY0);
                            g98VarA = wi6Var;
                        } else {
                            g98VarA = hk6Var.d(d75VarY0) == 0 ? wi6.b : hk6Var2.A(d75VarY0);
                        }
                        if (g98VarA.equals(wi6Var)) {
                            g98VarA = null;
                        }
                        if (g98VarA != null) {
                            Iterator it = hk6Var2.e0(hk6Var2.u(d75Var2)).iterator();
                            while (it.hasNext()) {
                                arrayDeque.add(g98VarA.c(xi6Var, (w43) it.next()));
                            }
                        }
                    }
                }
                xi6Var.a();
                return qu5Var;
            }
            if (hk6Var.S(hk6Var.u(d75Var), aj6Var)) {
                d75 d75VarY1 = hk6Var.y0(d75Var);
                if (d75VarY1 != null) {
                    d75Var = d75VarY1;
                }
                return qp2.V(d75Var);
            }
        }
        return lq1.k;
    }

    public static List i(xi6 xi6Var, hk6 hk6Var, d75 d75Var, aj6 aj6Var) {
        List listG = g(xi6Var, hk6Var, d75Var, aj6Var);
        if (listG.size() >= 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listG) {
                d75 d75Var2 = (d75) obj;
                d75Var2.getClass();
                si6 si6VarA0 = hk6Var.A0(d75Var2);
                int iX = hk6Var.X(si6VarA0);
                int i = 0;
                while (true) {
                    if (i >= iX) {
                        arrayList.add(obj);
                        break;
                    }
                    ti6 ti6VarY = hk6Var.y(si6VarA0, i);
                    ti6VarY.getClass();
                    w43 w43VarP0 = hk6Var.p0(ti6VarY);
                    if ((w43VarP0 != null ? hk6Var.D0(w43VarP0) : null) != null) {
                        break;
                    }
                    i++;
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return listG;
    }

    public static zx2 m(String str) {
        cx2 cx2Var;
        char cCharAt = str.charAt(0);
        cx2[] cx2VarArrValues = cx2.values();
        int length = cx2VarArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                cx2Var = null;
                break;
            }
            cx2Var = cx2VarArrValues[i];
            if (cx2Var.m.charAt(0) == cCharAt) {
                break;
            }
            i++;
        }
        if (cx2Var != null) {
            return new yx2(cx2Var);
        }
        if (cCharAt == 'V') {
            return new yx2(null);
        }
        if (cCharAt == '[') {
            return new wx2(m(str.substring(1)));
        }
        if (cCharAt == 'L') {
            j06.h0(str, ';');
        }
        return new xx2(str.substring(1, str.length() - 1));
    }

    public static boolean n(xi6 xi6Var, w43 w43Var, w43 w43Var2) {
        c48 c48Var = xi6Var.d;
        f48 f48Var = xi6Var.e;
        w43Var.getClass();
        w43Var2.getClass();
        hk6 hk6Var = xi6Var.c;
        if (w43Var == w43Var2) {
            return true;
        }
        if (q(hk6Var, w43Var) && q(hk6Var, w43Var2)) {
            w43 w43VarB = c48Var.b(f48Var.b(w43Var));
            w43 w43VarB2 = c48Var.b(f48Var.b(w43Var2));
            d75 d75VarF = hk6Var.F(w43VarB);
            if (!hk6Var.S(hk6Var.s0(w43VarB), hk6Var.s0(w43VarB2))) {
                return false;
            }
            if (hk6Var.d(d75VarF) == 0) {
                return hk6Var.x0(w43VarB) || hk6Var.x0(w43VarB2) || hk6Var.d0(d75VarF) == hk6Var.d0(hk6Var.F(w43VarB2));
            }
        }
        qe0 qe0Var = l;
        return s(qe0Var, xi6Var, w43Var, w43Var2) && s(qe0Var, xi6Var, w43Var2, w43Var);
    }

    public static qe0 o() {
        return new qe0((byte) 23);
    }

    public static vj6 p(hk6 hk6Var, w43 w43Var, d75 d75Var) {
        w43 w43VarP0;
        hk6Var.getClass();
        int iD = hk6Var.d(w43Var);
        int i = 0;
        while (true) {
            if (i >= iD) {
                return null;
            }
            ti6 ti6VarO0 = hk6Var.o0(w43Var, i);
            ti6VarO0.getClass();
            ti6 ti6Var = hk6Var.v(ti6VarO0) ? null : ti6VarO0;
            if (ti6Var != null && (w43VarP0 = hk6Var.p0(ti6Var)) != null) {
                boolean z = hk6Var.j(hk6Var.F(w43VarP0)) && hk6Var.j(hk6Var.F(d75Var));
                if (w43VarP0.equals(d75Var) || (z && qp2.o(hk6Var.s0(w43VarP0), hk6Var.s0(d75Var)))) {
                    aj6 aj6VarS0 = hk6Var.s0(w43Var);
                    aj6VarS0.getClass();
                    return hk6Var.T(aj6VarS0, i);
                }
                vj6 vj6VarP = p(hk6Var, w43VarP0, d75Var);
                if (vj6VarP != null) {
                    return vj6VarP;
                }
            }
            i++;
        }
    }

    public static boolean q(hk6 hk6Var, w43 w43Var) {
        hk6Var.getClass();
        w43Var.getClass();
        aj6 aj6VarS0 = hk6Var.s0(w43Var);
        aj6VarS0.getClass();
        if (!hk6Var.v0(aj6VarS0)) {
            return false;
        }
        hk6Var.m(w43Var);
        return (hk6Var.q0(w43Var) || hk6Var.C0(w43Var) || hk6Var.o(w43Var)) ? false : true;
    }

    public static boolean r(xi6 xi6Var, hk6 hk6Var, si6 si6Var, d75 d75Var) {
        boolean zS;
        hk6Var.getClass();
        si6Var.getClass();
        aj6 aj6VarU = hk6Var.u(d75Var);
        int iX = hk6Var.X(si6Var);
        aj6VarU.getClass();
        int iJ0 = hk6Var.j0(aj6VarU);
        if (iX == iJ0 && iX == hk6Var.d(d75Var)) {
            for (int i = 0; i < iJ0; i++) {
                ti6 ti6VarO0 = hk6Var.o0(d75Var, i);
                ti6VarO0.getClass();
                w43 w43VarP0 = hk6Var.p0(ti6VarO0);
                if (w43VarP0 != null) {
                    ti6 ti6VarY = hk6Var.y(si6Var, i);
                    ti6VarY.getClass();
                    hk6Var.w0(ti6VarY);
                    w43 w43VarP1 = hk6Var.p0(ti6VarY);
                    w43VarP1.getClass();
                    mk6 mk6VarD = hk6Var.D(hk6Var.T(aj6VarU, i));
                    mk6 mk6VarW0 = hk6Var.w0(ti6VarO0);
                    mk6 mk6Var = mk6.INV;
                    if (mk6VarD == mk6Var) {
                        mk6VarD = mk6VarW0;
                    } else if (mk6VarW0 != mk6Var && mk6VarD != mk6VarW0) {
                        mk6VarD = null;
                    }
                    if (mk6VarD == null) {
                        return xi6Var.a;
                    }
                    if (mk6VarD == mk6Var) {
                        t(hk6Var, w43VarP1, w43VarP0);
                        t(hk6Var, w43VarP0, w43VarP1);
                    }
                    int i2 = xi6Var.f;
                    if (i2 > 100) {
                        lw.i("Arguments depth is too high. Some related argument: ", w43VarP1);
                        return false;
                    }
                    xi6Var.f = i2 + 1;
                    int iOrdinal = mk6VarD.ordinal();
                    qe0 qe0Var = l;
                    if (iOrdinal == 0) {
                        zS = s(qe0Var, xi6Var, w43VarP0, w43VarP1);
                    } else if (iOrdinal == 1) {
                        zS = s(qe0Var, xi6Var, w43VarP1, w43VarP0);
                    } else {
                        if (iOrdinal != 2) {
                            bv1.p();
                            return false;
                        }
                        zS = n(xi6Var, w43VarP1, w43VarP0);
                    }
                    xi6Var.f--;
                    if (!zS) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean s(qe0 qe0Var, xi6 xi6Var, w43 w43Var, w43 w43Var2) {
        hk6 hk6Var = xi6Var.c;
        w43Var.getClass();
        w43Var2.getClass();
        if (w43Var == w43Var2) {
            return true;
        }
        o82 o82VarO = hk6Var.O();
        Boolean bool = o82VarO != null ? (Boolean) o82VarO.invoke(w43Var, w43Var2) : null;
        return bool != null ? bool.booleanValue() : l.j(xi6Var, hk6Var, w43Var, w43Var2);
    }

    public static void t(hk6 hk6Var, w43 w43Var, w43 w43Var2) {
        hk6Var.getClass();
        d75 d75VarU0 = hk6Var.u0(w43Var);
        if (d75VarU0 instanceof em0) {
            em0 em0Var = (em0) d75VarU0;
            if (hk6Var.t0(em0Var)) {
                return;
            }
            dm0 dm0VarH0 = hk6Var.h0(em0Var);
            dm0VarH0.getClass();
            ti6 ti6VarW = hk6Var.W(dm0VarH0);
            ti6VarW.getClass();
            if (hk6Var.v(ti6VarW) && hk6Var.Z(em0Var) == tl0.k) {
                hk6Var.s0(w43Var2);
            }
        }
    }

    public static InputStream u(String str) throws IOException {
        ClassLoader classLoader = qe0.class.getClassLoader();
        if (classLoader == null) {
            return ClassLoader.getSystemResourceAsStream(str);
        }
        URL resource = classLoader.getResource(str);
        if (resource == null) {
            return null;
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        uRLConnectionOpenConnection.setUseCaches(false);
        return uRLConnectionOpenConnection.getInputStream();
    }

    public static ta5 v(hr2 hr2Var) {
        hr2Var.getClass();
        return new ta5((e25) hr2Var);
    }

    public static String w(zx2 zx2Var) {
        zx2Var.getClass();
        if (zx2Var instanceof wx2) {
            return "[".concat(w(((wx2) zx2Var).i));
        }
        if (zx2Var instanceof yx2) {
            cx2 cx2Var = ((yx2) zx2Var).i;
            return cx2Var != null ? cx2Var.m : "V";
        }
        if (zx2Var instanceof xx2) {
            return l8.j(new StringBuilder(hy5.u), ((xx2) zx2Var).i, ';');
        }
        bv1.p();
        return null;
    }

    @Override // com.aibrowser.runtime.vt1
    public Boolean I() {
        return null;
    }

    @Override // com.aibrowser.runtime.tf0
    public byte[] a(byte[] bArr, int i, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // com.aibrowser.runtime.cg6
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // com.aibrowser.runtime.b70
    public Rect b(Activity activity) throws Exception {
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
            objInvoke.getClass();
            return new Rect((Rect) objInvoke);
        } catch (Exception e) {
            if (!(e instanceof NoSuchFieldException) && !(e instanceof NoSuchMethodException) && !(e instanceof IllegalAccessException) && !(e instanceof InvocationTargetException)) {
                throw e;
            }
            b70.a.getClass();
            Log.w(a70.b, e);
            return zs8.m.b(activity);
        }
    }

    @Override // com.aibrowser.runtime.a20
    public Object b0(kd1 kd1Var) throws ProtocolException {
        switch (this.k) {
            case xb8.e /* 15 */:
                kd1Var.getClass();
                oz4 oz4Var = kd1Var.b;
                if (kd1Var.b() == -1 || kd1Var.f) {
                    throw new ProtocolException("constructed bit strings not supported for DER");
                }
                if (kd1Var.b() < 1) {
                    throw new ProtocolException("malformed bit string");
                }
                return new t40(oz4Var.j(kd1Var.b()), oz4Var.d() & 255);
            default:
                kd1Var.getClass();
                return null;
        }
    }

    @Override // com.aibrowser.runtime.zr6
    public z72 c(k0 k0Var) {
        if (!k0Var.isAttachedToWindow()) {
            m15 m15Var = new m15();
            yr6 yr6Var = new yr6(k0Var, m15Var);
            k0Var.addOnAttachStateChangeListener(yr6Var);
            m15Var.k = new m73(k0Var, yr6Var, (byte) 26);
            return new p73(m15Var, (byte) 27);
        }
        od3 od3VarQ = qu2.q(k0Var);
        if (od3VarQ != null) {
            return eb8.a(k0Var, od3VarQ.m());
        }
        rl2.c("View tree for " + k0Var + " has no ViewTreeLifecycleOwner");
        bv1.t();
        return null;
    }

    @Override // com.aibrowser.runtime.k14
    public String d() {
        return "expected an Int value";
    }

    @Override // com.aibrowser.runtime.l02
    public s43 h(rw4 rw4Var, String str, zr5 zr5Var, zr5 zr5Var2) {
        rw4Var.getClass();
        str.getClass();
        zr5Var.getClass();
        zr5Var2.getClass();
        if (!str.equals("kotlin.jvm.PlatformType")) {
            return xu1.c(vu1.w, str, zr5Var.toString(), zr5Var2.toString());
        }
        if (!rw4Var.l(tx2.f)) {
            return yo8.a(zr5Var, zr5Var2);
        }
        yy4 yy4Var = new yy4(zr5Var, zr5Var2);
        u43.a.b(zr5Var, zr5Var2);
        return yy4Var;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x021e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0280  */
    /* JADX WARN: Code duplicated, block: B:171:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:174:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:176:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:178:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:186:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:190:0x030a  */
    /* JADX WARN: Code duplicated, block: B:191:0x030f  */
    /* JADX WARN: Code duplicated, block: B:195:0x0317  */
    /* JADX WARN: Code duplicated, block: B:201:0x032d A[LOOP:9: B:199:0x0327->B:201:0x032d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:205:0x0355 A[LOOP:10: B:203:0x034f->B:205:0x0355, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:210:0x037f  */
    /* JADX WARN: Code duplicated, block: B:213:0x0398  */
    /* JADX WARN: Code duplicated, block: B:217:0x03a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:218:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:220:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:223:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:226:0x03db  */
    /* JADX WARN: Code duplicated, block: B:228:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:231:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:233:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:23:0x007e  */
    /* JADX WARN: Code duplicated, block: B:242:0x044b  */
    /* JADX WARN: Code duplicated, block: B:245:0x0457  */
    /* JADX WARN: Code duplicated, block: B:250:0x046e  */
    /* JADX WARN: Code duplicated, block: B:252:0x0480  */
    /* JADX WARN: Code duplicated, block: B:254:0x048f  */
    /* JADX WARN: Code duplicated, block: B:256:0x0494  */
    /* JADX WARN: Code duplicated, block: B:259:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:25:0x008b  */
    /* JADX WARN: Code duplicated, block: B:262:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:266:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:267:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:271:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:277:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:281:0x050b A[LOOP:7: B:275:0x04e7->B:281:0x050b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:297:0x0399 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x0404 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:0x0404 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:0x0442 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x03c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:305:0x0460 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x0451 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:310:0x04c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x04db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x0507 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x04b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x04b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:318:0x0304 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:0x031b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x02ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x02ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:? A[LOOP:12: B:31:0x00a7->B:333:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:335:0x010f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:? A[LOOP:13: B:47:0x00eb->B:336:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:54:0x0102  */
    /* JADX WARN: Code duplicated, block: B:57:0x010f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.aibrowser.runtime.hk6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [int] */
    public boolean j(xi6 xi6Var, hk6 hk6Var, w43 w43Var, w43 w43Var2) {
        Boolean boolValueOf;
        Boolean bool;
        aj6 aj6VarU;
        qu5<d75> qu5Var;
        ArrayDeque arrayDeque;
        ru5 ru5Var;
        boolean z;
        ArrayList arrayList;
        List<d75> listG;
        d75 d75Var;
        wi6 wi6Var;
        Iterator it;
        ArrayList<d75> arrayList2;
        int size;
        aj6 aj6VarU2;
        aj6 aj6VarU3;
        ArrayDeque arrayDeque2;
        ru5 ru5Var2;
        d75 d75Var2;
        wi6 wi6Var2;
        Iterator it2;
        d75 d75VarC;
        aj6 aj6VarU4;
        jw jwVar;
        int iJ0;
        ?? r6;
        boolean zR;
        boolean zR2;
        ti6 ti6VarZ0;
        w43 w43VarP0;
        d75 d75VarU0;
        aj6 aj6VarU5;
        aj6 aj6VarU6;
        vj6 vj6VarP;
        Collection collectionE0;
        Iterator it3;
        Collection collectionE1;
        Iterator it4;
        boolean z2;
        w43Var.getClass();
        f48 f48Var = xi6Var.e;
        w43 w43VarB = f48Var.b(w43Var);
        c48 c48Var = xi6Var.d;
        w43 w43VarB2 = c48Var.b(w43VarB);
        w43Var2.getClass();
        w43 w43VarB3 = c48Var.b(f48Var.b(w43Var2));
        hk6Var.getClass();
        w43VarB2.getClass();
        d75 d75VarF = hk6Var.F(w43VarB2);
        w43VarB3.getClass();
        d75 d75VarL = hk6Var.L(w43VarB3);
        boolean z3 = false;
        boolean z4 = true;
        if (!hk6Var.m0(d75VarF) && !hk6Var.m0(d75VarL)) {
            hk6Var.E(d75VarF);
            hk6Var.J(d75VarF);
            hk6Var.J(d75VarL);
            em0 em0VarV = hk6Var.V(d75VarL);
            w43 w43VarR = em0VarV != null ? hk6Var.R(em0VarV) : null;
            if (em0VarV == null || w43VarR == null) {
                aj6VarU5 = hk6Var.u(d75VarL);
                aj6VarU5.getClass();
                if (hk6Var.z(aj6VarU5)) {
                    hk6Var.d0(d75VarL);
                    collectionE1 = hk6Var.e0(aj6VarU5);
                    if (!(collectionE1 instanceof Collection) && collectionE1.isEmpty()) {
                        z2 = true;
                        break;
                    }
                    it4 = collectionE1.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            z2 = true;
                            break;
                        }
                        if (!s(l, xi6Var, d75VarF, (w43) it4.next())) {
                            z2 = false;
                            break;
                        }
                    }
                    boolValueOf = Boolean.valueOf(z2);
                } else {
                    aj6VarU6 = hk6Var.u(d75VarF);
                    if (d75VarF instanceof em0) {
                        vj6VarP = p(hk6Var, d75VarL, d75VarF);
                        if (vj6VarP == null) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = null;
                        }
                    } else {
                        aj6VarU6.getClass();
                        if (hk6Var.z(aj6VarU6)) {
                            collectionE0 = hk6Var.e0(aj6VarU6);
                            if ((collectionE0 instanceof Collection) || !collectionE0.isEmpty()) {
                                it3 = collectionE0.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        vj6VarP = p(hk6Var, d75VarL, d75VarF);
                                        if (vj6VarP == null && hk6Var.q(vj6VarP, hk6Var.u(d75VarL))) {
                                            boolValueOf = Boolean.TRUE;
                                        }
                                    } else if (!(((w43) it3.next()) instanceof em0)) {
                                    }
                                }
                            } else {
                                vj6VarP = p(hk6Var, d75VarL, d75VarF);
                                if (vj6VarP == null) {
                                }
                            }
                        }
                        boolValueOf = null;
                    }
                }
            } else {
                if (hk6Var.d0(d75VarL)) {
                    w43VarR = hk6Var.p(w43VarR);
                } else if (hk6Var.P(d75VarL)) {
                    w43VarR = hk6Var.l0(w43VarR);
                }
                if (s(this, xi6Var, d75VarF, w43VarR)) {
                    boolValueOf = Boolean.TRUE;
                } else {
                    aj6VarU5 = hk6Var.u(d75VarL);
                    aj6VarU5.getClass();
                    if (hk6Var.z(aj6VarU5)) {
                        hk6Var.d0(d75VarL);
                        collectionE1 = hk6Var.e0(aj6VarU5);
                        if (!(collectionE1 instanceof Collection)) {
                            it4 = collectionE1.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    z2 = true;
                                    break;
                                }
                                if (!s(l, xi6Var, d75VarF, (w43) it4.next())) {
                                    z2 = false;
                                    break;
                                }
                            }
                        } else {
                            it4 = collectionE1.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    z2 = true;
                                    break;
                                }
                                if (!s(l, xi6Var, d75VarF, (w43) it4.next())) {
                                    z2 = false;
                                    break;
                                }
                            }
                        }
                        boolValueOf = Boolean.valueOf(z2);
                    } else {
                        aj6VarU6 = hk6Var.u(d75VarF);
                        if (d75VarF instanceof em0) {
                            aj6VarU6.getClass();
                            if (hk6Var.z(aj6VarU6)) {
                                collectionE0 = hk6Var.e0(aj6VarU6);
                                if (collectionE0 instanceof Collection) {
                                    it3 = collectionE0.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            vj6VarP = p(hk6Var, d75VarL, d75VarF);
                                            if (vj6VarP == null) {
                                            }
                                        } else if (!(((w43) it3.next()) instanceof em0)) {
                                        }
                                    }
                                } else {
                                    it3 = collectionE0.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            vj6VarP = p(hk6Var, d75VarL, d75VarF);
                                            if (vj6VarP == null) {
                                            }
                                        } else if (!(((w43) it3.next()) instanceof em0)) {
                                        }
                                    }
                                }
                            }
                            boolValueOf = null;
                        } else {
                            vj6VarP = p(hk6Var, d75VarL, d75VarF);
                            if (vj6VarP == null) {
                                boolValueOf = null;
                            } else {
                                boolValueOf = null;
                            }
                        }
                    }
                }
            }
        } else if (xi6Var.a) {
            boolValueOf = Boolean.TRUE;
        } else if (!hk6Var.d0(d75VarF) || hk6Var.d0(d75VarL)) {
            if (!hk6Var.m0(d75VarF)) {
                d75VarF = hk6Var.g(d75VarF);
            }
            if (!hk6Var.m0(d75VarL)) {
                d75VarL = hk6Var.g(d75VarL);
            }
            d75VarF.getClass();
            d75VarL.getClass();
            boolValueOf = Boolean.valueOf(z38.c(hk6Var, d75VarF, d75VarL));
        } else {
            boolValueOf = Boolean.FALSE;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        d75 d75VarF2 = hk6Var.F(w43VarB2);
        d75 d75VarL2 = hk6Var.L(w43VarB3);
        wi6 wi6Var3 = wi6.c;
        wi6 wi6Var4 = wi6.b;
        hk6 hk6Var2 = xi6Var.c;
        if (!hk6Var2.d0(d75VarL2) && !hk6Var2.C0(d75VarF2) && !hk6Var2.P(d75VarF2) && ((!(d75VarF2 instanceof em0) || !hk6Var2.r((em0) d75VarF2)) && !q38.a(xi6Var, d75VarF2, wi6Var4))) {
            if (hk6Var2.P(d75VarL2) || q38.a(xi6Var, d75VarL2, wi6.d) || hk6Var2.a0(d75VarF2)) {
                return false;
            }
            aj6 aj6VarU7 = hk6Var2.u(d75VarL2);
            aj6VarU7.getClass();
            if (!q38.b(xi6Var, d75VarF2, aj6VarU7)) {
                xi6Var.b();
                ArrayDeque arrayDeque3 = xi6Var.g;
                arrayDeque3.getClass();
                ru5 ru5Var3 = xi6Var.h;
                ru5Var3.getClass();
                arrayDeque3.push(d75VarF2);
                loop0: while (true) {
                    if (arrayDeque3.isEmpty()) {
                        xi6Var.a();
                        return false;
                    }
                    d75 d75Var3 = (d75) arrayDeque3.pop();
                    d75Var3.getClass();
                    if (ru5Var3.add(d75Var3)) {
                        wi6 wi6Var5 = hk6Var2.d0(d75Var3) ? wi6Var3 : wi6Var4;
                        if (wi6Var5.equals(wi6Var3)) {
                            wi6Var5 = null;
                        }
                        if (wi6Var5 == null) {
                            continue;
                        } else {
                            Iterator it5 = hk6Var2.e0(hk6Var2.u(d75Var3)).iterator();
                            while (it5.hasNext()) {
                                d75 d75VarC2 = wi6Var5.c(xi6Var, (w43) it5.next());
                                if (q38.b(xi6Var, d75VarC2, aj6VarU7)) {
                                    xi6Var.a();
                                    break loop0;
                                }
                                arrayDeque3.add(d75VarC2);
                            }
                        }
                    }
                }
            }
        }
        if (!hk6Var.G(d75VarF2) && !hk6Var.G(d75VarL2)) {
            bool = null;
        } else if (e(hk6Var, d75VarF2) && e(hk6Var, d75VarL2)) {
            bool = Boolean.TRUE;
        } else if (hk6Var.G(d75VarF2)) {
            if (f(hk6Var, xi6Var, d75VarF2, d75VarL2, false)) {
                bool = Boolean.TRUE;
            } else {
                bool = null;
            }
        } else if (hk6Var.G(d75VarL2)) {
            aj6 aj6VarU8 = hk6Var.u(d75VarF2);
            if (aj6VarU8 instanceof gp2) {
                Collection collectionE2 = hk6Var.e0(aj6VarU8);
                if (!(collectionE2 instanceof Collection) || !collectionE2.isEmpty()) {
                    Iterator it6 = collectionE2.iterator();
                    while (true) {
                        if (it6.hasNext()) {
                            w43 w43Var3 = (w43) it6.next();
                            w43Var3.getClass();
                            d75 d75VarU1 = hk6Var.u0(w43Var3);
                            if (d75VarU1 == null || !hk6Var.G(d75VarU1)) {
                            }
                        } else if (!f(hk6Var, xi6Var, d75VarL2, d75VarF2, true)) {
                            bool = null;
                        }
                    }
                } else if (!f(hk6Var, xi6Var, d75VarL2, d75VarF2, true)) {
                    bool = null;
                }
            } else if (!f(hk6Var, xi6Var, d75VarL2, d75VarF2, true)) {
                bool = null;
            }
            bool = Boolean.TRUE;
        } else {
            bool = null;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        aj6 aj6VarU9 = hk6Var.u(d75VarL2);
        if (hk6Var.S(hk6Var.u(d75VarF2), aj6VarU9)) {
            aj6VarU9.getClass();
            if (hk6Var.j0(aj6VarU9) != 0) {
                aj6VarU = hk6Var.u(d75VarL2);
                aj6VarU.getClass();
                if (!hk6Var.H(aj6VarU)) {
                    aj6VarU9.getClass();
                    if (hk6Var2.a0(d75VarF2)) {
                        if (!hk6Var2.t(aj6VarU9) || hk6Var2.Q(aj6VarU9)) {
                            qu5Var = new qu5();
                            xi6Var.b();
                            arrayDeque = xi6Var.g;
                            arrayDeque.getClass();
                            ru5Var = xi6Var.h;
                            ru5Var.getClass();
                            arrayDeque.push(d75VarF2);
                            while (!arrayDeque.isEmpty()) {
                                d75Var = (d75) arrayDeque.pop();
                                d75Var.getClass();
                                if (!ru5Var.add(d75Var)) {
                                    if (hk6Var2.a0(d75Var)) {
                                        qu5Var.add(d75Var);
                                        wi6Var = wi6Var3;
                                    } else {
                                        wi6Var = wi6Var4;
                                    }
                                    if (wi6Var.equals(wi6Var3)) {
                                        wi6Var = null;
                                    }
                                    if (wi6Var == null) {
                                        it = hk6Var2.e0(hk6Var2.u(d75Var)).iterator();
                                        while (it.hasNext()) {
                                            arrayDeque.add(wi6Var.c(xi6Var, (w43) it.next()));
                                            z3 = z3;
                                        }
                                    }
                                }
                            }
                            z = z3;
                            xi6Var.a();
                            arrayList = new ArrayList();
                            for (d75 d75Var4 : qu5Var) {
                                d75Var4.getClass();
                                ns0.s0(arrayList, i(xi6Var, hk6Var2, d75Var4, aj6VarU9));
                            }
                            listG = arrayList;
                        } else {
                            listG = g(xi6Var, hk6Var2, d75VarF2, aj6VarU9);
                        }
                        listG.size();
                        arrayList2 = new ArrayList(js0.p0(listG, 10));
                        for (d75 d75Var5 : listG) {
                            d75Var5.getClass();
                            w43 w43VarB4 = xi6Var.d.b(d75Var5);
                            w43VarB4.getClass();
                            d75VarU0 = hk6Var.u0(w43VarB4);
                            if (d75VarU0 == null) {
                                d75Var5 = d75VarU0;
                            }
                            arrayList2.add(d75Var5);
                        }
                        size = arrayList2.size();
                        if (size != 0) {
                            aj6VarU2 = hk6Var.u(d75VarF2);
                            aj6VarU2.getClass();
                            if (hk6Var.t(aj6VarU2)) {
                                return hk6Var.Y(aj6VarU2);
                            }
                            aj6VarU3 = hk6Var.u(d75VarF2);
                            aj6VarU3.getClass();
                            if (hk6Var.Y(aj6VarU3)) {
                                return true;
                            }
                            xi6Var.b();
                            arrayDeque2 = xi6Var.g;
                            arrayDeque2.getClass();
                            ru5Var2 = xi6Var.h;
                            ru5Var2.getClass();
                            arrayDeque2.push(d75VarF2);
                            while (!arrayDeque2.isEmpty()) {
                                d75Var2 = (d75) arrayDeque2.pop();
                                d75Var2.getClass();
                                if (!ru5Var2.add(d75Var2)) {
                                    if (hk6Var.a0(d75Var2)) {
                                        wi6Var2 = wi6Var3;
                                    } else {
                                        wi6Var2 = wi6Var4;
                                    }
                                    if (wi6Var2.equals(wi6Var3)) {
                                        wi6Var2 = null;
                                    }
                                    if (wi6Var2 == null) {
                                        continue;
                                    } else {
                                        it2 = hk6Var2.e0(hk6Var2.u(d75Var2)).iterator();
                                        while (it2.hasNext()) {
                                            d75VarC = wi6Var2.c(xi6Var, (w43) it2.next());
                                            d75VarC.getClass();
                                            aj6VarU4 = hk6Var.u(d75VarC);
                                            aj6VarU4.getClass();
                                            if (hk6Var.Y(aj6VarU4)) {
                                                xi6Var.a();
                                                return true;
                                            }
                                            arrayDeque2.add(d75VarC);
                                        }
                                    }
                                }
                            }
                            xi6Var.a();
                            return z;
                        }
                        if (size != 1) {
                            d75 d75Var6 = (d75) is0.C0(arrayList2);
                            d75Var6.getClass();
                            return r(xi6Var, hk6Var, hk6Var.A0(d75Var6), d75VarL2);
                        }
                        jwVar = new jw(hk6Var.j0(aj6VarU9));
                        iJ0 = hk6Var.j0(aj6VarU9);
                        r6 = z;
                        while (true) {
                            if (r6 < iJ0) {
                                zR = r(xi6Var, hk6Var, jwVar, d75VarL2);
                                break;
                            }
                            if (hk6Var.D(hk6Var.T(aj6VarU9, r6)) != mk6.OUT) {
                                zR = z;
                                break;
                            }
                            ArrayList arrayList3 = new ArrayList(js0.p0(arrayList2, 10));
                            for (d75 d75Var7 : arrayList2) {
                                d75Var7.getClass();
                                ti6VarZ0 = hk6Var.z0(d75Var7, r6);
                                if (ti6VarZ0 != null) {
                                    boolean z5 = z4;
                                    if (hk6Var.w0(ti6VarZ0) != mk6.INV) {
                                        ti6VarZ0 = null;
                                    }
                                    if (ti6VarZ0 == null && (w43VarP0 = hk6Var.p0(ti6VarZ0)) != null) {
                                        arrayList3.add(w43VarP0);
                                        z4 = z5;
                                    }
                                }
                                throw new IllegalStateException(("Incorrect type: " + d75Var7 + ", subType: " + d75VarF2 + ", superType: " + d75VarL2).toString());
                            }
                            boolean z6 = z4;
                            w43 w43VarG0 = hk6Var.g0(arrayList3);
                            w43VarG0.getClass();
                            jwVar.add(hk6Var.N(w43VarG0));
                            z4 = z6;
                            r6++;
                        }
                        if (zR) {
                            return z4;
                        }
                        zR2 = z;
                        for (d75 d75Var8 : arrayList2) {
                            if (zR2) {
                                d75Var8.getClass();
                                zR2 = r(xi6Var, hk6Var, hk6Var.A0(d75Var8), d75VarL2);
                            }
                        }
                        return zR2;
                    }
                    listG = i(xi6Var, hk6Var2, d75VarF2, aj6VarU9);
                    z = false;
                    listG.size();
                    arrayList2 = new ArrayList(js0.p0(listG, 10));
                    while (r11.hasNext()) {
                        d75Var5.getClass();
                        w43 w43VarB5 = xi6Var.d.b(d75Var5);
                        w43VarB5.getClass();
                        d75VarU0 = hk6Var.u0(w43VarB5);
                        if (d75VarU0 == null) {
                            d75Var5 = d75VarU0;
                        }
                        arrayList2.add(d75Var5);
                    }
                    size = arrayList2.size();
                    if (size != 0) {
                        aj6VarU2 = hk6Var.u(d75VarF2);
                        aj6VarU2.getClass();
                        if (hk6Var.t(aj6VarU2)) {
                            return hk6Var.Y(aj6VarU2);
                        }
                        aj6VarU3 = hk6Var.u(d75VarF2);
                        aj6VarU3.getClass();
                        if (hk6Var.Y(aj6VarU3)) {
                            return true;
                        }
                        xi6Var.b();
                        arrayDeque2 = xi6Var.g;
                        arrayDeque2.getClass();
                        ru5Var2 = xi6Var.h;
                        ru5Var2.getClass();
                        arrayDeque2.push(d75VarF2);
                        while (!arrayDeque2.isEmpty()) {
                            d75Var2 = (d75) arrayDeque2.pop();
                            d75Var2.getClass();
                            if (!ru5Var2.add(d75Var2)) {
                                if (hk6Var.a0(d75Var2)) {
                                    wi6Var2 = wi6Var3;
                                } else {
                                    wi6Var2 = wi6Var4;
                                }
                                if (wi6Var2.equals(wi6Var3)) {
                                    wi6Var2 = null;
                                }
                                if (wi6Var2 == null) {
                                    continue;
                                } else {
                                    it2 = hk6Var2.e0(hk6Var2.u(d75Var2)).iterator();
                                    while (it2.hasNext()) {
                                        d75VarC = wi6Var2.c(xi6Var, (w43) it2.next());
                                        d75VarC.getClass();
                                        aj6VarU4 = hk6Var.u(d75VarC);
                                        aj6VarU4.getClass();
                                        if (hk6Var.Y(aj6VarU4)) {
                                            xi6Var.a();
                                            return true;
                                        }
                                        arrayDeque2.add(d75VarC);
                                    }
                                }
                            }
                        }
                        xi6Var.a();
                        return z;
                    }
                    if (size != 1) {
                        d75 d75Var9 = (d75) is0.C0(arrayList2);
                        d75Var9.getClass();
                        return r(xi6Var, hk6Var, hk6Var.A0(d75Var9), d75VarL2);
                    }
                    jwVar = new jw(hk6Var.j0(aj6VarU9));
                    iJ0 = hk6Var.j0(aj6VarU9);
                    r6 = z;
                    while (true) {
                        if (r6 < iJ0) {
                            zR = r(xi6Var, hk6Var, jwVar, d75VarL2);
                            break;
                        }
                        if (hk6Var.D(hk6Var.T(aj6VarU9, r6)) != mk6.OUT) {
                            zR = z;
                            break;
                        }
                        ArrayList arrayList4 = new ArrayList(js0.p0(arrayList2, 10));
                        while (r13.hasNext()) {
                            d75Var7.getClass();
                            ti6VarZ0 = hk6Var.z0(d75Var7, r6);
                            if (ti6VarZ0 != null) {
                                boolean z7 = z4;
                                if (hk6Var.w0(ti6VarZ0) != mk6.INV) {
                                    ti6VarZ0 = null;
                                }
                                if (ti6VarZ0 == null) {
                                }
                            }
                            throw new IllegalStateException(("Incorrect type: " + d75Var7 + ", subType: " + d75VarF2 + ", superType: " + d75VarL2).toString());
                        }
                        boolean z8 = z4;
                        w43 w43VarG1 = hk6Var.g0(arrayList4);
                        w43VarG1.getClass();
                        jwVar.add(hk6Var.N(w43VarG1));
                        z4 = z8;
                        r6++;
                    }
                    if (zR) {
                        return z4;
                    }
                    zR2 = z;
                    while (r3.hasNext()) {
                        if (zR2) {
                            d75Var8.getClass();
                            zR2 = r(xi6Var, hk6Var, hk6Var.A0(d75Var8), d75VarL2);
                        }
                    }
                    return zR2;
                }
            }
        } else {
            aj6VarU = hk6Var.u(d75VarL2);
            aj6VarU.getClass();
            if (!hk6Var.H(aj6VarU)) {
                aj6VarU9.getClass();
                if (hk6Var2.a0(d75VarF2)) {
                    if (hk6Var2.t(aj6VarU9)) {
                    }
                    qu5Var = new qu5();
                    xi6Var.b();
                    arrayDeque = xi6Var.g;
                    arrayDeque.getClass();
                    ru5Var = xi6Var.h;
                    ru5Var.getClass();
                    arrayDeque.push(d75VarF2);
                    while (!arrayDeque.isEmpty()) {
                        d75Var = (d75) arrayDeque.pop();
                        d75Var.getClass();
                        if (!ru5Var.add(d75Var)) {
                            if (hk6Var2.a0(d75Var)) {
                                qu5Var.add(d75Var);
                                wi6Var = wi6Var3;
                            } else {
                                wi6Var = wi6Var4;
                            }
                            if (wi6Var.equals(wi6Var3)) {
                                wi6Var = null;
                            }
                            if (wi6Var == null) {
                                it = hk6Var2.e0(hk6Var2.u(d75Var)).iterator();
                                while (it.hasNext()) {
                                    arrayDeque.add(wi6Var.c(xi6Var, (w43) it.next()));
                                    z3 = z3;
                                }
                            }
                        }
                    }
                    z = z3;
                    xi6Var.a();
                    arrayList = new ArrayList();
                    while (r11.hasNext()) {
                        d75Var4.getClass();
                        ns0.s0(arrayList, i(xi6Var, hk6Var2, d75Var4, aj6VarU9));
                    }
                    listG = arrayList;
                    listG.size();
                    arrayList2 = new ArrayList(js0.p0(listG, 10));
                    while (r11.hasNext()) {
                        d75Var5.getClass();
                        w43 w43VarB6 = xi6Var.d.b(d75Var5);
                        w43VarB6.getClass();
                        d75VarU0 = hk6Var.u0(w43VarB6);
                        if (d75VarU0 == null) {
                            d75Var5 = d75VarU0;
                        }
                        arrayList2.add(d75Var5);
                    }
                    size = arrayList2.size();
                    if (size != 0) {
                        aj6VarU2 = hk6Var.u(d75VarF2);
                        aj6VarU2.getClass();
                        if (hk6Var.t(aj6VarU2)) {
                            return hk6Var.Y(aj6VarU2);
                        }
                        aj6VarU3 = hk6Var.u(d75VarF2);
                        aj6VarU3.getClass();
                        if (hk6Var.Y(aj6VarU3)) {
                            return true;
                        }
                        xi6Var.b();
                        arrayDeque2 = xi6Var.g;
                        arrayDeque2.getClass();
                        ru5Var2 = xi6Var.h;
                        ru5Var2.getClass();
                        arrayDeque2.push(d75VarF2);
                        while (!arrayDeque2.isEmpty()) {
                            d75Var2 = (d75) arrayDeque2.pop();
                            d75Var2.getClass();
                            if (!ru5Var2.add(d75Var2)) {
                                if (hk6Var.a0(d75Var2)) {
                                    wi6Var2 = wi6Var3;
                                } else {
                                    wi6Var2 = wi6Var4;
                                }
                                if (wi6Var2.equals(wi6Var3)) {
                                    wi6Var2 = null;
                                }
                                if (wi6Var2 == null) {
                                    continue;
                                } else {
                                    it2 = hk6Var2.e0(hk6Var2.u(d75Var2)).iterator();
                                    while (it2.hasNext()) {
                                        d75VarC = wi6Var2.c(xi6Var, (w43) it2.next());
                                        d75VarC.getClass();
                                        aj6VarU4 = hk6Var.u(d75VarC);
                                        aj6VarU4.getClass();
                                        if (hk6Var.Y(aj6VarU4)) {
                                            xi6Var.a();
                                            return true;
                                        }
                                        arrayDeque2.add(d75VarC);
                                    }
                                }
                            }
                        }
                        xi6Var.a();
                        return z;
                    }
                    if (size != 1) {
                        d75 d75Var10 = (d75) is0.C0(arrayList2);
                        d75Var10.getClass();
                        return r(xi6Var, hk6Var, hk6Var.A0(d75Var10), d75VarL2);
                    }
                    jwVar = new jw(hk6Var.j0(aj6VarU9));
                    iJ0 = hk6Var.j0(aj6VarU9);
                    r6 = z;
                    while (true) {
                        if (r6 < iJ0) {
                            zR = r(xi6Var, hk6Var, jwVar, d75VarL2);
                            break;
                        }
                        if (hk6Var.D(hk6Var.T(aj6VarU9, r6)) != mk6.OUT) {
                            zR = z;
                            break;
                        }
                        ArrayList arrayList5 = new ArrayList(js0.p0(arrayList2, 10));
                        while (r13.hasNext()) {
                            d75Var7.getClass();
                            ti6VarZ0 = hk6Var.z0(d75Var7, r6);
                            if (ti6VarZ0 != null) {
                                boolean z9 = z4;
                                if (hk6Var.w0(ti6VarZ0) != mk6.INV) {
                                    ti6VarZ0 = null;
                                }
                                if (ti6VarZ0 == null) {
                                }
                            }
                            throw new IllegalStateException(("Incorrect type: " + d75Var7 + ", subType: " + d75VarF2 + ", superType: " + d75VarL2).toString());
                        }
                        boolean z10 = z4;
                        w43 w43VarG2 = hk6Var.g0(arrayList5);
                        w43VarG2.getClass();
                        jwVar.add(hk6Var.N(w43VarG2));
                        z4 = z10;
                        r6++;
                    }
                    if (zR) {
                        return z4;
                    }
                    zR2 = z;
                    while (r3.hasNext()) {
                        if (zR2) {
                            d75Var8.getClass();
                            zR2 = r(xi6Var, hk6Var, hk6Var.A0(d75Var8), d75VarL2);
                        }
                    }
                    return zR2;
                }
                listG = i(xi6Var, hk6Var2, d75VarF2, aj6VarU9);
                z = false;
                listG.size();
                arrayList2 = new ArrayList(js0.p0(listG, 10));
                while (r11.hasNext()) {
                    d75Var5.getClass();
                    w43 w43VarB7 = xi6Var.d.b(d75Var5);
                    w43VarB7.getClass();
                    d75VarU0 = hk6Var.u0(w43VarB7);
                    if (d75VarU0 == null) {
                        d75Var5 = d75VarU0;
                    }
                    arrayList2.add(d75Var5);
                }
                size = arrayList2.size();
                if (size != 0) {
                    aj6VarU2 = hk6Var.u(d75VarF2);
                    aj6VarU2.getClass();
                    if (hk6Var.t(aj6VarU2)) {
                        return hk6Var.Y(aj6VarU2);
                    }
                    aj6VarU3 = hk6Var.u(d75VarF2);
                    aj6VarU3.getClass();
                    if (hk6Var.Y(aj6VarU3)) {
                        return true;
                    }
                    xi6Var.b();
                    arrayDeque2 = xi6Var.g;
                    arrayDeque2.getClass();
                    ru5Var2 = xi6Var.h;
                    ru5Var2.getClass();
                    arrayDeque2.push(d75VarF2);
                    while (!arrayDeque2.isEmpty()) {
                        d75Var2 = (d75) arrayDeque2.pop();
                        d75Var2.getClass();
                        if (!ru5Var2.add(d75Var2)) {
                            if (hk6Var.a0(d75Var2)) {
                                wi6Var2 = wi6Var3;
                            } else {
                                wi6Var2 = wi6Var4;
                            }
                            if (wi6Var2.equals(wi6Var3)) {
                                wi6Var2 = null;
                            }
                            if (wi6Var2 == null) {
                                continue;
                            } else {
                                it2 = hk6Var2.e0(hk6Var2.u(d75Var2)).iterator();
                                while (it2.hasNext()) {
                                    d75VarC = wi6Var2.c(xi6Var, (w43) it2.next());
                                    d75VarC.getClass();
                                    aj6VarU4 = hk6Var.u(d75VarC);
                                    aj6VarU4.getClass();
                                    if (hk6Var.Y(aj6VarU4)) {
                                        xi6Var.a();
                                        return true;
                                    }
                                    arrayDeque2.add(d75VarC);
                                }
                            }
                        }
                    }
                    xi6Var.a();
                    return z;
                }
                if (size != 1) {
                    d75 d75Var11 = (d75) is0.C0(arrayList2);
                    d75Var11.getClass();
                    return r(xi6Var, hk6Var, hk6Var.A0(d75Var11), d75VarL2);
                }
                jwVar = new jw(hk6Var.j0(aj6VarU9));
                iJ0 = hk6Var.j0(aj6VarU9);
                r6 = z;
                while (true) {
                    if (r6 < iJ0) {
                        zR = r(xi6Var, hk6Var, jwVar, d75VarL2);
                        break;
                    }
                    if (hk6Var.D(hk6Var.T(aj6VarU9, r6)) != mk6.OUT) {
                        zR = z;
                        break;
                    }
                    ArrayList arrayList6 = new ArrayList(js0.p0(arrayList2, 10));
                    while (r13.hasNext()) {
                        d75Var7.getClass();
                        ti6VarZ0 = hk6Var.z0(d75Var7, r6);
                        if (ti6VarZ0 != null) {
                            boolean z11 = z4;
                            if (hk6Var.w0(ti6VarZ0) != mk6.INV) {
                                ti6VarZ0 = null;
                            }
                            if (ti6VarZ0 == null) {
                            }
                        }
                        throw new IllegalStateException(("Incorrect type: " + d75Var7 + ", subType: " + d75VarF2 + ", superType: " + d75VarL2).toString());
                    }
                    boolean z12 = z4;
                    w43 w43VarG3 = hk6Var.g0(arrayList6);
                    w43VarG3.getClass();
                    jwVar.add(hk6Var.N(w43VarG3));
                    z4 = z12;
                    r6++;
                }
                if (zR) {
                    return z4;
                }
                zR2 = z;
                while (r3.hasNext()) {
                    if (zR2) {
                        d75Var8.getClass();
                        zR2 = r(xi6Var, hk6Var, hk6Var.A0(d75Var8), d75VarL2);
                    }
                }
                return zR2;
            }
        }
        return true;
    }

    @Override // com.aibrowser.runtime.a20
    public void k(ld1 ld1Var, Object obj) {
        switch (this.k) {
            case xb8.e /* 15 */:
                t40 t40Var = (t40) obj;
                ld1Var.getClass();
                t40Var.getClass();
                vd0 vd0VarM = ld1Var.m();
                vd0VarM.writeByte(t40Var.b);
                vd0VarM.a0(t40Var.a);
                break;
            default:
                ld1Var.getClass();
                break;
        }
    }

    @Override // com.aibrowser.runtime.t41
    public Iterable l(Object obj) {
        Collection collectionR;
        ck0 ck0Var = (ck0) obj;
        return (ck0Var == null || (collectionR = ck0Var.r()) == null) ? lq1.k : collectionR;
    }

    public String toString() {
        switch (this.k) {
            case lo8.c /* 12 */:
                return "TextFieldLineLimits.SingleLine";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ qe0(byte b) {
        this.k = b;
    }
}
