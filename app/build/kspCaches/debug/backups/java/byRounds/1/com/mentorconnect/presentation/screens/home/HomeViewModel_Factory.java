package com.mentorconnect.presentation.screens.home;

import com.mentorconnect.domain.repository.AuthRepository;
import com.mentorconnect.domain.repository.BookingRepository;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<BookingRepository> bookingRepositoryProvider;

  public HomeViewModel_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider,
      Provider<BookingRepository> bookingRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.userRepositoryProvider = userRepositoryProvider;
    this.bookingRepositoryProvider = bookingRepositoryProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(authRepositoryProvider.get(), userRepositoryProvider.get(), bookingRepositoryProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<AuthRepository> authRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider,
      Provider<BookingRepository> bookingRepositoryProvider) {
    return new HomeViewModel_Factory(authRepositoryProvider, userRepositoryProvider, bookingRepositoryProvider);
  }

  public static HomeViewModel newInstance(AuthRepository authRepository,
      UserRepository userRepository, BookingRepository bookingRepository) {
    return new HomeViewModel(authRepository, userRepository, bookingRepository);
  }
}
