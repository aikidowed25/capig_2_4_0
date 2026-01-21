/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthManager
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager
 *  graphql.schema.DataFetcher
 *  graphql.schema.FieldCoordinates
 *  graphql.schema.GraphQLAppliedDirective
 *  graphql.schema.GraphQLFieldDefinition
 *  graphql.schema.GraphQLFieldsContainer
 *  graphql.schema.GraphQLObjectType
 *  graphql.schema.GraphQLObjectType$Builder
 *  graphql.schema.idl.SchemaDirectiveWiring
 *  graphql.schema.idl.SchemaDirectiveWiringEnvironment
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.auth;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthManager;
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager;
import com.facebook.business.cloudbridge.graphql.controlplane.auth.AuthDataFetcher;
import graphql.schema.DataFetcher;
import graphql.schema.FieldCoordinates;
import graphql.schema.GraphQLAppliedDirective;
import graphql.schema.GraphQLFieldDefinition;
import graphql.schema.GraphQLFieldsContainer;
import graphql.schema.GraphQLObjectType;
import graphql.schema.idl.SchemaDirectiveWiring;
import graphql.schema.idl.SchemaDirectiveWiringEnvironment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0016J\u0016\u0010\u000f\u001a\u00020\u00102\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00100\u000eH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/AuthDirectiveWiring;", "Lgraphql/schema/idl/SchemaDirectiveWiring;", "authManager", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthManager;", "dataMigrationAuthManager", "Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthManager;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lcom/facebook/business/cloudbridge/controlplane/account/AuthManager;Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthManager;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "authDataFetcher", "Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/AuthDataFetcher;", "onField", "Lgraphql/schema/GraphQLFieldDefinition;", "environment", "Lgraphql/schema/idl/SchemaDirectiveWiringEnvironment;", "onObject", "Lgraphql/schema/GraphQLObjectType;", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAuthDirectiveWiring.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthDirectiveWiring.kt\ncom/facebook/business/cloudbridge/graphql/controlplane/auth/AuthDirectiveWiring\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n1#2:62\n1557#3:63\n1628#3,2:64\n1755#3,3:66\n1630#3:69\n*S KotlinDebug\n*F\n+ 1 AuthDirectiveWiring.kt\ncom/facebook/business/cloudbridge/graphql/controlplane/auth/AuthDirectiveWiring\n*L\n47#1:63\n47#1:64,2\n48#1:66,3\n47#1:69\n*E\n"})
public final class AuthDirectiveWiring
implements SchemaDirectiveWiring {
    @NotNull
    private final AuthDataFetcher authDataFetcher;

    @Inject
    public AuthDirectiveWiring(@NotNull AuthManager authManager, @NotNull DataMigrationAuthManager dataMigrationAuthManager, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)authManager, (String)"authManager");
        Intrinsics.checkNotNullParameter((Object)dataMigrationAuthManager, (String)"dataMigrationAuthManager");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.authDataFetcher = new AuthDataFetcher(authManager, dataMigrationAuthManager, scopes);
    }

    @NotNull
    public GraphQLFieldDefinition onField(@NotNull SchemaDirectiveWiringEnvironment<GraphQLFieldDefinition> environment) {
        Intrinsics.checkNotNullParameter(environment, (String)"environment");
        GraphQLFieldDefinition field = (GraphQLFieldDefinition)environment.getElement();
        GraphQLFieldsContainer container = environment.getFieldsContainer();
        FieldCoordinates fieldCoordinates = FieldCoordinates.coordinates((GraphQLFieldsContainer)container, (GraphQLFieldDefinition)field);
        DataFetcher originalDataFetcher = environment.getCodeRegistry().getDataFetcher(fieldCoordinates, field);
        Intrinsics.checkNotNull((Object)originalDataFetcher);
        DataFetcher<CompletionStage<Object>> wrappedDataFetcher = this.authDataFetcher.wrap(originalDataFetcher);
        environment.getCodeRegistry().dataFetcher(fieldCoordinates, wrappedDataFetcher);
        Intrinsics.checkNotNull((Object)field);
        return field;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public GraphQLObjectType onObject(@NotNull SchemaDirectiveWiringEnvironment<GraphQLObjectType> environment) {
        void $this$mapTo$iv$iv;
        Object v1;
        Object object2;
        GraphQLObjectType objectType;
        block6: {
            Intrinsics.checkNotNullParameter(environment, (String)"environment");
            objectType = (GraphQLObjectType)environment.getElement();
            List list = objectType.getAppliedDirectives();
            Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getAppliedDirectives(...)");
            Iterable iterable = list;
            for (Object object2 : iterable) {
                GraphQLAppliedDirective it = (GraphQLAppliedDirective)object2;
                boolean bl = false;
                if (!Intrinsics.areEqual((Object)it.getName(), (Object)"Auth")) continue;
                v1 = object2;
                break block6;
            }
            v1 = null;
        }
        GraphQLAppliedDirective parentAuthDirective = v1;
        List list = objectType.getFieldDefinitions();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getFieldDefinitions(...)");
        Iterable $this$map$iv = list;
        boolean $i$f$map = false;
        object2 = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            boolean hasAuthDirective;
            void field;
            Collection collection;
            block7: {
                GraphQLFieldDefinition graphQLFieldDefinition = (GraphQLFieldDefinition)item$iv$iv;
                collection = destination$iv$iv;
                boolean bl = false;
                List list2 = field.getAppliedDirectives();
                Intrinsics.checkNotNullExpressionValue((Object)list2, (String)"getAppliedDirectives(...)");
                Iterable $this$any$iv = list2;
                boolean $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    v4 = false;
                } else {
                    for (Object element$iv : $this$any$iv) {
                        GraphQLAppliedDirective it = (GraphQLAppliedDirective)element$iv;
                        boolean bl2 = false;
                        if (!Intrinsics.areEqual((Object)it.getName(), (Object)"Auth")) continue;
                        v4 = true;
                        break block7;
                    }
                    v4 = hasAuthDirective = false;
                }
            }
            if (!hasAuthDirective && parentAuthDirective != null) {
                DataFetcher originalDataFetcher = environment.getCodeRegistry().getDataFetcher(objectType, (GraphQLFieldDefinition)field);
                Intrinsics.checkNotNull((Object)originalDataFetcher);
                DataFetcher<CompletionStage<Object>> wrappedDataFetcher = this.authDataFetcher.wrapWithParentDirective(originalDataFetcher, parentAuthDirective);
                environment.getCodeRegistry().dataFetcher(objectType, (GraphQLFieldDefinition)field, wrappedDataFetcher);
            }
            collection.add(field);
        }
        List newFields = (List)destination$iv$iv;
        GraphQLObjectType graphQLObjectType = objectType.transform(arg_0 -> AuthDirectiveWiring.onObject$lambda$3(newFields, arg_0));
        Intrinsics.checkNotNullExpressionValue((Object)graphQLObjectType, (String)"transform(...)");
        return graphQLObjectType;
    }

    private static final void onObject$lambda$3(List $newFields, GraphQLObjectType.Builder builder) {
        builder.clearFields().fields($newFields);
    }
}

