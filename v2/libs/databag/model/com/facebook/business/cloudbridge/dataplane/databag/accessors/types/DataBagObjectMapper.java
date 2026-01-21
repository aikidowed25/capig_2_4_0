/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.databag.accessors.types;

import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagObjectMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ServiceLoader;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagObjectMapper;", "", "mapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "Companion", "signals.cloudbridge.v2.libs.databag.model.jar-java17"})
public interface DataBagObjectMapper {
    @NotNull
    public static final Companion Companion = com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagObjectMapper$Companion.$$INSTANCE;

    @Nullable
    public ObjectMapper mapper();

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u0004R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R2\u0010\t\u001a&\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b \f*\u0012\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010\n0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagObjectMapper$Companion;", "", "()V", "fallback", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "getFallback", "()Lcom/fasterxml/jackson/databind/ObjectMapper;", "fallback$delegate", "Lkotlin/Lazy;", "loader", "Ljava/util/ServiceLoader;", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagObjectMapper;", "kotlin.jvm.PlatformType", "mapper", "signals.cloudbridge.v2.libs.databag.model.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nDataBagObjectMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataBagObjectMapper.kt\ncom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagObjectMapper$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,18:1\n1#2:19\n*E\n"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE;
        private static final ServiceLoader<DataBagObjectMapper> loader;
        @NotNull
        private static final Lazy<ObjectMapper> fallback$delegate;

        private Companion() {
        }

        private final ObjectMapper getFallback() {
            Lazy<ObjectMapper> lazy = fallback$delegate;
            return (ObjectMapper)lazy.getValue();
        }

        @NotNull
        public final ObjectMapper mapper() {
            ObjectMapper objectMapper;
            ObjectMapper objectMapper2;
            block2: {
                ServiceLoader<DataBagObjectMapper> serviceLoader = loader;
                Intrinsics.checkNotNullExpressionValue(serviceLoader, (String)"loader");
                for (DataBagObjectMapper it : (Iterable)serviceLoader) {
                    boolean bl = false;
                    ObjectMapper objectMapper3 = it.mapper();
                    if (objectMapper3 == null) continue;
                    objectMapper2 = objectMapper3;
                    break block2;
                }
                objectMapper2 = objectMapper = null;
            }
            if (objectMapper2 == null) {
                objectMapper = this.getFallback();
            }
            return objectMapper;
        }

        static {
            $$INSTANCE = new Companion();
            loader = ServiceLoader.load(DataBagObjectMapper.class);
            fallback$delegate = LazyKt.lazy((Function0)fallback.2.INSTANCE);
        }
    }
}

