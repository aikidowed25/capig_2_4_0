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

import com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.DataProcessingOptionsData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagItem;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/fbpixel/DataProcessingOptionsDataBagItem;", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagItem;", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/fbpixel/DataProcessingOptionsData;", "()V", "signals.cloudbridge.v2.libs.databag.accessor.data-processing-options.jar-java17"})
public final class DataProcessingOptionsDataBagItem
extends DataBagItem<DataProcessingOptionsData> {
    @NotNull
    public static final DataProcessingOptionsDataBagItem INSTANCE = new DataProcessingOptionsDataBagItem();

    private DataProcessingOptionsDataBagItem() {
        super(Reflection.getOrCreateKotlinClass(DataProcessingOptionsData.class), "fb.data_processing_options", CollectionsKt.listOf((Object)"data_processing_options"));
    }
}

