# Lincoln University Sculpture Trial

## Design Decisions

### User Interaction / Layouts
The app is built with user-friendly design principles:

- Splash screen on launch for branding and smooth entry
- Tab bar navigation at the bottom provides quick access to different screens
- Dashboard view displays all sculptures with image and name in a grid layout
- Tapping a sculpture opens a detailed view with:
  - Multiple images
  - An audio playback option to listen to sculpture information
- Map Screen to show all the sculptures and directions.

This layout ensures quick access, easy browsing, and inclusive interactions for all user types.

## Navigation
Tab bar at the bottom includes:

- Dashboard (list of sculptures)
- Map view (interactive sculpture map)
- Instagram access
- Tap on one to view its full details and hear an audio guide

## Routes
Logical and descriptive routes are used:

- `/` → Splash Screen
- `/home` → Main screen with tabs
- `/details/:id` → Sculpture detail screen
- Map screen
  - Markers for each sculpture within campus bounds
  - Tapping a marker opens a pop-up with a detail option
  - Selecting detail opens the same detailed view as the dashboard

## How to Run

### Prerequisites
- Flutter SDK installed
- Dart SDK installed
- An emulator or a physical device connected

### Installation
1. Clone this repository
2. Navigate to the project directory
3. Run the following commands in your terminal:

```bash
flutter clean
flutter pub get
flutter run
