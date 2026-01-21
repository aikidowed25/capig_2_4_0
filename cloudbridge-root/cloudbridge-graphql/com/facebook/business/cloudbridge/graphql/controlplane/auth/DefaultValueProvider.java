/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PartnerIntegrationsDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.account.PartnerDTO
 *  graphql.schema.DataFetchingEnvironment
 *  graphql.schema.GraphQLList
 *  graphql.schema.GraphQLNonNull
 *  graphql.schema.GraphQLObjectType
 *  graphql.schema.GraphQLOutputType
 *  graphql.schema.GraphQLType
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.reflect.KClass
 *  kotlin.reflect.full.KClasses
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.graphql.controlplane.auth;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PartnerIntegrationsDTO;
import com.facebook.business.cloudbridge.graphql.controlplane.auth.DefaultValueProviderKt;
import com.facebook.business.cloudbridge.hub.graphql.data.account.PartnerDTO;
import graphql.schema.DataFetchingEnvironment;
import graphql.schema.GraphQLList;
import graphql.schema.GraphQLNonNull;
import graphql.schema.GraphQLObjectType;
import graphql.schema.GraphQLOutputType;
import graphql.schema.GraphQLType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.full.KClasses;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u001e\u0010\t\u001a\u0004\u0018\u00010\u00012\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0002J\u0010\u0010\r\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/DefaultValueProvider;", "", "()V", "createDefaultDTOInstance", "graphqlTypeName", "", "createDefaultValue", "type", "Lgraphql/schema/GraphQLType;", "createInstanceSafely", "dtoClass", "Lkotlin/reflect/KClass;", "typeName", "getDefaultValue", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "getRegisteredDTOClass", "unwrapType", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class DefaultValueProvider {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final Map<String, KClass<?>> TYPE_REGISTRY;

    @Nullable
    public final Object getDefaultValue(@NotNull DataFetchingEnvironment environment) {
        Intrinsics.checkNotNullParameter((Object)environment, (String)"environment");
        GraphQLOutputType graphQLOutputType = environment.getFieldType();
        if (graphQLOutputType == null) {
            return null;
        }
        GraphQLOutputType fieldType = graphQLOutputType;
        return this.createDefaultValue((GraphQLType)fieldType);
    }

    private final Object createDefaultValue(GraphQLType type) {
        Object object;
        GraphQLType unwrappedType = this.unwrapType(type);
        if (unwrappedType instanceof GraphQLList) {
            object = CollectionsKt.emptyList();
        } else if (unwrappedType instanceof GraphQLObjectType) {
            String string = ((GraphQLObjectType)unwrappedType).getName();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getName(...)");
            object = this.createDefaultDTOInstance(string);
        } else {
            object = null;
        }
        return object;
    }

    private final GraphQLType unwrapType(GraphQLType type) {
        GraphQLType currentType = type;
        while (currentType instanceof GraphQLNonNull) {
            Intrinsics.checkNotNullExpressionValue((Object)((GraphQLNonNull)currentType).getWrappedType(), (String)"getWrappedType(...)");
        }
        return currentType;
    }

    private final Object createDefaultDTOInstance(String graphqlTypeName) {
        Object object;
        try {
            Object object2;
            KClass<?> dtoClass = this.getRegisteredDTOClass(graphqlTypeName);
            if (dtoClass != null) {
                object2 = this.createInstanceSafely(dtoClass, graphqlTypeName);
            } else {
                DefaultValueProviderKt.access$getLogger$p().debug("No DTO mapping found for GraphQL type: " + graphqlTypeName + ", returning null");
                object2 = null;
            }
            object = object2;
        }
        catch (Exception e) {
            DefaultValueProviderKt.access$getLogger$p().warn("Failed to create default instance for type " + graphqlTypeName + ": " + e.getMessage());
            object = null;
        }
        return object;
    }

    private final Object createInstanceSafely(KClass<?> dtoClass, String typeName) {
        Object object;
        try {
            object = KClasses.createInstance(dtoClass);
        }
        catch (Exception e) {
            DefaultValueProviderKt.access$getLogger$p().warn("Failed to instantiate " + typeName + " using default constructor: " + e.getMessage());
            object = null;
        }
        return object;
    }

    private final KClass<?> getRegisteredDTOClass(String graphqlTypeName) {
        return TYPE_REGISTRY.get(graphqlTypeName);
    }

    static {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"Partner", (Object)Reflection.getOrCreateKotlinClass(PartnerDTO.class)), TuplesKt.to((Object)"PartnerIntegrations", (Object)Reflection.getOrCreateKotlinClass(PartnerIntegrationsDTO.class))};
        TYPE_REGISTRY = MapsKt.mapOf((Pair[])pairArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/DefaultValueProvider$Companion;", "", "()V", "TYPE_REGISTRY", "", "", "Lkotlin/reflect/KClass;", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

