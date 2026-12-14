package com.aibrowser.runtime;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class eh0 implements cn, nn, ar, g56, wa5, wn5, d01, j91 {
    public static final int[] n = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final int[] o = {1, 2, 1};
    public final /* synthetic */ byte k;
    public Object l;
    public Object m;

    public eh0(byte b) {
        this.k = b;
        switch (b) {
            case 2:
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                this.l = ag.r;
                this.m = new WeakReference(null);
                break;
            case 26:
                xy5 xy5VarM = rl3.m(new gh4(Integer.MIN_VALUE, null));
                this.l = xy5VarM;
                this.m = new u95(xy5VarM, (byte) 13);
                break;
            default:
                this.l = null;
                break;
        }
    }

    public static rg0 a0(fg0 fg0Var) throws IOException {
        Double dValueOf;
        rg0 rg0Var = new rg0();
        rg0Var.a = new ArrayList();
        rg0Var.b = null;
        while (true) {
            int iN = fg0Var.n();
            if (iN >= 0 && iN <= 21) {
                rg0Var.b = (ng0) ng0.c.get(iN == 12 ? new mg0(iN, fg0Var.n()) : new mg0(iN));
                return rg0Var;
            }
            if (iN == 28 || iN == 29) {
                rg0Var.a.add(d0(fg0Var, iN));
            } else if (iN == 30) {
                ArrayList arrayList = rg0Var.a;
                StringBuilder sb = new StringBuilder();
                boolean z = false;
                boolean z2 = false;
                boolean z3 = false;
                while (!z) {
                    int iN2 = fg0Var.n();
                    int[] iArr = {iN2 / 16, iN2 % 16};
                    for (int i = 0; i < 2; i++) {
                        int i2 = iArr[i];
                        switch (i2) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                            case lo8.a /* 9 */:
                                sb.append(i2);
                                z2 = false;
                                break;
                            case lo8.b /* 10 */:
                                sb.append(".");
                                break;
                            case 11:
                                if (z3) {
                                    Log.w("PdfBox-Android", "duplicate 'E' ignored after " + ((Object) sb));
                                } else {
                                    sb.append("E");
                                    z2 = true;
                                    z3 = true;
                                }
                                break;
                            case lo8.c /* 12 */:
                                if (z3) {
                                    Log.w("PdfBox-Android", "duplicate 'E-' ignored after " + ((Object) sb));
                                } else {
                                    sb.append("E-");
                                    z2 = true;
                                    z3 = true;
                                }
                                break;
                            case 13:
                                break;
                            case 14:
                                sb.append("-");
                                break;
                            case xb8.e /* 15 */:
                                z = true;
                                break;
                            default:
                                lw.n(ps4.h(i2, "illegal nibble "));
                                return null;
                        }
                    }
                }
                if (z2) {
                    sb.append(sb4.R0);
                }
                if (sb.length() == 0) {
                    dValueOf = Double.valueOf(0.0d);
                } else {
                    try {
                        dValueOf = Double.valueOf(sb.toString());
                    } catch (NumberFormatException e) {
                        throw new IOException(e);
                    }
                }
                arrayList.add(dValueOf);
            } else {
                if (iN < 32 || iN > 254) {
                    lw.u(ps4.h(iN, "invalid DICT data b0 byte: "));
                    return null;
                }
                rg0Var.a.add(d0(fg0Var, iN));
            }
        }
    }

    public static byte[][] b0(fg0 fg0Var) throws IOException {
        int[] iArrC0 = c0(fg0Var);
        if (iArrC0 == null) {
            return null;
        }
        int length = iArrC0.length - 1;
        byte[][] bArr = new byte[length][];
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            bArr[i] = fg0Var.k(iArrC0[i2] - iArrC0[i]);
            i = i2;
        }
        return bArr;
    }

    public static int[] c0(fg0 fg0Var) throws IOException {
        int iO = fg0Var.o();
        if (iO == 0) {
            return null;
        }
        int iS = fg0Var.s();
        int[] iArr = new int[iO + 1];
        for (int i = 0; i <= iO; i++) {
            int iN = 0;
            for (int i2 = 0; i2 < iS; i2++) {
                iN = (iN << 8) | fg0Var.n();
            }
            if (iN > ((byte[]) fg0Var.m).length) {
                lw.u(ps4.i("illegal offset value ", iN, " in CFF font"));
                return null;
            }
            iArr[i] = iN;
        }
        return iArr;
    }

    public static Integer d0(fg0 fg0Var, int i) {
        if (i == 28) {
            return Integer.valueOf((short) fg0Var.o());
        }
        if (i == 29) {
            return Integer.valueOf(fg0Var.l());
        }
        if (i >= 32 && i <= 246) {
            return Integer.valueOf(i - 139);
        }
        if (i >= 247 && i <= 250) {
            return Integer.valueOf(((i - 247) * 256) + fg0Var.n() + 108);
        }
        if (i < 251 || i > 254) {
            zu3.m();
            return null;
        }
        return Integer.valueOf((((-(i - 251)) * 256) - fg0Var.n()) - 108);
    }

    public static LinkedHashMap e0(sg0 sg0Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(17);
        linkedHashMap.put("BlueValues", sg0Var.c("BlueValues"));
        linkedHashMap.put("OtherBlues", sg0Var.c("OtherBlues"));
        linkedHashMap.put("FamilyBlues", sg0Var.c("FamilyBlues"));
        linkedHashMap.put("FamilyOtherBlues", sg0Var.c("FamilyOtherBlues"));
        linkedHashMap.put("BlueScale", sg0Var.e(Double.valueOf(0.039625d), "BlueScale"));
        linkedHashMap.put("BlueShift", sg0Var.e(7, "BlueShift"));
        linkedHashMap.put("BlueFuzz", sg0Var.e(1, "BlueFuzz"));
        linkedHashMap.put("StdHW", sg0Var.e(null, "StdHW"));
        linkedHashMap.put("StdVW", sg0Var.e(null, "StdVW"));
        linkedHashMap.put("StemSnapH", sg0Var.c("StemSnapH"));
        linkedHashMap.put("StemSnapV", sg0Var.c("StemSnapV"));
        linkedHashMap.put("ForceBold", sg0Var.b("ForceBold"));
        linkedHashMap.put("LanguageGroup", sg0Var.e(0, "LanguageGroup"));
        linkedHashMap.put("ExpansionFactor", sg0Var.e(Double.valueOf(0.06d), "ExpansionFactor"));
        linkedHashMap.put("initialRandomSeed", sg0Var.e(0, "initialRandomSeed"));
        linkedHashMap.put("defaultWidthX", sg0Var.e(0, "defaultWidthX"));
        linkedHashMap.put("nominalWidthX", sg0Var.e(0, "nominalWidthX"));
        return linkedHashMap;
    }

    public static String[] g0(fg0 fg0Var) throws IOException {
        int[] iArrC0 = c0(fg0Var);
        if (iArrC0 == null) {
            return null;
        }
        int length = iArrC0.length - 1;
        String[] strArr = new String[length];
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            int i3 = iArrC0[i2] - iArrC0[i];
            if (i3 < 0) {
                StringBuilder sbQ = ps4.q("Negative index data length + ", i3, " at ", i, ": offsets[");
                sbQ.append(i2);
                sbQ.append("]=");
                sbQ.append(iArrC0[i2]);
                sbQ.append(", offsets[");
                sbQ.append(i);
                sbQ.append("]=");
                sbQ.append(iArrC0[i]);
                throw new IOException(sbQ.toString());
            }
            strArr[i] = new String(fg0Var.k(i3), io0.a);
            i = i2;
        }
        return strArr;
    }

    public static v55 j0(t55 t55Var, zh2 zh2Var, long j) throws IOException {
        t45 t45Var = t55Var.k;
        v55 v55Var = t55Var.q;
        zh2 zh2Var2 = t45Var.a;
        if (qp2.o(zh2Var2.a, "https") && qp2.o(zh2Var2.a, zh2Var.a) && qp2.o(zh2Var2.d, zh2Var.d) && zh2Var2.e == zh2Var.e && t55Var.A && v55Var.a() <= j) {
            return v55Var;
        }
        lw.u("Connector returned an invalid, unsuccessful, or oversized response.");
        return null;
    }

    public static eh0 p0(ContentCaptureSession contentCaptureSession, View view) {
        return new eh0(contentCaptureSession, view, (byte) 27);
    }

    public boolean A(rz0 rz0Var, s43 s43Var, dv4 dv4Var) {
        xq3 xq3Var = (xq3) this.l;
        cv4 cv4Var = dv4Var.m;
        int i = cv4Var == null ? -1 : ln.a[cv4Var.ordinal()];
        if (i != 10) {
            if (i != 13) {
                return qp2.o(rz0Var.a(xq3Var), s43Var);
            }
            if (rz0Var instanceof hx) {
                Object obj = ((hx) rz0Var).a;
                if (((List) obj).size() == dv4Var.u.size()) {
                    s43 s43VarG = xq3Var.f().g(s43Var);
                    if (s43VarG != null) {
                        Iterable iterableP = qp2.P((Collection) obj);
                        if ((iterableP instanceof Collection) && ((Collection) iterableP).isEmpty()) {
                            return true;
                        }
                        Iterator it = iterableP.iterator();
                        while (((xn2) it).m) {
                            int iNextInt = ((rn2) it).nextInt();
                            rz0 rz0Var2 = (rz0) ((List) obj).get(iNextInt);
                            dv4 dv4Var2 = (dv4) dv4Var.u.get(iNextInt);
                            dv4Var2.getClass();
                            if (!A(rz0Var2, s43VarG, dv4Var2)) {
                            }
                        }
                        return true;
                    }
                }
            }
            zu3.g("Deserialized ArrayValue should have the same number of elements as the original array value: ", rz0Var);
            return false;
        }
        pq0 pq0VarA = s43Var.o0().A();
        uq3 uq3Var = pq0VarA instanceof uq3 ? (uq3) pq0VarA : null;
        if (uq3Var == null) {
            return true;
        }
        cv3 cv3Var = y23.e;
        if (y23.b(uq3Var, dy5.Q)) {
            return true;
        }
        return false;
    }

    public String B(zh2 zh2Var, long j, fg5 fg5Var) throws IOException {
        rr rrVar = new rr((byte) 6);
        rrVar.l = zh2Var;
        rrVar.g("Accept", "application/json");
        rrVar.e();
        String str = fg5Var.a;
        if (str != null) {
            rrVar.g("Authorization", "Bearer ".concat(str));
        }
        t45 t45Var = new t45(rrVar);
        Set set = fg5Var.b;
        r34 r34Var = (r34) this.l;
        if (!set.isEmpty()) {
            LinkedHashSet<String> linkedHashSetN = bt7.N(bt7.M(set));
            if (linkedHashSetN == null) {
                lw.n("Required value was null.");
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (String str2 : linkedHashSetN) {
                String str3 = zh2Var.d;
                str3.getClass();
                arrayList.add(new xm0(str3, new String[]{str2}[0]));
            }
            ym0 ym0Var = new ym0(is0.n1(arrayList), null);
            r34Var.getClass();
            q34 q34Var = new q34(r34Var);
            if (!ym0Var.equals(q34Var.w)) {
                q34Var.F = null;
            }
            q34Var.w = ym0Var;
            r34Var = new r34(q34Var);
        }
        r34Var.getClass();
        t55 t55VarE = new sz4(r34Var, t45Var).e();
        try {
            wd0 wd0VarW = j0(t55VarE, zh2Var, j).W();
            wd0VarW.I(1 + j);
            if (wd0VarW.q().l > j) {
                throw new IOException("Connector response is too large.");
            }
            String strO = wd0VarW.O();
            t55VarE.close();
            return strO;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                t60.r(t55VarE, th);
                throw th2;
            }
        }
    }

    @Override // com.aibrowser.runtime.j91
    public Object C(zu4 zu4Var, Object obj) {
        return h(zu4Var, obj);
    }

    @Override // com.aibrowser.runtime.j91
    public Object D(j2 j2Var, Object obj) {
        return null;
    }

    public void E() {
        ((ContentCaptureSession) this.l).notifyViewsDisappeared(((View) this.m).getAutofillId(), new long[]{Long.MIN_VALUE});
    }

    public Object F(gy2 gy2Var, ArrayList arrayList) {
        Object a65Var;
        Object a65Var2;
        Object objPutIfAbsent;
        switch (this.k) {
            case 23:
                Object obj = ((jq0) this.m).get(hw2.m(gy2Var));
                obj.getClass();
                ju3 ju3Var = (ju3) obj;
                Object ci4Var = ju3Var.a.get();
                if (ci4Var == null) {
                    synchronized (ju3Var) {
                        ci4Var = ju3Var.a.get();
                        if (ci4Var == null) {
                            ci4Var = new ci4();
                            ju3Var.a = new SoftReference(ci4Var);
                        }
                    }
                }
                ci4 ci4Var2 = (ci4) ci4Var;
                ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new i03((a03) it.next()));
                }
                ConcurrentHashMap concurrentHashMap = ci4Var2.a;
                Object obj2 = concurrentHashMap.get(arrayList2);
                if (obj2 == null) {
                    try {
                        a65Var = (zz2) ((o82) this.l).invoke(gy2Var, arrayList);
                    } catch (Throwable th) {
                        a65Var = new a65(th);
                    }
                    b65 b65Var = new b65(a65Var);
                    Object objPutIfAbsent2 = concurrentHashMap.putIfAbsent(arrayList2, b65Var);
                    obj2 = objPutIfAbsent2 == null ? b65Var : objPutIfAbsent2;
                    break;
                }
                return ((b65) obj2).k;
            default:
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) this.m;
                Class clsM = hw2.m(gy2Var);
                Object ci4Var3 = concurrentHashMap2.get(clsM);
                if (ci4Var3 == null && (objPutIfAbsent = concurrentHashMap2.putIfAbsent(clsM, (ci4Var3 = new ci4()))) != null) {
                    ci4Var3 = objPutIfAbsent;
                }
                ci4 ci4Var4 = (ci4) ci4Var3;
                ArrayList arrayList3 = new ArrayList(js0.p0(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(new i03((a03) it2.next()));
                }
                ConcurrentHashMap concurrentHashMap3 = ci4Var4.a;
                Object obj3 = concurrentHashMap3.get(arrayList3);
                if (obj3 == null) {
                    try {
                        a65Var2 = (zz2) ((o82) this.l).invoke(gy2Var, arrayList);
                    } catch (Throwable th2) {
                        a65Var2 = new a65(th2);
                    }
                    b65 b65Var2 = new b65(a65Var2);
                    Object objPutIfAbsent3 = concurrentHashMap3.putIfAbsent(arrayList3, b65Var2);
                    obj3 = objPutIfAbsent3 == null ? b65Var2 : objPutIfAbsent3;
                    break;
                }
                return ((b65) obj3).k;
        }
    }

    public KeyListener G(KeyListener keyListener) {
        if ((keyListener instanceof NumberKeyListener) || (keyListener instanceof qp1)) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new qp1(keyListener);
    }

    public String H(sg0 sg0Var, String str) {
        rg0 rg0VarD = sg0Var.d(str);
        if (rg0VarD == null || !rg0VarD.b()) {
            return null;
        }
        return f0(rg0VarD.a(0).intValue());
    }

    public boolean I(yz2 yz2Var, Object obj) {
        yz2Var.getClass();
        zz1 zz1Var = (zz1) this.m;
        return ((((Number) ((iz2) this.l).get(obj)).intValue() >>> zz1Var.a) & ((1 << zz1Var.b) - 1)) == zz1Var.c;
    }

    @Override // com.aibrowser.runtime.j91
    public Object J(vu4 vu4Var, Object obj) {
        return h(vu4Var, obj);
    }

    @Override // com.aibrowser.runtime.j91
    public Object K(e73 e73Var, Object obj) {
        return null;
    }

    @Override // com.aibrowser.runtime.j91
    public Object L(uq3 uq3Var, Object obj) {
        return null;
    }

    public ArrayList M(List list, List list2, ev3 ev3Var) {
        if (list.isEmpty()) {
            list = list2 == null ? lq1.k : list2;
        }
        ArrayList arrayList = new ArrayList(js0.p0(list, 10));
        for (gv4 gv4Var : list) {
            gv4Var.getClass();
            ev3Var.getClass();
            arrayList.add(((eh0) this.m).z(gv4Var, ev3Var));
        }
        return arrayList;
    }

    public void N(AttributeSet attributeSet, int i) {
        boolean z = true;
        switch (this.k) {
            case 1:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.l;
                os5 os5VarJ = os5.j(absSeekBar.getContext(), attributeSet, n, i);
                Drawable drawableE = os5VarJ.e(0);
                if (drawableE != null) {
                    if (drawableE instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) drawableE;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable drawableO0 = o0(animationDrawable.getFrame(i2), true);
                            drawableO0.setLevel(10000);
                            animationDrawable2.addFrame(drawableO0, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        drawableE = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(drawableE);
                }
                Drawable drawableE2 = os5VarJ.e(1);
                if (drawableE2 != null) {
                    absSeekBar.setProgressDrawable(o0(drawableE2, false));
                }
                os5VarJ.l();
                return;
            default:
                TypedArray typedArrayObtainStyledAttributes = ((EditText) this.l).getContext().obtainStyledAttributes(attributeSet, jy4.i, i, 0);
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(14)) {
                        z = typedArrayObtainStyledAttributes.getBoolean(14, true);
                        break;
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    m0(z);
                    return;
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public AutofillId O(long j) {
        return ((ContentCaptureSession) this.l).newAutofillId(((View) this.m).getAutofillId(), j);
    }

    public ln3 P(AutofillId autofillId, long j) {
        return new ln3(((ContentCaptureSession) this.l).newVirtualViewStructure(autofillId, j), (byte) 18);
    }

    @Override // com.aibrowser.runtime.j91
    public Object Q(up6 up6Var, Object obj) {
        return null;
    }

    public void R(ViewStructure viewStructure) {
        ((ContentCaptureSession) this.l).notifyViewAppeared(viewStructure);
    }

    public void S(AutofillId autofillId) {
        ((ContentCaptureSession) this.l).notifyViewDisappeared(autofillId);
    }

    public void T(AutofillId autofillId, String str) {
        ((ContentCaptureSession) this.l).notifyViewTextChanged(autofillId, str);
    }

    public np1 U(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        u95 u95Var = (u95) this.m;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            ba1 ba1Var = (ba1) u95Var.l;
            if (!(inputConnection instanceof np1)) {
                inputConnection = new np1(editorInfo, inputConnection, (EditText) ba1Var.l);
            }
            inputConnection2 = inputConnection;
        }
        return (np1) inputConnection2;
    }

    public void V(p4 p4Var) {
        o oVar = (o) this.l;
        ((ActionMode.Callback) oVar.l).onDestroyActionMode(oVar.v(p4Var));
        wp wpVar = (wp) this.m;
        if (wpVar.F != null) {
            wpVar.v.getDecorView().removeCallbacks(wpVar.G);
        }
        if (wpVar.E != null) {
            rs6 rs6Var = wpVar.H;
            if (rs6Var != null) {
                rs6Var.b();
            }
            rs6 rs6VarA = xr6.a(wpVar.E);
            rs6VarA.a(0.0f);
            wpVar.H = rs6VarA;
            rs6VarA.d(new qp(this, (byte) 2));
        }
        wpVar.D = null;
        ViewGroup viewGroup = wpVar.J;
        WeakHashMap weakHashMap = xr6.a;
        viewGroup.requestApplyInsets();
        wpVar.K();
    }

    public boolean W(p4 p4Var, Menu menu) {
        ViewGroup viewGroup = ((wp) this.m).J;
        WeakHashMap weakHashMap = xr6.a;
        viewGroup.requestApplyInsets();
        o oVar = (o) this.l;
        ActionMode.Callback callback = (ActionMode.Callback) oVar.l;
        z16 z16VarV = oVar.v(p4Var);
        tr5 tr5Var = (tr5) oVar.o;
        Menu go3Var = (Menu) tr5Var.get(menu);
        if (go3Var == null) {
            go3Var = new go3((Context) oVar.n, (gn3) menu);
            tr5Var.put(menu, go3Var);
        }
        return callback.onPrepareActionMode(z16VarV, go3Var);
    }

    public void X(z42 z42Var) {
        rg rgVar = (rg) this.m;
        fr2 fr2Var = (fr2) this.l;
        int i = z42Var.b;
        if (i == 0) {
            rgVar.execute(new j4((byte) 2, fr2Var, z42Var.a, false));
        } else {
            rgVar.execute(new ia(fr2Var, i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [com.aibrowser.runtime.sg0] */
    /* JADX WARN: Type inference failed for: r16v3, types: [java.lang.Number, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v62, types: [com.aibrowser.runtime.eg0, com.aibrowser.runtime.vg0] */
    /* JADX WARN: Type inference failed for: r1v63 */
    /* JADX WARN: Type inference failed for: r1v64, types: [com.aibrowser.runtime.eg0, com.aibrowser.runtime.yg0] */
    /* JADX WARN: Type inference failed for: r45v0, types: [com.aibrowser.runtime.eh0] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.aibrowser.runtime.lg0] */
    /* JADX WARN: Type inference failed for: r9v4, types: [com.aibrowser.runtime.eg0] */
    /* JADX WARN: Type inference failed for: r9v5, types: [com.aibrowser.runtime.eg0] */
    public ArrayList Y(byte[] bArr, og0 og0Var) throws IOException {
        ?? r16;
        kg0 hh0Var;
        int i;
        Double d;
        ?? ug0Var;
        gg0 gg0Var;
        int i2;
        LinkedHashMap linkedHashMap;
        mi8 mi8Var;
        int i3;
        ?? vg0Var;
        String str;
        String str2;
        fg0 fg0Var = new fg0(bArr);
        int i4 = 4;
        String str3 = new String(fg0Var.k(4), io0.a);
        boolean z = false;
        int i5 = 0;
        if ("OTTO".equals(str3)) {
            short sO = (short) fg0Var.o();
            fg0Var.o();
            fg0Var.o();
            fg0Var.o();
            int i6 = 0;
            while (true) {
                if (i6 >= sO) {
                    lw.u("CFF tag not found in this OpenType font.");
                    return null;
                }
                String str4 = new String(fg0Var.k(4), io0.a);
                fg0Var.o();
                fg0Var.o();
                long jO = (fg0Var.o() << 16) | fg0Var.o();
                long jO2 = (fg0Var.o() << 16) | fg0Var.o();
                if ("CFF ".equals(str4)) {
                    fg0Var = new fg0(Arrays.copyOfRange(bArr, (int) jO, (int) (jO + jO2)));
                    break;
                }
                i6++;
            }
        } else {
            if ("ttcf".equals(str3)) {
                lw.u("True Type Collection fonts are not supported.");
                return null;
            }
            if ("\u0000\u0001\u0000\u0000".equals(str3)) {
                lw.u("OpenType fonts containing a true type font are not supported.");
                return null;
            }
            fg0Var.l = 0;
        }
        fg0Var.n();
        fg0Var.n();
        fg0Var.n();
        fg0Var.s();
        String[] strArrG0 = g0(fg0Var);
        if (strArrG0 == null) {
            lw.u("Name index missing in CFF font");
            return null;
        }
        byte[][] bArrB0 = b0(fg0Var);
        this.l = g0(fg0Var);
        byte[][] bArrB1 = b0(fg0Var);
        ArrayList arrayList = new ArrayList(strArrG0.length);
        int i7 = 0;
        while (i7 < strArrG0.length) {
            String str5 = strArrG0[i7];
            byte[] bArr2 = bArrB0[i7];
            Double dValueOf = Double.valueOf(0.001d);
            Double dValueOf2 = Double.valueOf(0.0d);
            Integer numValueOf = Integer.valueOf(i5);
            fg0 fg0Var2 = new fg0(bArr2);
            ?? sg0Var = new sg0();
            int i8 = i4;
            ?? r6 = z;
            while (true) {
                r16 = r6;
                if (fg0Var2.l >= ((byte[]) fg0Var2.m).length) {
                    break;
                }
                rg0 rg0VarA0 = a0(fg0Var2);
                ng0 ng0Var = rg0VarA0.b;
                if (ng0Var != null) {
                    sg0Var.l.put(ng0Var.b, rg0VarA0);
                }
                r6 = r16;
            }
            if (sg0Var.d("SyntheticBase") != null) {
                lw.u("Synthetic Fonts are not supported");
                return r16;
            }
            boolean z2 = sg0Var.d("ROS") != null;
            if (z2) {
                dg0 dg0Var = new dg0();
                rg0 rg0VarD = sg0Var.d("ROS");
                if (rg0VarD == null || rg0VarD.a.size() < 3) {
                    lw.u("ROS entry must have 3 elements");
                    return r16;
                }
                dg0Var.p = f0(rg0VarD.a(0).intValue());
                dg0Var.q = f0(rg0VarD.a(1).intValue());
                dg0Var.r = rg0VarD.a(2).intValue();
                hh0Var = dg0Var;
            } else {
                hh0Var = new hh0();
            }
            this.m = str5;
            hh0Var.k = str5;
            hh0Var.b("version", H(sg0Var, "version"));
            hh0Var.b("Notice", H(sg0Var, "Notice"));
            hh0Var.b("Copyright", H(sg0Var, "Copyright"));
            hh0Var.b("FullName", H(sg0Var, "FullName"));
            hh0Var.b("FamilyName", H(sg0Var, "FamilyName"));
            hh0Var.b("Weight", H(sg0Var, "Weight"));
            hh0Var.b("isFixedPitch", sg0Var.b("isFixedPitch"));
            hh0Var.b("ItalicAngle", sg0Var.e(numValueOf, "ItalicAngle"));
            hh0Var.b("UnderlinePosition", sg0Var.e(-100, "UnderlinePosition"));
            hh0Var.b("UnderlineThickness", sg0Var.e(50, "UnderlineThickness"));
            hh0Var.b("PaintType", sg0Var.e(numValueOf, "PaintType"));
            hh0Var.b("CharstringType", sg0Var.e(2, "CharstringType"));
            Number[] numberArr = new Number[6];
            numberArr[0] = dValueOf;
            numberArr[1] = dValueOf2;
            numberArr[2] = dValueOf2;
            numberArr[3] = dValueOf;
            numberArr[i8] = dValueOf2;
            numberArr[5] = dValueOf2;
            String str6 = "FontMatrix";
            hh0Var.b("FontMatrix", sg0Var.a("FontMatrix", Arrays.asList(numberArr)));
            hh0Var.b("UniqueID", sg0Var.e(r16, "UniqueID"));
            Number[] numberArr2 = new Number[i8];
            numberArr2[0] = numValueOf;
            numberArr2[1] = numValueOf;
            numberArr2[2] = numValueOf;
            numberArr2[3] = numValueOf;
            List listAsList = Arrays.asList(numberArr2);
            String str7 = "FontBBox";
            hh0Var.b("FontBBox", sg0Var.a("FontBBox", listAsList));
            hh0Var.b("StrokeWidth", sg0Var.e(numValueOf, "StrokeWidth"));
            byte[][] bArr3 = bArrB0;
            hh0Var.b("XUID", sg0Var.a("XUID", null));
            rg0 rg0VarD2 = sg0Var.d("CharStrings");
            if (rg0VarD2 == null || !rg0VarD2.b()) {
                lw.u("CharStrings is missing or empty");
                return null;
            }
            fg0Var.l = rg0VarD2.a(0).intValue();
            byte[][] bArrB2 = b0(fg0Var);
            if (bArrB2 == null) {
                lw.u("CharStringsIndex is missing");
                return null;
            }
            rg0 rg0VarD3 = sg0Var.d("charset");
            if (rg0VarD3 == null || !rg0VarD3.b()) {
                str6 = "FontMatrix";
                bArrB1 = bArrB1;
                arrayList = arrayList;
                i = i7;
                str7 = "FontBBox";
                d = dValueOf;
                dValueOf2 = dValueOf2;
                if (z2) {
                    int length = bArrB2.length;
                    ug0Var = new ug0(true);
                    ug0Var.a(0, 0);
                    for (int i9 = 1; i9 <= length; i9++) {
                        ug0Var.a(i9, i9);
                    }
                } else {
                    ug0Var = lg0.h;
                }
            } else {
                i = i7;
                int iIntValue = rg0VarD3.a(0).intValue();
                if (!z2 && iIntValue == 0) {
                    ug0Var = lg0.h;
                } else if (!z2 && iIntValue == 1) {
                    ug0Var = hg0.h;
                } else if (z2 || iIntValue != 2) {
                    fg0Var.l = iIntValue;
                    int length2 = bArrB2.length;
                    int iN = fg0Var.n();
                    if (iN != 0) {
                        d = dValueOf;
                        if (iN == 1) {
                            vg0Var = new yg0(z2);
                            vg0Var.g = iN;
                            if (z2) {
                                vg0Var.a(0, 0);
                                vg0Var.h = new ArrayList();
                            } else {
                                vg0Var.b(0, ".notdef", 0);
                            }
                            int i10 = 1;
                            while (i10 < length2) {
                                int iO = fg0Var.o();
                                int iN2 = fg0Var.n();
                                if (z2) {
                                    vg0Var.h.add(new dh0(i10, iO, iN2));
                                } else {
                                    for (int i11 = 0; i11 < iN2 + 1; i11++) {
                                        int i12 = iO + i11;
                                        vg0Var.b(i10 + i11, f0(i12), i12);
                                    }
                                }
                                i10 = i10 + iN2 + 1;
                            }
                        } else {
                            if (iN != 2) {
                                lw.u(ps4.h(iN, "Incorrect charset format "));
                                return null;
                            }
                            ah0 ah0Var = new ah0(z2);
                            ah0Var.g = iN;
                            if (z2) {
                                ah0Var.a(0, 0);
                                ah0Var.h = new ArrayList();
                            } else {
                                ah0Var.b(0, ".notdef", 0);
                            }
                            int i13 = 1;
                            while (i13 < length2) {
                                Double d2 = dValueOf2;
                                int iO2 = fg0Var.o();
                                ArrayList arrayList2 = arrayList;
                                int iO3 = fg0Var.o();
                                if (z2) {
                                    str = str6;
                                    str2 = str7;
                                    ah0Var.h.add(new dh0(i13, iO2, iO3));
                                } else {
                                    int i14 = 0;
                                    while (true) {
                                        str = str6;
                                        if (i14 >= iO3 + 1) {
                                            break;
                                        }
                                        int i15 = iO2 + i14;
                                        int i16 = i14;
                                        ah0Var.b(i13 + i16, f0(i15), i15);
                                        i14 = i16 + 1;
                                        str6 = str;
                                        str7 = str7;
                                    }
                                    str2 = str7;
                                }
                                i13 = i13 + iO3 + 1;
                                dValueOf2 = d2;
                                arrayList = arrayList2;
                                bArrB1 = bArrB1;
                                str6 = str;
                                str7 = str2;
                            }
                            str6 = str6;
                            bArrB1 = bArrB1;
                            arrayList = arrayList;
                            str7 = str7;
                            dValueOf2 = dValueOf2;
                            ug0Var = ah0Var;
                        }
                    } else {
                        d = dValueOf;
                        vg0Var = new vg0(z2);
                        vg0Var.g = iN;
                        if (z2) {
                            vg0Var.a(0, 0);
                        } else {
                            vg0Var.b(0, ".notdef", 0);
                        }
                        for (int i17 = 1; i17 < length2; i17++) {
                            int iO4 = fg0Var.o();
                            if (z2) {
                                vg0Var.a(i17, iO4);
                            } else {
                                vg0Var.b(i17, f0(iO4), iO4);
                            }
                        }
                    }
                    ug0Var = vg0Var;
                } else {
                    ug0Var = jg0.h;
                }
                str6 = "FontMatrix";
                bArrB1 = bArrB1;
                arrayList = arrayList;
                str7 = "FontBBox";
                d = dValueOf;
                dValueOf2 = dValueOf2;
            }
            hh0Var.m = ug0Var;
            hh0Var.n = bArrB2;
            String str8 = hy5.l;
            if (z2) {
                dg0 dg0Var2 = (dg0) hh0Var;
                int length3 = bArrB2.length;
                rg0 rg0VarD4 = sg0Var.d("FDArray");
                if (rg0VarD4 == null || !rg0VarD4.b()) {
                    lw.u("FDArray is missing for a CIDKeyed Font.");
                    return null;
                }
                fg0Var.l = rg0VarD4.a(0).intValue();
                byte[][] bArrB3 = b0(fg0Var);
                if (bArrB3 == null) {
                    lw.u("Font dict index is missing for a CIDKeyed Font");
                    return null;
                }
                LinkedList linkedList = new LinkedList();
                LinkedList linkedList2 = new LinkedList();
                int length4 = bArrB3.length;
                int i18 = 0;
                while (i18 < length4) {
                    fg0 fg0Var3 = new fg0(bArrB3[i18]);
                    sg0 sg0Var2 = new sg0();
                    byte[][] bArr4 = bArrB3;
                    while (true) {
                        i3 = length4;
                        if (fg0Var3.l >= ((byte[]) fg0Var3.m).length) {
                            break;
                        }
                        rg0 rg0VarA1 = a0(fg0Var3);
                        ng0 ng0Var2 = rg0VarA1.b;
                        if (ng0Var2 != null) {
                            sg0Var2.l.put(ng0Var2.b, rg0VarA1);
                        }
                        length4 = i3;
                        i18 = i18;
                    }
                    int i19 = i18;
                    rg0 rg0VarD5 = sg0Var2.d(str8);
                    if (rg0VarD5 == null || rg0VarD5.a.size() < 2) {
                        lw.u("Font DICT invalid without \"Private\" entry");
                        return null;
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(4);
                    linkedHashMap2.put("FontName", H(sg0Var2, "FontName"));
                    linkedHashMap2.put("FontType", sg0Var2.e(numValueOf, "FontType"));
                    String str9 = str7;
                    String str10 = str8;
                    linkedHashMap2.put(str9, sg0Var2.a(str9, null));
                    String str11 = str6;
                    linkedHashMap2.put(str11, sg0Var2.a(str11, null));
                    linkedList2.add(linkedHashMap2);
                    int iIntValue2 = rg0VarD5.a(1).intValue();
                    fg0Var.l = iIntValue2;
                    int iIntValue3 = rg0VarD5.a(0).intValue();
                    sg0 sg0Var3 = new sg0();
                    int i20 = fg0Var.l + iIntValue3;
                    while (fg0Var.l < i20) {
                        rg0 rg0VarA2 = a0(fg0Var);
                        int i21 = iIntValue2;
                        ng0 ng0Var3 = rg0VarA2.b;
                        if (ng0Var3 != null) {
                            sg0Var3.l.put(ng0Var3.b, rg0VarA2);
                        }
                        iIntValue2 = i21;
                        str9 = str9;
                    }
                    int i22 = iIntValue2;
                    String str12 = str9;
                    LinkedHashMap linkedHashMapE0 = e0(sg0Var3);
                    linkedList.add(linkedHashMapE0);
                    Number numberE = sg0Var3.e(numValueOf, "Subrs");
                    if (numberE instanceof Integer) {
                        Integer num = (Integer) numberE;
                        if (num.intValue() > 0) {
                            fg0Var.l = num.intValue() + i22;
                            linkedHashMapE0.put("Subrs", b0(fg0Var));
                        }
                    }
                    i18 = i19 + 1;
                    str6 = str11;
                    bArrB3 = bArr4;
                    str8 = str10;
                    length4 = i3;
                    str7 = str12;
                }
                String str13 = str6;
                rg0 rg0VarD6 = sg0Var.d("FDSelect");
                if (rg0VarD6 == null || !rg0VarD6.b()) {
                    lw.u("FDSelect is missing or empty");
                    return null;
                }
                fg0Var.l = rg0VarD6.a(0).intValue();
                int iN3 = fg0Var.n();
                if (iN3 == 0) {
                    xg0 xg0Var = new xg0();
                    xg0Var.a = new int[length3];
                    int i23 = 0;
                    while (true) {
                        int[] iArr = xg0Var.a;
                        if (i23 >= iArr.length) {
                            break;
                        }
                        iArr[i23] = fg0Var.n();
                        i23++;
                    }
                    mi8Var = xg0Var;
                } else {
                    if (iN3 != 3) {
                        zu3.m();
                        return null;
                    }
                    bh0 bh0Var = new bh0();
                    bh0Var.a = iN3;
                    int iO5 = fg0Var.o();
                    bh0Var.b = iO5;
                    bh0Var.c = new ch0[iO5];
                    for (int i24 = 0; i24 < bh0Var.b; i24++) {
                        ch0 ch0Var = new ch0();
                        ch0Var.b = fg0Var.o();
                        ch0Var.c = fg0Var.n();
                        bh0Var.c[i24] = ch0Var;
                    }
                    bh0Var.d = fg0Var.o();
                    mi8Var = bh0Var;
                }
                dg0Var2.s = linkedList;
                dg0Var2.t = mi8Var;
                List list = (linkedList2.isEmpty() || !((Map) linkedList2.get(0)).containsKey(str13)) ? null : (List) ((Map) linkedList2.get(0)).get(str13);
                List listA = sg0Var.a(str13, null);
                if (listA != null) {
                    i2 = 0;
                    if (list != null) {
                        double dDoubleValue = ((Number) listA.get(0)).doubleValue();
                        double dDoubleValue2 = ((Number) listA.get(1)).doubleValue();
                        double dDoubleValue3 = ((Number) listA.get(2)).doubleValue();
                        double dDoubleValue4 = ((Number) listA.get(3)).doubleValue();
                        double dDoubleValue5 = ((Number) listA.get(4)).doubleValue();
                        double dDoubleValue6 = ((Number) listA.get(5)).doubleValue();
                        double dDoubleValue7 = ((Number) list.get(0)).doubleValue();
                        double dDoubleValue8 = ((Number) list.get(1)).doubleValue();
                        double dDoubleValue9 = ((Number) list.get(2)).doubleValue();
                        double dDoubleValue10 = ((Number) list.get(3)).doubleValue();
                        double dDoubleValue11 = ((Number) list.get(4)).doubleValue();
                        double dDoubleValue12 = ((Number) list.get(5)).doubleValue();
                        listA.set(0, Double.valueOf((dDoubleValue2 * dDoubleValue9) + (dDoubleValue * dDoubleValue7)));
                        listA.set(1, Double.valueOf((dDoubleValue2 * dDoubleValue4) + (dDoubleValue * dDoubleValue8)));
                        listA.set(2, Double.valueOf((dDoubleValue4 * dDoubleValue9) + (dDoubleValue3 * dDoubleValue7)));
                        listA.set(3, Double.valueOf((dDoubleValue4 * dDoubleValue10) + (dDoubleValue3 * dDoubleValue8)));
                        listA.set(4, Double.valueOf((dDoubleValue9 * dDoubleValue6) + (dDoubleValue7 * dDoubleValue5) + dDoubleValue11));
                        listA.set(5, Double.valueOf((dDoubleValue6 * dDoubleValue10) + (dDoubleValue5 * dDoubleValue8) + dDoubleValue12));
                        i2 = 0;
                    }
                } else if (list != null) {
                    hh0Var.b(str13, list);
                    i2 = 0;
                } else {
                    i2 = 0;
                    hh0Var.b(str13, sg0Var.a(str13, Arrays.asList(d, dValueOf2, dValueOf2, d, dValueOf2, dValueOf2)));
                }
                hh0Var.o = bArrB1;
                ArrayList arrayList3 = arrayList;
                arrayList3.add(hh0Var);
                i7 = i + 1;
                bArrB1 = bArrB1;
                arrayList = arrayList3;
                i5 = i2;
                strArrG0 = strArrG0;
                bArrB0 = bArr3;
                i4 = 4;
                z = false;
            } else {
                hh0 hh0Var2 = (hh0) hh0Var;
                rg0 rg0VarD7 = sg0Var.d("Encoding");
                int iIntValue4 = (rg0VarD7 == null || !rg0VarD7.b()) ? 0 : rg0VarD7.a(0).intValue();
                if (iIntValue4 == 0) {
                    gg0Var = fh0.c;
                } else if (iIntValue4 != 1) {
                    fg0Var.l = iIntValue4;
                    int iN4 = fg0Var.n();
                    int i25 = iN4 & 127;
                    if (i25 == 0) {
                        wg0 wg0Var = new wg0((byte) 3);
                        wg0Var.d = iN4;
                        wg0Var.e = fg0Var.n();
                        wg0Var.c(0, ".notdef");
                        for (int i26 = 1; i26 <= wg0Var.e; i26++) {
                            wg0Var.c(fg0Var.n(), f0(ug0Var.e(i26)));
                        }
                        gg0Var = wg0Var;
                        if ((iN4 & 128) != 0) {
                            h0(fg0Var, wg0Var);
                            gg0Var = wg0Var;
                        }
                    } else {
                        if (i25 != 1) {
                            lw.u(ps4.h(i25, "Invalid encoding base format "));
                            return null;
                        }
                        zg0 zg0Var = new zg0((byte) 3);
                        zg0Var.d = iN4;
                        zg0Var.e = fg0Var.n();
                        zg0Var.c(0, ".notdef");
                        int i27 = 1;
                        for (int i28 = 0; i28 < zg0Var.e; i28++) {
                            int iN5 = fg0Var.n();
                            int iN6 = fg0Var.n();
                            for (int i29 = 0; i29 <= iN6; i29++) {
                                zg0Var.c(iN5 + i29, f0(ug0Var.e(i27)));
                                i27++;
                            }
                        }
                        gg0Var = zg0Var;
                        if ((iN4 & 128) != 0) {
                            h0(fg0Var, zg0Var);
                            gg0Var = zg0Var;
                        }
                    }
                } else {
                    gg0Var = ig0.c;
                }
                hh0Var2.q = gg0Var;
                rg0 rg0VarD8 = sg0Var.d(hy5.l);
                if (rg0VarD8 == null || rg0VarD8.a.size() < 2) {
                    bv1.u("Private dictionary entry missing for font ", hh0Var2.k);
                    return null;
                }
                int iIntValue5 = rg0VarD8.a(1).intValue();
                fg0Var.l = iIntValue5;
                i2 = 0;
                int iIntValue6 = rg0VarD8.a(0).intValue();
                sg0 sg0Var4 = new sg0();
                int i30 = fg0Var.l + iIntValue6;
                while (fg0Var.l < i30) {
                    rg0 rg0VarA3 = a0(fg0Var);
                    ng0 ng0Var4 = rg0VarA3.b;
                    if (ng0Var4 != null) {
                        sg0Var4.l.put(ng0Var4.b, rg0VarA3);
                    }
                }
                Iterator it = e0(sg0Var4).entrySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    linkedHashMap = hh0Var2.p;
                    if (!zHasNext) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    String str14 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        linkedHashMap.put(str14, value);
                    }
                }
                Number numberE2 = sg0Var4.e(numValueOf, "Subrs");
                if (numberE2 instanceof Integer) {
                    Integer num2 = (Integer) numberE2;
                    if (num2.intValue() > 0) {
                        fg0Var.l = num2.intValue() + iIntValue5;
                        byte[][] bArrB4 = b0(fg0Var);
                        if (bArrB4 != null) {
                            linkedHashMap.put("Subrs", bArrB4);
                        }
                    }
                }
            }
            hh0Var.o = bArrB1;
            ArrayList arrayList4 = arrayList;
            arrayList4.add(hh0Var);
            i7 = i + 1;
            bArrB1 = bArrB1;
            arrayList = arrayList4;
            i5 = i2;
            strArrG0 = strArrG0;
            bArrB0 = bArr3;
            i4 = 4;
            z = false;
        }
        return arrayList;
    }

    public void Z(byte[] bArr) throws IOException {
        if (bArr.length < 18) {
            lw.u("PFB header missing");
            return;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        this.l = new byte[bArr.length - 18];
        this.m = new int[3];
        int i = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            if (byteArrayInputStream.read() != 128) {
                lw.u("Start marker missing");
                return;
            }
            if (byteArrayInputStream.read() != o[i2]) {
                lw.u("Incorrect record type");
                return;
            }
            int i3 = byteArrayInputStream.read() + (byteArrayInputStream.read() << 8) + (byteArrayInputStream.read() << 16) + (byteArrayInputStream.read() << 24);
            if (i3 < 0) {
                lw.u(ps4.h(i3, "PFB record size is negative: "));
                return;
            }
            ((int[]) this.m)[i2] = i3;
            byte[] bArr2 = (byte[]) this.l;
            if (i >= bArr2.length) {
                throw new EOFException("attempted to read past EOF");
            }
            if (i3 > bArr2.length - i) {
                StringBuilder sbQ = ps4.q("attempted to read ", i3, " bytes at position ", i, " into array of size ");
                sbQ.append(((byte[]) this.l).length);
                sbQ.append(", but only space for ");
                sbQ.append(((byte[]) this.l).length - i);
                sbQ.append(" bytes left");
                throw new EOFException(sbQ.toString());
            }
            int i4 = byteArrayInputStream.read(bArr2, i, i3);
            if (i4 < 0) {
                bv1.b();
                return;
            }
            i += i4;
        }
    }

    @Override // com.aibrowser.runtime.j91
    public Object a(je4 je4Var, Object obj) {
        return null;
    }

    @Override // com.aibrowser.runtime.nn
    public List b(ix4 ix4Var, d1 d1Var, int i) {
        String str;
        ev3 ev3Var = ix4Var.a;
        if (i == 0) {
            throw null;
        }
        if (d1Var instanceof zv4) {
            List list = ((zv4) d1Var).F;
            list.getClass();
            return M(list, null, ev3Var);
        }
        if (!(d1Var instanceof gw4)) {
            lw.i("Unknown message: ", d1Var);
            return null;
        }
        int iX = ps4.x(i);
        if (iX == 1 || iX == 2 || iX == 3) {
            List list2 = ((gw4) d1Var).H;
            list2.getClass();
            return M(list2, null, ev3Var);
        }
        if (i == 1) {
            str = "FUNCTION";
        } else if (i == 2) {
            str = "PROPERTY";
        } else if (i != 3) {
            str = i != 4 ? "null" : "PROPERTY_SETTER";
        } else {
            str = "PROPERTY_GETTER";
        }
        throw new IllegalStateException("Unsupported callable kind with property proto for receiver annotations: ".concat(str).toString());
    }

    @Override // com.aibrowser.runtime.j91
    public Object c(rb3 rb3Var, Object obj) {
        return null;
    }

    @Override // com.aibrowser.runtime.j91
    public Object d(qp0 qp0Var, Object obj) {
        return h(qp0Var, obj);
    }

    @Override // com.aibrowser.runtime.nn
    public List e(ix4 ix4Var, gw4 gw4Var) {
        List list = gw4Var.J;
        list.getClass();
        return M(list, null, ix4Var.a);
    }

    @Override // com.aibrowser.runtime.nn
    public List f(ix4 ix4Var, uv4 uv4Var) {
        ix4Var.getClass();
        List list = uv4Var.o;
        list.getClass();
        return M(list, (List) uv4Var.k(((ie0) this.l).h), ix4Var.a);
    }

    public String f0(int i) throws IOException {
        int i2;
        if (i < 0) {
            lw.u("Invalid negative index when reading a string");
            return null;
        }
        if (i <= 390) {
            return tk7.a[i];
        }
        String[] strArr = (String[]) this.l;
        return (strArr == null || (i2 = i + (-391)) >= strArr.length) ? ps4.h(i, "SID") : strArr[i2];
    }

    @Override // com.aibrowser.runtime.nn
    public List g(ix4 ix4Var, d1 d1Var, int i, int i2, zw4 zw4Var) {
        if (i == 0) {
            throw null;
        }
        zw4Var.getClass();
        List list = zw4Var.t;
        list.getClass();
        return M(list, (List) zw4Var.k(((ie0) this.l).j), ix4Var.a);
    }

    @Override // com.aibrowser.runtime.j91
    public Object h(e92 e92Var, Object obj) {
        return new wd1((yy2) this.l, e92Var);
    }

    public void h0(fg0 fg0Var, qg0 qg0Var) throws IOException {
        qg0Var.c = new pg0[fg0Var.n()];
        for (int i = 0; i < qg0Var.c.length; i++) {
            pg0 pg0Var = new pg0((byte) 0);
            pg0Var.b = fg0Var.n();
            int iO = fg0Var.o();
            pg0Var.c = iO;
            f0(iO);
            qg0Var.c[i] = pg0Var;
            qg0Var.c(pg0Var.b, f0(pg0Var.c));
        }
    }

    @Override // com.aibrowser.runtime.wn5
    public zz2 i(gy2 gy2Var) {
        Object obj = ((jq0) this.m).get(hw2.m(gy2Var));
        obj.getClass();
        ju3 ju3Var = (ju3) obj;
        Object yi0Var = ju3Var.a.get();
        if (yi0Var == null) {
            synchronized (ju3Var) {
                yi0Var = ju3Var.a.get();
                if (yi0Var == null) {
                    yi0Var = new yi0((zz2) ((k82) this.l).A(gy2Var));
                    ju3Var.a = new SoftReference(yi0Var);
                }
            }
        }
        return ((yi0) yi0Var).a;
    }

    public InputMethodManager i0() {
        InputMethodManager inputMethodManager = (InputMethodManager) this.m;
        if (inputMethodManager != null) {
            return inputMethodManager;
        }
        Object systemService = ((View) this.l).getContext().getSystemService("input_method");
        systemService.getClass();
        InputMethodManager inputMethodManager2 = (InputMethodManager) systemService;
        this.m = inputMethodManager2;
        return inputMethodManager2;
    }

    @Override // com.aibrowser.runtime.j91
    public Object j(uu4 uu4Var, Object obj) {
        int i;
        yy2 yy2Var = (yy2) this.m;
        List listA0 = uu4Var.a0();
        listA0.getClass();
        if (listA0.isEmpty()) {
            i = (uu4Var.D != null ? 1 : 0) + (uu4Var.E != null ? 1 : 0);
        } else {
            i = -1;
        }
        if (uu4Var.p) {
            if (i == -1) {
                return new ee1(yy2Var, uu4Var, fy2.j);
            }
            if (i == 0) {
                return new yd1(yy2Var, uu4Var, fy2.j);
            }
            if (i == 1) {
                return new ae1(yy2Var, uu4Var, fy2.j);
            }
            if (i == 2) {
                return new ce1(yy2Var, uu4Var, fy2.j);
            }
        } else {
            if (i == -1) {
                return new ze1(yy2Var, uu4Var, fy2.j);
            }
            if (i == 0) {
                return new qe1(yy2Var, uu4Var, fy2.j);
            }
            if (i == 1) {
                return new te1(yy2Var, uu4Var, fy2.j);
            }
            if (i == 2) {
                return new we1(yy2Var, uu4Var, fy2.j);
            }
        }
        bv1.y("Unsupported property: ", uu4Var);
        return null;
    }

    @Override // com.aibrowser.runtime.nn
    public List k(ix4 ix4Var, d1 d1Var, int i, int i2, zw4 zw4Var) {
        if (i == 0) {
            throw null;
        }
        List listG = zw4Var != null ? g(ix4Var, d1Var, i, i2, zw4Var) : null;
        return listG == null ? lq1.k : listG;
    }

    public rz0 k0(s43 s43Var, dv4 dv4Var, ev3 ev3Var) {
        dv4Var.getClass();
        ev3Var.getClass();
        boolean zBooleanValue = d02.S.d(dv4Var.w).booleanValue();
        cv4 cv4Var = dv4Var.m;
        switch (cv4Var == null ? -1 : ln.a[cv4Var.ordinal()]) {
            case 1:
                byte b = (byte) dv4Var.n;
                return zBooleanValue ? new jl6(b) : new yf0(b);
            case 2:
                return new eo0(Character.valueOf((char) dv4Var.n));
            case 3:
                short s = (short) dv4Var.n;
                return zBooleanValue ? new jl6(s) : new cr5(s);
            case 4:
                int i = (int) dv4Var.n;
                return zBooleanValue ? new jl6(i) : new io2(i);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                long j = dv4Var.n;
                return zBooleanValue ? new jl6(j) : new bj3(j);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new g60(dv4Var.o);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return new g60(dv4Var.p);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return new g60(Boolean.valueOf(dv4Var.n != 0));
            case lo8.a /* 9 */:
                return new i06(ev3Var.getString(dv4Var.q));
            case lo8.b /* 10 */:
                return new sy2(or8.a(ev3Var, dv4Var.r), dv4Var.v);
            case 11:
                return new bu1(or8.a(ev3Var, dv4Var.r), cv3.d(ev3Var.getString(dv4Var.s)));
            case lo8.c /* 12 */:
                gv4 gv4Var = dv4Var.t;
                gv4Var.getClass();
                return new un((Object) z(gv4Var, ev3Var));
            case 13:
                List<dv4> list = dv4Var.u;
                list.getClass();
                ArrayList arrayList = new ArrayList(js0.p0(list, 10));
                for (dv4 dv4Var2 : list) {
                    zr5 zr5VarE = ((xq3) this.l).f().e();
                    dv4Var2.getClass();
                    arrayList.add(k0(zr5VarE, dv4Var2, ev3Var));
                }
                return new ok6(arrayList, s43Var);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + dv4Var.m + " (expected " + s43Var + ')').toString());
        }
    }

    @Override // com.aibrowser.runtime.j91
    public Object l(vg1 vg1Var, Object obj) {
        return null;
    }

    public void l0(Object obj) {
        xy5 xy5Var = (xy5) this.l;
        xy5Var.j(null, new gh4(Integer.valueOf(((Number) ((gh4) xy5Var.getValue()).k).intValue() + 1), obj));
    }

    @Override // com.aibrowser.runtime.nn
    public ArrayList m(rw4 rw4Var, ev3 ev3Var) {
        rw4Var.getClass();
        ev3Var.getClass();
        List list = rw4Var.B;
        list.getClass();
        return M(list, (List) rw4Var.k(((ie0) this.l).k), ev3Var);
    }

    public void m0(boolean z) {
        zp1 zp1Var = (zp1) ((ba1) ((u95) this.m).l).m;
        if (zp1Var.m != z) {
            if (zp1Var.l != null) {
                fp1 fp1VarA = fp1.a();
                yp1 yp1Var = zp1Var.l;
                fp1VarA.getClass();
                et2.l("initCallback cannot be null", yp1Var);
                ReentrantReadWriteLock reentrantReadWriteLock = fp1VarA.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    fp1VarA.b.remove(yp1Var);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            zp1Var.m = z;
            if (z) {
                zp1.a(zp1Var.k, fp1.a().c());
            }
        }
    }

    @Override // com.aibrowser.runtime.nn
    public List n(ix4 ix4Var, gw4 gw4Var) {
        List list = gw4Var.I;
        list.getClass();
        return M(list, null, ix4Var.a);
    }

    @Override // com.aibrowser.runtime.j91
    public Object o(yq3 yq3Var, Object obj) {
        return null;
    }

    public Drawable o0(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.m) == null) {
                this.m = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = o0(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
            layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
            layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
            layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
            layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
            layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
            layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
            layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
            layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
            layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
        }
        return layerDrawable2;
    }

    @Override // com.aibrowser.runtime.g56
    public void onStart(ni2 ni2Var) {
        dh4 dh4VarJ;
        yi2 yi2Var = (yi2) this.l;
        cy cyVar = (cy) this.m;
        dh4 dh4VarA = ni2Var != null ? cl8.a(ni2Var, yi2Var.a) : null;
        if (dh4VarA == null && ((Boolean) ji8.a(yi2Var, bn7.a)).booleanValue() && (dh4VarJ = cyVar.j()) != null) {
            dh4VarA = dh4VarJ;
        }
        cyVar.n(new yx(dh4VarA));
    }

    @Override // com.aibrowser.runtime.nn
    public ArrayList p(ww4 ww4Var, ev3 ev3Var) {
        ww4Var.getClass();
        ev3Var.getClass();
        List list = ww4Var.u;
        list.getClass();
        return M(list, (List) ww4Var.k(((ie0) this.l).l), ev3Var);
    }

    @Override // com.aibrowser.runtime.wa5
    public va5 q(String str) {
        FileChannel fileChannel;
        FileChannel fileChannel2;
        str.getClass();
        xl3 xl3Var = (xl3) this.m;
        if (!str.equals(":memory:")) {
            str = ((m71) xl3Var.c).a.getDatabasePath(str).getAbsolutePath();
            str.getClass();
        }
        boolean z = true;
        qv1 qv1Var = new qv1(str, (xl3Var.a || xl3Var.b || str.equals(":memory:")) ? false : true);
        ReentrantLock reentrantLock = qv1Var.a;
        reentrantLock.lock();
        ba1 ba1Var = qv1Var.b;
        if (ba1Var != null) {
            try {
                ba1Var.w();
            } catch (Throwable th) {
                th = th;
                z = false;
            }
        }
        try {
            try {
                if (xl3Var.b) {
                    throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
                }
                va5 va5VarQ = ((wa5) this.l).q(str);
                if (xl3Var.a) {
                    xl3.b(va5VarQ);
                    if (((m71) xl3Var.c).g == w75.l) {
                        ir7.h(va5VarQ, "PRAGMA synchronous = NORMAL");
                    } else {
                        ir7.h(va5VarQ, "PRAGMA synchronous = FULL");
                    }
                    ((m85) xl3Var.d).d(va5VarQ);
                } else {
                    try {
                        xl3Var.b = true;
                        xl3Var.c(va5VarQ);
                        xl3Var.b = false;
                    } catch (Throwable th2) {
                        xl3Var.b = false;
                        throw th2;
                    }
                }
                if (ba1Var != null && (fileChannel2 = (FileChannel) ba1Var.m) != null) {
                    try {
                        fileChannel2.close();
                        ba1Var.m = null;
                    } catch (Throwable th3) {
                        ba1Var.m = null;
                        throw th3;
                    }
                }
                reentrantLock.unlock();
                return va5VarQ;
            } catch (Throwable th4) {
                if (ba1Var != null && (fileChannel = (FileChannel) ba1Var.m) != null) {
                    try {
                        fileChannel.close();
                    } finally {
                        ba1Var.m = null;
                    }
                }
                throw th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        th = th5;
        try {
            if (z) {
                throw th;
            }
            throw new IllegalStateException("Unable to open database '" + str + "'. Was a proper path / name used in Room's database builder?", th);
        } catch (Throwable th6) {
            reentrantLock.unlock();
            throw th6;
        }
    }

    @Override // com.aibrowser.runtime.cn
    public Object r(ix4 ix4Var, gw4 gw4Var, s43 s43Var) {
        dv4 dv4Var = (dv4) fm7.a(gw4Var, ((ie0) this.l).i);
        if (dv4Var == null) {
            return null;
        }
        return ((eh0) this.m).k0(s43Var, dv4Var, ix4Var.a);
    }

    @Override // com.aibrowser.runtime.nn
    public List s(ix4 ix4Var, d1 d1Var, int i) {
        ie0 ie0Var = (ie0) this.l;
        ev3 ev3Var = ix4Var.a;
        if (i == 0) {
            throw null;
        }
        if (d1Var instanceof mv4) {
            mv4 mv4Var = (mv4) d1Var;
            List list = mv4Var.r;
            list.getClass();
            return M(list, (List) mv4Var.k(ie0Var.b), ev3Var);
        }
        if (d1Var instanceof zv4) {
            zv4 zv4Var = (zv4) d1Var;
            List list2 = zv4Var.E;
            list2.getClass();
            return M(list2, (List) zv4Var.k(ie0Var.d), ev3Var);
        }
        if (!(d1Var instanceof gw4)) {
            lw.i("Unknown message: ", d1Var);
            return null;
        }
        int iX = ps4.x(i);
        if (iX == 1) {
            gw4 gw4Var = (gw4) d1Var;
            List list3 = gw4Var.E;
            list3.getClass();
            return M(list3, (List) gw4Var.k(ie0Var.e), ev3Var);
        }
        if (iX == 2) {
            gw4 gw4Var2 = (gw4) d1Var;
            List list4 = gw4Var2.F;
            list4.getClass();
            return M(list4, (List) gw4Var2.k(ie0Var.f), ev3Var);
        }
        if (iX != 3) {
            lw.r("Unsupported callable kind with property proto");
            return null;
        }
        gw4 gw4Var3 = (gw4) d1Var;
        List list5 = gw4Var3.G;
        list5.getClass();
        return M(list5, (List) gw4Var3.k(ie0Var.g), ev3Var);
    }

    @Override // com.aibrowser.runtime.cn
    public Object t(ix4 ix4Var, gw4 gw4Var, s43 s43Var) {
        return null;
    }

    public String toString() {
        switch (this.k) {
            case 0:
                StringBuilder sb = new StringBuilder(eh0.class.getSimpleName());
                sb.append("[");
                return ps4.n(sb, (String) this.m, "]");
            case 21:
                StringBuilder sb2 = new StringBuilder("ChangeList(changes=[");
                nu3 nu3Var = (nu3) this.l;
                Object[] objArr = nu3Var.k;
                int i = nu3Var.m;
                for (int i2 = 0; i2 < i; i2++) {
                    cn0 cn0Var = (cn0) objArr[i2];
                    int i3 = cn0Var.c;
                    int i4 = cn0Var.d;
                    int i5 = cn0Var.a;
                    int i6 = cn0Var.b;
                    StringBuilder sbQ = ps4.q("(", i3, ",", i4, ")->(");
                    sbQ.append(i5);
                    sbQ.append(",");
                    sbQ.append(i6);
                    sbQ.append(")");
                    sb2.append(sbQ.toString());
                    if (i2 < ((nu3) this.l).m - 1) {
                        sb2.append(", ");
                    }
                }
                sb2.append("])");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    @Override // com.aibrowser.runtime.wa5
    public boolean u() {
        return ((wa5) this.l).u();
    }

    @Override // com.aibrowser.runtime.nn
    public List w(gx4 gx4Var) {
        gx4Var.getClass();
        jv4 jv4Var = gx4Var.d;
        List list = jv4Var.J;
        list.getClass();
        return M(list, (List) jv4Var.k(((ie0) this.l).c), gx4Var.a);
    }

    public void x(cn0 cn0Var, int i, int i2, int i3, boolean z) {
        int i4;
        nu3 nu3Var = (nu3) this.m;
        int i5 = nu3Var.m;
        boolean z2 = true;
        if (i5 == 0) {
            i4 = 0;
        } else if (i5 == 0) {
            zu3.n("MutableVector is empty.");
            return;
        } else {
            cn0 cn0Var2 = (cn0) nu3Var.k[i5 - 1];
            i4 = cn0Var2.b - cn0Var2.d;
        }
        if (cn0Var == null) {
            int i6 = i - i4;
            cn0Var = new cn0(z, i, i2 + i3, i6, (i2 - i) + i6);
        } else {
            if (!cn0Var.e && !z) {
                z2 = false;
            }
            cn0Var.e = z2;
            if (cn0Var.a > i) {
                cn0Var.a = i;
                cn0Var.c = i;
            }
            int i7 = cn0Var.b;
            if (i2 > i7) {
                int i8 = i7 - cn0Var.d;
                cn0Var.b = i2;
                cn0Var.d = i2 - i8;
            } else {
                i2 = i7;
            }
            cn0Var.b = i2 + i3;
        }
        nu3Var.b(cn0Var);
    }

    public void y() {
        ((nu3) this.l).g();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00f7  */
    public kn z(gv4 gv4Var, ev3 ev3Var) {
        Map mapX;
        gv4Var.getClass();
        ev3Var.getClass();
        uq3 uq3VarC = yi8.c((xq3) this.l, or8.a(ev3Var, gv4Var.m), (o) this.m);
        if (gv4Var.n.size() == 0 || xu1.f(uq3VarC)) {
            mapX = mq1.k;
        } else {
            int i = rf1.a;
            if (rf1.l(uq3VarC, cq0.o)) {
                Collection collectionB = uq3VarC.B();
                collectionB.getClass();
                qp0 qp0Var = (qp0) is0.a1(collectionB);
                if (qp0Var != null) {
                    List listK = qp0Var.K();
                    listK.getClass();
                    int iT = il3.T(js0.p0(listK, 10));
                    if (iT < 16) {
                        iT = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iT);
                    for (Object obj : listK) {
                        linkedHashMap.put(((up6) obj).getName(), obj);
                    }
                    List<ev4> list = gv4Var.n;
                    list.getClass();
                    ArrayList arrayList = new ArrayList();
                    for (ev4 ev4Var : list) {
                        ev4Var.getClass();
                        up6 up6Var = (up6) linkedHashMap.get(cv3.d(ev3Var.getString(ev4Var.m)));
                        Object gh4Var = null;
                        if (up6Var != null) {
                            cv3 cv3VarD = cv3.d(ev3Var.getString(ev4Var.m));
                            s43 type = up6Var.getType();
                            type.getClass();
                            dv4 dv4Var = ev4Var.n;
                            dv4Var.getClass();
                            rz0 rz0VarK0 = k0(type, dv4Var, ev3Var);
                            gh4Var = A(rz0VarK0, type, dv4Var) ? rz0VarK0 : null;
                            if (gh4Var == null) {
                                gh4Var = new yu1("Unexpected argument value: actual type " + dv4Var.m + " != expected type " + type);
                            }
                            gh4Var = new gh4(cv3VarD, gh4Var);
                        }
                        if (gh4Var != null) {
                            arrayList.add(gh4Var);
                        }
                    }
                    mapX = il3.X(arrayList);
                } else {
                    mapX = mq1.k;
                }
            } else {
                mapX = mq1.k;
            }
        }
        return new kn(uq3VarC.Z(), mapX, qw5.h);
    }

    public void n0() {
    }

    @Override // com.aibrowser.runtime.g56
    public void onError(ni2 ni2Var) {
    }

    @Override // com.aibrowser.runtime.g56
    public void onSuccess(ni2 ni2Var) {
    }

    public void v(int i, float f) {
    }

    public /* synthetic */ eh0(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }

    public eh0(String str, oz6 oz6Var, qe0 qe0Var) {
        this.k = (byte) 10;
        this.m = str;
        this.l = oz6Var;
    }

    public eh0(wj2 wj2Var, oz5 oz5Var) {
        this.k = (byte) 6;
        wj2Var.getClass();
        this.l = wj2Var;
        this.m = oz5Var;
    }

    public eh0(xq3 xq3Var, o oVar, ie0 ie0Var) {
        this.k = (byte) 8;
        xq3Var.getClass();
        ie0Var.getClass();
        this.l = ie0Var;
        this.m = new eh0(xq3Var, oVar);
    }

    public eh0(yy2 yy2Var) {
        this.k = (byte) 28;
        yy2Var.getClass();
        this.l = yy2Var;
        this.m = yy2Var;
    }

    public eh0(eh0 eh0Var) {
        nu3 nu3Var;
        this.k = (byte) 21;
        this.l = new nu3(0, new cn0[16]);
        this.m = new nu3(0, new cn0[16]);
        if (eh0Var == null || (nu3Var = (nu3) eh0Var.l) == null) {
            return;
        }
        Object[] objArr = nu3Var.k;
        int i = nu3Var.m;
        for (int i2 = 0; i2 < i; i2++) {
            cn0 cn0Var = (cn0) objArr[i2];
            ((nu3) this.l).b(new cn0(cn0Var.e, cn0Var.a, cn0Var.b, cn0Var.c, cn0Var.d));
        }
    }

    public eh0(iz2 iz2Var, zz1 zz1Var) {
        this.k = (byte) 18;
        this.l = iz2Var;
        this.m = zz1Var;
        if (zz1Var.b == 1 && zz1Var.c == 1) {
            return;
        }
        lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var, " was passed"));
        throw null;
    }

    public /* synthetic */ eh0(View view, byte b) {
        this.k = b;
        this.l = view;
    }

    public eh0(xq3 xq3Var, o oVar) {
        this.k = (byte) 9;
        xq3Var.getClass();
        oVar.getClass();
        this.l = xq3Var;
        this.m = oVar;
    }

    public eh0(k82 k82Var) {
        this.k = (byte) 22;
        this.l = k82Var;
        this.m = new jq0();
    }

    public eh0(EditText editText) {
        this.k = (byte) 12;
        this.l = editText;
        this.m = new u95(editText);
    }

    public eh0(xl3 xl3Var, wa5 wa5Var) {
        this.k = (byte) 17;
        wa5Var.getClass();
        this.m = xl3Var;
        this.l = wa5Var;
    }

    public eh0(r34 r34Var, wr1 wr1Var) {
        this.k = (byte) 29;
        r34Var.getClass();
        wr1Var.getClass();
        this.l = r34Var;
        this.m = wr1Var;
    }

    public eh0(o40 o40Var) {
        this.k = (byte) 16;
        this.m = o40Var;
    }

    public eh0(lc lcVar, HashMap map, HashMap map2) {
        this.k = (byte) 3;
        this.l = lcVar;
        this.m = map;
    }

    public eh0(o82 o82Var, byte b) {
        this.k = b;
        switch (b) {
            case 25:
                this.l = o82Var;
                this.m = new ConcurrentHashMap();
                break;
            default:
                this.l = o82Var;
                this.m = new jq0();
                break;
        }
    }

    public eh0(nt ntVar, nc ncVar) {
        this.k = (byte) 14;
        ntVar.getClass();
        ncVar.getClass();
        this.l = ntVar;
        this.m = ncVar;
    }

    public eh0(Context context, vt vtVar) {
        this.k = (byte) 7;
        vtVar.getClass();
        this.l = context;
        this.m = vtVar;
    }

    public eh0(ac acVar) {
        this.k = (byte) 4;
        this.m = acVar;
        this.l = new zb(acVar);
    }

    public eh0(cr crVar) {
        this.k = (byte) 13;
        this.m = crVar;
        this.l = crVar;
    }

    public eh0(wp wpVar, o oVar) {
        this.k = (byte) 11;
        this.m = wpVar;
        this.l = oVar;
    }
}
