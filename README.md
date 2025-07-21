# Event entry (enrol and identify)

## The problem

Matches ticket holders to the photo they registered with at the gate. Gates peak in bursts. Throughput beats perfection, so keep the frame gap low and always have a manual lane.

## What this does

Keeps a small on-device gallery of attendees: enrol someone once, then ask who is this for any photo.

`FaceGallery.get(context)` gives the SQLite-backed gallery. `enroll` runs the SDK's quality and duplicate checks, and `identify` does a 1:N search with liveness gating on. A hit has to clear the match limit, otherwise it is reported as no match.

Built on the on-device FaceOnLive SDK ([Android SDK](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness SDK](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)). Nothing is uploaded for the check itself.

## Try it

- **SDK:** The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`.
- **Licence:** Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`).
- **Build:** Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
- **Device:** Use a physical device; liveness needs a real camera.
- **Try it:** Enrol one person from a photo, then use *Who is this?* with a different photo of them.

## FAQ

**How many people can the gallery hold?**
The gallery is SQLite on the device, so thousands is routine. Measure search time on your slowest handset.

**How many people can it hold?**
Thousands is normal. The limit is how long you will wait for a search on your slowest phone.

## More from FaceOnLive

For the server-side version of this whole flow, see https://github.com/faceonlive/idv-agent. More on-device and server SDKs are at https://solutions.faceonlive.si.
