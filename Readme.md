# Simple Notepad

A lightweight text editor built with Java Swing that provides basic text editing functionality with a clean and intuitive interface.

## Features

- **Text Editing**: Full-featured text area with scrolling support
- **File Operations**:
    - Create new documents
    - Open existing text files
    - Save documents to disk
- **Edit Operations**:
    - Cut, Copy, and Paste text
    - Select All functionality
- **User-friendly Interface**: Clean menu-driven interface with File and Edit menus

## Requirements

- Java Development Kit (JDK) 8 or higher
- Any Java-compatible operating system (Windows, macOS, Linux)

## How to Run

1. **Compile the program**:
   ```bash
   javac SimpleNotepad.java
   ```

2. **Run the application**:
   ```bash
   java SimpleNotepad
   ```

## Usage

### File Menu
- **New**: Clear the current text area to start a new document
- **Open**: Browse and open an existing text file
- **Save**: Save the current document to a file
- **Exit**: Close the application

### Edit Menu
- **Cut**: Cut selected text to clipboard
- **Copy**: Copy selected text to clipboard
- **Paste**: Paste text from clipboard
- **Select All**: Select all text in the document

## Window Features

- **Size**: Opens with a default size of 600x400 pixels
- **Position**: Automatically centers on screen when launched
- **Scrolling**: Text area includes scroll bars for large documents
- **File Dialogs**: Standard system file chooser for opening and saving files

## Error Handling

The application includes proper error handling for:
- File reading errors
- File writing errors
- Invalid file operations

Error messages are displayed using standard dialog boxes to inform the user of any issues.

## Technical Details

- Built using Java Swing framework
- Uses `JTextArea` for text editing
- Implements `JFileChooser` for file operations
- Follows standard Java GUI best practices
- Single-class design for simplicity

