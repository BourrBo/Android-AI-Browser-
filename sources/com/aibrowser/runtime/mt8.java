package com.aibrowser.runtime;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mt8 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                int iL = ur7.l(parcel);
                String strB = null;
                String strB2 = null;
                String strB3 = null;
                String strB4 = null;
                boolean zF = false;
                int iH = 0;
                boolean zF2 = false;
                while (parcel.dataPosition() < iL) {
                    int i = parcel.readInt();
                    switch ((char) i) {
                        case 1:
                            strB = ur7.b(parcel, i);
                            break;
                        case 2:
                            strB2 = ur7.b(parcel, i);
                            break;
                        case 3:
                            strB3 = ur7.b(parcel, i);
                            break;
                        case 4:
                            zF = ur7.f(parcel, i);
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            iH = ur7.h(parcel, i);
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            strB4 = ur7.b(parcel, i);
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            zF2 = ur7.f(parcel, i);
                            break;
                        default:
                            ur7.k(parcel, i);
                            break;
                    }
                }
                ur7.e(parcel, iL);
                return new lt8(strB, strB2, strB3, zF, iH, strB4, zF2);
            default:
                int iL2 = ur7.l(parcel);
                String strB5 = null;
                Rect rect = null;
                ArrayList arrayListD = null;
                float fG = 0.0f;
                float fG2 = 0.0f;
                while (parcel.dataPosition() < iL2) {
                    int i2 = parcel.readInt();
                    char c = (char) i2;
                    if (c == 1) {
                        strB5 = ur7.b(parcel, i2);
                    } else if (c == 2) {
                        rect = (Rect) ur7.a(parcel, i2, Rect.CREATOR);
                    } else if (c == 3) {
                        arrayListD = ur7.d(parcel, i2, Point.CREATOR);
                    } else if (c == 4) {
                        fG = ur7.g(parcel, i2);
                    } else if (c != 5) {
                        ur7.k(parcel, i2);
                    } else {
                        fG2 = ur7.g(parcel, i2);
                    }
                }
                ur7.e(parcel, iL2);
                return new nt8(strB5, rect, arrayListD, fG, fG2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new lt8[i];
            default:
                return new nt8[i];
        }
    }
}
