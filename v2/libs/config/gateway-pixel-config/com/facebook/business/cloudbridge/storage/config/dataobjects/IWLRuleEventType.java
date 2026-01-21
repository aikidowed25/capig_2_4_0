/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\u0081\u0002\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001aB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLRuleEventType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "ADD_PAYMENT_INFO", "ADD_TO_CART", "ADD_TO_WISHLIST", "CATALOG", "COMPLETE_REGISTRATION", "CONTACT", "CUSTOMIZE_PRODUCT", "DONATE", "FIND_LOCATION", "INITIATE_CHECKOUT", "LEAD", "OTHER", "PURCHASE", "SCHEDULE", "SEARCH", "START_TRIAL", "SUBMIT_APPLICATION", "SUBSCRIBE", "VIEW_CONTENT", "Companion", "signals.cloudbridge.v2.libs.config.gateway-pixel-config.jar-java17"})
public final class IWLRuleEventType
extends Enum<IWLRuleEventType> {
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String type;
    public static final /* enum */ IWLRuleEventType ADD_PAYMENT_INFO;
    public static final /* enum */ IWLRuleEventType ADD_TO_CART;
    public static final /* enum */ IWLRuleEventType ADD_TO_WISHLIST;
    public static final /* enum */ IWLRuleEventType CATALOG;
    public static final /* enum */ IWLRuleEventType COMPLETE_REGISTRATION;
    public static final /* enum */ IWLRuleEventType CONTACT;
    public static final /* enum */ IWLRuleEventType CUSTOMIZE_PRODUCT;
    public static final /* enum */ IWLRuleEventType DONATE;
    public static final /* enum */ IWLRuleEventType FIND_LOCATION;
    public static final /* enum */ IWLRuleEventType INITIATE_CHECKOUT;
    public static final /* enum */ IWLRuleEventType LEAD;
    public static final /* enum */ IWLRuleEventType OTHER;
    public static final /* enum */ IWLRuleEventType PURCHASE;
    public static final /* enum */ IWLRuleEventType SCHEDULE;
    public static final /* enum */ IWLRuleEventType SEARCH;
    public static final /* enum */ IWLRuleEventType START_TRIAL;
    public static final /* enum */ IWLRuleEventType SUBMIT_APPLICATION;
    public static final /* enum */ IWLRuleEventType SUBSCRIBE;
    public static final /* enum */ IWLRuleEventType VIEW_CONTENT;
    private static final /* synthetic */ IWLRuleEventType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private IWLRuleEventType(String type) {
        this.type = type;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public static IWLRuleEventType[] values() {
        return (IWLRuleEventType[])$VALUES.clone();
    }

    public static IWLRuleEventType valueOf(String value) {
        return Enum.valueOf(IWLRuleEventType.class, value);
    }

    @NotNull
    public static EnumEntries<IWLRuleEventType> getEntries() {
        return $ENTRIES;
    }

    static {
        ADD_PAYMENT_INFO = new IWLRuleEventType("AddPaymentInfo");
        ADD_TO_CART = new IWLRuleEventType("AddToCart");
        ADD_TO_WISHLIST = new IWLRuleEventType("AddToWishlist");
        CATALOG = new IWLRuleEventType("Catalog");
        COMPLETE_REGISTRATION = new IWLRuleEventType("CompleteRegistration");
        CONTACT = new IWLRuleEventType("Contact");
        CUSTOMIZE_PRODUCT = new IWLRuleEventType("CustomizeProduct");
        DONATE = new IWLRuleEventType("Donate");
        FIND_LOCATION = new IWLRuleEventType("FindLocation");
        INITIATE_CHECKOUT = new IWLRuleEventType("InitiateCheckout");
        LEAD = new IWLRuleEventType("Lead");
        OTHER = new IWLRuleEventType("Other");
        PURCHASE = new IWLRuleEventType("Purchase");
        SCHEDULE = new IWLRuleEventType("Schedule");
        SEARCH = new IWLRuleEventType("Search");
        START_TRIAL = new IWLRuleEventType("StartTrial");
        SUBMIT_APPLICATION = new IWLRuleEventType("SubmitApplication");
        SUBSCRIBE = new IWLRuleEventType("Subscribe");
        VIEW_CONTENT = new IWLRuleEventType("ViewContent");
        $VALUES = iWLRuleEventTypeArray = new IWLRuleEventType[]{IWLRuleEventType.ADD_PAYMENT_INFO, IWLRuleEventType.ADD_TO_CART, IWLRuleEventType.ADD_TO_WISHLIST, IWLRuleEventType.CATALOG, IWLRuleEventType.COMPLETE_REGISTRATION, IWLRuleEventType.CONTACT, IWLRuleEventType.CUSTOMIZE_PRODUCT, IWLRuleEventType.DONATE, IWLRuleEventType.FIND_LOCATION, IWLRuleEventType.INITIATE_CHECKOUT, IWLRuleEventType.LEAD, IWLRuleEventType.OTHER, IWLRuleEventType.PURCHASE, IWLRuleEventType.SCHEDULE, IWLRuleEventType.SEARCH, IWLRuleEventType.START_TRIAL, IWLRuleEventType.SUBMIT_APPLICATION, IWLRuleEventType.SUBSCRIBE, IWLRuleEventType.VIEW_CONTENT};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLRuleEventType$Companion;", "", "()V", "fromType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLRuleEventType;", "type", "", "signals.cloudbridge.v2.libs.config.gateway-pixel-config.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nIWLParameter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IWLParameter.kt\ncom/facebook/business/cloudbridge/storage/config/dataobjects/IWLRuleEventType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final IWLRuleEventType fromType(@NotNull String type) {
            IWLRuleEventType iWLRuleEventType;
            block1: {
                Intrinsics.checkNotNullParameter((Object)type, (String)"type");
                IWLRuleEventType[] iWLRuleEventTypeArray = IWLRuleEventType.values();
                int n = iWLRuleEventTypeArray.length;
                for (int i = 0; i < n; ++i) {
                    IWLRuleEventType iWLRuleEventType2;
                    IWLRuleEventType it = iWLRuleEventType2 = iWLRuleEventTypeArray[i];
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.getType(), (Object)type)) continue;
                    iWLRuleEventType = iWLRuleEventType2;
                    break block1;
                }
                iWLRuleEventType = null;
            }
            return iWLRuleEventType;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

