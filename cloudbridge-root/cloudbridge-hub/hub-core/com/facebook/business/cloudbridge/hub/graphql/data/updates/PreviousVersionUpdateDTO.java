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

import com.facebook.business.cloudbridge.hub.graphql.data.VersionDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.updates.FailedVersionUpdateDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.updates.SuccessfulVersionUpdateDTO;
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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u0012\u0010\r\u001a\u00020\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\n\u0082\u0001\u0002\u0010\u0011\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/PreviousVersionUpdateDTO;", "", "()V", "id", "", "getId", "()Ljava/lang/String;", "sourceVersion", "Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;", "getSourceVersion", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/VersionDTO;", "startedAtTime", "getStartedAtTime", "targetVersion", "getTargetVersion", "Companion", "Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/FailedVersionUpdateDTO;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/SuccessfulVersionUpdateDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public abstract class PreviousVersionUpdateDTO {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final TypeResolver graphQLResolver = PreviousVersionUpdateDTO::graphQLResolver$lambda$0;

    private PreviousVersionUpdateDTO() {
    }

    @NotNull
    public abstract String getId();

    @NotNull
    public abstract VersionDTO getSourceVersion();

    @NotNull
    public abstract VersionDTO getTargetVersion();

    @NotNull
    public abstract String getStartedAtTime();

    private static final GraphQLObjectType graphQLResolver$lambda$0(TypeResolutionEnvironment env) {
        GraphQLObjectType graphQLObjectType;
        PreviousVersionUpdateDTO previousVersionUpdateDTO = (PreviousVersionUpdateDTO)env.getObject();
        if (previousVersionUpdateDTO instanceof SuccessfulVersionUpdateDTO) {
            graphQLObjectType = env.getSchema().getObjectType("SuccessfulVersionUpdate");
        } else if (previousVersionUpdateDTO instanceof FailedVersionUpdateDTO) {
            graphQLObjectType = env.getSchema().getObjectType("FailedVersionUpdate");
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return graphQLObjectType;
    }

    public /* synthetic */ PreviousVersionUpdateDTO(DefaultConstructorMarker $constructor_marker) {
        this();
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/PreviousVersionUpdateDTO$Companion;", "", "()V", "graphQLResolver", "Lgraphql/schema/TypeResolver;", "getGraphQLResolver", "()Lgraphql/schema/TypeResolver;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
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

