package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class so4 implements nn5, gj0 {
    public final String a;
    public final sa2 b;
    public final int c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final b73 i;
    public final b73 j;
    public final b73 k;

    public so4(String str, sa2 sa2Var, int i) {
        this.a = str;
        this.b = sa2Var;
        this.c = i;
        String[] strArr = new String[i];
        final byte b = 0;
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i3 = this.c;
        this.f = new List[i3];
        this.g = new boolean[i3];
        this.h = mq1.k;
        z72 z72Var = new z72(this) { // from class: com.aibrowser.runtime.ro4
            public final /* synthetic */ so4 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b2 = b;
                so4 so4Var = this.l;
                switch (b2) {
                    case 0:
                        sa2 sa2Var2 = so4Var.b;
                        return sa2Var2 != null ? sa2Var2.c() : as7.a;
                    case 1:
                        return he.r(so4Var.b != null ? new ArrayList(0) : null);
                    default:
                        return Integer.valueOf(nl7.a(so4Var, (nn5[]) so4Var.j.getValue()));
                }
            }
        };
        fc3 fc3Var = fc3.k;
        this.i = hw2.t(fc3Var, z72Var);
        final byte b2 = 1;
        this.j = hw2.t(fc3Var, new z72(this) { // from class: com.aibrowser.runtime.ro4
            public final /* synthetic */ so4 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b3 = b2;
                so4 so4Var = this.l;
                switch (b3) {
                    case 0:
                        sa2 sa2Var2 = so4Var.b;
                        return sa2Var2 != null ? sa2Var2.c() : as7.a;
                    case 1:
                        return he.r(so4Var.b != null ? new ArrayList(0) : null);
                    default:
                        return Integer.valueOf(nl7.a(so4Var, (nn5[]) so4Var.j.getValue()));
                }
            }
        });
        final byte b3 = 2;
        this.k = hw2.t(fc3Var, new z72(this) { // from class: com.aibrowser.runtime.ro4
            public final /* synthetic */ so4 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b4 = b3;
                so4 so4Var = this.l;
                switch (b4) {
                    case 0:
                        sa2 sa2Var2 = so4Var.b;
                        return sa2Var2 != null ? sa2Var2.c() : as7.a;
                    case 1:
                        return he.r(so4Var.b != null ? new ArrayList(0) : null);
                    default:
                        return Integer.valueOf(nl7.a(so4Var, (nn5[]) so4Var.j.getValue()));
                }
            }
        });
    }

    @Override // com.aibrowser.runtime.nn5
    public final String a() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.gj0
    public final Set b() {
        return this.h.keySet();
    }

    @Override // com.aibrowser.runtime.nn5
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // com.aibrowser.runtime.nn5
    public final int e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof so4) {
            nn5 nn5Var = (nn5) obj;
            if (this.a.equals(nn5Var.a()) && Arrays.equals((nn5[]) this.j.getValue(), (nn5[]) ((so4) obj).j.getValue())) {
                int iE = nn5Var.e();
                int i = this.c;
                if (i == iE) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (qp2.o(i(i2).a(), nn5Var.i(i2).a()) && qp2.o(i(i2).h(), nn5Var.i(i2).h())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.nn5
    public final String f(int i) {
        return this.e[i];
    }

    @Override // com.aibrowser.runtime.nn5
    public final List g(int i) {
        List list = this.f[i];
        return list == null ? lq1.k : list;
    }

    @Override // com.aibrowser.runtime.nn5
    public final List getAnnotations() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.nn5
    public et2 h() {
        return s06.b;
    }

    public int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // com.aibrowser.runtime.nn5
    public nn5 i(int i) {
        return ((zz2[]) this.i.getValue())[i].d();
    }

    @Override // com.aibrowser.runtime.nn5
    public final boolean k(int i) {
        return this.g[i];
    }

    public final void l(String str, boolean z) {
        str.getClass();
        int i = this.d + 1;
        this.d = i;
        String[] strArr = this.e;
        strArr[i] = str;
        this.g[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                map.put(strArr[i2], Integer.valueOf(i2));
            }
            this.h = map;
        }
    }

    public String toString() {
        return nl7.b(this);
    }
}
