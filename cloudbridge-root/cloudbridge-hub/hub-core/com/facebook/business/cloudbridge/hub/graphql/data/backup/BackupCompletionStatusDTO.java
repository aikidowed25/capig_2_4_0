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
package com.facebook.business.cloudbridge.hub.graphql.data.backup;

import com.facebook.business.cloudbridge.hub.graphql.data.backup.BackupCompletionStatusFailedDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.backup.BackupCompletionStatusSuccessfulDTO;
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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0004\u0005\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/backup/BackupCompletionStatusDTO;", "", "()V", "Companion", "Lcom/facebook/business/cloudbridge/hub/graphql/data/backup/BackupCompletionStatusFailedDTO;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/backup/BackupCompletionStatusSuccessfulDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public abstract class BackupCompletionStatusDTO {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final TypeResolver graphQLResolver = BackupCompletionStatusDTO::graphQLResolver$lambda$0;

    private BackupCompletionStatusDTO() {
    }

    private static final GraphQLObjectType graphQLResolver$lambda$0(TypeResolutionEnvironment env) {
        GraphQLObjectType graphQLObjectType;
        BackupCompletionStatusDTO backupCompletionStatusDTO = (BackupCompletionStatusDTO)env.getObject();
        if (backupCompletionStatusDTO instanceof BackupCompletionStatusSuccessfulDTO) {
            graphQLObjectType = env.getSchema().getObjectType("BackupCompletionStatusSuccessful");
        } else if (backupCompletionStatusDTO instanceof BackupCompletionStatusFailedDTO) {
            graphQLObjectType = env.getSchema().getObjectType("BackupCompletionStatusFailed");
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return graphQLObjectType;
    }

    public /* synthetic */ BackupCompletionStatusDTO(DefaultConstructorMarker $constructor_marker) {
        this();
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/backup/BackupCompletionStatusDTO$Companion;", "", "()V", "graphQLResolver", "Lgraphql/schema/TypeResolver;", "getGraphQLResolver", "()Lgraphql/schema/TypeResolver;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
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

