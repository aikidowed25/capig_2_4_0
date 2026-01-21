/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagItem
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane.databag.accessors;

import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0002X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/OneTrustCookieDataBagItem;", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagItem;", "", "()V", "COOKIE_NAME", "signals.cloudbridge.v2.libs.databag.accessor.plugin.jar-java17"})
public final class OneTrustCookieDataBagItem
extends DataBagItem<String> {
    @NotNull
    public static final OneTrustCookieDataBagItem INSTANCE = new OneTrustCookieDataBagItem();
    @NotNull
    public static final String COOKIE_NAME = "OptanonConsent";

    private OneTrustCookieDataBagItem() {
        super(Reflection.getOrCreateKotlinClass(String.class), "plugin.oneTrustCookie", null, 4, null);
    }
}

