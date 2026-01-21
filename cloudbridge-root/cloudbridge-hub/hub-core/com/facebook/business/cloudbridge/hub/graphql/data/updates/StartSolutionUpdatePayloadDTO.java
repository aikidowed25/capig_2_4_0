/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  graphql.TypeResolutionEnvironment
 *  graphql.schema.GraphQLObjectType
 *  graphql.schema.TypeResolver
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.data.updates;

import com.facebook.business.cloudbridge.hub.graphql.data.updates.StartSolutionUpdateFailedDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.updates.StartSolutionUpdateSuccessfulDTO;
import graphql.TypeResolutionEnvironment;
import graphql.schema.GraphQLObjectType;
import graphql.schema.TypeResolver;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/*
 * Uses 'sealed' constructs - enablewith --sealed true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0004\u0005\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/StartSolutionUpdatePayloadDTO;", "", "()V", "Companion", "Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/StartSolutionUpdateFailedDTO;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/StartSolutionUpdateSuccessfulDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public abstract class StartSolutionUpdatePayloadDTO {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final TypeResolver graphQLResolver = StartSolutionUpdatePayloadDTO::graphQLResolver$lambda$0;

    private StartSolutionUpdatePayloadDTO() {
    }

    private static final GraphQLObjectType graphQLResolver$lambda$0(TypeResolutionEnvironment env) {
        GraphQLObjectType graphQLObjectType;
        StartSolutionUpdatePayloadDTO startSolutionUpdatePayloadDTO = (StartSolutionUpdatePayloadDTO)env.getObject();
        if (startSolutionUpdatePayloadDTO instanceof StartSolutionUpdateSuccessfulDTO) {
            graphQLObjectType = env.getSchema().getObjectType("StartSolutionUpdateSuccessful");
        } else if (startSolutionUpdatePayloadDTO instanceof StartSolutionUpdateFailedDTO) {
            graphQLObjectType = env.getSchema().getObjectType("StartSolutionUpdateFailed");
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return graphQLObjectType;
    }

    public /* synthetic */ StartSolutionUpdatePayloadDTO(DefaultConstructorMarker $constructor_marker) {
        this();
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/StartSolutionUpdatePayloadDTO$Companion;", "", "()V", "graphQLResolver", "Lgraphql/schema/TypeResolver;", "getGraphQLResolver", "()Lgraphql/schema/TypeResolver;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final TypeResolver getGraphQLResolver() {
            return graphQLResolver;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

