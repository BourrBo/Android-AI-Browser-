package com.aibrowser.runtime;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ya4 implements hi0, ab4 {
    public static final sl3 s = new sl3(0.001f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);
    public final vh0 k;
    public final mh0 l;
    public final r42 m;
    public final za4 n;
    public List o;
    public float p;
    public float q;
    public final AbstractMap r;

    public ya4(vh0 vh0Var) {
        za4 za4VarK;
        this.q = -1.0f;
        this.k = vh0Var;
        this.r = new HashMap();
        r42 r42VarA = wx5.a(getName());
        this.m = r42VarA;
        vh0 vh0VarI0 = vh0Var.i0(ci0.O1);
        mh0 mh0VarA = null;
        if (vh0VarI0 != null) {
            za4VarK = new za4(vh0VarI0);
        } else {
            za4VarK = r42VarA != null ? t75.k(r42VarA) : null;
        }
        this.n = za4VarK;
        th0 th0VarL0 = vh0Var.l0(ci0.T4);
        if (th0VarL0 != null) {
            try {
                mh0VarA = A(th0VarL0);
                if (mh0VarA.h.isEmpty()) {
                    Log.w("PdfBox-Android", "Invalid ToUnicode CMap in font " + getName());
                    String str = mh0VarA.b;
                    str = str == null ? "" : str;
                    String str2 = mh0VarA.d;
                    String str3 = str2 != null ? str2 : "";
                    th0 th0VarL1 = vh0Var.l0(ci0.x1);
                    if (str.contains("Identity") || str3.contains("Identity") || ci0.p2.equals(th0VarL1) || ci0.q2.equals(th0VarL1)) {
                        mh0VarA = nh0.a(ci0.p2.k);
                        Log.w("PdfBox-Android", "Using predefined identity CMap instead");
                    }
                }
            } catch (IOException e) {
                Log.e("PdfBox-Android", "Could not read ToUnicode CMap in font " + getName(), e);
            }
        }
        this.l = mh0VarA;
    }

    public static mh0 A(th0 th0Var) throws IOException {
        if (th0Var instanceof ci0) {
            return nh0.a(((ci0) th0Var).k);
        }
        ai0 ai0VarF0 = null;
        if (!(th0Var instanceof ki0)) {
            lw.u("Expected Name or Stream");
            return null;
        }
        try {
            ai0VarF0 = ((ki0) th0Var).F0(o91.b);
            ConcurrentHashMap concurrentHashMap = nh0.a;
            return new qh0(0).h(ai0VarF0);
        } finally {
            wk8.b(ai0VarF0);
        }
    }

    public int B(ByteArrayInputStream byteArrayInputStream) {
        return byteArrayInputStream.read();
    }

    public String C(int i) {
        mh0 mh0Var = this.l;
        if (mh0Var == null) {
            return null;
        }
        HashMap map = mh0Var.h;
        String str = mh0Var.b;
        return (str != null && str.startsWith("Identity-") && ((this.k.l0(ci0.T4) instanceof ci0) || map.isEmpty())) ? new String(new char[]{(char) i}) : (String) map.get(Integer.valueOf(i));
    }

    public String E(int i, vb2 vb2Var) {
        return C(i);
    }

    public boolean F() {
        return false;
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        return this.k;
    }

    public sl3 d() {
        return s;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ya4) && ((ya4) obj).k == this.k;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public void i(int i) {
        throw new IllegalStateException("This font was created with subsetting disabled");
    }

    public byte[] k(int i) {
        throw new UnsupportedOperationException("Not implemented: Type3");
    }

    public final byte[] l(String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iCharCount = 0;
        while (iCharCount < str.length()) {
            int iCodePointAt = str.codePointAt(iCharCount);
            byteArrayOutputStream.write(k(iCodePointAt));
            iCharCount += Character.charCount(iCodePointAt);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public float n() {
        float f;
        float f2;
        float f3 = this.p;
        if (f3 != 0.0f) {
            return f3;
        }
        rh0 rh0VarH0 = this.k.h0(ci0.n5);
        if (rh0VarH0 != null) {
            f = 0.0f;
            f2 = 0.0f;
            for (int i = 0; i < rh0VarH0.k.size(); i++) {
                th0 th0VarJ0 = rh0VarH0.j0(i);
                if (th0VarJ0 instanceof ei0) {
                    float fF0 = ((ei0) th0VarJ0).f0();
                    if (fF0 > 0.0f) {
                        f += fF0;
                        f2 += 1.0f;
                    }
                }
            }
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        float f4 = f > 0.0f ? f / f2 : 0.0f;
        this.p = f4;
        return f4;
    }

    public zp6 o(int i) {
        return new zp6(v(i) / 1000.0f, 0.0f);
    }

    public za4 p() {
        return this.n;
    }

    public zp6 q(int i) {
        throw new UnsupportedOperationException("Horizontal fonts have no position vector");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028 A[Catch: Exception -> 0x0026, TryCatch #0 {Exception -> 0x0026, blocks: (B:6:0x000e, B:8:0x001a, B:10:0x001f, B:14:0x002e, B:16:0x0035, B:18:0x003f, B:13:0x0028), top: B:23:0x000e }] */
    public final float r() {
        float f = this.q;
        if (f != -1.0f) {
            return f;
        }
        mh0 mh0Var = this.l;
        if (mh0Var != null) {
            try {
                vh0 vh0Var = this.k;
                if (vh0Var.k.containsKey(ci0.T4)) {
                    int i = mh0Var.l;
                    if (i > -1) {
                        this.q = v(i);
                    }
                } else {
                    this.q = v(32);
                }
            } catch (Exception e) {
                Log.e("PdfBox-Android", "Can't determine the width of the space character, assuming 250", e);
                this.q = 250.0f;
                return 250.0f;
            }
        } else {
            this.q = v(32);
        }
        float f2 = this.q;
        if (f2 > 0.0f) {
            return f2;
        }
        float f3 = f(32);
        this.q = f3;
        if (f3 > 0.0f) {
            return f3;
        }
        float fN = n();
        this.q = fN;
        return fN;
    }

    public float s(int i) {
        throw new UnsupportedOperationException("not supported");
    }

    public String toString() {
        return getClass().getSimpleName() + " " + getName();
    }

    public float u(String str) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(l(str));
        float fV = 0.0f;
        while (byteArrayInputStream.available() > 0) {
            fV += v(B(byteArrayInputStream));
        }
        return fV;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    public float v(int i) {
        int size;
        za4 za4VarP;
        Integer numValueOf = Integer.valueOf(i);
        AbstractMap abstractMap = this.r;
        Float f = (Float) abstractMap.get(numValueOf);
        if (f != null) {
            return f.floatValue();
        }
        ci0 ci0Var = ci0.n5;
        vh0 vh0Var = this.k;
        if (vh0Var.l0(ci0Var) == null) {
            if (vh0Var.k.containsKey(ci0.h3)) {
                int iR0 = vh0Var.r0(ci0.H1, null, -1);
                int iR1 = vh0Var.r0(ci0.J2, null, -1);
                size = x().size();
                int i2 = i - iR0;
                if (size <= 0 && i >= iR0 && i <= iR1 && i2 < size) {
                    Float fValueOf = (Float) x().get(i2);
                    if (fValueOf == null) {
                        fValueOf = Float.valueOf(0.0f);
                    }
                    abstractMap.put(Integer.valueOf(i), fValueOf);
                    return fValueOf.floatValue();
                }
                za4VarP = p();
                if (za4VarP != null) {
                    float fQ0 = za4VarP.k.q0(ci0.h3, 0.0f);
                    abstractMap.put(Integer.valueOf(i), Float.valueOf(fQ0));
                    return fQ0;
                }
            }
        } else {
            int iR2 = vh0Var.r0(ci0.H1, null, -1);
            int iR3 = vh0Var.r0(ci0.J2, null, -1);
            size = x().size();
            int i3 = i - iR2;
            if (size <= 0) {
            }
            za4VarP = p();
            if (za4VarP != null) {
                float fQ1 = za4VarP.k.q0(ci0.h3, 0.0f);
                abstractMap.put(Integer.valueOf(i), Float.valueOf(fQ1));
                return fQ1;
            }
        }
        if (y()) {
            float fS = s(i);
            abstractMap.put(Integer.valueOf(i), Float.valueOf(fS));
            return fS;
        }
        float f2 = f(i);
        abstractMap.put(Integer.valueOf(i), Float.valueOf(f2));
        return f2;
    }

    public final List x() {
        List list = this.o;
        if (list != null) {
            return list;
        }
        rh0 rh0VarH0 = this.k.h0(ci0.n5);
        if (rh0VarH0 == null) {
            List list2 = Collections.EMPTY_LIST;
            this.o = list2;
            return list2;
        }
        ArrayList arrayList = rh0VarH0.k;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            th0 th0VarJ0 = rh0VarH0.j0(i);
            if (th0VarJ0 instanceof ei0) {
                arrayList2.add(Float.valueOf(((ei0) th0VarJ0).f0()));
            } else {
                arrayList2.add(null);
            }
        }
        sh0 sh0Var = new sh0(arrayList2, rh0VarH0);
        this.o = sh0Var;
        return sh0Var;
    }

    public boolean y() {
        return false;
    }

    public boolean z() {
        return false;
    }

    public ya4(String str) {
        this.q = -1.0f;
        vh0 vh0Var = new vh0();
        this.k = vh0Var;
        vh0Var.z0(ci0.Z4, ci0.M1);
        this.l = null;
        r42 r42VarA = wx5.a(str);
        this.m = r42VarA;
        if (r42VarA != null) {
            this.n = t75.k(r42VarA);
            this.r = new ConcurrentHashMap();
        } else {
            lw.n("No AFM for font ".concat(str));
            throw null;
        }
    }

    public ya4() {
        this.q = -1.0f;
        vh0 vh0Var = new vh0();
        this.k = vh0Var;
        vh0Var.z0(ci0.Z4, ci0.M1);
        this.l = null;
        this.n = null;
        this.m = null;
        this.r = new HashMap();
    }
}
