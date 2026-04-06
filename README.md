
<img width="2125" height="1219" alt="rich_text_editor_thumbnail_v4" src="https://github.com/user-attachments/assets/7b497a5c-7545-42fc-80df-a5e83d7d284d" />

# ✏️ RichTextEditor

A lightweight, pure Kotlin (no libs used), material3 expressive, open source rich text editor for Android with real-time formatting controls, font customization, and color support.

---

## Demo
<details>
   https://github.com/user-attachments/assets/826741a4-b81a-451c-b674-a39afc7b5dc0
</details>

## 📸 Screenshots

<details>
<summary>View Screenshots</summary>

<br/>

| Empty State | Font Picker | Size Picker |
|:-----------:|:-----------:|:-----------:|
| ![Empty State](https://github.com/user-attachments/assets/542def4b-8a82-40e4-b9a6-569dd31a9c72) | ![Font Picker](https://github.com/user-attachments/assets/7af3cffd-2944-4f98-8f25-33339954b150) | ![Size Picker](https://github.com/user-attachments/assets/7630a0c6-0e84-4578-ba0f-e7b8e5e59e67) |

</details>

## ✨ Features

- **Text Formatting** — Bold, Italic, and Underline toggles available directly from the toolbar
- **Font Family Selection** — Switch between fonts (e.g. Montserrat, PT Serif) via a dropdown picker
- **Font Size Control** — Choose from Small, Medium, and Large text sizes
- **Text Color** — Apply custom colors to selected text using the color picker
- **Strikethrough Support** — Mark text with strikethrough styling
- **Reset Formatting** — One-tap reset button to clear all active styles
- **Expandable Toolbar** — Secondary toolbar expands to reveal advanced formatting options

---

## 🛠️ Getting Started

### Prerequisites

- Android Studio **Hedgehog** or later
- Minimum SDK: **21** (Android 5.0 Lollipop)
- Target SDK: **34**

### Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/your-username/RichTextEditor.git
   ```

2. Open the project in Android Studio.

3. Sync Gradle and run the app on an emulator or physical device.

---

## 🎨 Formatting Options

### Toolbar (always visible)

| Button | Action |
|--------|--------|
| **B** | Toggle **Bold** |
| *I* | Toggle *Italic* |
| <u>U</u> | Toggle Underline |
| ● | Open color picker |
| ⋮ | More options |
| ∧ | Expand / collapse secondary toolbar |

### Secondary Toolbar (expandable)

| Control | Description |
|---------|-------------|
| Font Family | Dropdown to select font (e.g. Montserrat, PT Serif) |
| Font Size | Dropdown to select size: Small / Medium / Large |
| ↺ Reset | Resets all formatting on selected text |

---

## 📐 Supported Text Styles

The editor supports combining multiple styles simultaneously:

- Regular
- **Bold**
- *Italic*
- *__Bold Italic__*
- <u>*__Bold Italic Underline__*</u>
- ~~Strikethrough~~
- Colored text (custom color via picker)

---

## 🤝 Contributing

Contributions are welcome! Please open an issue first to discuss what you'd like to change.

1. Fork the repository
2. Create your feature branch: `git checkout -b feature/your-feature`
3. Commit your changes: `git commit -m 'Add your feature'`
4. Push to the branch: `git push origin feature/your-feature`
5. Open a Pull Request
