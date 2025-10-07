# site-clockin-ui — Jetpack Compose UI for workers

A small Compose app that walks a worker through pick, check and result, with the state held in one ViewModel.

Still being filled in. The roadmap below is what I intend to do next.

## Run it

- [ ] `app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
- [ ] You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`.
- [ ] Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24.
- [ ] Deploy to a phone, not an emulator.
- [ ] Pick a photo of someone already enrolled (enrol with the gallery project first, or add records another way).

## Before you use this for real

- [ ] Get consent and write down how long you keep each worker's face
- [ ] Measure the threshold on your own devices and lighting (the numbers here are a first guess)
- [ ] Provide a path for people the camera fails; a face check should never be the only way in
- [ ] Remove `allowBackup`-style leaks: check where the gallery and logs end up on the device
- [ ] Re-test after every SDK update, and pin the aar version you ship
- [ ] Dust on the lens will quietly ruin your accuracy. Put a wipe on the cleaning checklist.

## Credits

The biometric part is the FaceOnLive on-device SDK (https://github.com/FaceOnLive/Face-Recognition-SDK-Android); this repo is the app around it.

Part of a bigger sign-up flow? There is a server-side agent for the whole thing: [FaceOnLive/idv-agent](https://github.com/faceonlive/idv-agent).
