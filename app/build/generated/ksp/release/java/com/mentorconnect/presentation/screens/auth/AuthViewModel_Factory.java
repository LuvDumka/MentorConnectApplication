package com.mentorconnect.presentation.screens.auth;

import com.google.firebase.messaging.FirebaseMessaging;
import com.mentorconnect.domain.repository.AuthRepository;
import com.mentorconnect.domain.repository.UserRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class AuthViewModel_Factory implements Factory<AuthViewModel> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<FirebaseMessaging> messagingProvider;

  public AuthViewModel_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider,
      Provider<FirebaseMessaging> messagingProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.userRepositoryProvider = userRepositoryProvider;
    this.messagingProvider = messagingProvider;
  }

  @Override
  public AuthViewModel get() {
    return newInstance(authRepositoryProvider.get(), userRepositoryProvider.get(), messagingProvider.get());
  }

  public static AuthViewModel_Factory create(Provider<AuthRepository> authRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider,
      Provider<FirebaseMessaging> messagingProvider) {
    return new AuthViewModel_Factory(authRepositoryProvider, userRepositoryProvider, messagingProvider);
  }

  public static AuthViewModel newInstance(AuthRepository authRepository,
      UserRepository userRepository, FirebaseMessaging messaging) {
    return new AuthViewModel(authRepository, userRepository, messaging);
  }
}
