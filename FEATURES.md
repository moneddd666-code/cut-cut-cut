# Feature registry

Status indicates source implementation, not verified runtime functionality.

| ID | Feature | Files | Status |
|---|---|---|---|
| F01 | projects, rename, delete, copy, autosave | MainActivity, ProjectStore | partial: no preview/date UI |
| F02 | SAF media import, size limit, basic type check | MainActivity, ProjectStore | partial: validation basic; synchronous import |
| F03 | layer list, visibility, lock, order, numeric transforms | MainActivity, Preview, Model | partial: no canvas hit test or gestures |
| F04 | 11 filled shapes | Preview/Shapes | partial: no separate classes, stroke controls |
| F05 | 14 GL effects | — | off |
| F06 | 8 curve functions, numeric keys | Curves, MainActivity | partial: fixed bezier, no graph editor |
| F07 | seek, numeric trim, split, 50-entry undo | MainActivity, History | partial: no drag tracks/zoom; trim not media-duration constrained |
| F08 | text, size, local font import | MainActivity, Preview | partial: no alignment or color UI |
| F09 | audio layers/import | MainActivity, Model | partial: no audio playback or mix |
| F10 | preview renderer | Preview | partial: Android Canvas, not GLES; approximate video frames |
| F11 | MP4 export | — | off |
| F12 | settings | — | off: dark theme only, Russian UI strings |
| F13 | donations | — | off |
| F14 | assistant screen | — | off |
| F15 | external link | — | off |

All rows are unverified on Android. No feature is claimed as complete.
