# Prototype specification

Application: cut cut cut. Package: io.github.cutcutcut.motionedit. Kotlin/Gradle KTS; min SDK 29, target 34; no permissions declared, backup disabled. Native Views and Canvas are a temporary proof-of-concept, not the requested final Compose/OpenGL ES architecture.

Storage: filesDir/projects/<uuid>/project.json with schemaVersion=1 and project-relative media/ and fonts/ assets. AtomicFile for save; invalid JSON ignored. The prototype schema is flat for transforms and canvas, and differs from the intended final schema; implement a migration before switching. Project history is in memory (50 undo snapshots). Assets are not automatically reclaimed after undo or layer deletion.

Preview: visual layers composited in list order; normalized position, scalar scale, rotation, alpha, time range; simple text and shapes. Image downsampling and 24 MB image cache. Video preview uses approximate MediaMetadataRetriever frames; no audio playback. Curves have fixed formulas and fixed Bezier controls. UI is Russian, text and numeric controls, with a simple seek bar, no gestures.

Next: verify build/device, split features and registries, add Compose UI and GLES render pipeline, precise decoder/audio, timeline and curve editing, effects, MediaCodec/Muxer export, localization and tests. See FEATURES.md for individual gaps. Never treat this alpha as satisfying the full acceptance criteria.
