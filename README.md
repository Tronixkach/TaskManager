# TaskManager

A console-based task manager in Java created as part of a learning project (`javaLearning.TaskManager`). It lets you create tasks, view them, change their status, delete them, and persist data to a text file.

## Features

- **View all tasks** — display tasks in the console along with their `ID`, title, and current status.
- **Create new tasks** — add a task with an auto-incremented `ID` and default `TODO` status.
- **Change task status** — switch a task's status between `DONE`, `TODO`, and `IN_PROGRESS` by `ID`.
- **Delete tasks** — remove a task by `ID`, handling cases where the task is not found.
- **Load and save to file** — automatically load tasks on startup and save changes to disk via the menu.

## Task Statuses

- `TODO` (`TO DO`) — planned / not started
- `IN_PROGRESS` (`IN PROGRESS`) — currently in progress
- `DONE` (`DONE`) — completed

## Project Structure

All classes live in the `javaLearning.TaskManager` package:

- `Main.java` — application entry point, main loop, and console input handling.
- `Menu.java` — prints the text menu options to the console.
- `TaskManager.java` — business logic managing the task map (`HashMap`), `ID` counter, and load/save operations.
- `Task.java` — task entity (`id`, `title`, `taskStatus`).
- `Status.java` — `enum` of available task statuses.
- `Storage.java` — storage abstraction interface (`load` and `save`).
- `FileStorage.java` — `Storage` implementation reading and writing tasks in `id;STATUS;title` format.
- `TaskNotFoundException.java` — exception thrown when a task with the given `ID` does not exist.
- `StorageException.java` — exception thrown when storage I/O fails.
- `TaskManagerTESTS.java` — JUnit 5 tests for `TaskManager` and `FileStorage` (error handling and file writing).
## Data Storage Format

By default, tasks are stored at `TaskManager/Tasks.txt`. Each line follows this format:

```text
<id>;<STATUS>;<title>