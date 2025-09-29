# Farm Management System

This is an Android application for a Farm Management System, built with Kotlin and Jetpack Compose. The app provides a native mobile interface for the features of the existing web layout.

## Features

-   **Role-Based Access:** The app supports five user roles: Farmer, Farm Manager, Veterinarian, Pharmacist, and Dairy Management.
-   **Modern UI:** The user interface is built with Jetpack Compose, following Material Design principles.
-   **MVVM Architecture:** The app follows the MVVM (Model-View-ViewModel) architecture with a repository pattern for a clean and scalable codebase.
-   **Offline First (Prototype):** The app uses a mock data source to simulate real-world data, allowing it to function offline for demonstration purposes.

## Getting Started

To run the app, you will need Android Studio. Follow these steps:

1.  Clone the repository to your local machine.
2.  Open the project in Android Studio.
3.  Build the project to install the necessary dependencies.
4.  Run the app on an Android emulator or a physical device.

## Code Structure

The project is organized into the following packages:

-   `data`: Contains the data models and the repository.
    -   `model`: Defines the data classes for the app (e.g., `Animal`, `Batch`).
    -   `repository`: Includes the `FarmRepository` and `MockDataSource` for data handling.
-   `ui`: Contains the UI-related files, including themes, navigation, and screens.
    -   `navigation`: Defines the navigation graphs for the app and each user role.
    -   `screens`: Contains the Jetpack Compose screens for each user role.
    -   `theme`: Defines the app's theme, colors, and typography.
-   `viewmodel`: Contains the `FarmViewModel` for managing the app's data and business logic.

## How to Use

1.  Launch the app to see the role selection screen.
2.  Choose a user role from the list.
3.  Click the "Login" button to navigate to the dashboard for the selected role.
4.  Use the bottom navigation bar to switch between different screens within the role's dashboard.
5.  Explore the various features, such as adding new animals, creating batches, and viewing lists of data.
