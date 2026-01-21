/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.meta.business.ubaia.chat.UnknownMessageHandler
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.meta.business.ubaia.chat;

import com.meta.business.ubaia.chat.UnknownMessageHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class UnknownMessageHandler_Factory
implements Factory<UnknownMessageHandler> {
    public UnknownMessageHandler get() {
        return UnknownMessageHandler_Factory.newInstance();
    }

    public static UnknownMessageHandler_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static UnknownMessageHandler newInstance() {
        return new UnknownMessageHandler();
    }

    private static final class InstanceHolder {
        private static final UnknownMessageHandler_Factory INSTANCE = new UnknownMessageHandler_Factory();

        private InstanceHolder() {
        }
    }
}

