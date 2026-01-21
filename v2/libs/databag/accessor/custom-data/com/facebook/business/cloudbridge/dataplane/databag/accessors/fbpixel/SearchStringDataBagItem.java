/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagItem
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel;

import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagItem;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/fbpixel/SearchStringDataBagItem;", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagItem;", "", "()V", "signals.cloudbridge.v2.libs.databag.accessor.custom-data.jar-java17"})
public final class SearchStringDataBagItem
extends DataBagItem<String> {
    @NotNull
    public static final SearchStringDataBagItem INSTANCE = new SearchStringDataBagItem();

    private SearchStringDataBagItem() {
        super(Reflection.getOrCreateKotlinClass(String.class), "fb.search_string", CollectionsKt.listOf((Object)"search_string"));
    }
}

