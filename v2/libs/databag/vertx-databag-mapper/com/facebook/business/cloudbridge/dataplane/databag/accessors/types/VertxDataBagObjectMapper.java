/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagObjectMapper
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  io.vertx.core.json.jackson.DatabindCodec
 *  kotlin.Metadata
 */
package com.facebook.business.cloudbridge.dataplane.databag.accessors.types;

import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagObjectMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.vertx.core.json.jackson.DatabindCodec;
import kotlin.Metadata;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0016\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/VertxDataBagObjectMapper;", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagObjectMapper;", "()V", "mapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "kotlin.jvm.PlatformType", "signals.cloudbridge.v2.libs.databag.vertx-databag-mapper.jar-java17"})
public final class VertxDataBagObjectMapper
implements DataBagObjectMapper {
    public ObjectMapper mapper() {
        return DatabindCodec.mapper();
    }
}

