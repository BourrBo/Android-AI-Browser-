package com.aibrowser.runtime;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xz {
    public final String a;
    public final Integer b;
    public final yq1 c;
    public final long d;
    public final long e;
    public final Map f;

    public xz(String str, Integer num, yq1 yq1Var, long j, long j2, HashMap map) {
        this.a = str;
        this.b = num;
        this.c = yq1Var;
        this.d = j;
        this.e = j2;
        this.f = map;
    }

    public final String a(String str) {
        String str2 = (String) this.f.get(str);
        return str2 == null ? "" : str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final lc c() {
        lc lcVar = new lc();
        String str = this.a;
        if (str == null) {
            zu3.f("Null transportName");
            return null;
        }
        lcVar.k = str;
        lcVar.l = this.b;
        yq1 yq1Var = this.c;
        if (yq1Var == null) {
            zu3.f("Null encodedPayload");
            return null;
        }
        lcVar.m = yq1Var;
        lcVar.n = Long.valueOf(this.d);
        lcVar.o = Long.valueOf(this.e);
        lcVar.p = new HashMap(this.f);
        return lcVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xz) {
            xz xzVar = (xz) obj;
            if (this.a.equals(xzVar.a)) {
                Integer num = xzVar.b;
                Integer num2 = this.b;
                if (num2 != null ? num2.equals(num) : num == null) {
                    if (this.c.equals(xzVar.c) && this.d == xzVar.d && this.e == xzVar.e && this.f.equals(xzVar.f)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.e;
        return this.f.hashCode() ^ ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003);
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.a + ", code=" + this.b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + "}";
    }
}
