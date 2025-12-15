# ✨ Magic Show — Interactive Image Filter App (Java Swing)

Magic Show is a fun and interactive image-processing application built using **Java Swing**.  
The goal of the project is to demonstrate "computer magic" through dynamic color effects, real-time animation, and simple image manipulation — all presented in a clean two-page interface.

---

## 🚀 Features

- **Welcome Screen** with the title and a button:
  - "Show me the magic ✨"
- **Main Application Screen** including:
  - Image upload button
  - Two image preview panels
  - **Animated Image Panel** with Start/Stop button
  - **Magic Step Panel** that applies one-time color transformation
- Uses hue shifting to create smooth and colorful visual effects
- Organized and clean UI suitable for beginner-level projects

---

## 🖼️ How It Works

1. The user uploads an image from their device.
2. The app displays:
   - A version that continuously shifts colors (animation)
   - A version that changes color only when the user clicks "Magic Step"
3. Color effects are created using:
   - `BufferedImage`
   - `RGBtoHSB` and `HSBtoRGB` conversions
4. A `Timer` is used to animate the image smoothly.

---

## 🧠 Technologies Used

- **Java Swing** for UI development
- **CardLayout** to switch between screens (Intro → Application)
- **BufferedImage** for image manipulation
- **Swing Timer** for animation effects
- **Color.RGBtoHSB / HSBtoRGB** to transform image colors

---

## 📂 Project Structure


All application logic is inside a single file: **MagicShow.java**, making the project easy to understand and perfect for learning.

---

## ▶️ How to Run the Project

### Requirements
- Java 8 or higher  
- Any IDE or text editor (VS Code, IntelliJ, NetBeans, etc.)

### Run the App
Compile and run using terminal:


Or simply click **Run** in your IDE.

---

## 🎨 Screenshots (Optional)

You can add your images here after running the project:


---

## ⭐ Why This Project?

This project demonstrates:

- GUI development using Java Swing  
- Image processing and color manipulation  
- Simple animation using timers  
- Clean UI design and multi-screen navigation  
- A creative way to visualize computer graphics concepts

Perfect for a portfolio project or university assignment.

---

## 🤝 Contributions

Contributions and improvements are welcome!  
Feel free to submit a pull request with new filters, UI enhancements, or optimizations.


