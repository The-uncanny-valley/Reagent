# Reagent

Reagent is a native Android application built with Kotlin and Jetpack Compose for monitoring internet censorship and testing endpoint accessibility.

The app automatically monitors whitelist-based internet restrictions, which are periodically imposed on Russian mobile networks, and notifies users when
restrictions are detected or lifted.

Reagent also allows users to manually test HTTP endpoints, inspect responses,
and maintain a local history of previous tests.

## Features

### Internet censorship monitoring

- Perform connectivity checks every 15 minutes
- Send notifications when whitelist-based restrictions are detected or lifted
- Monitor the currently active network (Wi-Fi or mobile data) and automatically detect whitelist-based internet restrictions

### Manual endpoint testing

- Execute HTTP `GET` requests
- Paste endpoint URLs from the clipboard
- Show response status, duration, timestamp, URL, and body
- Persist request history locally with Room

## Screenshots

<table>
  <tr>
    <td>
      <img
        width="280"
        alt="reagent_1"
        src="https://github.com/user-attachments/assets/367dd29d-b6c1-4a37-bcaa-0a786b202675"
      />
    </td>
    <td>
      <img
        width="280"
        alt="reagent_2"
        src="https://github.com/user-attachments/assets/6cd25bf0-2893-4288-95d1-93a1fb2208cf"
      />
    </td>
  </tr>
</table>




