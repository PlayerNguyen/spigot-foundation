Sure! Here's the raw markdown content:

```markdown
# AutoPlug – Gradle Settings Plugin

**AutoPlug** is a custom Gradle *settings plugin* that simplifies module inclusion in multi-project builds. You define a list of parent module directories, and it automatically includes them and their submodules based on folder structure.

Ideal for monorepos or modular architectures.

---

## ✨ Features

- Automatically includes top-level modules and their nested submodules
- Keeps your `settings.gradle` clean
- Configurable from `settings.gradle` using a simple DSL
- No need to hardcode `include(...)` for every module

---

## 📦 Plugin ID

```groovy
id "com.github.playernguyen.foundation.plugin.autoplug"
```

---

## 🧩 Usage

### 1. Include the plugin via `pluginManagement`:

```groovy
pluginManagement {
    includeBuild("plugins/autoplug")
}
```

### 2. Apply and configure the plugin in `settings.gradle`:

```groovy
plugins {
    id "com.github.playernguyen.foundation.plugin.autoplug"
}

rootProject.name = 'foundation'

autoPlug {
    inclusion = [
        "essentials"
    ]
}
```

---

## 📁 What It Does

Given a directory structure like:

```
foundation/
├── essentials/
│   ├── moduleA/
│   └── moduleB/
├── plugins/
│   └── autoplug/   ← plugin lives here
└── settings.gradle
```

And this configuration:
```groovy
autoPlug {
    inclusion = ["essentials"]
}
```

AutoPlug will automatically include:

```
:essentials
:essentials:moduleA
:essentials:moduleB
```

---

## 🔧 Extension Options

| Property    | Type           | Description                                        |
|-------------|----------------|----------------------------------------------------|
| `inclusion` | `List<String>` | List of top-level folders to scan for submodules  |

---

## ✅ Requirements

- Gradle 7.0+
- Plugin project must be included via `includeBuild(...)` in `pluginManagement`

---

## 🛠 Development

AutoPlug is implemented as a `Plugin<Settings>` and lives under `plugins/autoplug`.

### Directory structure:

```
plugins/
└── autoplug/
    ├── build.gradle
    └── src/main/
        ├── groovy/
        │   └── com/github/playernguyen/foundation/plugin/AutoPlugPlugin.groovy
        └── resources/
            └── META-INF/gradle-plugins/com.github.playernguyen.foundation.plugin.autoplug.properties
```

---

## 📄 License

MIT (or your preferred license)

---

## 🙌 Credits

Developed by [@playernguyen](https://github.com/playernguyen) for the Foundation modular Gradle architecture.
```