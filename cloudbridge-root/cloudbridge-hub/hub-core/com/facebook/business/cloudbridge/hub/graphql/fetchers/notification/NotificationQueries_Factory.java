/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.NotificationQueryEngine
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.notification;

import com.facebook.business.cloudbridge.NotificationQueryEngine;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.notification.NotificationQueries;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NotificationQueries_Factory
implements Factory<NotificationQueries> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<NotificationQueryEngine> notificationQueryEngineProvider;

    public NotificationQueries_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<NotificationQueryEngine> notificationQueryEngineProvider) {
        this.scopesProvider = scopesProvider;
        this.notificationQueryEngineProvider = notificationQueryEngineProvider;
    }

    public NotificationQueries get() {
        return NotificationQueries_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (NotificationQueryEngine)this.notificationQueryEngineProvider.get());
    }

    public static NotificationQueries_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<NotificationQueryEngine> notificationQueryEngineProvider) {
        return new NotificationQueries_Factory(scopesProvider, notificationQueryEngineProvider);
    }

    public static NotificationQueries newInstance(CloudBridgeScopes scopes, NotificationQueryEngine notificationQueryEngine) {
        return new NotificationQueries(scopes, notificationQueryEngine);
    }
}

