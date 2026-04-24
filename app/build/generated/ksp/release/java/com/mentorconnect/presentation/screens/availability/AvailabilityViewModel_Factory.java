package com.mentorconnect.presentation.screens.availability;

import com.mentorconnect.domain.repository.AuthRepository;
import com.mentorconnect.domain.repository.BookingRepository;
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
public final class AvailabilityViewModel_Factory implements Factory<AvailabilityViewModel> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<BookingRepository> bookingRepositoryProvider;

  public AvailabilityViewModel_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<BookingRepository> bookingRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.bookingRepositoryProvider = bookingRepositoryProvider;
  }

  @Override
  public AvailabilityViewModel get() {
    return newInstance(authRepositoryProvider.get(), bookingRepositoryProvider.get());
  }

  public static AvailabilityViewModel_Factory create(
      Provider<AuthRepository> authRepositoryProvider,
      Provider<BookingRepository> bookingRepositoryProvider) {
    return new AvailabilityViewModel_Factory(authRepositoryProvider, bookingRepositoryProvider);
  }

  public static AvailabilityViewModel newInstance(AuthRepository authRepository,
      BookingRepository bookingRepository) {
    return new AvailabilityViewModel(authRepository, bookingRepository);
  }
}
