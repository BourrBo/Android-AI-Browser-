package com.aibrowser.runtime;

import android.content.ClipData;
import android.os.Parcel;
import android.text.Annotation;
import android.text.Spanned;
import android.util.Base64;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class et implements z72 {
    public final /* synthetic */ byte k = 1;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ et(vs vsVar, hv hvVar, boolean z) {
        this.m = vsVar;
        this.n = hvVar;
        this.l = z;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:75:0x016f  */
    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        an anVar;
        int i;
        long j;
        long j2;
        byte b;
        d76 d76Var;
        byte b2 = this.k;
        boolean z = this.l;
        Object obj = this.n;
        Object obj2 = this.m;
        switch (b2) {
            case 0:
                gr0 gr0Var = (gr0) obj2;
                ct ctVar = (ct) obj;
                if (z) {
                    ClipData primaryClip = ((ad) gr0Var).a().getPrimaryClip();
                    if (primaryClip == null || primaryClip.getItemCount() <= 0) {
                        z = z;
                        anVar = null;
                    } else {
                        int i2 = 0;
                        ClipData.Item itemAt = primaryClip.getItemAt(0);
                        CharSequence text = itemAt != null ? itemAt.getText() : null;
                        if (text == null) {
                            z = z;
                            anVar = null;
                        } else if (text instanceof Spanned) {
                            Spanned spanned = (Spanned) text;
                            Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class);
                            ArrayList arrayList = new ArrayList();
                            annotationArr.getClass();
                            byte b3 = 1;
                            int length = annotationArr.length - 1;
                            if (length >= 0) {
                                int i3 = 0;
                                while (true) {
                                    Annotation annotation = annotationArr[i3];
                                    if (qp2.o(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                                        int spanStart = spanned.getSpanStart(annotation);
                                        int spanEnd = spanned.getSpanEnd(annotation);
                                        String value = annotation.getValue();
                                        Parcel parcelObtain = Parcel.obtain();
                                        byte[] bArrDecode = Base64.decode(value, i2);
                                        parcelObtain.unmarshall(bArrDecode, i2, bArrDecode.length);
                                        parcelObtain.setDataPosition(i2);
                                        long jB = ps0.g;
                                        long jB2 = jB;
                                        long jT = qc6.c;
                                        long jT2 = jT;
                                        k52 k52Var = null;
                                        i52 i52Var = null;
                                        j52 j52Var = null;
                                        String string = null;
                                        w10 w10Var = null;
                                        eb6 eb6Var = null;
                                        d76 d76Var2 = null;
                                        yp5 yp5Var = null;
                                        while (true) {
                                            if (parcelObtain.dataAvail() > b3) {
                                                byte b4 = parcelObtain.readByte();
                                                if (b4 != b3) {
                                                    z = z;
                                                    int i4 = 2;
                                                    if (b4 != 2) {
                                                        i3 = i3;
                                                        if (b4 == 3) {
                                                            if (parcelObtain.dataAvail() >= 4) {
                                                                k52Var = new k52(parcelObtain.readInt());
                                                            } else {
                                                                arrayList.add(new zm(spanStart, spanEnd, new ww5(jB, jT, k52Var, i52Var, j52Var, (h42) null, string, jT2, w10Var, eb6Var, (qh3) null, jB2, d76Var2, yp5Var, 49152)));
                                                                i = i3;
                                                            }
                                                        } else if (b4 == 4) {
                                                            if (parcelObtain.dataAvail() >= 1) {
                                                                byte b5 = parcelObtain.readByte();
                                                                b3 = 1;
                                                                i52Var = new i52((b5 != 0 && b5 == 1) ? 1 : 0);
                                                                z = z;
                                                                i3 = i3;
                                                            } else {
                                                                arrayList.add(new zm(spanStart, spanEnd, new ww5(jB, jT, k52Var, i52Var, j52Var, (h42) null, string, jT2, w10Var, eb6Var, (qh3) null, jB2, d76Var2, yp5Var, 49152)));
                                                                i = i3;
                                                            }
                                                        } else if (b4 == 5) {
                                                            if (parcelObtain.dataAvail() >= 1) {
                                                                byte b6 = parcelObtain.readByte();
                                                                if (b6 == 0) {
                                                                    i4 = 0;
                                                                } else if (b6 == 1) {
                                                                    i4 = 65535;
                                                                } else if (b6 != 3) {
                                                                    if (b6 == 2) {
                                                                        i4 = 1;
                                                                    } else {
                                                                        i4 = 0;
                                                                    }
                                                                }
                                                                j52Var = new j52(i4);
                                                            } else {
                                                                arrayList.add(new zm(spanStart, spanEnd, new ww5(jB, jT, k52Var, i52Var, j52Var, (h42) null, string, jT2, w10Var, eb6Var, (qh3) null, jB2, d76Var2, yp5Var, 49152)));
                                                                i = i3;
                                                            }
                                                        } else if (b4 == 6) {
                                                            string = parcelObtain.readString();
                                                        } else if (b4 == 7) {
                                                            if (parcelObtain.dataAvail() >= 5) {
                                                                byte b7 = parcelObtain.readByte();
                                                                if (b7 == 1) {
                                                                    j2 = 4294967296L;
                                                                } else {
                                                                    j2 = b7 == 2 ? 8589934592L : 0L;
                                                                }
                                                                jT2 = rc6.a(j2, 0L) ? qc6.c : vp2.t(parcelObtain.readFloat(), j2);
                                                            } else {
                                                                arrayList.add(new zm(spanStart, spanEnd, new ww5(jB, jT, k52Var, i52Var, j52Var, (h42) null, string, jT2, w10Var, eb6Var, (qh3) null, jB2, d76Var2, yp5Var, 49152)));
                                                                i = i3;
                                                            }
                                                        } else if (b4 == 8) {
                                                            if (parcelObtain.dataAvail() >= 4) {
                                                                w10Var = new w10(parcelObtain.readFloat());
                                                            } else {
                                                                arrayList.add(new zm(spanStart, spanEnd, new ww5(jB, jT, k52Var, i52Var, j52Var, (h42) null, string, jT2, w10Var, eb6Var, (qh3) null, jB2, d76Var2, yp5Var, 49152)));
                                                                i = i3;
                                                            }
                                                        } else if (b4 != 9) {
                                                            if (b4 == 10) {
                                                                if (parcelObtain.dataAvail() >= 8) {
                                                                    int i5 = ps0.h;
                                                                    jB2 = r68.b(parcelObtain.readLong());
                                                                }
                                                            } else if (b4 != 11) {
                                                                b = 1;
                                                                if (b4 != 12) {
                                                                    b3 = b;
                                                                    z = z;
                                                                    i3 = i3;
                                                                } else if (parcelObtain.dataAvail() >= 20) {
                                                                    int i6 = ps0.h;
                                                                    i3 = i3;
                                                                    yp5Var = new yp5(parcelObtain.readFloat(), r68.b(parcelObtain.readLong()), (((long) Float.floatToRawIntBits(parcelObtain.readFloat())) << 32) | (((long) Float.floatToRawIntBits(parcelObtain.readFloat())) & 4294967295L));
                                                                    b3 = 1;
                                                                }
                                                            } else if (parcelObtain.dataAvail() >= 4) {
                                                                int i7 = parcelObtain.readInt();
                                                                if ((i7 | 3) != 3) {
                                                                    sl2.a("The given mask=" + i7 + " is not recognized by TextDecoration.");
                                                                }
                                                                if (i7 != 0) {
                                                                    b = 1;
                                                                    if (i7 != 1) {
                                                                        if (i7 != 2) {
                                                                            d76Var2 = new d76(i7);
                                                                        } else {
                                                                            d76Var = d76.d;
                                                                        }
                                                                        b3 = b;
                                                                        z = z;
                                                                        i3 = i3;
                                                                    } else {
                                                                        d76Var = d76.c;
                                                                    }
                                                                } else {
                                                                    b = 1;
                                                                    d76Var = d76.b;
                                                                }
                                                                d76Var2 = d76Var;
                                                                b3 = b;
                                                                z = z;
                                                                i3 = i3;
                                                            }
                                                            arrayList.add(new zm(spanStart, spanEnd, new ww5(jB, jT, k52Var, i52Var, j52Var, (h42) null, string, jT2, w10Var, eb6Var, (qh3) null, jB2, d76Var2, yp5Var, 49152)));
                                                            i = i3;
                                                        } else if (parcelObtain.dataAvail() >= 8) {
                                                            eb6Var = new eb6(parcelObtain.readFloat(), parcelObtain.readFloat());
                                                        } else {
                                                            arrayList.add(new zm(spanStart, spanEnd, new ww5(jB, jT, k52Var, i52Var, j52Var, (h42) null, string, jT2, w10Var, eb6Var, (qh3) null, jB2, d76Var2, yp5Var, 49152)));
                                                            i = i3;
                                                        }
                                                    } else if (parcelObtain.dataAvail() >= 5) {
                                                        byte b8 = parcelObtain.readByte();
                                                        if (b8 == b3) {
                                                            j = 4294967296L;
                                                        } else {
                                                            j = b8 == 2 ? 8589934592L : 0L;
                                                        }
                                                        jT = rc6.a(j, 0L) ? qc6.c : vp2.t(parcelObtain.readFloat(), j);
                                                    } else {
                                                        i3 = i3;
                                                        arrayList.add(new zm(spanStart, spanEnd, new ww5(jB, jT, k52Var, i52Var, j52Var, (h42) null, string, jT2, w10Var, eb6Var, (qh3) null, jB2, d76Var2, yp5Var, 49152)));
                                                        i = i3;
                                                    }
                                                    i3 = i3;
                                                    b3 = 1;
                                                } else if (parcelObtain.dataAvail() >= 8) {
                                                    int i8 = ps0.h;
                                                    jB = r68.b(parcelObtain.readLong());
                                                }
                                            }
                                            z = z;
                                            i3 = i3;
                                            arrayList.add(new zm(spanStart, spanEnd, new ww5(jB, jT, k52Var, i52Var, j52Var, (h42) null, string, jT2, w10Var, eb6Var, (qh3) null, jB2, d76Var2, yp5Var, 49152)));
                                            i = i3;
                                        }
                                    } else {
                                        z = z;
                                        i = i3;
                                    }
                                    if (i != length) {
                                        i3 = i + 1;
                                        z = z;
                                        i2 = 0;
                                        b3 = 1;
                                    }
                                }
                            } else {
                                z = z;
                            }
                            anVar = new an(text.toString(), arrayList);
                        } else {
                            anVar = new an(text.toString());
                            z = z;
                        }
                    }
                    if (anVar != null) {
                        yt0 yt0Var = ctVar.a;
                        k76 k76VarJ = yt0Var.j();
                        try {
                            k76VarJ.c(zb6.g(k76VarJ.p), anVar.l, zb6.f(k76VarJ.p));
                            yt0Var.a(k76VarJ);
                        } finally {
                            yt0Var.c();
                        }
                    }
                } else {
                    z = z;
                }
                return Boolean.valueOf(z);
            default:
                ((vs) obj2).b((hv) obj, z);
                return nm6.a;
        }
    }

    public /* synthetic */ et(boolean z, gr0 gr0Var, ct ctVar) {
        this.l = z;
        this.m = gr0Var;
        this.n = ctVar;
    }
}
