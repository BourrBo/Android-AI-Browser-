package com.aibrowser.runtime;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w4 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ w4(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iH = 0;
        int iH2 = 0;
        int iH3 = 0;
        int iH4 = 0;
        boolean zF = false;
        int iH5 = 0;
        int iH6 = 0;
        boolean zF2 = false;
        String strB = null;
        Account account = null;
        uy0 uy0Var = null;
        y07 y07Var = null;
        ArrayList arrayListD = null;
        Intent intent = null;
        PendingIntent pendingIntent = null;
        ArrayList arrayListD2 = null;
        switch (this.a) {
            case 0:
                parcel.getClass();
                return new x4(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
            case 1:
                rq rqVar = new rq(parcel);
                rqVar.k = parcel.readByte() != 0;
                return rqVar;
            case 2:
                return new f10(parcel);
            case 3:
                return new g10(parcel);
            case 4:
                w62 w62Var = new w62();
                w62Var.k = parcel.readString();
                w62Var.l = parcel.readInt();
                return w62Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                b72 b72Var = new b72();
                b72Var.o = null;
                b72Var.p = new ArrayList();
                b72Var.q = new ArrayList();
                b72Var.k = parcel.createStringArrayList();
                b72Var.l = parcel.createStringArrayList();
                b72Var.m = (f10[]) parcel.createTypedArray(f10.CREATOR);
                b72Var.n = parcel.readInt();
                b72Var.o = parcel.readString();
                b72Var.p = parcel.createStringArrayList();
                b72Var.q = parcel.createTypedArrayList(g10.CREATOR);
                b72Var.r = parcel.createTypedArrayList(w62.CREATOR);
                return b72Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new g72(parcel);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                parcel.getClass();
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                parcelable.getClass();
                return new lo2((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ey3 ey3Var = new ey3(parcel);
                ey3Var.k = parcel.readInt();
                return ey3Var;
            case lo8.a /* 9 */:
                return new ParcelImpl(parcel);
            case lo8.b /* 10 */:
                int iL = ur7.l(parcel);
                int iH7 = 0;
                while (parcel.dataPosition() < iL) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 1) {
                        zF2 = ur7.f(parcel, i);
                    } else if (c != 2) {
                        ur7.k(parcel, i);
                    } else {
                        iH7 = ur7.h(parcel, i);
                    }
                }
                ur7.e(parcel, iL);
                return new tq3(zF2, iH7);
            case 11:
                int iL2 = ur7.l(parcel);
                while (parcel.dataPosition() < iL2) {
                    int i2 = parcel.readInt();
                    char c2 = (char) i2;
                    if (c2 == 1) {
                        iH6 = ur7.h(parcel, i2);
                    } else if (c2 != 2) {
                        ur7.k(parcel, i2);
                    } else {
                        arrayListD2 = ur7.d(parcel, i2, vo3.CREATOR);
                    }
                }
                ur7.e(parcel, iL2);
                return new t56(iH6, arrayListD2);
            case lo8.c /* 12 */:
                int iL3 = ur7.l(parcel);
                while (parcel.dataPosition() < iL3) {
                    int i3 = parcel.readInt();
                    if (((char) i3) != 1) {
                        ur7.k(parcel, i3);
                    } else {
                        pendingIntent = (PendingIntent) ur7.a(parcel, i3, PendingIntent.CREATOR);
                    }
                }
                ur7.e(parcel, iL3);
                return new zq3(pendingIntent);
            case 13:
                int iL4 = ur7.l(parcel);
                int iH8 = 0;
                while (parcel.dataPosition() < iL4) {
                    int i4 = parcel.readInt();
                    char c3 = (char) i4;
                    if (c3 == 1) {
                        iH5 = ur7.h(parcel, i4);
                    } else if (c3 == 2) {
                        iH8 = ur7.h(parcel, i4);
                    } else if (c3 != 3) {
                        ur7.k(parcel, i4);
                    } else {
                        intent = (Intent) ur7.a(parcel, i4, Intent.CREATOR);
                    }
                }
                ur7.e(parcel, iL4);
                return new pz6(iH5, iH8, intent);
            case 14:
                int iL5 = ur7.l(parcel);
                long jI = 0;
                int iH9 = 0;
                String strB2 = null;
                String strB3 = null;
                String strB4 = null;
                String strB5 = null;
                Uri uri = null;
                String strB6 = null;
                String strB7 = null;
                ArrayList arrayListD3 = null;
                String strB8 = null;
                String strB9 = null;
                while (parcel.dataPosition() < iL5) {
                    int i5 = parcel.readInt();
                    switch ((char) i5) {
                        case 1:
                            iH9 = ur7.h(parcel, i5);
                            break;
                        case 2:
                            strB2 = ur7.b(parcel, i5);
                            break;
                        case 3:
                            strB3 = ur7.b(parcel, i5);
                            break;
                        case 4:
                            strB4 = ur7.b(parcel, i5);
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            strB5 = ur7.b(parcel, i5);
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            uri = (Uri) ur7.a(parcel, i5, Uri.CREATOR);
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            strB6 = ur7.b(parcel, i5);
                            break;
                        case qs4.BYTES_FIELD_NUMBER /* 8 */:
                            jI = ur7.i(parcel, i5);
                            break;
                        case lo8.a /* 9 */:
                            strB7 = ur7.b(parcel, i5);
                            break;
                        case lo8.b /* 10 */:
                            arrayListD3 = ur7.d(parcel, i5, Scope.CREATOR);
                            break;
                        case 11:
                            strB8 = ur7.b(parcel, i5);
                            break;
                        case lo8.c /* 12 */:
                            strB9 = ur7.b(parcel, i5);
                            break;
                        default:
                            ur7.k(parcel, i5);
                            break;
                    }
                }
                ur7.e(parcel, iL5);
                return new GoogleSignInAccount(iH9, strB2, strB3, strB4, strB5, uri, strB6, jI, strB7, arrayListD3, strB8, strB9);
            case xb8.e /* 15 */:
                int iL6 = ur7.l(parcel);
                String strB10 = null;
                String strB11 = null;
                while (parcel.dataPosition() < iL6) {
                    int i6 = parcel.readInt();
                    char c4 = (char) i6;
                    if (c4 == 1) {
                        arrayListD = ur7.d(parcel, i6, tx1.CREATOR);
                    } else if (c4 == 2) {
                        zF = ur7.f(parcel, i6);
                    } else if (c4 == 3) {
                        strB10 = ur7.b(parcel, i6);
                    } else if (c4 != 4) {
                        ur7.k(parcel, i6);
                    } else {
                        strB11 = ur7.b(parcel, i6);
                    }
                }
                ur7.e(parcel, iL6);
                return new so(arrayListD, zF, strB10, strB11);
            case 16:
                int iL7 = ur7.l(parcel);
                boolean zF3 = false;
                while (parcel.dataPosition() < iL7) {
                    int i7 = parcel.readInt();
                    char c5 = (char) i7;
                    if (c5 == 1) {
                        iH4 = ur7.h(parcel, i7);
                    } else if (c5 != 2) {
                        ur7.k(parcel, i7);
                    } else {
                        zF3 = ur7.f(parcel, i7);
                    }
                }
                ur7.e(parcel, iL7);
                return new ar3(iH4, zF3);
            case 17:
                int iL8 = ur7.l(parcel);
                ArrayList<String> arrayList = null;
                String strB12 = null;
                while (parcel.dataPosition() < iL8) {
                    int i8 = parcel.readInt();
                    char c6 = (char) i8;
                    if (c6 == 1) {
                        int iJ = ur7.j(parcel, i8);
                        int iDataPosition = parcel.dataPosition();
                        if (iJ == 0) {
                            arrayList = null;
                        } else {
                            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                            parcel.setDataPosition(iDataPosition + iJ);
                            arrayList = arrayListCreateStringArrayList;
                        }
                    } else if (c6 != 2) {
                        ur7.k(parcel, i8);
                    } else {
                        strB12 = ur7.b(parcel, i8);
                    }
                }
                ur7.e(parcel, iL8);
                return new o07(strB12, arrayList);
            case 18:
                int iL9 = ur7.l(parcel);
                while (parcel.dataPosition() < iL9) {
                    int i9 = parcel.readInt();
                    char c7 = (char) i9;
                    if (c7 == 1) {
                        iH3 = ur7.h(parcel, i9);
                    } else if (c7 != 2) {
                        ur7.k(parcel, i9);
                    } else {
                        y07Var = (y07) ur7.a(parcel, i9, y07.CREATOR);
                    }
                }
                ur7.e(parcel, iL9);
                return new s07(iH3, y07Var);
            case 19:
                int iL10 = ur7.l(parcel);
                a17 a17Var = null;
                while (parcel.dataPosition() < iL10) {
                    int i10 = parcel.readInt();
                    char c8 = (char) i10;
                    if (c8 == 1) {
                        iH2 = ur7.h(parcel, i10);
                    } else if (c8 == 2) {
                        uy0Var = (uy0) ur7.a(parcel, i10, uy0.CREATOR);
                    } else if (c8 != 3) {
                        ur7.k(parcel, i10);
                    } else {
                        a17Var = (a17) ur7.a(parcel, i10, a17.CREATOR);
                    }
                }
                ur7.e(parcel, iL10);
                return new t07(iH2, uy0Var, a17Var);
            case 20:
                int iL11 = ur7.l(parcel);
                long jI2 = 0;
                long jI3 = 0;
                int iH10 = -1;
                int iH11 = 0;
                int iH12 = 0;
                int iH13 = 0;
                int iH14 = 0;
                String strB13 = null;
                String strB14 = null;
                while (parcel.dataPosition() < iL11) {
                    int i11 = parcel.readInt();
                    switch ((char) i11) {
                        case 1:
                            iH11 = ur7.h(parcel, i11);
                            break;
                        case 2:
                            iH12 = ur7.h(parcel, i11);
                            break;
                        case 3:
                            iH13 = ur7.h(parcel, i11);
                            break;
                        case 4:
                            jI2 = ur7.i(parcel, i11);
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            jI3 = ur7.i(parcel, i11);
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            strB13 = ur7.b(parcel, i11);
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            strB14 = ur7.b(parcel, i11);
                            break;
                        case qs4.BYTES_FIELD_NUMBER /* 8 */:
                            iH14 = ur7.h(parcel, i11);
                            break;
                        case lo8.a /* 9 */:
                            iH10 = ur7.h(parcel, i11);
                            break;
                        default:
                            ur7.k(parcel, i11);
                            break;
                    }
                }
                ur7.e(parcel, iL11);
                return new vo3(iH11, iH12, iH13, jI2, jI3, strB13, strB14, iH14, iH10);
            case 21:
                int iL12 = ur7.l(parcel);
                int iH15 = 0;
                GoogleSignInAccount googleSignInAccount = null;
                while (parcel.dataPosition() < iL12) {
                    int i12 = parcel.readInt();
                    char c9 = (char) i12;
                    if (c9 == 1) {
                        iH = ur7.h(parcel, i12);
                    } else if (c9 == 2) {
                        account = (Account) ur7.a(parcel, i12, Account.CREATOR);
                    } else if (c9 == 3) {
                        iH15 = ur7.h(parcel, i12);
                    } else if (c9 != 4) {
                        ur7.k(parcel, i12);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) ur7.a(parcel, i12, GoogleSignInAccount.CREATOR);
                    }
                }
                ur7.e(parcel, iL12);
                return new y07(iH, account, iH15, googleSignInAccount);
            case 22:
                int iL13 = ur7.l(parcel);
                int iH16 = 0;
                boolean zF4 = false;
                boolean zF5 = false;
                IBinder iBinder = null;
                uy0 uy0Var2 = null;
                while (parcel.dataPosition() < iL13) {
                    int i13 = parcel.readInt();
                    char c10 = (char) i13;
                    if (c10 == 1) {
                        iH16 = ur7.h(parcel, i13);
                    } else if (c10 == 2) {
                        int iJ2 = ur7.j(parcel, i13);
                        int iDataPosition2 = parcel.dataPosition();
                        if (iJ2 == 0) {
                            iBinder = null;
                        } else {
                            IBinder strongBinder = parcel.readStrongBinder();
                            parcel.setDataPosition(iDataPosition2 + iJ2);
                            iBinder = strongBinder;
                        }
                    } else if (c10 == 3) {
                        uy0Var2 = (uy0) ur7.a(parcel, i13, uy0.CREATOR);
                    } else if (c10 == 4) {
                        zF4 = ur7.f(parcel, i13);
                    } else if (c10 != 5) {
                        ur7.k(parcel, i13);
                    } else {
                        zF5 = ur7.f(parcel, i13);
                    }
                }
                ur7.e(parcel, iL13);
                return new a17(iH16, iBinder, uy0Var2, zF4, zF5);
            case 23:
                int iL14 = ur7.l(parcel);
                long jI4 = 0;
                int iH17 = 0;
                int iH18 = 0;
                int iH19 = 0;
                int iH20 = 0;
                while (parcel.dataPosition() < iL14) {
                    int i14 = parcel.readInt();
                    char c11 = (char) i14;
                    if (c11 == 1) {
                        iH17 = ur7.h(parcel, i14);
                    } else if (c11 == 2) {
                        iH18 = ur7.h(parcel, i14);
                    } else if (c11 == 3) {
                        iH19 = ur7.h(parcel, i14);
                    } else if (c11 == 4) {
                        iH20 = ur7.h(parcel, i14);
                    } else if (c11 != 5) {
                        ur7.k(parcel, i14);
                    } else {
                        jI4 = ur7.i(parcel, i14);
                    }
                }
                ur7.e(parcel, iL14);
                return new id7(iH17, iH18, iH19, iH20, jI4);
            case 24:
                int iL15 = ur7.l(parcel);
                String strB15 = null;
                Rect rect = null;
                ArrayList arrayListD4 = null;
                String strB16 = null;
                ArrayList arrayListD5 = null;
                while (parcel.dataPosition() < iL15) {
                    int i15 = parcel.readInt();
                    char c12 = (char) i15;
                    if (c12 == 1) {
                        strB15 = ur7.b(parcel, i15);
                    } else if (c12 == 2) {
                        rect = (Rect) ur7.a(parcel, i15, Rect.CREATOR);
                    } else if (c12 == 3) {
                        arrayListD4 = ur7.d(parcel, i15, Point.CREATOR);
                    } else if (c12 == 4) {
                        strB16 = ur7.b(parcel, i15);
                    } else if (c12 != 5) {
                        ur7.k(parcel, i15);
                    } else {
                        arrayListD5 = ur7.d(parcel, i15, pd7.CREATOR);
                    }
                }
                ur7.e(parcel, iL15);
                return new nd7(strB15, rect, arrayListD4, strB16, arrayListD5);
            case 25:
                int iL16 = ur7.l(parcel);
                float fG = 0.0f;
                float fG2 = 0.0f;
                Rect rect2 = null;
                String strB17 = null;
                String strB18 = null;
                ArrayList arrayListD6 = null;
                ArrayList arrayListD7 = null;
                while (parcel.dataPosition() < iL16) {
                    int i16 = parcel.readInt();
                    switch ((char) i16) {
                        case 1:
                            strB17 = ur7.b(parcel, i16);
                            break;
                        case 2:
                            rect2 = (Rect) ur7.a(parcel, i16, Rect.CREATOR);
                            break;
                        case 3:
                            arrayListD6 = ur7.d(parcel, i16, Point.CREATOR);
                            break;
                        case 4:
                            strB18 = ur7.b(parcel, i16);
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            fG = ur7.g(parcel, i16);
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            fG2 = ur7.g(parcel, i16);
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            arrayListD7 = ur7.d(parcel, i16, sd7.CREATOR);
                            break;
                        default:
                            ur7.k(parcel, i16);
                            break;
                    }
                }
                ur7.e(parcel, iL16);
                return new od7(fG, fG2, rect2, strB17, strB18, arrayListD6, arrayListD7);
            case 26:
                int iL17 = ur7.l(parcel);
                float fG3 = 0.0f;
                float fG4 = 0.0f;
                Rect rect3 = null;
                String strB19 = null;
                String strB20 = null;
                ArrayList arrayListD8 = null;
                ArrayList arrayListD9 = null;
                while (parcel.dataPosition() < iL17) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 1:
                            strB19 = ur7.b(parcel, i17);
                            break;
                        case 2:
                            rect3 = (Rect) ur7.a(parcel, i17, Rect.CREATOR);
                            break;
                        case 3:
                            arrayListD8 = ur7.d(parcel, i17, Point.CREATOR);
                            break;
                        case 4:
                            strB20 = ur7.b(parcel, i17);
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            arrayListD9 = ur7.d(parcel, i17, od7.CREATOR);
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            fG3 = ur7.g(parcel, i17);
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            fG4 = ur7.g(parcel, i17);
                            break;
                        default:
                            ur7.k(parcel, i17);
                            break;
                    }
                }
                ur7.e(parcel, iL17);
                return new pd7(fG3, fG4, rect3, strB19, strB20, arrayListD8, arrayListD9);
            case 27:
                int iL18 = ur7.l(parcel);
                ArrayList arrayListD10 = null;
                while (parcel.dataPosition() < iL18) {
                    int i18 = parcel.readInt();
                    char c13 = (char) i18;
                    if (c13 == 1) {
                        strB = ur7.b(parcel, i18);
                    } else if (c13 != 2) {
                        ur7.k(parcel, i18);
                    } else {
                        arrayListD10 = ur7.d(parcel, i18, nd7.CREATOR);
                    }
                }
                ur7.e(parcel, iL18);
                return new qd7(strB, arrayListD10);
            case 28:
                int iL19 = ur7.l(parcel);
                boolean zF6 = false;
                int iH21 = 0;
                boolean zF7 = false;
                String strB21 = null;
                String strB22 = null;
                String strB23 = null;
                String strB24 = null;
                while (parcel.dataPosition() < iL19) {
                    int i19 = parcel.readInt();
                    switch ((char) i19) {
                        case 1:
                            strB21 = ur7.b(parcel, i19);
                            break;
                        case 2:
                            strB22 = ur7.b(parcel, i19);
                            break;
                        case 3:
                            strB23 = ur7.b(parcel, i19);
                            break;
                        case 4:
                            zF6 = ur7.f(parcel, i19);
                            break;
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            iH21 = ur7.h(parcel, i19);
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            strB24 = ur7.b(parcel, i19);
                            break;
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            zF7 = ur7.f(parcel, i19);
                            break;
                        default:
                            ur7.k(parcel, i19);
                            break;
                    }
                }
                ur7.e(parcel, iL19);
                return new rd7(strB21, strB22, strB23, zF6, iH21, strB24, zF7);
            default:
                int iL20 = ur7.l(parcel);
                float fG5 = 0.0f;
                float fG6 = 0.0f;
                String strB25 = null;
                Rect rect4 = null;
                ArrayList arrayListD11 = null;
                while (parcel.dataPosition() < iL20) {
                    int i20 = parcel.readInt();
                    char c14 = (char) i20;
                    if (c14 == 1) {
                        strB25 = ur7.b(parcel, i20);
                    } else if (c14 == 2) {
                        rect4 = (Rect) ur7.a(parcel, i20, Rect.CREATOR);
                    } else if (c14 == 3) {
                        arrayListD11 = ur7.d(parcel, i20, Point.CREATOR);
                    } else if (c14 == 4) {
                        fG5 = ur7.g(parcel, i20);
                    } else if (c14 != 5) {
                        ur7.k(parcel, i20);
                    } else {
                        fG6 = ur7.g(parcel, i20);
                    }
                }
                ur7.e(parcel, iL20);
                return new sd7(strB25, rect4, arrayListD11, fG5, fG6);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new x4[i];
            case 1:
                return new rq[i];
            case 2:
                return new f10[i];
            case 3:
                return new g10[i];
            case 4:
                return new w62[i];
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return new b72[i];
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new g72[i];
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return new lo2[i];
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return new ey3[i];
            case lo8.a /* 9 */:
                return new ParcelImpl[i];
            case lo8.b /* 10 */:
                return new tq3[i];
            case 11:
                return new t56[i];
            case lo8.c /* 12 */:
                return new zq3[i];
            case 13:
                return new pz6[i];
            case 14:
                return new GoogleSignInAccount[i];
            case xb8.e /* 15 */:
                return new so[i];
            case 16:
                return new ar3[i];
            case 17:
                return new o07[i];
            case 18:
                return new s07[i];
            case 19:
                return new t07[i];
            case 20:
                return new vo3[i];
            case 21:
                return new y07[i];
            case 22:
                return new a17[i];
            case 23:
                return new id7[i];
            case 24:
                return new nd7[i];
            case 25:
                return new od7[i];
            case 26:
                return new pd7[i];
            case 27:
                return new qd7[i];
            case 28:
                return new rd7[i];
            default:
                return new sd7[i];
        }
    }
}
