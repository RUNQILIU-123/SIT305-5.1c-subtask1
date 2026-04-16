# SIT305 5.1C Subtask 1 - Sports News Feed App

This repository contains my Android implementation for **SIT305 Task 5.1C Subtask 1: Sports News Feed App**.

## Overview

This app is built to demonstrate the use of **RecyclerView** and **Fragments** in Android development.  
It follows the task requirements by using a **Single Activity Architecture** and fragment-based navigation.

The app allows users to:
- view featured matches in a horizontal list
- view latest sports news in a vertical list
- open a detail screen for each story
- browse related stories
- filter news by sport category
- save favourite stories using bookmarks

## Features

### Home Screen
- Horizontal RecyclerView for **Featured Matches**
- Vertical RecyclerView for **Latest Sports News**
- Search / filter bar for sport categories such as Football, Basketball, and Cricket

### Detail Screen
When the user taps a story or match card, a detail fragment opens and shows:
- large image
- story title
- story description
- vertical RecyclerView of related stories

### Bookmark Feature
- A **Bookmark** button is available in the detail screen
- Users can save favourite stories locally
- Saved stories can be viewed later in a separate **Bookmarks Fragment**

## Technologies Used

- Java
- Android Studio
- XML Layouts
- RecyclerView
- Fragments
- Single Activity Architecture

## Project Structure

- `MainActivity`  
  Hosts all fragments

- `HomeFragment`  
  Displays featured matches and latest news

- `DetailFragment`  
  Displays selected story details and related stories

- `BookmarksFragment`  
  Displays bookmarked stories

- `Adapter` classes  
  Used for RecyclerView lists

- `Model` classes  
  Used for sports news data

- Dummy data source  
  Used to provide hardcoded story content

## Data

All news content in this project uses **hardcoded dummy data**, including:
- title
- image
- description
- category

This matches the task requirement for local dummy content.

## How to Run

1. Open the project in Android Studio
2. Wait for Gradle sync to finish
3. Start an emulator or connect an Android device
4. Click **Run**
5. Test the app features on the home screen, detail screen, and bookmarks screen

## How to Test

- Scroll the **Featured Matches** list horizontally
- Scroll the **Latest Sports News** list vertically
- Tap a story card to open the detail screen
- Check the image, title, description, and related stories
- Use the search/filter bar to filter stories by sport category
- Tap the **Bookmark** button to save a story
- Open the bookmarks page and confirm the saved story appears

## Task Requirement Checklist

This project includes:

- Single Activity Architecture
- Horizontal RecyclerView for Featured Matches
- Vertical RecyclerView for Latest Sports News
- Detail Fragment with image, title, and description
- Related Stories shown in a vertical RecyclerView
- Search/filter by sport category
- Bookmark button for saving favourite stories locally
- Separate fragment for bookmarked stories
- Fragment-based navigation
- Hardcoded dummy data

## Repository

GitHub Repository:  
https://github.com/RUNQILIU-123/SIT305-5.1c-subtask1

## Notes

This repository contains **Subtask 1 only**.  
The project was developed to match the task wireframe and required functionality as closely as possible.
