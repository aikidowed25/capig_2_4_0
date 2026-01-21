/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.Binds
 *  dagger.Module
 *  io.vertx.core.Verticle
 *  javax.inject.Named
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.producer.main;

import com.facebook.business.cloudbridge.producer.main.ProducerMainVerticle;
import dagger.Binds;
import dagger.Module;
import io.vertx.core.Verticle;
import javax.inject.Named;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/producer/main/ProducerModule;", "", "mainVerticle", "Lio/vertx/core/Verticle;", "verticle", "Lcom/facebook/business/cloudbridge/producer/main/ProducerMainVerticle;", "signals.cloudbridge.cloudbridge-root.cloudbridge-producer.producer-app.jar-java17"})
public interface ProducerModule {
    @Binds
    @Named(value="main verticle")
    @NotNull
    public Verticle mainVerticle(@NotNull ProducerMainVerticle var1);
}

