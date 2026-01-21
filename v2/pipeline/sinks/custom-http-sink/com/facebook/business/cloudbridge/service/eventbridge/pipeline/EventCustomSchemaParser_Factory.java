/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.jinja.Jinja
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.service.eventbridge.pipeline;

import com.facebook.business.cloudbridge.jinja.Jinja;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventCustomSchemaParser;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EventCustomSchemaParser_Factory
implements Factory<EventCustomSchemaParser> {
    private final Provider<Jinja> jinjaProvider;

    public EventCustomSchemaParser_Factory(Provider<Jinja> jinjaProvider) {
        this.jinjaProvider = jinjaProvider;
    }

    public EventCustomSchemaParser get() {
        return EventCustomSchemaParser_Factory.newInstance((Jinja)this.jinjaProvider.get());
    }

    public static EventCustomSchemaParser_Factory create(Provider<Jinja> jinjaProvider) {
        return new EventCustomSchemaParser_Factory(jinjaProvider);
    }

    public static EventCustomSchemaParser newInstance(Jinja jinja) {
        return new EventCustomSchemaParser(jinja);
    }
}

