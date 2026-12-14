package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class uo6 {
    public static final c62 a = new c62("kotlin.jvm.JvmStatic");
    public static final String b;

    static {
        StringBuilder sb = new StringBuilder();
        n92 n92Var = n92.d;
        sb.append(n92Var.a.a.a);
        sb.append('.');
        sb.append(n92Var.b);
        b = sb.toString();
    }

    public static final r25 a(Object obj) {
        if (obj instanceof m93) {
            return a(((m93) obj).w());
        }
        if (obj instanceof r25) {
            return (r25) obj;
        }
        if (obj instanceof ek0) {
            ey2 ey2VarS = ((ek0) obj).S();
            if (ey2VarS == obj) {
                ey2VarS = null;
            }
            if (ey2VarS != null) {
                return a(ey2VarS);
            }
        }
        return null;
    }

    public static final u25 b(Object obj) {
        if (obj instanceof u25) {
            return (u25) obj;
        }
        if (obj instanceof j92) {
            ey2 ey2VarS = ((j92) obj).S();
            if (ey2VarS instanceof u25) {
                return (u25) ey2VarS;
            }
        }
        return null;
    }

    public static final w25 c(Object obj) {
        if (obj instanceof m93) {
            return c(((m93) obj).w());
        }
        if (obj instanceof w25) {
            return (w25) obj;
        }
        if (obj instanceof yu4) {
            ey2 ey2VarS = ((yu4) obj).S();
            if (ey2VarS == obj) {
                ey2VarS = null;
            }
            if (ey2VarS != null) {
                return c(ey2VarS);
            }
        }
        return null;
    }

    public static final List d(vm vmVar) {
        Annotation annotationP;
        vmVar.getClass();
        wn<jn> annotations = vmVar.getAnnotations();
        ArrayList arrayList = new ArrayList();
        for (jn jnVar : annotations) {
            qw5 qw5VarD = jnVar.d();
            if (qw5VarD instanceof o15) {
                annotationP = ((o15) qw5VarD).k;
            } else if (qw5VarD instanceof ta5) {
                e25 e25Var = ((ta5) qw5VarD).k;
                q15 q15Var = e25Var instanceof q15 ? (q15) e25Var : null;
                annotationP = q15Var != null ? q15Var.a : null;
            } else {
                annotationP = p(jnVar);
            }
            if (annotationP != null) {
                arrayList.add(annotationP);
            }
        }
        return t(arrayList);
    }

    public static final Class e(Class cls) {
        cls.getClass();
        return Array.newInstance((Class<?>) cls, 0).getClass();
    }

    public static final Object f(Type type) {
        type.getClass();
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (cls.isPrimitive()) {
                if (cls.equals(Boolean.TYPE)) {
                    return Boolean.FALSE;
                }
                if (cls.equals(Character.TYPE)) {
                    return (char) 0;
                }
                if (cls.equals(Byte.TYPE)) {
                    return (byte) 0;
                }
                if (cls.equals(Short.TYPE)) {
                    return (short) 0;
                }
                if (cls.equals(Integer.TYPE)) {
                    return 0;
                }
                if (cls.equals(Float.TYPE)) {
                    return Float.valueOf(0.0f);
                }
                if (cls.equals(Long.TYPE)) {
                    return 0L;
                }
                if (cls.equals(Double.TYPE)) {
                    return Double.valueOf(0.0d);
                }
                if (cls.equals(Void.TYPE)) {
                    lw.r("Parameter with void type is illegal");
                    return null;
                }
                b35.g("Unknown primitive: ", type);
            }
        }
        return null;
    }

    public static final ak0 g(Class cls, jg1 jg1Var, na2 na2Var, ev3 ev3Var, ri1 ri1Var, y30 y30Var, o82 o82Var) {
        List list;
        na2Var.getClass();
        ev3Var.getClass();
        y30Var.getClass();
        ra5 ra5VarA = vq3.a(cls);
        if (na2Var instanceof zv4) {
            list = ((zv4) na2Var).s;
        } else {
            if (!(na2Var instanceof gw4)) {
                lw.i("Unsupported message: ", na2Var);
                return null;
            }
            list = ((gw4) na2Var).s;
        }
        List list2 = list;
        wf1 wf1Var = ra5VarA.a;
        xq3 xq3Var = wf1Var.b;
        cr6 cr6Var = cr6.b;
        list2.getClass();
        return (ak0) o82Var.invoke(new pm3(new xf1(wf1Var, ev3Var, xq3Var, ri1Var, cr6Var, y30Var, jg1Var, null, list2)), na2Var);
    }

    public static final e73 h(ud1 ud1Var) {
        ud1Var.getClass();
        ck0 ck0VarW = ud1Var.W();
        fy2 fy2Var = ud1Var.k;
        if (fy2Var.d == null || !jx1.e(ud1Var)) {
            if (fy2Var.d != null && !jx1.e(ud1Var)) {
                yy2 yy2VarD = ud1Var.D();
                oy2 oy2Var = yy2VarD instanceof oy2 ? (oy2) yy2VarD : null;
                if (oy2Var != null) {
                    return oy2Var.i0().p0();
                }
            } else {
                if (ck0VarW instanceof xz0) {
                    return ((g92) ((xz0) ck0VarW)).t;
                }
                if (ck0VarW.Q() != null) {
                    f91 f91VarQ = ck0VarW.q();
                    f91VarQ.getClass();
                    return ((uq3) f91VarQ).p0();
                }
            }
        }
        return null;
    }

    public static final boolean i(a03 a03Var) {
        a03Var.getClass();
        vy2 vy2VarJ = a03Var.J();
        oy2 oy2Var = vy2VarJ instanceof oy2 ? (oy2) vy2VarJ : null;
        return oy2Var != null && oy2Var.B();
    }

    public static final boolean j(gy2 gy2Var) {
        Method declaredMethod;
        Class<?> componentType;
        Annotation annotation;
        Object objInvoke;
        Class clsM = hw2.m(gy2Var);
        try {
            declaredMethod = clsM.getDeclaredMethod("value", (Class[]) Arrays.copyOf(new Class[0], 0));
        } catch (NoSuchMethodException unused) {
            declaredMethod = null;
        }
        if (declaredMethod != null && (componentType = declaredMethod.getReturnType().getComponentType()) != null && componentType.isAnnotation()) {
            Annotation[] annotations = componentType.getAnnotations();
            annotations.getClass();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    annotation = null;
                    break;
                }
                annotation = annotations[i];
                if (hw2.m(hw2.j(annotation)).getName().equals(sv2.g.a.a)) {
                    break;
                }
                i++;
            }
            if (annotation != null && (objInvoke = hw2.m(hw2.j(annotation)).getMethod("value", null).invoke(annotation, null)) != null) {
                return clsM.equals(objInvoke);
            }
        }
        return false;
    }

    public static final boolean k(a03 a03Var) {
        a03Var.getClass();
        if (a03Var.z()) {
            return true;
        }
        v0 v0Var = (v0) a03Var;
        v0 v0VarT = v0Var.T();
        if (v0VarT != null && k(v0VarT)) {
            return true;
        }
        if (v0Var.w()) {
            return false;
        }
        vy2 vy2VarJ = a03Var.J();
        if (!(vy2VarJ instanceof c03)) {
            return false;
        }
        List upperBounds = ((c03) vy2VarJ).getUpperBounds();
        if (upperBounds.isEmpty()) {
            return false;
        }
        Iterator it = upperBounds.iterator();
        while (it.hasNext()) {
            if (k((a03) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class l(ClassLoader classLoader, aq0 aq0Var, int i) {
        aq0Var.getClass();
        d62 d62Var = aq0Var.a().a;
        String str = d62Var.a;
        Integer numD0 = q06.d0(j06.D0(str, b, str));
        if (numD0 != null) {
            int iIntValue = numD0.intValue();
            k92 k92Var = k92.d;
            return l(classLoader, new aq0(k92Var.a, k92Var.a(iIntValue + 1)), i);
        }
        String str2 = os2.a;
        aq0 aq0VarH = os2.h(d62Var);
        if (aq0VarH == null) {
            aq0VarH = aq0Var;
        }
        if (!aq0VarH.equals(aq0Var)) {
            classLoader = p15.d(nm6.class);
        }
        String str3 = aq0VarH.a.a.a;
        String str4 = aq0VarH.b.a.a;
        if (qp2.o(str3, "kotlin")) {
            switch (str4.hashCode()) {
                case -901856463:
                    if (str4.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (str4.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (str4.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (str4.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (str4.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (str4.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (str4.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (str4.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (str4.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            for (int i2 = 0; i2 < i; i2++) {
                sb.append("[");
            }
            sb.append(hy5.u);
        }
        if (str3.length() > 0) {
            sb.append(str3.concat("."));
        }
        sb.append(q06.Z(str4, '.', '$'));
        if (i > 0) {
            sb.append(";");
        }
        try {
            return Class.forName(sb.toString(), false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static final ba1 m(ClassLoader classLoader, String str, boolean z) {
        Class clsN;
        str.getClass();
        i92 i92VarO = o(str);
        ArrayList<String> arrayList = i92VarO.c;
        ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
        for (String str2 : arrayList) {
            arrayList2.add(n(classLoader, str2, 0, str2.length()));
        }
        if (z) {
            String str3 = i92VarO.b;
            clsN = n(classLoader, str3, 0, str3.length());
        } else {
            clsN = null;
        }
        return new ba1(arrayList2, clsN, (byte) 18);
    }

    public static final Class n(ClassLoader classLoader, String str, int i, int i2) throws ClassNotFoundException {
        char cCharAt = str.charAt(i);
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'L') {
            String strReplace = str.substring(i + 1, i2 - 1).replace('/', '.');
            strReplace.getClass();
            Class<?> clsLoadClass = classLoader.loadClass(strReplace);
            clsLoadClass.getClass();
            return clsLoadClass;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'V') {
            Class cls = Void.TYPE;
            cls.getClass();
            return cls;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == '[') {
            return e(n(classLoader, str, i + 1, i2));
        }
        switch (cCharAt) {
            case 'B':
                return Byte.TYPE;
            case 'C':
                return Character.TYPE;
            case 'D':
                return Double.TYPE;
            default:
                throw new h31("Unknown type prefix in the method signature: ".concat(str));
        }
    }

    public static final i92 o(String str) {
        int iL0;
        str.getClass();
        ArrayList arrayList = new ArrayList();
        int i = 1;
        while (str.charAt(i) != ')') {
            int i2 = i;
            while (str.charAt(i2) == '[') {
                i2++;
            }
            char cCharAt = str.charAt(i2);
            if (j06.g0("VZCBSIFJD", cCharAt)) {
                iL0 = i2 + 1;
            } else {
                if (cCharAt != 'L') {
                    throw new h31("Unknown type prefix in the method signature: ".concat(str));
                }
                iL0 = j06.l0(str, ';', i, 4) + 1;
            }
            arrayList.add(str.substring(i, iL0));
            i = iL0;
        }
        return new i92(str.substring(i + 1), arrayList);
    }

    public static final Annotation p(jn jnVar) {
        uq3 uq3VarD = tf1.d(jnVar);
        Class clsQ = uq3VarD != null ? q(uq3VarD) : null;
        if (clsQ == null) {
            clsQ = null;
        }
        if (clsQ == null) {
            return null;
        }
        Set<Map.Entry> setEntrySet = jnVar.f().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            cv3 cv3Var = (cv3) entry.getKey();
            Object objR = r((rz0) entry.getValue(), p15.d(clsQ));
            gh4 gh4Var = objR != null ? new gh4(cv3Var.b(), objR) : null;
            if (gh4Var != null) {
                arrayList.add(gh4Var);
            }
        }
        return (Annotation) u78.b(clsQ, il3.X(arrayList));
    }

    public static final Class q(uq3 uq3Var) {
        qw5 qw5VarD = uq3Var.d();
        qw5VarD.getClass();
        if (qw5VarD instanceof n33) {
            return ((n33) qw5VarD).k.a;
        }
        if (qw5VarD instanceof ta5) {
            return ((a25) ((ta5) qw5VarD).k).a;
        }
        aq0 aq0VarF = tf1.f(uq3Var);
        if (aq0VarF == null) {
            return null;
        }
        return l(p15.d(uq3Var.getClass()), aq0VarF, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object r(rz0 rz0Var, ClassLoader classLoader) {
        Class clsL;
        if (rz0Var instanceof un) {
            return p((jn) ((un) rz0Var).a);
        }
        int i = 0;
        if (rz0Var instanceof hx) {
            hx hxVar = (hx) rz0Var;
            ok6 ok6Var = hxVar instanceof ok6 ? (ok6) hxVar : null;
            if (ok6Var != null) {
                s43 s43Var = ok6Var.c;
                Object obj = hxVar.a;
                Iterable iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(js0.p0(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(r((rz0) it.next(), classLoader));
                }
                cv3 cv3Var = y23.e;
                pq0 pq0VarA = s43Var.o0().A();
                mt4 mt4VarS = pq0VarA == null ? null : y23.s(pq0VarA);
                switch (mt4VarS == null ? -1 : to6.a[mt4VarS.ordinal()]) {
                    case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                        if (!y23.z(s43Var)) {
                            zu3.g("Not an array type: ", s43Var);
                            return null;
                        }
                        s43 s43VarB = ((zj6) is0.Z0(s43Var.m0())).b();
                        s43VarB.getClass();
                        pq0 pq0VarA2 = s43VarB.o0().A();
                        uq3 uq3Var = pq0VarA2 instanceof uq3 ? (uq3) pq0VarA2 : null;
                        if (uq3Var == null) {
                            lw.i("Not a class type: ", s43VarB);
                            return null;
                        }
                        if (y23.H(s43VarB)) {
                            int size = ((List) obj).size();
                            String[] strArr = new String[size];
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                obj2.getClass();
                                strArr[i] = obj2;
                                i++;
                            }
                            return strArr;
                        }
                        if (y23.b(uq3Var, dy5.Q)) {
                            int size2 = ((List) obj).size();
                            Class[] clsArr = new Class[size2];
                            while (i < size2) {
                                Object obj3 = arrayList.get(i);
                                obj3.getClass();
                                clsArr[i] = obj3;
                                i++;
                            }
                            return clsArr;
                        }
                        aq0 aq0VarF = tf1.f(uq3Var);
                        if (aq0VarF != null && (clsL = l(classLoader, aq0VarF, 0)) != null) {
                            Object objNewInstance = Array.newInstance((Class<?>) clsL, ((List) obj).size());
                            objNewInstance.getClass();
                            Object[] objArr = (Object[]) objNewInstance;
                            int size3 = arrayList.size();
                            while (i < size3) {
                                objArr[i] = arrayList.get(i);
                                i++;
                            }
                            return objArr;
                        }
                        break;
                    case 0:
                    default:
                        bv1.p();
                        return null;
                    case 1:
                        int size4 = ((List) obj).size();
                        boolean[] zArr = new boolean[size4];
                        while (i < size4) {
                            Object obj4 = arrayList.get(i);
                            obj4.getClass();
                            zArr[i] = ((Boolean) obj4).booleanValue();
                            i++;
                        }
                        return zArr;
                    case 2:
                        int size5 = ((List) obj).size();
                        char[] cArr = new char[size5];
                        while (i < size5) {
                            Object obj5 = arrayList.get(i);
                            obj5.getClass();
                            cArr[i] = ((Character) obj5).charValue();
                            i++;
                        }
                        return cArr;
                    case 3:
                        int size6 = ((List) obj).size();
                        byte[] bArr = new byte[size6];
                        while (i < size6) {
                            Object obj6 = arrayList.get(i);
                            obj6.getClass();
                            bArr[i] = ((Byte) obj6).byteValue();
                            i++;
                        }
                        return bArr;
                    case 4:
                        int size7 = ((List) obj).size();
                        short[] sArr = new short[size7];
                        while (i < size7) {
                            Object obj7 = arrayList.get(i);
                            obj7.getClass();
                            sArr[i] = ((Short) obj7).shortValue();
                            i++;
                        }
                        return sArr;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        int size8 = ((List) obj).size();
                        int[] iArr = new int[size8];
                        while (i < size8) {
                            Object obj8 = arrayList.get(i);
                            obj8.getClass();
                            iArr[i] = ((Integer) obj8).intValue();
                            i++;
                        }
                        return iArr;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        int size9 = ((List) obj).size();
                        float[] fArr = new float[size9];
                        while (i < size9) {
                            Object obj9 = arrayList.get(i);
                            obj9.getClass();
                            fArr[i] = ((Float) obj9).floatValue();
                            i++;
                        }
                        return fArr;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        int size10 = ((List) obj).size();
                        long[] jArr = new long[size10];
                        while (i < size10) {
                            Object obj10 = arrayList.get(i);
                            obj10.getClass();
                            jArr[i] = ((Long) obj10).longValue();
                            i++;
                        }
                        return jArr;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        int size11 = ((List) obj).size();
                        double[] dArr = new double[size11];
                        while (i < size11) {
                            Object obj11 = arrayList.get(i);
                            obj11.getClass();
                            dArr[i] = ((Double) obj11).doubleValue();
                            i++;
                        }
                        return dArr;
                }
            }
        } else if (rz0Var instanceof bu1) {
            gh4 gh4Var = (gh4) ((bu1) rz0Var).a;
            aq0 aq0Var = (aq0) gh4Var.k;
            cv3 cv3Var2 = (cv3) gh4Var.l;
            Class clsL2 = l(classLoader, aq0Var, 0);
            if (clsL2 != null) {
                return Enum.valueOf(clsL2, cv3Var2.b());
            }
        } else {
            if (!(rz0Var instanceof sy2)) {
                if ((rz0Var instanceof yu1) || (rz0Var instanceof a14)) {
                    return null;
                }
                return rz0Var.b();
            }
            ry2 ry2Var = (ry2) ((sy2) rz0Var).a;
            if (ry2Var instanceof qy2) {
                dq0 dq0Var = ((qy2) ry2Var).a;
                return l(classLoader, dq0Var.a, dq0Var.b);
            }
            if (!(ry2Var instanceof py2)) {
                bv1.p();
                return null;
            }
            pq0 pq0VarA3 = ((py2) ry2Var).a.o0().A();
            uq3 uq3Var2 = pq0VarA3 instanceof uq3 ? (uq3) pq0VarA3 : null;
            if (uq3Var2 != null) {
                return q(uq3Var2);
            }
        }
        return null;
    }

    public static final a03 s(a03 a03Var) {
        a03Var.getClass();
        vy2 vy2VarJ = a03Var.J();
        oy2 oy2Var = vy2VarJ instanceof oy2 ? (oy2) vy2VarJ : null;
        if (oy2Var != null) {
            return (a03) ((ky2) oy2Var.m.getValue()).l.getValue();
        }
        return null;
    }

    public static final List t(List list) throws IllegalAccessException, InvocationTargetException {
        List listV;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (hw2.m(hw2.j((Annotation) it.next())).getSimpleName().equals("Container")) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        Annotation annotation = (Annotation) it2.next();
                        gy2 gy2VarJ = hw2.j(annotation);
                        Class clsM = hw2.m(gy2VarJ);
                        if (!clsM.getSimpleName().equals("Container") || clsM.getAnnotation(n45.class) == null) {
                            listV = qp2.V(annotation);
                        } else {
                            Object objInvoke = hw2.m(gy2VarJ).getDeclaredMethod("value", null).invoke(annotation, null);
                            objInvoke.getClass();
                            listV = Arrays.asList((Annotation[]) objInvoke);
                            listV.getClass();
                        }
                        ns0.s0(arrayList, listV);
                    }
                    return arrayList;
                }
            }
        }
        return list;
    }
}
