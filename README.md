# BeeTube

Android video-platform starter: native Jetpack Compose app, Node.js API, PostgreSQL schema and GitHub Actions APK build.

## Build APK
Push to `main` or open **Actions → BeeTube Android APK → Run workflow**. Download the `BeeTube-Android-APK` artifact from the completed run.

## Backend
Deploy `render.yaml` on Render. Run `backend/db/schema.sql` once against the provisioned PostgreSQL database.

## API
- `GET /` service status
- `GET /api/health` database health
- `POST /api/auth/register` register
- `POST /api/auth/login` login
- `GET /api/videos?q=term` public video list
- `POST /api/channels` create channel (Bearer token)
- `GET /api/channels/:id` channel details
- `POST /api/videos` register a video URL (Bearer token)

## Current scope
The Android app currently provides the native navigation UI and sample feed. The API has account, channel and video-metadata routes. Direct binary uploads, video transcoding, CDN storage, moderation, comments, likes, playlists, Shorts and live streaming still need implementation and integration before public release.
