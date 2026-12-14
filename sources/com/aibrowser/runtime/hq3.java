package com.aibrowser.runtime;

import android.util.Log;
import android.view.KeyEvent;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class hq3 implements t21, h16, yv5, bc1, ow, qw, eu4, n31, rq5, dv0 {
    public static final hq3 l = new hq3((byte) 1);
    public static final /* synthetic */ hq3 m = new hq3((byte) 2);
    public static final hq3 n = new hq3((byte) 3);
    public static final /* synthetic */ hq3 o = new hq3((byte) 4);
    public static final hq3 p = new hq3((byte) 5);
    public static final hq3 q = new hq3((byte) 7);
    public static final ax6 r = new ax6();
    public final /* synthetic */ byte k;

    public hq3(ai aiVar) {
        this.k = (byte) 21;
    }

    public static yt3 n(FileInputStream fileInputStream) throws i31 {
        byte[] bArr;
        try {
            ls4 ls4VarO = ls4.o(fileInputStream);
            yt3 yt3Var = new yt3(false);
            hs4[] hs4VarArr = (hs4[]) Arrays.copyOf(new hs4[0], 0);
            yt3Var.b();
            if (hs4VarArr.length > 0) {
                hs4 hs4Var = hs4VarArr[0];
                throw null;
            }
            Map mapL = ls4VarO.l();
            mapL.getClass();
            for (Map.Entry entry : mapL.entrySet()) {
                String str = (String) entry.getKey();
                qs4 qs4Var = (qs4) entry.getValue();
                str.getClass();
                qs4Var.getClass();
                int iU = qs4Var.u();
                switch (iU == 0 ? -1 : is4.a[ps4.x(iU)]) {
                    case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                        throw new i31("Value case is null.", null);
                    case 0:
                    default:
                        lw.q();
                        return null;
                    case 1:
                        yt3Var.f(new gs4(str), Boolean.valueOf(qs4Var.l()));
                        break;
                    case 2:
                        yt3Var.f(new gs4(str), Float.valueOf(qs4Var.p()));
                        break;
                    case 3:
                        yt3Var.f(new gs4(str), Double.valueOf(qs4Var.o()));
                        break;
                    case 4:
                        yt3Var.f(new gs4(str), Integer.valueOf(qs4Var.q()));
                        break;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        yt3Var.f(new gs4(str), Long.valueOf(qs4Var.r()));
                        break;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        yt3Var.f(new gs4(str), qs4Var.s());
                        break;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        gs4 gs4Var = new gs4(str);
                        so2 so2VarO = qs4Var.t().o();
                        so2VarO.getClass();
                        yt3Var.f(gs4Var, is0.n1(so2VarO));
                        break;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        gs4 gs4Var2 = new gs4(str);
                        uf0 uf0VarM = qs4Var.m();
                        int size = uf0VarM.size();
                        if (size == 0) {
                            bArr = uo2.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            uf0VarM.e(size, bArr2);
                            bArr = bArr2;
                        }
                        yt3Var.f(gs4Var2, bArr);
                        break;
                    case lo8.a /* 9 */:
                        throw new i31("Value not set.", null);
                }
            }
            return new yt3(new LinkedHashMap(yt3Var.a()), true);
        } catch (aq2 e) {
            throw new i31("Unable to parse preferences proto.", e);
        }
    }

    public static void p(Object obj, dm6 dm6Var) {
        ra2 ra2VarA;
        Map mapA = ((yt3) obj).a();
        js4 js4VarN = ls4.n();
        for (Map.Entry entry : mapA.entrySet()) {
            gs4 gs4Var = (gs4) entry.getKey();
            Object value = entry.getValue();
            String str = gs4Var.a;
            if (value instanceof Boolean) {
                os4 os4VarV = qs4.v();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                os4VarV.d();
                ((qs4) os4VarV.l).w(zBooleanValue);
                ra2VarA = os4VarV.a();
            } else if (value instanceof Float) {
                os4 os4VarV2 = qs4.v();
                float fFloatValue = ((Number) value).floatValue();
                os4VarV2.d();
                ((qs4) os4VarV2.l).z(fFloatValue);
                ra2VarA = os4VarV2.a();
            } else if (value instanceof Double) {
                os4 os4VarV3 = qs4.v();
                double dDoubleValue = ((Number) value).doubleValue();
                os4VarV3.d();
                ((qs4) os4VarV3.l).y(dDoubleValue);
                ra2VarA = os4VarV3.a();
            } else if (value instanceof Integer) {
                os4 os4VarV4 = qs4.v();
                int iIntValue = ((Number) value).intValue();
                os4VarV4.d();
                ((qs4) os4VarV4.l).A(iIntValue);
                ra2VarA = os4VarV4.a();
            } else if (value instanceof Long) {
                os4 os4VarV5 = qs4.v();
                long jLongValue = ((Number) value).longValue();
                os4VarV5.d();
                ((qs4) os4VarV5.l).B(jLongValue);
                ra2VarA = os4VarV5.a();
            } else if (value instanceof String) {
                os4 os4VarV6 = qs4.v();
                os4VarV6.d();
                ((qs4) os4VarV6.l).C((String) value);
                ra2VarA = os4VarV6.a();
            } else if (value instanceof Set) {
                os4 os4VarV7 = qs4.v();
                ms4 ms4VarP = ns4.p();
                ms4VarP.e((Set) value);
                os4VarV7.d();
                ((qs4) os4VarV7.l).D((ns4) ms4VarP.a());
                ra2VarA = os4VarV7.a();
            } else {
                if (!(value instanceof byte[])) {
                    lw.r("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                os4 os4VarV8 = qs4.v();
                byte[] bArr = (byte[]) value;
                uf0 uf0VarC = uf0.c(bArr, 0, bArr.length);
                os4VarV8.d();
                ((qs4) os4VarV8.l).x(uf0VarC);
                ra2VarA = os4VarV8.a();
            }
            js4VarN.getClass();
            js4VarN.d();
            ((ls4) js4VarN.l).m().put(str, (qs4) ra2VarA);
        }
        ls4 ls4Var = (ls4) js4VarN.a();
        int iA = ls4Var.a(null);
        Logger logger = bs0.f;
        if (iA > 4096) {
            iA = 4096;
        }
        bs0 bs0Var = new bs0(dm6Var, iA);
        ls4Var.b(bs0Var);
        if (bs0Var.d > 0) {
            bs0Var.k();
        }
    }

    @Override // com.aibrowser.runtime.bc1
    public boolean a(SSLSocket sSLSocket) {
        return q06.c0(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // com.aibrowser.runtime.ow, com.aibrowser.runtime.qw
    public float b() {
        return 0.0f;
    }

    @Override // com.aibrowser.runtime.rq5
    public e12 c(p16 p16Var) {
        return new j3(pq5.k);
    }

    @Override // com.aibrowser.runtime.ow
    public void c0(wc1 wc1Var, int i, int[] iArr, p53 p53Var, int[] iArr2) {
        if (p53Var == p53.k) {
            ds3.c0(i, iArr, iArr2, false);
        } else {
            ds3.c0(i, iArr, iArr2, true);
        }
    }

    @Override // com.aibrowser.runtime.eu4
    public void d() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // com.aibrowser.runtime.bc1
    public gw5 e(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                bv1.z("No OpenSSLSocketImpl superclass of socket of type ", cls);
                return null;
            }
        }
        return new pi(superclass);
    }

    @Override // com.aibrowser.runtime.eu4
    public void f(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case lo8.a /* 9 */:
            default:
                str = "";
                break;
            case lo8.b /* 10 */:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // com.aibrowser.runtime.qw
    public void g(int i, cm3 cm3Var, int[] iArr, int[] iArr2) {
        ds3.c0(i, iArr, iArr2, false);
    }

    @Override // com.aibrowser.runtime.h16
    public void h(g16 g16Var) {
        g16Var.clear();
    }

    @Override // com.aibrowser.runtime.h16
    public boolean i(Object obj, Object obj2) {
        return false;
    }

    @Override // com.aibrowser.runtime.yv5
    public boolean j(Object obj, Object obj2) {
        return qp2.o(obj, obj2);
    }

    @Override // com.aibrowser.runtime.dv0
    public Object k(x55 x55Var) {
        switch (this.k) {
            case 23:
                return new uv1(x55Var.C(lp3.class));
            default:
                return new c45(x55Var.C(wz7.class));
        }
    }

    public void l(mv0 mv0Var, z92 z92Var, int i) {
        z92Var.X(-2101003086);
        int i2 = (z92Var.f(this) ? 32 : 16) | i;
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            mv0Var.invoke(z92Var, 6);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new wa0((byte) 9, i, this, mv0Var);
        }
    }

    public n03 m(KeyEvent keyEvent) {
        int iA = mo8.a(keyEvent);
        n03 n03Var = null;
        if (lo8.a(iA, 9)) {
            long jA = ko8.a(keyEvent);
            int i = m03.O;
            if (m03.a(jA, ho8.e())) {
                n03Var = n03.SELECT_LINE_LEFT;
            } else if (m03.a(jA, ho8.f())) {
                n03Var = n03.SELECT_LINE_RIGHT;
            } else if (m03.a(jA, ho8.g())) {
                n03Var = n03.SELECT_HOME;
            } else if (m03.a(jA, ho8.d())) {
                n03Var = n03.SELECT_END;
            }
        } else if (lo8.a(iA, 1)) {
            long jA2 = ko8.a(keyEvent);
            int i2 = m03.O;
            if (m03.a(jA2, ho8.e())) {
                n03Var = n03.LINE_LEFT;
            } else if (m03.a(jA2, ho8.f())) {
                n03Var = n03.LINE_RIGHT;
            } else if (m03.a(jA2, ho8.g())) {
                n03Var = n03.HOME;
            } else if (m03.a(jA2, ho8.d())) {
                n03Var = n03.END;
            } else if (m03.a(jA2, ho8.b())) {
                n03Var = n03.DELETE_FROM_LINE_START;
            }
        }
        return n03Var == null ? gn7.a.x(keyEvent) : n03Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0064->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0081 -> B:25:0x0064). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0084 -> B:25:0x0064). Please report as a decompilation issue!!! */
    public Object o(List list, s51 s51Var, h11 h11Var) throws Throwable {
        f51 f51Var;
        List list2;
        Iterator it;
        m15 m15Var;
        Throwable th;
        k82 k82Var;
        if (h11Var instanceof f51) {
            f51Var = (f51) h11Var;
            int i = f51Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                f51Var.o = i - Integer.MIN_VALUE;
            } else {
                f51Var = new f51(this, h11Var);
            }
        } else {
            f51Var = new f51(this, h11Var);
        }
        Object obj = f51Var.m;
        int i2 = f51Var.o;
        Object obj2 = e31.k;
        if (i2 == 0) {
            et2.M(obj);
            ArrayList arrayList = new ArrayList();
            h51 h51Var = new h51(list, arrayList, null);
            f51Var.k = arrayList;
            f51Var.o = 1;
            if (s51Var.a(h51Var, f51Var) != obj2) {
                list2 = arrayList;
            }
            return obj2;
        }
        if (i2 == 1) {
            list2 = (List) f51Var.k;
            et2.M(obj);
        } else {
            if (i2 != 2) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = f51Var.l;
            m15Var = (m15) f51Var.k;
            try {
                et2.M(obj);
            } catch (Throwable th2) {
                Object obj3 = m15Var.k;
                if (obj3 == null) {
                    m15Var.k = th2;
                } else {
                    oh8.a((Throwable) obj3, th2);
                }
            }
        }
        while (it.hasNext()) {
            k82Var = (k82) it.next();
            f51Var.k = m15Var;
            f51Var.l = it;
            f51Var.o = 2;
            if (k82Var.A(f51Var) == obj2) {
                return obj2;
            }
        }
        th = (Throwable) m15Var.k;
        if (th == null) {
            return nm6.a;
        }
        throw th;
        m15 m15Var2 = new m15();
        it = list2.iterator();
        m15Var = m15Var2;
        while (it.hasNext()) {
            k82Var = (k82) it.next();
            f51Var.k = m15Var;
            f51Var.l = it;
            f51Var.o = 2;
            if (k82Var.A(f51Var) == obj2) {
                return obj2;
            }
        }
        th = (Throwable) m15Var.k;
        if (th == null) {
            return nm6.a;
        }
        throw th;
    }

    public String toString() {
        switch (this.k) {
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return "StructuralEqualityPolicy";
            case lo8.b /* 10 */:
                return "Arrangement#SpaceEvenly";
            case 18:
                int iHashCode = hashCode();
                rl3.u(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return ps4.m("CreationExtras.Key@", string, "<", f35.a.b(ns6.class).C(), ">");
            case 19:
                return "SharingStarted.Eagerly";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ hq3(byte b) {
        this.k = b;
    }
}
