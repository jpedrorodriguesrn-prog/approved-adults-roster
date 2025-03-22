# School pickup (Android, Kotlin)

Keeps a small on-device gallery of guardians: enrol someone once, then ask who is this for any photo.

```
1. aar files -> app/libs/
2. face.license=... in local.properties
3. open in Android Studio, run on an arm64 phone
```

Enrol one person from a photo, then use *Who is this?* with a different photo of them.

The biometric part is the FaceOnLive on-device SDK (https://github.com/FaceOnLive/Face-Recognition-SDK-Android); this repo is the app around it.
Part of a bigger KYC flow? There is a server-side agent for the whole thing: [FaceOnLive/idv-agent](https://github.com/faceonlive/idv-agent).

MIT.
