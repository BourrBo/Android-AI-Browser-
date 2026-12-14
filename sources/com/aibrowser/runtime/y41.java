package com.aibrowser.runtime;

import android.app.ActivityManager;
import android.app.DownloadManager;
import android.content.ContentResolver;
import android.content.Context;
import android.util.Log;
import com.aibrowser.core.database.AiBrowserDatabase;
import java.time.Clock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class y41 implements sx4 {
    public final z41 a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public y41(z41 z41Var, int i) {
        this.a = z41Var;
        this.b = i;
    }

    @Override // com.aibrowser.runtime.tx4
    public final Object get() {
        String name;
        m85 m85VarD;
        boolean zContainsKey;
        z41 z41Var = this.a;
        byte b = this.b;
        switch (b) {
            case 0:
                return new hs1((l71) z41Var.c.get(), (oi) z41Var.d.get());
            case 1:
                return new l71(z41Var.a.a);
            case 2:
                return new oi();
            case 3:
                return new tc(z41Var.a.a);
            case 4:
                return q5.l((qi0) z41Var.g.get(), new uq0());
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return q5.f(z41Var.a.a);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new g71(z41Var.a.a, (wr1) z41Var.j.get());
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return new wr1(z41Var.a.a, (ei) z41Var.i.get());
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return new ei();
            case lo8.a /* 9 */:
                return new ff(z41Var.a.a, (DownloadManager) z41Var.l.get(), new fr2(q5.h((AiBrowserDatabase) z41Var.m.get()), (byte) 18), (hs1) z41Var.e.get(), new kk1(new ao6()), new sj3((ContentResolver) z41Var.n.get()), (Clock) z41Var.o.get());
            case lo8.b /* 10 */:
                return q5.i(z41Var.a.a);
            case 11:
                Context context = z41Var.a.a;
                if (j06.o0("ai_browser.db")) {
                    lw.n("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ml2 ml2Var = new ml2((byte) 2);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                ArrayList arrayList3 = new ArrayList();
                gy2 gy2VarB = f35.a.b(AiBrowserDatabase.class);
                if (!linkedHashSet2.isEmpty()) {
                    Iterator it = linkedHashSet2.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        if (linkedHashSet.contains(Integer.valueOf(iIntValue))) {
                            lw.e(ps4.h(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: "));
                            return null;
                        }
                    }
                }
                wz7 wz7Var = new wz7((byte) 13);
                Object systemService = context.getSystemService("activity");
                ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                w75 w75Var = (activityManager == null || activityManager.isLowRamDevice()) ? w75.k : w75.l;
                hw hwVar = iw.e;
                m71 m71Var = new m71(context, "ai_browser.db", wz7Var, ml2Var, arrayList, false, w75Var, hwVar, hwVar, null, true, false, linkedHashSet, null, null, null, arrayList2, arrayList3, false, null, null);
                Class clsM = hw2.m(gy2VarB);
                Package r3 = clsM.getPackage();
                if (r3 == null || (name = r3.getName()) == null) {
                    name = "";
                }
                String canonicalName = clsM.getCanonicalName();
                canonicalName.getClass();
                if (name.length() != 0) {
                    canonicalName = canonicalName.substring(name.length() + 1);
                }
                String strReplace = canonicalName.replace('.', '_');
                strReplace.getClass();
                String strConcat = strReplace.concat("_Impl");
                try {
                    Class<?> cls = Class.forName(name.length() == 0 ? strConcat : name + '.' + strConcat, true, clsM.getClassLoader());
                    cls.getClass();
                    x75 x75Var = (x75) cls.getDeclaredConstructor(null).newInstance(null);
                    x75Var.getClass();
                    x75Var.k = true;
                    try {
                        m85VarD = x75Var.d();
                        m85VarD.getClass();
                    } catch (n04 unused) {
                        m85VarD = null;
                    }
                    if (m85VarD == null) {
                        new xl3(m71Var, new tc3(x75Var), new uw1(x75Var));
                        throw null;
                    }
                    x75Var.e = new xl3(m71Var, m85VarD, new a42(2, x75Var, y75.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1, (byte) 1));
                    x75Var.f = x75Var.c();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Set setH = x75Var.h();
                    List list = m71Var.n;
                    int size = list.size();
                    boolean[] zArr = new boolean[size];
                    Iterator it2 = setH.iterator();
                    while (true) {
                        int i = -1;
                        if (!it2.hasNext()) {
                            int size2 = list.size() - 1;
                            if (size2 >= 0) {
                                while (true) {
                                    int i2 = size2 - 1;
                                    if (size2 >= size || !zArr[size2]) {
                                        lw.n("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                                        return null;
                                    }
                                    if (i2 >= 0) {
                                        size2 = i2;
                                    }
                                }
                            }
                            for (wo3 wo3Var : x75Var.b(linkedHashMap)) {
                                byte b2 = wo3Var.a;
                                byte b3 = wo3Var.b;
                                LinkedHashMap linkedHashMap2 = m71Var.d.a;
                                if (linkedHashMap2.containsKey(Integer.valueOf(b2))) {
                                    Map map = (Map) linkedHashMap2.get(Integer.valueOf(b2));
                                    if (map == null) {
                                        map = mq1.k;
                                    }
                                    zContainsKey = map.containsKey(Integer.valueOf(b3));
                                } else {
                                    zContainsKey = false;
                                }
                                if (!zContainsKey) {
                                    Integer numValueOf = Integer.valueOf(wo3Var.a);
                                    Object treeMap = linkedHashMap2.get(numValueOf);
                                    if (treeMap == null) {
                                        treeMap = new TreeMap();
                                        linkedHashMap2.put(numValueOf, treeMap);
                                    }
                                    TreeMap treeMap2 = (TreeMap) treeMap;
                                    if (treeMap2.containsKey(Integer.valueOf(b3))) {
                                        Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(b3)) + " with " + wo3Var);
                                    }
                                    treeMap2.put(Integer.valueOf(b3), wo3Var);
                                }
                            }
                            LinkedHashMap linkedHashMapI = x75Var.i();
                            List list2 = m71Var.m;
                            boolean[] zArr2 = new boolean[list2.size()];
                            for (Map.Entry entry : linkedHashMapI.entrySet()) {
                                gy2 gy2Var = (gy2) entry.getKey();
                                for (gy2 gy2Var2 : (List) entry.getValue()) {
                                    int size3 = list2.size() - 1;
                                    if (size3 >= 0) {
                                        while (true) {
                                            int i3 = size3 - 1;
                                            if (gy2Var2.L(list2.get(size3))) {
                                                zArr2[size3] = true;
                                            } else if (i3 < 0) {
                                                size3 = -1;
                                            } else {
                                                size3 = i3;
                                            }
                                        }
                                    } else {
                                        size3 = -1;
                                    }
                                    if (size3 < 0) {
                                        zu3.q("A required type converter (", gy2Var2.q(), ") for ", gy2Var.q(), " is missing in the database configuration.");
                                        return null;
                                    }
                                    Object obj = list2.get(size3);
                                    gy2Var2.getClass();
                                    obj.getClass();
                                    x75Var.j.put(gy2Var2, obj);
                                }
                            }
                            int size4 = list2.size() - 1;
                            if (size4 >= 0) {
                                while (true) {
                                    int i4 = size4 - 1;
                                    if (!zArr2[size4]) {
                                        lw.v("Unexpected type converter ", list2.get(size4), ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                                        return null;
                                    }
                                    if (i4 >= 0) {
                                        size4 = i4;
                                    }
                                }
                            }
                            x75Var.c = m71Var.h;
                            x75Var.d = new sf6(m71Var.i);
                            Executor executor = x75Var.c;
                            if (executor == null) {
                                qp2.m0("internalQueryExecutor");
                                throw null;
                            }
                            e11 e11VarJ = qp2.j(t60.L(new tv1(executor), vp2.b()));
                            x75Var.a = e11VarJ;
                            u21 u21Var = e11VarJ.k;
                            sf6 sf6Var = x75Var.d;
                            if (sf6Var == null) {
                                qp2.m0("internalTransactionExecutor");
                                throw null;
                            }
                            x75Var.b = u21Var.T(new tv1(sf6Var));
                            x75Var.h = m71Var.f;
                            xl3 xl3Var = x75Var.e;
                            if (xl3Var == null) {
                                qp2.m0("connectionManager");
                                throw null;
                            }
                            g26 g26VarA = (g26) xl3Var.g;
                            if (g26VarA == null) {
                                g26VarA = null;
                            } else {
                                while (!(g26VarA instanceof pr4)) {
                                    if (g26VarA instanceof jc1) {
                                        g26VarA = ((jc1) g26VarA).a();
                                    } else {
                                        g26VarA = null;
                                    }
                                }
                            }
                            xl3 xl3Var2 = x75Var.e;
                            if (xl3Var2 == null) {
                                qp2.m0("connectionManager");
                                throw null;
                            }
                            g26 g26VarA2 = (g26) xl3Var2.g;
                            if (g26VarA2 == null) {
                                g26VarA2 = null;
                            } else {
                                while (!(g26VarA2 instanceof pz)) {
                                    if (g26VarA2 instanceof jc1) {
                                        g26VarA2 = ((jc1) g26VarA2).a();
                                    } else {
                                        g26VarA2 = null;
                                    }
                                }
                            }
                            return (AiBrowserDatabase) x75Var;
                        }
                        gy2 gy2Var3 = (gy2) it2.next();
                        int size5 = list.size() - 1;
                        if (size5 >= 0) {
                            while (true) {
                                int i5 = size5 - 1;
                                if (gy2Var3.L(list.get(size5))) {
                                    zArr[size5] = true;
                                    i = size5;
                                } else if (i5 >= 0) {
                                    size5 = i5;
                                }
                            }
                        }
                        if (i < 0) {
                            zu3.h("A required auto migration spec (", gy2Var3.q(), ") is missing in the database configuration.");
                            return null;
                        }
                        linkedHashMap.put(gy2Var3, list.get(i));
                    }
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException("Cannot find implementation for " + clsM.getCanonicalName() + ". " + strConcat + " does not exist. Is Room annotation processor correctly configured?", e);
                } catch (IllegalAccessException e2) {
                    throw new RuntimeException("Cannot access the constructor " + clsM.getCanonicalName(), e2);
                } catch (InstantiationException e3) {
                    throw new RuntimeException("Failed to create an instance of " + clsM.getCanonicalName(), e3);
                }
                break;
                break;
            case lo8.c /* 12 */:
                return q5.g(z41Var.a.a);
            case 13:
                Clock clockSystemUTC = Clock.systemUTC();
                clockSystemUTC.getClass();
                return clockSystemUTC;
            case 14:
                return new nc(new eh0(z41Var.a.a, (vt) z41Var.q.get()), (kv) z41Var.r.get());
            case xb8.e /* 15 */:
                return new vt();
            case 16:
                return new kv();
            case 17:
                return new m44(z41Var.a.a);
            case 18:
                return new p9();
            case 19:
                return new qs((lr1) z41Var.x.get(), (lr1) z41Var.x.get(), new eh0((nt) z41Var.y.get(), (nc) z41Var.s.get()), new vj8((byte) 17), (kv) z41Var.r.get(), q5.c());
            case 20:
                return new lr1((o51) z41Var.v.get(), (oc) z41Var.w.get(), (hs1) z41Var.e.get());
            case 21:
                return new o51(z41Var.a.a);
            case 22:
                return new oc();
            case 23:
                return q5.d();
            case 24:
                return new wj2();
            case 25:
                return new lf6(z41Var.a.a);
            case 26:
                return new we0();
            case 27:
                return new hg();
            case 28:
                return new yk4();
            case 29:
                return q5.o((r34) z41Var.h.get());
            case 30:
                return new di(z41Var.a.a, (hs1) z41Var.e.get());
            case 31:
                return new sr5(z41Var.a.a, (lf6) z41Var.B.get());
            case 32:
                return new rr1(z41Var.a.a, new ln3((AiBrowserDatabase) z41Var.m.get()), (hs1) z41Var.e.get(), (g71) z41Var.k.get(), (Clock) z41Var.o.get());
            case 33:
                return new iu6(z41Var.a.a);
            default:
                throw new AssertionError((int) b);
        }
    }
}
