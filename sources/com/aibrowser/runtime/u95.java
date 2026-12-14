package com.aibrowser.runtime;

import android.content.ClipData;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.ContentInfo;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.ai.edge.litertlm.R;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class u95 implements en3, t10, mi6, kn3, e12, k01, eq4, xr5, j91, c24, d92 {
    public static u95 m;
    public final /* synthetic */ byte k;
    public Object l;
    public static final v95 n = new v95(0, false, false, 0, 0);
    public static final byte[] o = {32};
    public static final byte[] p = {10};
    public static final kw q = new kw((byte) 0);
    public static final kw r = new kw((byte) 1);
    public static final kw s = new kw((byte) 2);
    public static final kw t = new kw((byte) 3);
    public static final kw u = new kw((byte) 4);
    public static final kw v = new kw((byte) 5);
    public static final kw w = new kw((byte) 6);
    public static final kw x = new kw((byte) 7);
    public static final kw y = new kw((byte) 8);
    public static final kw z = new kw((byte) 9);
    public static final kw A = new kw((byte) 10);
    public static final kw B = new kw((byte) 11);
    public static final kw C = new kw((byte) 12);
    public static final kw D = new kw((byte) 13);
    public static final kw E = new kw((byte) 14);
    public static final kw F = new kw((byte) 15);
    public static final kw G = new kw((byte) 16);
    public static final kw H = new kw((byte) 17);
    public static final kw I = new kw((byte) 18);
    public static final kw J = new kw((byte) 19);
    public static final kw K = new kw((byte) 20);
    public static final c50 L = new c50((byte) 0);
    public static final kw M = new kw((byte) 21);
    public static final kw N = new kw((byte) 27);
    public static final kw O = new kw((byte) 22);
    public static final p35 P = new p35((byte) 0);
    public static final p35 Q = new p35((byte) 1);
    public static final p35 R = new p35((byte) 2);
    public static final p35 S = new p35((byte) 3);
    public static final q35 T = new q35((byte) 27);
    public static final kw U = new kw((byte) 23);
    public static final c50 V = new c50((byte) 1);
    public static final kw W = new kw((byte) 24);
    public static final c50 X = new c50((byte) 2);
    public static final kw Y = new kw((byte) 25);
    public static final kw Z = new kw((byte) 26);
    public static final kw a0 = new kw((byte) 28);
    public static final kw b0 = new kw((byte) 29);
    public static final sx5 c0 = new sx5((byte) 0);
    public static final sx5 d0 = new sx5((byte) 1);
    public static final sx5 e0 = new sx5((byte) 2);
    public static final sx5 f0 = new sx5((byte) 3);

    public u95(byte b) {
        this.k = b;
        switch (b) {
            case 28:
                this.l = null;
                break;
            default:
                HashMap map = new HashMap();
                this.l = map;
                map.put("add", r);
                map.put("abs", q);
                map.put("atan", s);
                map.put("ceiling", t);
                map.put("cos", u);
                map.put("cvi", v);
                map.put("cvr", w);
                map.put("div", x);
                map.put("exp", y);
                map.put("floor", z);
                map.put("idiv", A);
                map.put("ln", B);
                map.put("log", C);
                map.put("mod", D);
                map.put("mul", E);
                map.put("neg", F);
                map.put("round", G);
                map.put("sin", H);
                map.put("sqrt", I);
                map.put("sub", J);
                map.put("truncate", K);
                map.put("and", L);
                map.put("bitshift", M);
                map.put("eq", N);
                map.put("false", O);
                map.put("ge", P);
                map.put("gt", Q);
                map.put("le", R);
                map.put("lt", S);
                map.put("ne", T);
                map.put("not", U);
                map.put("or", V);
                map.put("true", W);
                map.put("xor", X);
                map.put("if", Y);
                map.put("ifelse", Z);
                map.put("copy", a0);
                map.put("dup", b0);
                map.put("exch", c0);
                map.put("index", d0);
                map.put("pop", e0);
                map.put("roll", f0);
                break;
        }
    }

    public static synchronized u95 T() {
        u95 u95Var;
        u95Var = m;
        if (u95Var == null) {
            u95Var = new u95((byte) 0, false);
            m = u95Var;
        }
        return u95Var;
    }

    public static boolean V(zh2 zh2Var, zh2 zh2Var2) {
        return qp2.o(zh2Var.a, "https") && qp2.o(zh2Var.a, zh2Var2.a) && qp2.o(zh2Var.d, zh2Var2.d) && zh2Var.e == zh2Var2.e;
    }

    public static String W(v55 v55Var, long j) throws IOException {
        wd0 wd0VarW = v55Var.W();
        wd0VarW.I(1 + j);
        if (wd0VarW.q().l <= j) {
            return wd0VarW.O();
        }
        lw.u("Search response is too large.");
        return null;
    }

    public static void Z(File file, ArrayList arrayList) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (!file2.isDirectory()) {
                    String lowerCase = file2.getName().toLowerCase(Locale.US);
                    if ((lowerCase.endsWith(".ttf") || lowerCase.endsWith(".otf") || lowerCase.endsWith(".pfb") || lowerCase.endsWith(".ttc")) && !lowerCase.startsWith("fonts.")) {
                        arrayList.add(file2.toURI());
                    }
                } else if (!file2.getName().startsWith(".")) {
                    Z(file2, arrayList);
                }
            }
        }
    }

    @Override // com.aibrowser.runtime.j91
    public Object C(zu4 zu4Var, Object obj) {
        Y(zu4Var, (StringBuilder) obj, "setter");
        return nm6.a;
    }

    @Override // com.aibrowser.runtime.j91
    public Object D(j2 j2Var, Object obj) {
        ((mf1) this.l).S(j2Var, (StringBuilder) obj, true);
        return nm6.a;
    }

    @Override // com.aibrowser.runtime.en3
    public boolean F(gn3 gn3Var, MenuItem menuItem) {
        o4 o4Var = ((ActionMenuView) this.l).J;
        if (o4Var == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((ln3) o4Var).l).Q.n).iterator();
        while (it.hasNext()) {
            if (((t62) it.next()).a.q()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.j91
    public Object J(vu4 vu4Var, Object obj) {
        Y(vu4Var, (StringBuilder) obj, "getter");
        return nm6.a;
    }

    @Override // com.aibrowser.runtime.j91
    public Object K(e73 e73Var, Object obj) {
        ((StringBuilder) obj).append(e73Var.getName());
        return nm6.a;
    }

    @Override // com.aibrowser.runtime.j91
    public Object L(uq3 uq3Var, Object obj) throws IOException {
        qp0 qp0VarT0;
        String str;
        StringBuilder sb = (StringBuilder) obj;
        mf1 mf1Var = (mf1) this.l;
        pf1 pf1Var = mf1Var.a;
        boolean z2 = uq3Var.f0() == cq0.n;
        if (!pf1Var.A()) {
            List listR = uq3Var.R();
            listR.getClass();
            mf1Var.t(sb, listR);
            mf1Var.p(sb, uq3Var, null);
            if (!z2) {
                uf1 uf1VarE = uq3Var.e();
                uf1VarE.getClass();
                mf1Var.Y(uf1VarE, sb);
            }
            if ((uq3Var.f0() != cq0.l || uq3Var.n() != fq3.o) && (!uq3Var.f0().a() || uq3Var.n() != fq3.l)) {
                fq3 fq3VarN = uq3Var.n();
                fq3VarN.getClass();
                mf1Var.C(fq3VarN, sb, mf1.m(uq3Var));
            }
            mf1Var.B(uq3Var, sb);
            mf1Var.E(sb, pf1Var.u().contains(nf1.INNER) && uq3Var.o(), "inner");
            mf1Var.E(sb, pf1Var.u().contains(nf1.DATA) && uq3Var.w0(), "data");
            mf1Var.E(sb, pf1Var.u().contains(nf1.INLINE) && uq3Var.j(), "inline");
            mf1Var.E(sb, pf1Var.u().contains(nf1.VALUE) && uq3Var.y0(), "value");
            mf1Var.E(sb, pf1Var.u().contains(nf1.FUN) && uq3Var.x0(), "fun");
            if (uq3Var.v0()) {
                str = "companion object";
            } else {
                int iOrdinal = uq3Var.f0().ordinal();
                if (iOrdinal == 0) {
                    str = "class";
                } else if (iOrdinal == 1) {
                    str = "interface";
                } else if (iOrdinal == 2) {
                    str = "enum class";
                } else if (iOrdinal == 3) {
                    str = "enum entry";
                } else if (iOrdinal == 4) {
                    str = "annotation class";
                } else {
                    if (iOrdinal != 5) {
                        bv1.p();
                        return null;
                    }
                    str = "object";
                }
            }
            sb.append(mf1Var.z(str));
        }
        if (rf1.k(uq3Var)) {
            ba1 ba1Var = pf1Var.G;
            yz2 yz2Var = pf1.Z[31];
            ba1Var.getClass();
            yz2Var.getClass();
            if (((Boolean) ba1Var.l).booleanValue()) {
                if (pf1Var.A()) {
                    sb.append("companion object");
                }
                mf1.O(sb);
                f91 f91VarQ = uq3Var.q();
                if (f91VarQ != null) {
                    sb.append("of ");
                    cv3 name = f91VarQ.getName();
                    name.getClass();
                    sb.append(mf1Var.F(name, false));
                }
            }
            if (pf1Var.D() || !qp2.o(uq3Var.getName(), kx5.b)) {
                if (!pf1Var.A()) {
                    mf1.O(sb);
                }
                cv3 name2 = uq3Var.getName();
                name2.getClass();
                sb.append(mf1Var.F(name2, true));
            }
        } else {
            if (!pf1Var.A()) {
                mf1.O(sb);
            }
            mf1Var.G(uq3Var, sb, true);
        }
        if (!z2) {
            List listL0 = uq3Var.l0();
            listL0.getClass();
            mf1Var.U(sb, listL0, false);
            mf1Var.r(uq3Var, sb);
            if (!uq3Var.f0().a()) {
                ba1 ba1Var2 = pf1Var.i;
                yz2 yz2Var2 = pf1.Z[7];
                ba1Var2.getClass();
                yz2Var2.getClass();
                if (((Boolean) ba1Var2.l).booleanValue() && (qp0VarT0 = uq3Var.t0()) != null) {
                    sb.append(" ");
                    mf1Var.p(sb, qp0VarT0, null);
                    uf1 uf1VarE2 = qp0VarT0.e();
                    uf1VarE2.getClass();
                    mf1Var.Y(uf1VarE2, sb);
                    sb.append(mf1Var.z("constructor"));
                    List listK = qp0VarT0.K();
                    listK.getClass();
                    mf1Var.X(sb, listK, qp0VarT0.A());
                }
            }
            ba1 ba1Var3 = pf1Var.x;
            yz2 yz2Var3 = pf1.Z[22];
            ba1Var3.getClass();
            yz2Var3.getClass();
            if (!((Boolean) ba1Var3.l).booleanValue() && !y23.F(uq3Var.Z())) {
                Collection collectionD = uq3Var.m().d();
                collectionD.getClass();
                if (!collectionD.isEmpty() && (collectionD.size() != 1 || !y23.y((s43) collectionD.iterator().next()))) {
                    mf1.O(sb);
                    sb.append(": ");
                    is0.K0(collectionD, sb, ", ", null, null, new kf1(mf1Var, (byte) 1), 60);
                }
            }
            mf1Var.Z(sb, listL0);
        }
        return nm6.a;
    }

    @Override // com.aibrowser.runtime.eq4
    public long M(zn2 zn2Var, long j, p53 p53Var, long j2) {
        long j3 = ((vn2) ((z72) this.l).a()).a;
        int iA = td8.a(zn2Var.a + ((int) (j3 >> 32)), (int) (j2 >> 32), (int) (j >> 32), p53Var == p53.k);
        return (((long) td8.a(zn2Var.b + ((int) (j3 & 4294967295L)), (int) (j2 & 4294967295L), (int) (j & 4294967295L), true)) & 4294967295L) | (((long) iA) << 32);
    }

    @Override // com.aibrowser.runtime.kn3
    public void N(gn3 gn3Var, mn3 mn3Var) {
        rm0 rm0Var = (rm0) this.l;
        Handler handler = rm0Var.p;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = rm0Var.r;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (gn3Var == ((qm0) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new pm0(this, i2 < arrayList.size() ? (qm0) arrayList.get(i2) : null, mn3Var, gn3Var), gn3Var, SystemClock.uptimeMillis() + 200);
    }

    @Override // com.aibrowser.runtime.c24
    public void O(Object obj) {
        switch (this.k) {
            case 20:
                od3 od3Var = (od3) obj;
                fh1 fh1Var = (fh1) this.l;
                if (od3Var != null && fh1Var.p0) {
                    lw.t("Fragment ", fh1Var, " did not return a View from onCreateView() or this was called before onCreateView().");
                    break;
                }
                break;
            default:
                Integer num = (Integer) obj;
                kz1 kz1Var = (kz1) this.l;
                Handler handler = kz1Var.y0;
                mc mcVar = kz1Var.z0;
                handler.removeCallbacks(mcVar);
                int iIntValue = num.intValue();
                if (kz1Var.D0 != null) {
                    int i = kz1Var.A0.t;
                    Context contextL = kz1Var.l();
                    Drawable drawable = null;
                    if (contextL == null) {
                        Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
                    } else {
                        int i2 = R.drawable.fingerprint_dialog_fp_icon;
                        if (i == 0 && iIntValue == 1) {
                            drawable = contextL.getDrawable(i2);
                        } else {
                            if (i == 1 && iIntValue == 2) {
                                i2 = R.drawable.fingerprint_dialog_error;
                            } else if ((i == 2 && iIntValue == 1) || (i == 1 && iIntValue == 3)) {
                            }
                            drawable = contextL.getDrawable(i2);
                        }
                    }
                    if (drawable != null) {
                        kz1Var.D0.setImageDrawable(drawable);
                        if ((i != 0 || iIntValue != 1) && ((i == 1 && iIntValue == 2) || (i == 2 && iIntValue == 1))) {
                            iz1.a(drawable);
                        }
                        kz1Var.A0.t = iIntValue;
                    }
                }
                int iIntValue2 = num.intValue();
                TextView textView = kz1Var.E0;
                if (textView != null) {
                    textView.setTextColor(iIntValue2 == 2 ? kz1Var.B0 : kz1Var.C0);
                }
                handler.postDelayed(mcVar, 2000L);
                break;
        }
    }

    @Override // com.aibrowser.runtime.j91
    public Object Q(up6 up6Var, Object obj) {
        ((mf1) this.l).W(up6Var, true, (StringBuilder) obj, true);
        return nm6.a;
    }

    public c51 R() {
        Context context = (Context) this.l;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        c51 c51Var = new c51();
        c51Var.k = yj1.a(nm7.a);
        l31 l31Var = new l31(context, (byte) 1);
        c51Var.l = l31Var;
        c51Var.m = yj1.a(new oo3(l31Var, new l31(l31Var, (byte) 0)));
        tx4 tx4VarA = yj1.a(new l31(new l31(c51Var.l, (byte) 3), (byte) 2));
        c51Var.n = tx4VarA;
        rv1 rv1Var = new rv1((byte) 1);
        l31 l31Var2 = c51Var.l;
        kd5 kd5Var = new kd5(l31Var2, tx4VarA, rv1Var, (byte) 0);
        tx4 tx4Var = c51Var.k;
        tx4 tx4Var2 = c51Var.m;
        c51Var.o = yj1.a(new kd5(new bb1(tx4Var, tx4Var2, kd5Var, tx4VarA, tx4VarA), new un6(l31Var2, tx4Var2, tx4VarA, kd5Var, tx4Var, tx4VarA), new xx6(tx4Var, tx4VarA, kd5Var, tx4VarA), (byte) 1));
        return c51Var;
    }

    public ArrayList S() {
        f42 sfVar = (f42) this.l;
        if (sfVar == null) {
            if (System.getProperty("java.vendor").equals("The Android Project")) {
                sfVar = new sf((byte) 0);
            } else {
                String property = System.getProperty("os.name");
                if (property.startsWith("Windows")) {
                    sfVar = new pw5((byte) 3);
                } else if (property.startsWith("Mac")) {
                    sfVar = new sf((byte) 1);
                } else {
                    sfVar = property.startsWith("OS/400") ? new sf((byte) 2) : new sf((byte) 3);
                }
            }
            this.l = sfVar;
        }
        ArrayList arrayListA = sfVar.a();
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListA.iterator();
        while (it.hasNext()) {
            Z((File) it.next(), arrayList);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0168  */
    /* JADX WARN: Code duplicated, block: B:58:0x016f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0172  */
    public void X(e92 e92Var, StringBuilder sb) {
        String strP;
        boolean z2;
        mf1 mf1Var = (mf1) this.l;
        pf1 pf1Var = mf1Var.a;
        if (!pf1Var.A()) {
            if (!pf1Var.z()) {
                List listA0 = e92Var.a0();
                listA0.getClass();
                mf1Var.t(sb, listA0);
                mf1Var.p(sb, e92Var, null);
                uf1 uf1VarE = e92Var.e();
                uf1VarE.getClass();
                mf1Var.Y(uf1VarE, sb);
                mf1Var.D(e92Var, sb);
                if (pf1Var.t()) {
                    mf1Var.B(e92Var, sb);
                }
                mf1Var.J(e92Var, sb);
                if (pf1Var.t()) {
                    boolean z3 = false;
                    if (e92Var.p()) {
                        Collection collectionR = e92Var.r();
                        collectionR.getClass();
                        Collection collection = collectionR;
                        if (!collection.isEmpty()) {
                            Iterator it = collection.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((e92) it.next()).p()) {
                                        if (!pf1Var.l()) {
                                            z2 = false;
                                        }
                                    }
                                }
                            }
                        }
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (e92Var.t()) {
                        Collection collectionR2 = e92Var.r();
                        collectionR2.getClass();
                        Collection collection2 = collectionR2;
                        if (!collection2.isEmpty()) {
                            Iterator it2 = collection2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((e92) it2.next()).t()) {
                                        if (!pf1Var.l()) {
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                z3 = true;
                                break;
                            }
                        }
                        z3 = true;
                        break;
                    }
                    mf1Var.E(sb, e92Var.F(), "tailrec");
                    mf1Var.E(sb, e92Var.i(), "suspend");
                    mf1Var.E(sb, e92Var.j(), "inline");
                    mf1Var.E(sb, z3, "infix");
                    mf1Var.E(sb, z2, "operator");
                } else {
                    mf1Var.E(sb, e92Var.i(), "suspend");
                }
                mf1Var.A(e92Var, sb);
                if (pf1Var.D()) {
                    if (e92Var.d0()) {
                        sb.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if (e92Var.h0()) {
                        sb.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            }
            sb.append(mf1Var.z("fun"));
            sb.append(" ");
            List typeParameters = e92Var.getTypeParameters();
            typeParameters.getClass();
            mf1Var.U(sb, typeParameters, true);
            mf1Var.M(e92Var, sb);
        }
        mf1Var.G(e92Var, sb, true);
        List listK = e92Var.K();
        listK.getClass();
        mf1Var.X(sb, listK, e92Var.A());
        mf1Var.N(e92Var, sb);
        s43 s43VarK = e92Var.k();
        ba1 ba1Var = pf1Var.l;
        yz2[] yz2VarArr = pf1.Z;
        yz2 yz2Var = yz2VarArr[10];
        ba1Var.getClass();
        yz2Var.getClass();
        if (!((Boolean) ba1Var.l).booleanValue()) {
            ba1 ba1Var2 = pf1Var.k;
            yz2 yz2Var2 = yz2VarArr[9];
            ba1Var2.getClass();
            yz2Var2.getClass();
            if (((Boolean) ba1Var2.l).booleanValue() || s43VarK == null) {
                sb.append(": ");
                if (s43VarK == null) {
                    strP = "[NULL]";
                } else {
                    strP = mf1Var.P(s43VarK);
                }
                sb.append(strP);
            } else {
                cv3 cv3Var = y23.e;
                if (!y23.E(s43VarK, dy5.d)) {
                    sb.append(": ");
                    if (s43VarK == null) {
                        strP = "[NULL]";
                    } else {
                        strP = mf1Var.P(s43VarK);
                    }
                    sb.append(strP);
                }
            }
        }
        List typeParameters2 = e92Var.getTypeParameters();
        typeParameters2.getClass();
        mf1Var.Z(sb, typeParameters2);
    }

    public void Y(qu4 qu4Var, StringBuilder sb, String str) {
        mf1 mf1Var = (mf1) this.l;
        int iOrdinal = mf1Var.a.w().ordinal();
        if (iOrdinal == 0) {
            mf1Var.B(qu4Var, sb);
            sb.append(str.concat(" for "));
            mf1Var.L(qu4Var.r, sb);
        } else if (iOrdinal == 1) {
            X(qu4Var, sb);
        } else {
            if (iOrdinal == 2) {
                return;
            }
            bv1.p();
        }
    }

    @Override // com.aibrowser.runtime.j91
    public Object a(je4 je4Var, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        mf1 mf1Var = (mf1) this.l;
        mf1Var.getClass();
        c62 c62Var = je4Var.o;
        sb.append(mf1Var.z("package-fragment"));
        d62 d62Var = c62Var.a;
        d62Var.getClass();
        String strL = mf1Var.l(jn7.c(d62.f(d62Var)));
        if (strL.length() > 0) {
            sb.append(" ");
            sb.append(strL);
        }
        if (mf1Var.a.p()) {
            sb.append(" in ");
            mf1Var.G(je4Var.q(), sb, false);
        }
        return nm6.a;
    }

    public void a0(Object obj) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.l;
        boolean z2 = obj instanceof li0;
        byte[] bArr = o;
        if (z2) {
            byte[] bArr2 = mi0.k;
            mi0.a(byteArrayOutputStream, ((li0) obj).k);
            byteArrayOutputStream.write(bArr);
            return;
        }
        if (obj instanceof yh0) {
            byteArrayOutputStream.write(((yh0) obj).l.getBytes("ISO-8859-1"));
            byteArrayOutputStream.write(bArr);
            return;
        }
        if (obj instanceof bi0) {
            byteArrayOutputStream.write(String.valueOf(((bi0) obj).k).getBytes("ISO-8859-1"));
            byteArrayOutputStream.write(bArr);
            return;
        }
        if (obj instanceof uh0) {
            if (((uh0) obj).k) {
                byteArrayOutputStream.write(uh0.l);
            } else {
                byteArrayOutputStream.write(uh0.m);
            }
            byteArrayOutputStream.write(bArr);
            return;
        }
        if (obj instanceof ci0) {
            ((ci0) obj).g0(byteArrayOutputStream);
            byteArrayOutputStream.write(bArr);
            return;
        }
        if (obj instanceof rh0) {
            rh0 rh0Var = (rh0) obj;
            byteArrayOutputStream.write(mi0.m);
            for (int i = 0; i < rh0Var.k.size(); i++) {
                a0(rh0Var.g0(i));
            }
            byteArrayOutputStream.write(mi0.n);
            byteArrayOutputStream.write(bArr);
            return;
        }
        if (obj instanceof vh0) {
            byteArrayOutputStream.write(mi0.k);
            for (Map.Entry entry : ((vh0) obj).k.entrySet()) {
                if (entry.getValue() != null) {
                    a0(entry.getKey());
                    a0(entry.getValue());
                }
            }
            byteArrayOutputStream.write(mi0.l);
            byteArrayOutputStream.write(bArr);
            return;
        }
        if (!(obj instanceof p64)) {
            if (!(obj instanceof di0)) {
                zu3.w("Error:Unknown type in content stream:", obj);
                return;
            } else {
                byteArrayOutputStream.write("null".getBytes(go0.d));
                byteArrayOutputStream.write(bArr);
                return;
            }
        }
        p64 p64Var = (p64) obj;
        String str = p64Var.a;
        boolean zEquals = str.equals("BI");
        byte[] bArr3 = p;
        if (!zEquals) {
            byteArrayOutputStream.write(str.getBytes(go0.d));
            byteArrayOutputStream.write(bArr3);
            return;
        }
        byteArrayOutputStream.write("BI".getBytes(go0.d));
        byteArrayOutputStream.write(bArr3);
        vh0 vh0Var = p64Var.c;
        for (ci0 ci0Var : vh0Var.k.keySet()) {
            th0 th0VarL0 = vh0Var.l0(ci0Var);
            ci0Var.g0(byteArrayOutputStream);
            byteArrayOutputStream.write(bArr);
            a0(th0VarL0);
            byteArrayOutputStream.write(bArr3);
        }
        Charset charset = go0.d;
        byteArrayOutputStream.write("ID".getBytes(charset));
        byteArrayOutputStream.write(bArr3);
        byteArrayOutputStream.write(p64Var.b);
        byteArrayOutputStream.write(bArr3);
        byteArrayOutputStream.write("EI".getBytes(charset));
        byteArrayOutputStream.write(bArr3);
    }

    @Override // com.aibrowser.runtime.k01
    /* JADX INFO: renamed from: build */
    public n01 mo15build() {
        return new n01(new sj3(((ContentInfo.Builder) this.l).build()));
    }

    @Override // com.aibrowser.runtime.j91
    public Object c(rb3 rb3Var, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        mf1 mf1Var = (mf1) this.l;
        mf1Var.getClass();
        c62 c62Var = rb3Var.n;
        sb.append(mf1Var.z("package"));
        d62 d62Var = c62Var.a;
        d62Var.getClass();
        String strL = mf1Var.l(jn7.c(d62.f(d62Var)));
        if (strL.length() > 0) {
            sb.append(" ");
            sb.append(strL);
        }
        if (mf1Var.a.p()) {
            sb.append(" in context of ");
            mf1Var.G(rb3Var.m, sb, false);
        }
        return nm6.a;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0034  */
    @Override // com.aibrowser.runtime.j91
    public Object d(qp0 qp0Var, Object obj) {
        boolean z2;
        qp0 qp0VarT0;
        boolean z3 = qp0Var.N;
        StringBuilder sb = (StringBuilder) obj;
        mf1 mf1Var = (mf1) this.l;
        mf1Var.getClass();
        mf1Var.p(sb, qp0Var, null);
        pf1 pf1Var = mf1Var.a;
        if (pf1Var.x() || qp0Var.D0().n() != fq3.m) {
            uf1 uf1VarE = qp0Var.e();
            uf1VarE.getClass();
            if (mf1Var.Y(uf1VarE, sb)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        mf1Var.A(qp0Var, sb);
        ba1 ba1Var = pf1Var.P;
        yz2[] yz2VarArr = pf1.Z;
        yz2 yz2Var = yz2VarArr[40];
        ba1Var.getClass();
        yz2Var.getClass();
        boolean z4 = ((Boolean) ba1Var.l).booleanValue() || !z3 || z2;
        if (z4) {
            sb.append(mf1Var.z("constructor"));
        }
        uq3 uq3VarQ = qp0Var.q();
        uq3VarQ.getClass();
        if (pf1Var.y()) {
            if (z4) {
                sb.append(" ");
            }
            mf1Var.G(uq3VarQ, sb, true);
            mf1Var.U(sb, qp0Var.getTypeParameters(), false);
        }
        List listK = qp0Var.K();
        listK.getClass();
        mf1Var.X(sb, listK, qp0Var.A());
        ba1 ba1Var2 = pf1Var.q;
        yz2 yz2Var2 = yz2VarArr[15];
        ba1Var2.getClass();
        yz2Var2.getClass();
        if (((Boolean) ba1Var2.l).booleanValue() && !z3 && (qp0VarT0 = uq3VarQ.t0()) != null) {
            List listK2 = qp0VarT0.K();
            listK2.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listK2) {
                up6 up6Var = (up6) obj2;
                if (!up6Var.u0() && up6Var.t == null) {
                    arrayList.add(obj2);
                }
            }
            if (!arrayList.isEmpty()) {
                sb.append(" : ");
                sb.append(mf1Var.z("this"));
                sb.append(is0.L0(arrayList, ", ", "(", ")", lf1.l, 24));
            }
        }
        if (pf1Var.y()) {
            mf1Var.Z(sb, qp0Var.getTypeParameters());
        }
        return nm6.a;
    }

    @Override // com.aibrowser.runtime.d92
    public d92 f(uf1 uf1Var) {
        uf1Var.getClass();
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    @Override // com.aibrowser.runtime.e12
    public Object f0(f12 f12Var, g11 g11Var) throws Throwable {
        i71 i71Var;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        switch (b) {
            case 13:
                ((xy5) this.l).f0(new mj0(f12Var, (byte) 1), g11Var);
                return e31Var;
            case 17:
                if (g11Var instanceof i71) {
                    i71Var = (i71) g11Var;
                    int i = i71Var.l;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        i71Var.l = i - Integer.MIN_VALUE;
                    } else {
                        i71Var = new i71(this, g11Var);
                    }
                } else {
                    i71Var = new i71(this, g11Var);
                }
                Object obj = i71Var.k;
                int i2 = i71Var.l;
                if (i2 == 0) {
                    et2.M(obj);
                    e12 e12Var = (e12) this.l;
                    mj0 mj0Var = new mj0(f12Var, (byte) 3);
                    i71Var.l = 1;
                    if (e12Var.f0(mj0Var, i71Var) == e31Var) {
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
            case 25:
                y yVar = new y((s12) this.l, f12Var, null, (byte) 15);
                h12 h12Var = new h12(g11Var, g11Var.getContext());
                Object objL = hq2.L(h12Var, true, h12Var, yVar);
                return objL == e31Var ? objL : nm6Var;
            default:
                Object objF0 = ((d45) this.l).f0(new mj0(f12Var, (byte) 4), g11Var);
                return objF0 == e31Var ? objF0 : nm6Var;
        }
    }

    @Override // com.aibrowser.runtime.kn3
    public void g(gn3 gn3Var, MenuItem menuItem) {
        ((rm0) this.l).p.removeCallbacksAndMessages(gn3Var);
    }

    @Override // com.aibrowser.runtime.j91
    public /* bridge */ /* synthetic */ Object h(e92 e92Var, Object obj) {
        X(e92Var, (StringBuilder) obj);
        return nm6.a;
    }

    @Override // com.aibrowser.runtime.en3
    public void i(gn3 gn3Var) {
        fr2 fr2Var = ((ActionMenuView) this.l).E;
        if (fr2Var != null) {
            fr2Var.i(gn3Var);
        }
    }

    @Override // com.aibrowser.runtime.j91
    public Object j(uu4 uu4Var, Object obj) {
        ((mf1) this.l).L(uu4Var, (StringBuilder) obj);
        return nm6.a;
    }

    @Override // com.aibrowser.runtime.t10
    public void k(uy0 uy0Var) {
        boolean z2 = uy0Var.l == 0;
        com.google.android.gms.common.internal.a aVar = (com.google.android.gms.common.internal.a) this.l;
        if (z2) {
            aVar.k(null, aVar.w);
            return;
        }
        ev6 ev6Var = aVar.o;
        if (ev6Var != null) {
            ((mc2) ev6Var.k).a(uy0Var);
        }
    }

    @Override // com.aibrowser.runtime.j91
    public Object l(vg1 vg1Var, Object obj) {
        StringBuilder sb = (StringBuilder) obj;
        mf1 mf1Var = (mf1) this.l;
        mf1Var.getClass();
        mf1Var.p(sb, vg1Var, null);
        uf1 uf1Var = vg1Var.p;
        uf1Var.getClass();
        mf1Var.Y(uf1Var, sb);
        mf1Var.B(vg1Var, sb);
        sb.append(mf1Var.z("typealias"));
        sb.append(" ");
        mf1Var.G(vg1Var, sb, true);
        mf1Var.U(sb, vg1Var.l0(), false);
        mf1Var.r(vg1Var, sb);
        sb.append(" = ");
        sb.append(mf1Var.P(vg1Var.v0()));
        return nm6.a;
    }

    @Override // com.aibrowser.runtime.xr5
    public void lock() {
        ((ReentrantLock) this.l).lock();
    }

    @Override // com.aibrowser.runtime.d92
    public d92 m(int i) {
        if (i != 0) {
            return this;
        }
        throw null;
    }

    @Override // com.aibrowser.runtime.d92
    public d92 n(s43 s43Var) {
        s43Var.getClass();
        return this;
    }

    @Override // com.aibrowser.runtime.j91
    public Object o(yq3 yq3Var, Object obj) {
        ((mf1) this.l).G(yq3Var, (StringBuilder) obj, true);
        return nm6.a;
    }

    @Override // com.aibrowser.runtime.d92
    public d92 r(wn wnVar) {
        wnVar.getClass();
        return this;
    }

    @Override // com.aibrowser.runtime.k01
    public void s(Uri uri) {
        ((ContentInfo.Builder) this.l).setLinkUri(uri);
    }

    @Override // com.aibrowser.runtime.k01
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.l).setExtras(bundle);
    }

    @Override // com.aibrowser.runtime.mi6
    public li6 u(String str) {
        switch (this.k) {
            case lo8.b /* 10 */:
                return ((dg0) this.l).c(0);
            default:
                return ((hh0) this.l).e(str);
        }
    }

    @Override // com.aibrowser.runtime.xr5
    public void unlock() {
        ((ReentrantLock) this.l).unlock();
    }

    @Override // com.aibrowser.runtime.k01
    public void w(int i) {
        ((ContentInfo.Builder) this.l).setFlags(i);
    }

    @Override // com.aibrowser.runtime.d92
    public e92 build() {
        return (mu1) this.l;
    }

    @Override // com.aibrowser.runtime.d92
    public d92 G() {
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public d92 H() {
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public d92 P() {
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public d92 q() {
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public d92 t() {
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public d92 v() {
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public d92 z() {
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public d92 A(e73 e73Var) {
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public d92 E(cv3 cv3Var) {
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public d92 b(List list) {
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public d92 p(fq3 fq3Var) {
        return this;
    }

    @Override // com.aibrowser.runtime.d92
    public d92 y(f91 f91Var) {
        return this;
    }

    public /* synthetic */ u95(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    public /* synthetic */ u95(byte b, boolean z2) {
        this.k = b;
    }

    public u95(TextView textView) {
        this.k = (byte) 22;
        this.l = new xp1(textView);
    }

    public u95(EditText editText) {
        this.k = (byte) 21;
        this.l = new ba1(editText);
    }

    public u95(ClipData clipData, int i) {
        this.k = (byte) 14;
        this.l = de.f(clipData, i);
    }
}
