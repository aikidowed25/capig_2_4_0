/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.utils;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/utils/EventNameUtils;", "", "()V", "CUSTOM_EVENT", "", "STANDARD_EVENTS", "", "getSTANDARD_EVENTS", "()Ljava/util/Set;", "standardizeEventName", "eventName", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class EventNameUtils {
    @NotNull
    public static final EventNameUtils INSTANCE = new EventNameUtils();
    @NotNull
    public static final String CUSTOM_EVENT = "custom_event";
    @NotNull
    private static final Set<String> STANDARD_EVENTS;

    private EventNameUtils() {
    }

    @NotNull
    public final Set<String> getSTANDARD_EVENTS() {
        return STANDARD_EVENTS;
    }

    @NotNull
    public final String standardizeEventName(@NotNull String eventName) {
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        return STANDARD_EVENTS.contains(eventName) ? eventName : CUSTOM_EVENT;
    }

    static {
        Object[] objectArray = new String[]{"AddPaymentInfo", "AddToCart", "AddToWishlist", "CompleteRegistration", "Contact", "CustomizeProduct", "Donate", "FindLocation", "InitiateCheckout", "Lead", "PageView", "Purchase", "Schedule", "Search", "StartTrial", "SubmitApplication", "Subscribe", "ViewContent"};
        STANDARD_EVENTS = SetsKt.setOf((Object[])objectArray);
    }
}

