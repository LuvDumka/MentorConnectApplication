package com.mentorconnect.presentation.screens.booking;

import androidx.lifecycle.SavedStateHandle;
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
public final class BookingViewModel_Factory implements Factory<BookingViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<BookingRepository> bookingRepositoryProvider;

  public BookingViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider,
      Provider<BookingRepository> bookingRepositoryProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.authRepositoryProvider = authRepositoryProvider;
    this.userRepositoryProvider = userRepositoryProvider;
    this.bookingRepositoryProvider = bookingRepositoryProvider;
  }

  @Override
  public BookingViewModel get() {
    return newInstance(savedStateHandleProvider.get(), authRepositoryProvider.get(), userRepositoryProvider.get(), bookingRepositoryProvider.get());
  }

  public static BookingViewModel_Factory create(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider,
      Provider<BookingRepository> bookingRepositoryProvider) {
    return new BookingViewModel_Factory(savedStateHandleProvider, authRepositoryProvider, userRepositoryProvider, bookingRepositoryProvider);
  }

  public static BookingViewModel newInstance(SavedStateHandle savedStateHandle,
      AuthRepository authRepository, UserRepository userRepository,
      BookingRepository bookingRepository) {
    return new BookingViewModel(savedStateHandle, authRepository, userRepository, bookingRepository);
  }
}
