ULTRON-AI: Generate the real Gradle Wrapper using GitHub Actions

1. Extract this ZIP.
2. In your Ultron-Ai repository, upload the .github/workflows/generate-gradle-wrapper.yml file,
   preserving the folders exactly.
3. Commit the file to your repository.
4. Open the repository's Actions tab.
5. Select "Generate Gradle Wrapper" and press "Run workflow".
6. When it succeeds, open that workflow run and download the artifact named
   "gradle-wrapper-8.9".
7. Extract the artifact and upload its four files/folders to the repository root,
   preserving the gradle/wrapper folder structure.

This workflow generates the wrapper using the official Gradle 8.9 distribution.
It does not build the Android APK.
