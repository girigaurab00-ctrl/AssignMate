# AssignMate

An Android app that helps students track assignments across courses: deadlines, priorities and completion status.

**Student:** Giri Gaurav (2025621040), JEIU, AI 활용 모바일 앱 응용 [C]

## Features
- **Dashboard:** pending assignments sorted by due date, with priority labels
- **Add / Edit assignment:** course, title, due date picker, priority (HIGH / MEDIUM / LOW), notes
- **Courses:** add courses, tap a course to see only its pending assignments
- **Mark complete:** finished work moves to the **Completed** tab with its completion date
- **Bottom navigation:** Dashboard, Courses, Completed

## Tech stack
Kotlin · Room (SQLite + Flow) · Jetpack Navigation + Safe Args · RecyclerView (ListAdapter + DiffUtil) · Material Components · Coroutines · ViewBinding

## Run
Open the folder in Android Studio, let Gradle sync, and run the `app` configuration on an emulator or device (min SDK 26).
