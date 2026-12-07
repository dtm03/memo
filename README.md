# Memo

Mobile app (Expo / React Native) with a Spring Boot backend for saving quotes and linking them to books, movies, music, and other media. Media metadata comes from the public iTunes Search API.

## Screenshots

<table>
  <tr>
    <td align="center" width="33%">
      <img src="docs/screenshots/inspiration-feed.png" width="240" alt="Inspiration tab with quote cards" />
      <br />
      <sub><b>Inspiration</b> — discover quotes from others and save them to your collection.</sub>
    </td>
    <td align="center" width="33%">
      <img src="docs/screenshots/add-memo.png" width="240" alt="Add memo screen with media search" />
      <br />
      <sub><b>Add memo</b> — write a quote and attach it to a book, film, or track from search.</sub>
    </td>
    <td align="center" width="33%">
      <img src="docs/screenshots/memo-detail.png" width="240" alt="Memo detail with quote and source" />
      <br />
      <sub><b>Memo detail</b> — read the full quote, see the author, edit, or delete.</sub>
    </td>
  </tr>
</table>

## Stack

- **Frontend:** Expo 58, React Native, React Navigation
- **Backend:** Spring Boot, JPA, H2 (local dev)

## Local setup

### Backend

```bash
cd backend
./mvnw spring-boot:run
```

API runs at `http://localhost:8080/` by default.

### Frontend

```bash
cd frontend
npm install
cp .env.example .env   # Windows: copy .env.example .env
# Edit .env: set EXPO_PUBLIC_SERVER_URL to your backend URL
npx expo start -c
```

- **Same machine (simulator):** `EXPO_PUBLIC_SERVER_URL=http://localhost:8080/`
- **Physical phone on Wi‑Fi:** use your PC’s LAN IP, e.g. `http://192.168.x.x:8080/`, and ensure the backend is running and reachable (same network; allow Java through the firewall if needed).

Changing `.env` or the server URL requires **restarting** Expo (not just reloading the app). Use `npx expo start -c` after network or env changes.

## License

Licensed under the [PolyForm Noncommercial License 1.0.0](LICENSE) (`PolyForm-Noncommercial-1.0.0`). You may use, study, and share the code for **noncommercial** purposes (personal, educational, hobby, and similar). **Commercial use** is not permitted under this license; contact [@dtm03](https://github.com/dtm03) if you want a separate commercial license.
