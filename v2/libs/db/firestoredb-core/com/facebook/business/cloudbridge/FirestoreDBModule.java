/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.facebook.business.cloudbridge.infra.core.StartupMetadata
 *  com.google.auth.Credentials
 *  com.google.auth.oauth2.GoogleCredentials
 *  com.google.cloud.Service
 *  com.google.cloud.firestore.Firestore
 *  com.google.cloud.firestore.FirestoreOptions
 *  com.google.cloud.firestore.FirestoreOptions$Builder
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.infra.core.StartupMetadata;
import com.google.auth.Credentials;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.Service;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.FirestoreOptions;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Module
@CoverageIgnore(reason="Dagger Module")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/FirestoreDBModule;", "", "()V", "clusterNameSuffix", "", "firestoreDBNameSuffix", "provideClient", "Lcom/google/cloud/firestore/Firestore;", "startupMetadata", "Lcom/facebook/business/cloudbridge/infra/core/StartupMetadata;", "signals.cloudbridge.v2.libs.db.firestoredb-core.jar-java17"})
public final class FirestoreDBModule {
    @NotNull
    private final String firestoreDBNameSuffix;
    @NotNull
    private final String clusterNameSuffix;

    public FirestoreDBModule() {
        this.firestoreDBNameSuffix = "-firestore";
        this.clusterNameSuffix = "-cluster";
    }

    @Provides
    @Singleton
    @NotNull
    public final Firestore provideClient(@NotNull StartupMetadata startupMetadata) {
        Intrinsics.checkNotNullParameter((Object)startupMetadata, (String)"startupMetadata");
        String stackName = StringsKt.removeSuffix((String)startupMetadata.getClusterName(), (CharSequence)this.clusterNameSuffix);
        GoogleCredentials credentials = GoogleCredentials.getApplicationDefault();
        Service service = ((FirestoreOptions.Builder)FirestoreOptions.newBuilder().setCredentials((Credentials)credentials)).setDatabaseId(stackName + this.firestoreDBNameSuffix).build().getService();
        Intrinsics.checkNotNullExpressionValue((Object)service, (String)"getService(...)");
        return (Firestore)service;
    }
}

