package com.aibrowser.runtime;

import android.os.Bundle;
import android.os.Parcelable;
import com.google.ai.edge.litertlm.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tv0 implements o82 {
    public final /* synthetic */ byte k;

    public /* synthetic */ tv0(byte b) {
        this.k = b;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0076 A[LOOP:0: B:9:0x002f->B:22:0x0076, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:317:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v145 */
    /* JADX WARN: Type inference failed for: r1v146 */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r1v79, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r1v83 */
    /* JADX WARN: Type inference failed for: r1v84, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r1v85, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v86 */
    /* JADX WARN: Type inference failed for: r1v87 */
    /* JADX WARN: Type inference failed for: r1v88 */
    /* JADX WARN: Type inference failed for: r1v89 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r8v16 */
    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        mt0 mt0Var;
        LinkedHashMap linkedHashMap;
        byte b = this.k;
        Bundle bundleB = null;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    li2.a(dl8.a(), ao2.B(R.string.home_image_search, z92Var), null, 0L, z92Var, 0, 12);
                } else {
                    z92Var.Q();
                }
                return nm6Var;
            case 1:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    li2.a(ar8.a(), ao2.B(R.string.home_voice_search, z92Var2), null, 0L, z92Var2, 0, 12);
                } else {
                    z92Var2.Q();
                }
                return nm6Var;
            case 2:
                z92 z92Var3 = (z92) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (z92Var3.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    li2.a(nm7.a(), ao2.B(R.string.home_scan_qr, z92Var3), null, 0L, z92Var3, 0, 12);
                } else {
                    z92Var3.Q();
                }
                return nm6Var;
            case 3:
                z92 z92Var4 = (z92) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (z92Var4.N(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    iq3 iq3Var = iq3.k;
                    lq3 lq3VarW = ds3.W(iq3Var, 20.0f);
                    gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var4, 0);
                    int iHashCode = Long.hashCode(z92Var4.T);
                    zl4 zl4VarL = z92Var4.l();
                    lq3 lq3VarD0 = he.d0(z92Var4, lq3VarW);
                    xw0.c.getClass();
                    z92Var4.Z();
                    if (z92Var4.S) {
                        z92Var4.k(i63.c0);
                    } else {
                        z92Var4.j0();
                    }
                    qu2.M(wz7.p, z92Var4, gt0VarA);
                    qu2.M(wz7.o, z92Var4, zl4VarL);
                    qu2.M(wz7.q, z92Var4, Integer.valueOf(iHashCode));
                    qu2.F(z92Var4);
                    qu2.M(wz7.n, z92Var4, lq3VarD0);
                    String strB = ao2.B(R.string.home_status, z92Var4);
                    Object objK = z92Var4.K();
                    if (objK == dx0.a) {
                        objK = new vm0((byte) 5);
                        z92Var4.g0(objK);
                    }
                    mb6.b(strB, jm5.a(iq3Var, false, (k82) objK), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var4.j(bl6.a)).g, z92Var4, 0, 0, 131068);
                    xf2.k(kt7.a(), ao2.B(R.string.home_protection_trackers, z92Var4), z92Var4, 0);
                    xf2.k(bq8.a(), ao2.B(R.string.home_protection_https, z92Var4), z92Var4, 0);
                    xf2.k(ev7.a(), ao2.B(R.string.home_protection_ai, z92Var4), z92Var4, 0);
                    z92Var4.p(true);
                } else {
                    z92Var4.Q();
                }
                return nm6Var;
            case 4:
                z92 z92Var5 = (z92) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (z92Var5.N(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    li2.a(ar8.a(), ao2.B(R.string.home_voice_search, z92Var5), null, 0L, z92Var5, 0, 12);
                } else {
                    z92Var5.Q();
                }
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                z92 z92Var6 = (z92) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (z92Var6.N(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    li2.a(nm7.a(), ao2.B(R.string.home_scan_qr, z92Var6), null, 0L, z92Var6, 0, 12);
                } else {
                    z92Var6.Q();
                }
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                z92 z92Var7 = (z92) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (z92Var7.N(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.home_address_hint, z92Var7), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var7, 0, 0, 262142);
                } else {
                    z92Var7.Q();
                }
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                z92 z92Var8 = (z92) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (z92Var8.N(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    li2.a(ht7.c(), null, null, 0L, z92Var8, 48, 12);
                } else {
                    z92Var8.Q();
                }
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                z92 z92Var9 = (z92) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (z92Var9.N(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.settings_backup_confirm_passphrase, z92Var9), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var9, 0, 0, 262142);
                } else {
                    z92Var9.Q();
                }
                return nm6Var;
            case lo8.a /* 9 */:
                z92 z92Var10 = (z92) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (z92Var10.N(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.settings_clear_site_data, z92Var10), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var10, 0, 0, 262142);
                } else {
                    z92Var10.Q();
                }
                return nm6Var;
            case lo8.b /* 10 */:
                z92 z92Var11 = (z92) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (z92Var11.N(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.settings_custom_user_agent, z92Var11), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var11, 0, 0, 262142);
                } else {
                    z92Var11.Q();
                }
                return nm6Var;
            case 11:
                z92 z92Var12 = (z92) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                if (z92Var12.N(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    mb6.b(ao2.B(R.string.settings_backup_passphrase, z92Var12), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var12, 0, 0, 262142);
                } else {
                    z92Var12.Q();
                }
                return nm6Var;
            case lo8.c /* 12 */:
                z92 z92Var13 = (z92) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                if (!z92Var13.N(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    z92Var13.Q();
                }
                return nm6Var;
            case 13:
                z92 z92Var14 = (z92) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                if (!z92Var14.N(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    z92Var14.Q();
                }
                return nm6Var;
            case 14:
                ((i63) ((xw0) obj)).e0((lq3) obj2);
                return nm6Var;
            case xb8.e /* 15 */:
                wx0 wx0Var = (wx0) obj2;
                i63 i63Var = (i63) ((xw0) obj);
                i63Var.L = wx0Var;
                jz3 jz3Var = i63Var.P;
                zn1 zn1Var = ay0.h;
                zl4 zl4Var = (zl4) wx0Var;
                zl4Var.getClass();
                i63Var.a0((wc1) qp2.g0(zl4Var, zn1Var));
                zl4 zl4Var2 = (zl4) wx0Var;
                p53 p53Var = (p53) qp2.g0(zl4Var2, ay0.n);
                if (i63Var.J != p53Var) {
                    i63Var.J = p53Var;
                    i63Var.F();
                    i63 i63VarU = i63Var.u();
                    if (i63VarU != null) {
                        i63VarU.D();
                    } else {
                        q84 q84Var = i63Var.x;
                        if (q84Var != null) {
                            ((sd) q84Var).invalidate();
                        }
                    }
                    i63Var.E();
                    for (kq3 kq3Var = jz3Var.f; kq3Var != null; kq3Var = kq3Var.p) {
                        kq3Var.V();
                    }
                }
                i63Var.f0((as6) qp2.g0(zl4Var2, ay0.t));
                kq3 kq3Var2 = jz3Var.f;
                if ((kq3Var2.n & 32768) != 0) {
                    while (kq3Var2 != null) {
                        if ((kq3Var2.m & 32768) != 0) {
                            ?? M = kq3Var2;
                            ?? nu3Var = 0;
                            while (M != 0) {
                                if (M instanceof ux0) {
                                    kq3 kq3Var3 = ((kq3) ((ux0) M)).k;
                                    if (kq3Var3.x) {
                                        rz3.c(kq3Var3);
                                    } else {
                                        kq3Var3.t = true;
                                    }
                                } else if ((M.m & 32768) != 0 && (M instanceof ic1)) {
                                    kq3 kq3Var4 = ((ic1) M).z;
                                    int i = 0;
                                    while (kq3Var4 != null) {
                                        if ((kq3Var4.m & 32768) != 0) {
                                            i++;
                                            if (i == 1) {
                                                M = M;
                                                nu3Var = nu3Var;
                                                nu3Var = nu3Var;
                                                M = kq3Var4;
                                            } else {
                                                if (nu3Var == 0) {
                                                    nu3Var = new nu3(0, new kq3[16]);
                                                }
                                                if (M != 0) {
                                                    nu3Var.b(M);
                                                    M = 0;
                                                }
                                                nu3Var.b(kq3Var4);
                                            }
                                        } else {
                                            M = M;
                                            nu3Var = nu3Var;
                                        }
                                        kq3Var4 = kq3Var4.p;
                                        M = M;
                                        nu3Var = nu3Var;
                                    }
                                    if (i == 1) {
                                        M = M;
                                        nu3Var = nu3Var;
                                    } else {
                                        M = M;
                                        nu3Var = nu3Var;
                                    }
                                }
                                M = t60.M(nu3Var);
                            }
                        }
                        if ((kq3Var2.n & 32768) != 0) {
                            kq3Var2 = kq3Var2.p;
                        }
                    }
                }
                return nm6Var;
            case 16:
                ((i63) ((xw0) obj)).d0((am3) obj2);
                return nm6Var;
            case 17:
                ((Integer) obj2).getClass();
                ((i63) ((xw0) obj)).getClass();
                return nm6Var;
            case 18:
                u21 u21Var = (u21) obj;
                s21 s21Var = (s21) obj2;
                u21Var.getClass();
                s21Var.getClass();
                u21 u21VarJ = u21Var.J(s21Var.getKey());
                iq1 iq1Var = iq1.k;
                if (u21VarJ == iq1Var) {
                    return s21Var;
                }
                hq3 hq3Var = hq3.m;
                w21 w21Var = (w21) u21VarJ.b0(hq3Var);
                if (w21Var == null) {
                    mt0Var = new mt0(s21Var, u21VarJ);
                } else {
                    u21 u21VarJ2 = u21VarJ.J(hq3Var);
                    if (u21VarJ2 == iq1Var) {
                        return new mt0(w21Var, s21Var);
                    }
                    mt0Var = new mt0(w21Var, new mt0(s21Var, u21VarJ2));
                }
                return mt0Var;
            case 19:
                return ((u21) obj).T((s21) obj2);
            case 20:
                return ((u21) obj).T((s21) obj2);
            case 21:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 22:
                ho3 ho3Var = (ho3) obj;
                Throwable cancellationException = (Throwable) obj2;
                ho3Var.getClass();
                du0 du0Var = ho3Var.b;
                if (cancellationException == null) {
                    cancellationException = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                du0Var.V(new ku0(cancellationException, false));
                return nm6Var;
            case 23:
                return Boolean.valueOf(qp2.o(obj, obj2));
            case 24:
                nb3 nb3Var = (nb3) obj2;
                return qp2.W(Integer.valueOf(nb3Var.h()), Integer.valueOf(nb3Var.i()));
            case 25:
                Map mapD = ((wb3) obj2).d();
                if (mapD.isEmpty()) {
                    return null;
                }
                return mapD;
            case 26:
                lw3 lw3Var = (lw3) obj2;
                wv3 wv3Var = lw3Var.b;
                LinkedHashMap linkedHashMap2 = wv3Var.m;
                uw<pv3> uwVar = wv3Var.f;
                LinkedHashMap linkedHashMap3 = wv3Var.l;
                ArrayList arrayList = new ArrayList();
                Bundle bundleB2 = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                Bundle bundle = wv3Var.d;
                if (bundle != null && bundle.containsKey("android-support-nav:controller:navigatorState:names")) {
                    ArrayList<String> stringArrayList = bundle.getStringArrayList("android-support-nav:controller:navigatorState:names");
                    if (stringArrayList == null) {
                        gs7.c("android-support-nav:controller:navigatorState:names");
                        throw null;
                    }
                    for (String str : stringArrayList) {
                        str.getClass();
                        if (bundle.containsKey(str)) {
                            Bundle bundle2 = bundle.getBundle(str);
                            if (bundle2 == null) {
                                gs7.c(str);
                                throw null;
                            }
                            arrayList.add(str);
                            bundleB2.putBundle(str, bundle2);
                        }
                    }
                }
                for (Map.Entry entry : il3.Y(wv3Var.s.a).entrySet()) {
                    ((px3) entry.getValue()).getClass();
                }
                if (!arrayList.isEmpty()) {
                    bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                    qu2.E(bundleB2, "android-support-nav:controller:navigatorState:names", arrayList);
                    bundleB.putBundle("android-support-nav:controller:navigatorState", bundleB2);
                }
                if (uwVar.isEmpty()) {
                    linkedHashMap = linkedHashMap2;
                    if (wv3Var.e != null) {
                        if (bundleB == null) {
                            bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                        }
                        Bundle[] bundleArr = wv3Var.e;
                        bundleArr.getClass();
                        List listD1 = ix.d1(bundleArr);
                        bundleB.putParcelableArrayList("android-support-nav:controller:backStack", listD1 instanceof ArrayList ? (ArrayList) listD1 : new ArrayList<>(listD1));
                    }
                } else {
                    if (bundleB == null) {
                        bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    for (pv3 pv3Var : uwVar) {
                        pv3Var.getClass();
                        int i2 = pv3Var.l.l.a;
                        String str2 = pv3Var.p;
                        Bundle bundleB3 = pv3Var.b();
                        LinkedHashMap linkedHashMap4 = linkedHashMap2;
                        Bundle bundleB4 = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                        pv3Var.r.H(bundleB4);
                        Bundle bundleB5 = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                        bundleB5.putString("nav-entry-state:id", str2);
                        bundleB5.putInt("nav-entry-state:destination-id", i2);
                        if (bundleB3 == null) {
                            bundleB3 = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                        }
                        bundleB5.putBundle("nav-entry-state:args", bundleB3);
                        bundleB5.putBundle("nav-entry-state:saved-state", bundleB4);
                        arrayList2.add(bundleB5);
                        linkedHashMap2 = linkedHashMap4;
                    }
                    linkedHashMap = linkedHashMap2;
                    bundleB.putParcelableArrayList("android-support-nav:controller:backStack", arrayList2);
                }
                if (!linkedHashMap3.isEmpty()) {
                    if (bundleB == null) {
                        bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                    }
                    int[] iArr = new int[linkedHashMap3.size()];
                    ArrayList arrayList3 = new ArrayList();
                    int i3 = 0;
                    for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
                        int iIntValue15 = ((Number) entry2.getKey()).intValue();
                        String str3 = (String) entry2.getValue();
                        int i4 = i3 + 1;
                        iArr[i3] = iIntValue15;
                        if (str3 == null) {
                            str3 = "";
                        }
                        arrayList3.add(str3);
                        i3 = i4;
                    }
                    bundleB.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
                    qu2.E(bundleB, "android-support-nav:controller:backStackIds", arrayList3);
                }
                if (!linkedHashMap.isEmpty()) {
                    if (bundleB == null) {
                        bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                        String str4 = (String) entry3.getKey();
                        uw uwVar2 = (uw) entry3.getValue();
                        arrayList4.add(str4);
                        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
                        Iterator it = uwVar2.iterator();
                        while (it.hasNext()) {
                            zg zgVar = ((sv3) it.next()).a;
                            Bundle bundleB6 = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                            bundleB6.putString("nav-entry-state:id", (String) zgVar.c);
                            bundleB6.putInt("nav-entry-state:destination-id", zgVar.b);
                            Bundle bundleB7 = (Bundle) zgVar.d;
                            if (bundleB7 == null) {
                                bundleB7 = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                            }
                            bundleB6.putBundle("nav-entry-state:args", bundleB7);
                            bundleB6.putBundle("nav-entry-state:saved-state", (Bundle) zgVar.e);
                            arrayList5.add(bundleB6);
                        }
                        bundleB.putParcelableArrayList("android-support-nav:controller:backStackStates:" + str4, arrayList5);
                    }
                    qu2.E(bundleB, "android-support-nav:controller:backStackStates", arrayList4);
                }
                if (lw3Var.e) {
                    if (bundleB == null) {
                        bundleB = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
                    }
                    bundleB.putBoolean("android-support-nav:controller:deepLinkHandled", lw3Var.e);
                }
                return bundleB;
            case 27:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 28:
                sb5 sb5Var = (sb5) obj2;
                Map map = sb5Var.k;
                du3 du3Var = sb5Var.l;
                Object[] objArr = du3Var.b;
                Object[] objArr2 = du3Var.c;
                long[] jArr = du3Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j = jArr[i5];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8 - ((~(i5 - length)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((255 & j) < 128) {
                                    int i8 = (i5 << 3) + i7;
                                    Object obj3 = objArr[i8];
                                    Map mapD2 = ((ub5) objArr2[i8]).d();
                                    if (mapD2.isEmpty()) {
                                        map.remove(obj3);
                                    } else {
                                        map.put(obj3, mapD2);
                                    }
                                }
                                j >>= 8;
                            }
                            if (i6 == 8) {
                                if (i5 != length) {
                                    i5++;
                                }
                            }
                        } else if (i5 != length) {
                            i5++;
                        }
                    }
                }
                if (map.isEmpty()) {
                    return null;
                }
                return map;
            default:
                return obj2;
        }
    }
}
