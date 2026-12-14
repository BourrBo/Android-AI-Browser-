package com.aibrowser.runtime;

import android.graphics.Region;
import android.os.Bundle;
import android.util.Log;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class d45 implements dv0, e12, f65, k51, eu4 {
    public static final d45 m;
    public static final ia2 n;
    public final /* synthetic */ byte k;
    public Object l;

    static {
        byte b = 1;
        m = new d45(new float[]{0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f}, b);
        n = new ia2(b);
    }

    public d45(byte b) {
        io3 io3Var;
        this.k = b;
        switch (b) {
            case 3:
                this.l = new m3(this);
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                this.l = new AtomicInteger(0);
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                this.l = new AtomicReference(null);
                break;
            case xb8.e /* 15 */:
                this.l = new mw5(pj6.t);
                break;
            case 16:
                this.l = new ConcurrentHashMap(16);
                break;
            case 22:
                pk3 pk3Var = new pk3();
                this.l = pk3Var;
                if (!pk3Var.l) {
                    if (pk3Var.m) {
                        vr4.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    pk3Var.a();
                    pk3Var.m = true;
                    break;
                }
                break;
            case 23:
                this.l = new aj3();
                break;
            case 27:
                this.l = ip2.A(Boolean.FALSE);
                break;
            case 28:
                this.l = new Region();
                break;
            default:
                lx4 lx4Var = lx4.c;
                try {
                    io3Var = (io3) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    io3Var = n;
                }
                io3[] io3VarArr = {ia2.b, io3Var};
                qk3 qk3Var = new qk3();
                qk3Var.a = io3VarArr;
                Charset charset = uo2.a;
                this.l = qk3Var;
                break;
        }
    }

    public static ja3 t(d45 d45Var, int i) {
        nb3 nb3Var = (nb3) d45Var.l;
        jv5 jv5VarS = qu2.s();
        k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
        jv5 jv5VarZ = qu2.z(jv5VarS);
        try {
            fb3 fb3Var = (fb3) nb3Var.f.getValue();
            return nb3Var.q.a(i, fb3Var.j, nb3Var.d, new hn2(i, fb3Var));
        } finally {
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
        }
    }

    @Override // com.aibrowser.runtime.k51
    public Object a(o82 o82Var, h11 h11Var) {
        return ((k51) this.l).a(new ds4(o82Var, null, (byte) 0), h11Var);
    }

    public void b(i63 i63Var) {
        if (!i63Var.I()) {
            rl2.b("DepthSortedSet.add called on an unattached node");
        }
        ((mw5) this.l).add(i63Var);
    }

    @Override // com.aibrowser.runtime.eu4
    public void d() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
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
        ((ProfileInstallReceiver) this.l).setResultCode(i);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // com.aibrowser.runtime.e12
    public Object f0(f12 f12Var, g11 g11Var) throws Throwable {
        w61 w61Var;
        cs1 cs1Var;
        r0 r0Var;
        bb5 bb5Var;
        byte b = this.k;
        e31 e31Var = e31.k;
        byte b2 = 1;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case lo8.c /* 12 */:
                Object objF0 = ((x12) this.l).f0(new z51(f12Var, (byte) 0), g11Var);
                return objF0 == e31Var ? objF0 : nm6Var;
            case 13:
                if (g11Var instanceof w61) {
                    w61Var = (w61) g11Var;
                    int i = w61Var.l;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        w61Var.l = i - Integer.MIN_VALUE;
                    } else {
                        w61Var = new w61(this, g11Var);
                    }
                } else {
                    w61Var = new w61(this, g11Var);
                }
                Object obj = w61Var.k;
                int i2 = w61Var.l;
                if (i2 == 0) {
                    et2.M(obj);
                    v12 v12Var = (v12) this.l;
                    z51 z51Var = new z51(f12Var, b2);
                    w61Var.l = 1;
                    if (v12Var.f0(z51Var, w61Var) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (i2 != 1) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6Var;
            case 18:
                if (g11Var instanceof cs1) {
                    cs1Var = (cs1) g11Var;
                    int i3 = cs1Var.l;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        cs1Var.l = i3 - Integer.MIN_VALUE;
                    } else {
                        cs1Var = new cs1(this, g11Var);
                    }
                } else {
                    cs1Var = new cs1(this, g11Var);
                }
                Object obj2 = cs1Var.k;
                int i4 = cs1Var.l;
                if (i4 == 0) {
                    et2.M(obj2);
                    gm2 gm2Var = (gm2) this.l;
                    z51 z51Var2 = new z51(f12Var, (byte) 2);
                    cs1Var.l = 1;
                    if (gm2Var.f0(z51Var2, cs1Var) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (i4 != 1) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj2);
                }
                return nm6Var;
            default:
                if (g11Var instanceof r0) {
                    r0Var = (r0) g11Var;
                    int i5 = r0Var.n;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        r0Var.n = i5 - Integer.MIN_VALUE;
                    } else {
                        r0Var = new r0(this, g11Var);
                    }
                } else {
                    r0Var = new r0(this, g11Var);
                }
                Object obj3 = r0Var.l;
                int i6 = r0Var.n;
                if (i6 != 0) {
                    if (i6 != 1) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    bb5Var = r0Var.k;
                    try {
                        et2.M(obj3);
                        bb5Var.releaseIntercepted();
                        return nm6Var;
                    } catch (Throwable th) {
                        th = th;
                        bb5Var.releaseIntercepted();
                        throw th;
                    }
                }
                et2.M(obj3);
                bb5 bb5Var2 = new bb5(f12Var, r0Var.getContext());
                try {
                    r0Var.k = bb5Var2;
                    r0Var.n = 1;
                    try {
                        Object objInvoke = ((o82) this.l).invoke(bb5Var2, r0Var);
                        if (objInvoke != e31Var) {
                            objInvoke = nm6Var;
                        }
                        if (objInvoke == e31Var) {
                            return e31Var;
                        }
                        bb5Var = bb5Var2;
                        bb5Var.releaseIntercepted();
                        return nm6Var;
                    } catch (Throwable th2) {
                        th = th2;
                        bb5Var = bb5Var2;
                        bb5Var.releaseIntercepted();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                break;
        }
    }

    public l3 g(int i) {
        return null;
    }

    @Override // com.aibrowser.runtime.k51
    public e12 getData() {
        return ((k51) this.l).getData();
    }

    public void h() {
        ((ox0) this.l).getClass();
    }

    public l3 i(int i) {
        return null;
    }

    public uy5 j() {
        fp1 fp1VarA = fp1.a();
        if (fp1VarA.c() == 1) {
            return new sj2(true);
        }
        hi4 hi4VarA = ip2.A(Boolean.FALSE);
        fp1VarA.h(new oa1(hi4VarA, this));
        return hi4VarA;
    }

    @Override // com.aibrowser.runtime.dv0
    public Object k(x55 x55Var) {
        return this.l;
    }

    public void l(float f, float f2, float f3, float f4) {
        kr krVar = (kr) this.l;
        pl0 pl0VarV = krVar.v();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (krVar.z() >> 32)) - (f3 + f);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (krVar.z() & 4294967295L)) - (f4 + f2))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        if (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) < 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) < 0.0f) {
            ql2.a("Width and height must be greater than or equal to zero");
        }
        krVar.K(jFloatToRawIntBits);
        pl0VarV.n(f, f2);
    }

    public void m() {
        ((n62) this.l).b0.P();
    }

    public boolean n(int i, int i2, Bundle bundle) {
        return false;
    }

    public bp2 o(gm2 gm2Var, sd sdVar) {
        long j;
        boolean z;
        long jF;
        aj3 aj3Var = (aj3) this.l;
        ArrayList arrayList = (ArrayList) gm2Var.k;
        aj3 aj3Var2 = new aj3(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            cp4 cp4Var = (cp4) arrayList.get(i);
            long j2 = cp4Var.a;
            bp4 bp4Var = (bp4) aj3Var.c(j2);
            if (bp4Var == null) {
                j = cp4Var.b;
                jF = cp4Var.d;
                z = false;
            } else {
                long j3 = bp4Var.a;
                j = j3;
                z = bp4Var.c;
                jF = sdVar.F(bp4Var.b);
            }
            long j4 = cp4Var.a;
            int i2 = i;
            ArrayList arrayList2 = arrayList;
            int i3 = size;
            aj3Var2.e(j4, new ap4(j4, cp4Var.b, cp4Var.d, cp4Var.e, cp4Var.f, j, jF, z, cp4Var.g, cp4Var.i, cp4Var.j, cp4Var.k, cp4Var.l, cp4Var.m));
            boolean z2 = cp4Var.e;
            if (z2) {
                aj3Var.e(j2, new bp4(cp4Var.b, cp4Var.c, z2));
            } else {
                aj3Var.f(j2);
            }
            i = i2 + 1;
            arrayList = arrayList2;
            size = i3;
        }
        return new bp2(aj3Var2, gm2Var);
    }

    public boolean p(i63 i63Var) {
        if (!i63Var.I()) {
            rl2.b("DepthSortedSet.remove called on an unattached node");
        }
        return ((mw5) this.l).remove(i63Var);
    }

    public void q(float f, long j) {
        pl0 pl0VarV = ((kr) this.l).v();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        pl0VarV.n(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        pl0VarV.c(f);
        pl0VarV.n(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0080 A[LOOP:0: B:22:0x004b->B:32:0x0080, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x0083 A[EDGE_INSN: B:51:0x0083->B:33:0x0083 BREAK  A[LOOP:0: B:22:0x004b->B:32:0x0080], SYNTHETIC] */
    public Object r(en0 en0Var, z72 z72Var) {
        rs5 rs5Var;
        dn5 dn5Var;
        if (((g83) this.l) == null) {
            ur4.b("Called runAndWatch on a manager that has been disposed of");
        }
        g83 g83Var = (g83) this.l;
        if ((g83Var instanceof rs5) && (dn5Var = (rs5Var = (rs5) g83Var).f) != null && !dn5Var.equals(en0Var)) {
            os3 os3Var = new os3();
            dn5 dn5Var2 = rs5Var.f;
            if (dn5Var2 == null) {
                ur4.b("promote must only be called when a manager is managing subscriptions for one channel and needs to start managing them for a second");
            }
            eu3 eu3Var = rs5Var.d;
            if (eu3Var != null) {
                Object[] objArr = eu3Var.b;
                long[] jArr = eu3Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    os3Var.w(dn5Var2, objArr[(i << 3) + i3]);
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            }
                            if (i != length) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else {
                Object obj = rs5Var.b;
                obj.getClass();
                os3Var.w(dn5Var2, obj);
            }
            os3Var.b();
            rs5Var.d();
            this.l = os3Var;
        }
        g83 g83Var2 = (g83) this.l;
        g83Var2.getClass();
        jv5 jv5VarU = sv5.h().u(g83Var2.p(en0Var));
        g83Var2.a(en0Var);
        try {
            jv5 jv5VarJ = jv5VarU.j();
            try {
                Object objA = z72Var.a();
                jv5.q(jv5VarJ);
                jv5VarU.c();
                g83Var2.b();
                return objA;
            } catch (Throwable th) {
                jv5.q(jv5VarJ);
                throw th;
            }
        } catch (Throwable th2) {
            jv5VarU.c();
            throw th2;
        }
    }

    public void s(float f, float f2, long j) {
        pl0 pl0VarV = ((kr) this.l).v();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        pl0VarV.n(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        pl0VarV.a(f, f2);
        pl0VarV.n(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    public String toString() {
        switch (this.k) {
            case 1:
                return "Bradford";
            case xb8.e /* 15 */:
                return ((mw5) this.l).toString();
            default:
                return super.toString();
        }
    }

    public void u(zn2 zn2Var) {
        ((Region) this.l).set(zn2Var.a, zn2Var.b, zn2Var.c, zn2Var.d);
    }

    public void v(float f, float f2) {
        ((kr) this.l).v().n(f, f2);
    }

    public void w(int i, Object obj, ld5 ld5Var) {
        bs0 bs0Var = (bs0) this.l;
        bs0Var.B(i, 3);
        ld5Var.h((e1) obj, bs0Var.a);
        bs0Var.B(i, 4);
    }

    public /* synthetic */ d45(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    public d45(Set set) {
        this.k = (byte) 0;
        this.l = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            c45 c45Var = (c45) it.next();
            HashMap map = (HashMap) this.l;
            c45Var.getClass();
            map.put(f41.class, c45Var.a);
        }
    }

    public d45(bs0 bs0Var) {
        this.k = (byte) 9;
        uo2.a("output", bs0Var);
        this.l = bs0Var;
        bs0Var.a = this;
    }

    public d45(boolean z) {
        this.k = (byte) 5;
        this.l = new AtomicBoolean(z);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028 A[PHI: r11
  0x0028: PHI (r11v1 int) = (r11v0 int), (r11v3 int) binds: [B:5:0x0019, B:11:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    public d45(int[] iArr, float[] fArr, float[][] fArr2) {
        int i;
        int i2 = 4;
        this.k = (byte) 4;
        int length = fArr.length - 1;
        gw[][] gwVarArr = new gw[length][];
        int i3 = 1;
        int i4 = 1;
        int i5 = 0;
        while (i5 < length) {
            int i6 = iArr[i5];
            int i7 = 3;
            if (i6 == 0) {
                i = i7;
            } else if (i6 == 1) {
                i3 = 1;
                i = i3;
            } else {
                if (i6 != 2) {
                    if (i6 == 3) {
                        if (i3 != 1) {
                            i3 = 1;
                        }
                        i = i3;
                    } else if (i6 != i2) {
                        i7 = 5;
                        if (i6 != 5) {
                            i = i4;
                        } else {
                            i = i7;
                        }
                    } else {
                        i = i2;
                    }
                }
                i3 = 2;
                i = i3;
            }
            float[] fArr3 = fArr2[i5];
            int i8 = i5 + 1;
            float[] fArr4 = fArr2[i8];
            float f = fArr[i5];
            float f2 = fArr[i8];
            int length2 = (fArr3.length % 2) + (fArr3.length / 2);
            gw[] gwVarArr2 = new gw[length2];
            int i9 = 0;
            while (i9 < length2) {
                int i10 = i9 * 2;
                int i11 = i9;
                int i12 = i10 + 1;
                gwVarArr2[i11] = new gw(i, f, f2, fArr3[i10], fArr3[i12], fArr4[i10], fArr4[i12]);
                i9 = i11 + 1;
            }
            gwVarArr[i5] = gwVarArr2;
            i5 = i8;
            i4 = i;
            i2 = 4;
        }
        this.l = gwVarArr;
    }

    public /* synthetic */ d45(byte b, char c) {
        this.k = b;
    }

    public void c(int i, l3 l3Var, String str, Bundle bundle) {
    }
}
