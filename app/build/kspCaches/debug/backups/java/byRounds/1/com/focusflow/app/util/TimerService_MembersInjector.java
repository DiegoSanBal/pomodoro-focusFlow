package com.focusflow.app.util;

import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class TimerService_MembersInjector implements MembersInjector<TimerService> {
  private final Provider<NotificationHelper> notificationHelperProvider;

  public TimerService_MembersInjector(Provider<NotificationHelper> notificationHelperProvider) {
    this.notificationHelperProvider = notificationHelperProvider;
  }

  public static MembersInjector<TimerService> create(
      Provider<NotificationHelper> notificationHelperProvider) {
    return new TimerService_MembersInjector(notificationHelperProvider);
  }

  @Override
  public void injectMembers(TimerService instance) {
    injectNotificationHelper(instance, notificationHelperProvider.get());
  }

  @InjectedFieldSignature("com.focusflow.app.util.TimerService.notificationHelper")
  public static void injectNotificationHelper(TimerService instance,
      NotificationHelper notificationHelper) {
    instance.notificationHelper = notificationHelper;
  }
}
