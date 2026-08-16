# Implementation Plan: Restructuring App Flow

Restructuring the app to follow the sequence: Splash -> Login -> Home -> Trip Planner.

## Proposed Changes

### 1. New Screens

#### [NEW] [LoginActivity.kt](file:///C:/Users/ADMIN/AndroidStudioProjects/TravelApp/app/src/main/java/com/example/travelapp/LoginActivity.kt)
Create a simple login screen using Jetpack Compose with:
- Text fields for Username and Password.
- A "Login" button that navigates to `MainActivity`.

#### [NEW] [TripPlannerActivity.kt](file:///C:/Users/ADMIN/AndroidStudioProjects/TravelApp/app/src/main/java/com/example/travelapp/TripPlannerActivity.kt)
Create a trip planning screen using Jetpack Compose with:
- A title "Trip Planner".
- Some placeholder UI for adding trips.

### 2. Navigation Updates

#### [MODIFY] [SplashActivity.kt](file:///C:/Users/ADMIN/AndroidStudioProjects/TravelApp/app/src/main/java/com/example/travelapp/SplashActivity.kt)
Change the navigation target from `MainActivity` to `LoginActivity`.

#### [MODIFY] [MainActivity.kt](file:///C:/Users/ADMIN/AndroidStudioProjects/TravelApp/app/src/main/java/com/example/travelapp/MainActivity.kt)
Update the "Get Started" button in `HomeScreen` to navigate to `TripPlannerActivity`.

### 3. Manifest Update

#### [MODIFY] [AndroidManifest.xml](file:///C:/Users/ADMIN/AndroidStudioProjects/TravelApp/app/src/main/java/com/example/travelapp/AndroidManifest.xml)
Register `LoginActivity` and `TripPlannerActivity`.

## Verification Plan

### Manual Verification
- Launch the app.
- Verify Splash shows for 3 seconds, then moves to Login.
- Click "Login" and verify it moves to Home.
- Click "Get Started" and verify it moves to Trip Planner.
