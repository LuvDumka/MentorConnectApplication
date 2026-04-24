# MentorConnect

A premium Android mentoring platform built with **Kotlin**, **Jetpack Compose**, and **Firebase**.
Connects mentees with industry mentors through calendar booking, video calls, and real-time chat.


## Features

- **Dual Role System** — Separate experiences for Mentors and Mentees
- **Mentor Discovery** — Search, filter by expertise, and browse top-rated mentors
- **Calendar Booking** — Automated availability management with atomic slot booking
- **Video Calls** — In-app Jitsi Meet integration (free, no account needed)
- **Real-time Chat** — Firestore-powered messaging per booking session
- **Reviews & Ratings** — Post-session feedback with star ratings
- **Push Notifications** — Firebase Cloud Messaging for booking alerts
- **Premium Dark UI** — Material 3 with glassmorphism, gradients, and animations

---

## 🛠 Tech Stack

| Component | Technology |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose + Material 3 |
| Architecture | MVVM + Clean Architecture |
| DI | Hilt |
| Auth | Firebase Authentication |
| Database | Cloud Firestore |
| Notifications | Firebase Cloud Messaging |
| Video Calls | Jitsi Meet (WebView) |
| Image Loading | Coil |
| Navigation | Jetpack Navigation Compose |

---

## Setup Instructions

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or newer
- JDK 17
- Android SDK 35
- A Firebase project

### Step 1: Clone / Open Project
Open the project in Android Studio:
```
File → Open → Select c:\Users\ASUS\Downloads\new
```

### Step 2: Firebase Setup
1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Create a new project (or use existing)
3. Add an Android app with package name: `com.mentorconnect`
4. Download **`google-services.json`**
5. Place it in: `app/google-services.json`

### Step 3: Enable Firebase Services
In Firebase Console, enable:
- **Authentication** → Email/Password sign-in method
- **Cloud Firestore** → Create database in test mode
- **Cloud Messaging** → Enabled by default

### Step 4: Firestore Security Rules (Development)
In Firestore → Rules tab, set:
```
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    match /{document=**} {
      allow read, write: if request.auth != null;
    }
  }
}
```

### Step 5: Create Firestore Indexes
The app will prompt you to create indexes for composite queries. Click the links in the error messages to auto-create them, or create these manually:

| Collection | Fields | Order |
|---|---|---|
| `users` | `role` ASC, `rating` DESC | Composite |
| `bookings` | `menteeId` ASC, `createdAt` DESC | Composite |
| `bookings` | `mentorId` ASC, `createdAt` DESC | Composite |
| `reviews` | `mentorId` ASC, `createdAt` DESC | Composite |

### Step 6: Build & Run
```bash
./gradlew assembleDebug
```
Or simply click **Run ▶** in Android Studio.

---

## 📱 App Flow

```
Splash → Login/SignUp → Role Selection → Profile Setup
                                              ↓
              ┌─────────────────────────────────────────────┐
              │                                             │
        [Mentee Flow]                              [Mentor Flow]
              │                                             │
    Home → Search → Detail → Book         Dashboard → Set Availability
              │                                             │
    My Bookings → Chat / Video Call       My Sessions → Chat / Video Call
              │                                             │
         Profile                                       Profile
```

---

## 📂 Project Structure

```
app/src/main/java/com/mentorconnect/
├── di/                          # Hilt DI modules
├── data/
│   ├── model/                   # Firestore DTOs
│   ├── repository/              # Firebase implementations
│   └── service/                 # FCM service
├── domain/
│   ├── model/                   # Domain entities
│   └── repository/              # Repository interfaces
├── navigation/                  # NavGraph + Screen routes
└── presentation/
    ├── theme/                   # Color, Type, Shape, Theme
    ├── components/              # Reusable composables
    └── screens/                 # Feature screens with ViewModels
```

---

## 📄 License

This project is created for educational purposes.
