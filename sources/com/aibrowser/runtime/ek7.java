package com.aibrowser.runtime;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ek7 implements s14 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final ay1 f = new ay1("key", ak7.i(ak7.g(zj7.class, new mj7(1))));
    public static final ay1 g = new ay1("value", ak7.i(ak7.g(zj7.class, new mj7(2))));
    public static final wt2 h = wt2.d;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final lk7 d = new lk7(this, (byte) 1);

    public ek7(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2) {
        this.a = byteArrayOutputStream;
        this.b = map;
        this.c = map2;
    }

    public static int f(ay1 ay1Var) {
        zj7 zj7Var = (zj7) ay1Var.b(zj7.class);
        if (zj7Var != null) {
            return zj7Var.zza();
        }
        throw new er1("Field has no @Protobuf config");
    }

    @Override // com.aibrowser.runtime.s14
    public final s14 a(ay1 ay1Var, Object obj) {
        b(ay1Var, obj, true);
        return this;
    }

    public final void b(ay1 ay1Var, Object obj, boolean z) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return;
            }
            h((f(ay1Var) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(e);
            h(bytes.length);
            this.a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                b(ay1Var, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                g(h, ay1Var, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (z && dDoubleValue == 0.0d) {
                return;
            }
            h((f(ay1Var) << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(dDoubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z && fFloatValue == 0.0f) {
                return;
            }
            h((f(ay1Var) << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            e(ay1Var, ((Number) obj).longValue(), z);
            return;
        }
        if (obj instanceof Boolean) {
            c(ay1Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return;
            }
            h((f(ay1Var) << 3) | 2);
            h(bArr.length);
            this.a.write(bArr);
            return;
        }
        r14 r14Var = (r14) this.b.get(obj.getClass());
        if (r14Var != null) {
            g(r14Var, ay1Var, obj, z);
            return;
        }
        np6 np6Var = (np6) this.c.get(obj.getClass());
        if (np6Var != null) {
            lk7 lk7Var = this.d;
            lk7Var.b = false;
            lk7Var.d = ay1Var;
            lk7Var.c = z;
            np6Var.a(obj, lk7Var);
            return;
        }
        if (obj instanceof uj7) {
            c(ay1Var, ((uj7) obj).zza(), true);
        } else if (obj instanceof Enum) {
            c(ay1Var, ((Enum) obj).ordinal(), true);
        } else {
            g(wt2.f, ay1Var, obj, z);
        }
    }

    public final void c(ay1 ay1Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        zj7 zj7Var = (zj7) ay1Var.b(zj7.class);
        if (zj7Var == null) {
            throw new er1("Field has no @Protobuf config");
        }
        int iOrdinal = zj7Var.zzb().ordinal();
        if (iOrdinal == 0) {
            h(zj7Var.zza() << 3);
            h(i);
        } else if (iOrdinal == 1) {
            h(zj7Var.zza() << 3);
            h((i + i) ^ (i >> 31));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            h((zj7Var.zza() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    @Override // com.aibrowser.runtime.s14
    public final /* synthetic */ s14 d(ay1 ay1Var, long j) throws IOException {
        e(ay1Var, j, true);
        return this;
    }

    public final void e(ay1 ay1Var, long j, boolean z) throws IOException {
        if (z && j == 0) {
            return;
        }
        zj7 zj7Var = (zj7) ay1Var.b(zj7.class);
        if (zj7Var == null) {
            throw new er1("Field has no @Protobuf config");
        }
        int iOrdinal = zj7Var.zzb().ordinal();
        if (iOrdinal == 0) {
            h(zj7Var.zza() << 3);
            i(j);
        } else if (iOrdinal == 1) {
            h(zj7Var.zza() << 3);
            i((j >> 63) ^ (j + j));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            h((zj7Var.zza() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void g(r14 r14Var, ay1 ay1Var, Object obj, boolean z) throws IOException {
        qj7 qj7Var = new qj7((byte) 1);
        qj7Var.l = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = qj7Var;
            try {
                r14Var.a(obj, this);
                this.a = outputStream;
                long j = qj7Var.l;
                qj7Var.close();
                if (z && j == 0) {
                    return;
                }
                h((f(ay1Var) << 3) | 2);
                i(j);
                r14Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                qj7Var.close();
            } catch (Throwable th3) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                } catch (Exception unused) {
                }
            }
            throw th2;
        }
    }

    public final void h(int i) throws IOException {
        while (true) {
            long j = i & (-128);
            OutputStream outputStream = this.a;
            if (j == 0) {
                outputStream.write(i & 127);
                return;
            } else {
                outputStream.write((i & 127) | 128);
                i >>>= 7;
            }
        }
    }

    public final void i(long j) throws IOException {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & 127);
                return;
            } else {
                outputStream.write((((int) j) & 127) | 128);
                j >>>= 7;
            }
        }
    }
}
