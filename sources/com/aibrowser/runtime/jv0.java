package com.aibrowser.runtime;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class jv0 extends y75 {
    public final zu1 b0;
    public final HashMap Y = new HashMap();
    public final HashMap Z = new HashMap();
    public final HashMap a0 = new HashMap();
    public final AtomicReference c0 = new AtomicReference();

    public jv0(ArrayList arrayList, ArrayList arrayList2) {
        zu1 zu1Var = new zu1();
        new HashMap();
        zu1Var.a = new ArrayDeque();
        this.b0 = zu1Var;
        ArrayList<mu0> arrayList3 = new ArrayList();
        arrayList3.add(mu0.b(zu1Var, zu1.class, o16.class, zx4.class));
        arrayList3.add(mu0.b(this, jv0.class, new Class[0]));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            mu0 mu0Var = (mu0) it.next();
            if (mu0Var != null) {
                arrayList3.add(mu0Var);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(it2.next());
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((ux4) it3.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(componentRegistrar.a());
                        it3.remove();
                    }
                } catch (bq2 e) {
                    it3.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            if (this.Y.isEmpty()) {
                rl3.B(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(this.Y.keySet());
                arrayList6.addAll(arrayList3);
                rl3.B(arrayList6);
            }
            for (final mu0 mu0Var2 : arrayList3) {
                this.Y.put(mu0Var2, new c73(new ux4(this, mu0Var2) { // from class: com.aibrowser.runtime.hv0
                    public final jv0 a;
                    public final mu0 b;

                    {
                        this.a = this;
                        this.b = mu0Var2;
                    }

                    @Override // com.aibrowser.runtime.ux4
                    public final Object get() {
                        mu0 mu0Var3 = this.b;
                        return mu0Var3.d.k(new x55(mu0Var3, this.a));
                    }
                }));
            }
            arrayList5.addAll(V(arrayList3));
            arrayList5.addAll(W());
            U();
        }
        Iterator it4 = arrayList5.iterator();
        while (it4.hasNext()) {
            ((Runnable) it4.next()).run();
        }
        Boolean bool = (Boolean) this.c0.get();
        if (bool != null) {
            T(this.Y, bool.booleanValue());
        }
    }

    @Override // com.aibrowser.runtime.y75
    public final synchronized ux4 C(Class cls) {
        return (ux4) this.Z.get(cls);
    }

    @Override // com.aibrowser.runtime.y75
    public final synchronized ux4 O(Class cls) {
        zb3 zb3Var = (zb3) this.a0.get(cls);
        if (zb3Var != null) {
            return zb3Var;
        }
        return iv0.a;
    }

    public final void T(HashMap map, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            mu0 mu0Var = (mu0) entry.getKey();
            mu0Var.getClass();
        }
        zu1 zu1Var = this.b0;
        synchronized (zu1Var) {
            try {
                arrayDeque = zu1Var.a;
                if (arrayDeque != null) {
                    zu1Var.a = null;
                } else {
                    arrayDeque = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                zu3.c();
            }
        }
    }

    public final void U() {
        HashMap map = this.Z;
        HashMap map2 = this.a0;
        for (mu0 mu0Var : this.Y.keySet()) {
            for (bd1 bd1Var : mu0Var.b) {
                boolean z = bd1Var.b == 2;
                Class cls = bd1Var.a;
                if (z && !map2.containsKey(cls)) {
                    Set set = Collections.EMPTY_SET;
                    zb3 zb3Var = new zb3();
                    zb3Var.b = null;
                    zb3Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    zb3Var.a.addAll(set);
                    map2.put(cls, zb3Var);
                } else if (map.containsKey(cls)) {
                    continue;
                } else {
                    byte b = bd1Var.b;
                    if (b == 1) {
                        throw new cd1("Unsatisfied dependency for component " + mu0Var + ": " + cls);
                    }
                    if (b != 2) {
                        map.put(cls, y64.a());
                    }
                }
            }
        }
    }

    public final ArrayList V(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            mu0 mu0Var = (mu0) it.next();
            if (!mu0Var.c) {
                ux4 ux4Var = (ux4) this.Y.get(mu0Var);
                for (Class cls : mu0Var.a) {
                    HashMap map = this.Z;
                    if (map.containsKey(cls)) {
                        arrayList2.add(j4.b((y64) ((ux4) map.get(cls)), ux4Var));
                    } else {
                        map.put(cls, ux4Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList W() {
        HashMap map = this.a0;
        ArrayList arrayList = new ArrayList();
        HashMap map2 = new HashMap();
        for (Map.Entry entry : this.Y.entrySet()) {
            mu0 mu0Var = (mu0) entry.getKey();
            if (mu0Var.c) {
                ux4 ux4Var = (ux4) entry.getValue();
                for (Class cls : mu0Var.a) {
                    if (!map2.containsKey(cls)) {
                        map2.put(cls, new HashSet());
                    }
                    ((Set) map2.get(cls)).add(ux4Var);
                }
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (map.containsKey(entry2.getKey())) {
                zb3 zb3Var = (zb3) map.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(j4.a(zb3Var, (ux4) it.next()));
                }
            } else {
                Class cls2 = (Class) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                zb3 zb3Var2 = new zb3();
                zb3Var2.b = null;
                zb3Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                zb3Var2.a.addAll(set);
                map.put(cls2, zb3Var2);
            }
        }
        return arrayList;
    }
}
