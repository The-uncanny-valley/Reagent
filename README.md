# Reagent

<img align="left" src="./assets/animated-r.svg" alt="Reagent logo" width="137"/>

Reagent is a native Android application for monitoring internet censorship and testing endpoint accessibility.

The app automatically monitors whitelist-based internet restrictions, which are periodically imposed on Russian mobile networks, and notifies users when
restrictions are detected or lifted.

Reagent also allows users to manually test HTTP endpoints, inspect responses,
and maintain a local history of previous tests.
<br clear="all"/>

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
        src="./assets/screenshot_tester.jpg"
      />
    </td>
    <td>
      <img
        width="280"
        alt="reagent_2"
        src="./assets/screenshot_monitor.jpg"
      />
    </td>
  </tr>
</table>
