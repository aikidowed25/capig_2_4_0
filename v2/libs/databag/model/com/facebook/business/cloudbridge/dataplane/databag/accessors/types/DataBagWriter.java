/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.JsonNode
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane.databag.accessors.types;

import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagAccessor;
import com.fasterxml.jackson.databind.JsonNode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagWriter;", "TData", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagAccessor;", "serialize", "Lcom/fasterxml/jackson/databind/JsonNode;", "value", "(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JsonNode;", "signals.cloudbridge.v2.libs.databag.model.jar-java17"})
public interface DataBagWriter<TData>
extends DataBagAccessor {
    @NotNull
    public JsonNode serialize(TData var1);
}

